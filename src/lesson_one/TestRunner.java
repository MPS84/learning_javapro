package lesson_one;

import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.util.*;

public class TestRunner {
    public static void main(String[] args) throws Exception {
        System.out.println("Test run");
        Box box = new Box();
        runTest(box.getClass());
    }

    public static void runTest(Class c) throws Exception {

        Method methodBeforeSuite = null;
        Method methodAfterSuite = null;
        Boolean isFindBeforeSuite = false;
        Boolean isFindAfterSuite = false;

        for (Method m : c.getMethods()) {
            if (m.isAnnotationPresent(BeforeSuite.class)) {
                if (isFindBeforeSuite)
                {
                    throw new Exception("Аннотации BeforeSuite больше одной");
                }
                methodBeforeSuite = m;
                isFindBeforeSuite = true;
            }
            if (m.isAnnotationPresent(AfterSuite.class)) {
                if (isFindAfterSuite)
                {
                    throw new Exception("Аннотации AfterSuite больше одной");
                }
                methodAfterSuite = m;
                isFindAfterSuite = true;
            }
        }

        Map<Annotation, Method> annotationTestSuiteMap = new HashMap<Annotation, Method>();

        for(Method method: c.getDeclaredMethods()) {
            Annotation annotationTest = method.getAnnotation(Test.class);
            if (annotationTest != null) {
                if (!annotationTestSuiteMap.containsKey(annotationTest)) {
                    annotationTestSuiteMap.put(annotationTest, method);
                }
            }
        }


        if (methodBeforeSuite != null) {
            methodBeforeSuite.invoke(null);
        }

        if (annotationTestSuiteMap.size() > 1) {
            List<Map.Entry<Annotation, Method>> list = new ArrayList<>(annotationTestSuiteMap.entrySet());

            Collections.sort(list, new Comparator<Map.Entry<Annotation, Method>>() {
                public int compare(Map.Entry<Annotation, Method> o1, Map.Entry<Annotation, Method> o2) {
                    return ((Test)o1.getKey()).priority() - ((Test)o2.getKey()).priority();
                }
            });

            for (Map.Entry<Annotation, Method> entry : list) {
                entry.getValue().invoke(c.getConstructor().newInstance());
            }
        }

        if (methodAfterSuite != null) {
            methodAfterSuite.invoke(null);
        }

    }

}
