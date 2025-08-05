package lesson_one;

import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.util.*;

public class TestRunner {
    public static void main(String[] args) throws Exception {
        System.out.println("Test run");
        Box box = new Box();
        runTest(box.getClass(), box);
    }

    public static void runTest(Class c, Object instance ) throws Exception {
        //Параметр instance - для вызова нестатических методов необходимо передавать экземпляр объекта

        Map<Annotation, Method> annotationBeforeSuiteMap = new HashMap<Annotation, Method>();
        Map<Annotation, Method> annotationAfterSuiteMap = new HashMap<Annotation, Method>();
        Map<Annotation, Method> annotationTestSuiteMap = new HashMap<Annotation, Method>();

        for(Method method: c.getDeclaredMethods()) {
            Annotation annotationAfterSuite = method.getAnnotation(AfterSuite.class);
            if (annotationAfterSuite != null) {
                if (!annotationAfterSuiteMap.containsKey(annotationAfterSuite)) {
                    annotationAfterSuiteMap.put(annotationAfterSuite, method);
                }
            }

            Annotation annotationBeforeSuite = method.getAnnotation(BeforeSuite.class);
            if (annotationBeforeSuite != null) {
                if (!annotationBeforeSuiteMap.containsKey(annotationBeforeSuite)) {
                    annotationBeforeSuiteMap.put(annotationBeforeSuite, method);
                }
            }

            Annotation annotationTest = method.getAnnotation(Test.class);
            if (annotationTest != null) {
                if (!annotationTestSuiteMap.containsKey(annotationTest)) {
                    annotationTestSuiteMap.put(annotationTest, method);
                }
            }
        }

        if (annotationBeforeSuiteMap.size() > 1) {
            throw new Exception("Аннотации AfterSuite больше одной");
        }

        if (annotationAfterSuiteMap.size() > 1) {
            throw new Exception("Аннотации BeforeSuite больше одной");
        }

        if (annotationBeforeSuiteMap.size() == 1) {
            Method method = (Method) ((HashMap) annotationBeforeSuiteMap).values().toArray()[0];
            method.invoke(null);
        }

        if (annotationTestSuiteMap.size() > 1) {
            List<Map.Entry<Annotation, Method>> list = new ArrayList<>(annotationTestSuiteMap.entrySet());

            Collections.sort(list, new Comparator<Map.Entry<Annotation, Method>>() {
                public int compare(Map.Entry<Annotation, Method> o1, Map.Entry<Annotation, Method> o2) {
                    return ((Test)o1.getKey()).priority() - ((Test)o2.getKey()).priority();
                }
            });

            for (Map.Entry<Annotation, Method> entry : list) {
                entry.getValue().invoke(instance); //Вызов нестатического метода объекта
            }
        }

        if (annotationAfterSuiteMap.size() == 1) {
            Method method = (Method) ((HashMap) annotationAfterSuiteMap).values().toArray()[0];
            method.invoke(null);
        }

    }

}
