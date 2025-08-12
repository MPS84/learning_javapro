package lesson_two;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class ExampleStream {

    static List<Person> personList = new ArrayList<>(
        Arrays.asList(
                new Person("Петров Петр Петрович", Person.Position.Director, 50),
                new Person("Сергеев Сергей Сергеевич", Person.Position.Engineer, 40),
                new Person("Иванов Иван Иванович", Person.Position.Manager, 45),
                new Person("Средний Инженер Инженерович", Person.Position.Engineer, 30),
                new Person("Старший Инженер Инженерович", Person.Position.Engineer, 35),
                new Person("Юный Подаван Подаванович", Person.Position.Engineer, 25),
                new Person("Младший Инженер Инженерович", Person.Position.Engineer, 27),
                new Person("Наполставки Работы Делать", Person.Position.Engineer, 20)
        )
    );

    public static void main(String[] args) {
        Stream<Integer> integerStream = Stream.of(5, 2, 10, 9, 4, 3, 10, 1, 13);
        Stream<Integer> integerAltStream = Stream.of(5, 2, 10, 9, 4, 3, 10, 1, 13);
        Stream<Integer> integerDistinctStream = Stream.of(5, 2, 10, 9, 4, 3, 10, 1, 13);

        //Найдите в списке целых чисел 3-е наибольшее число (пример: 5 2 10 9 4 3 10 1 13 => 10)
        Optional<Integer> findFirst = integerStream.sorted(Collections.reverseOrder()).skip(2).findFirst();
        findFirst.ifPresent(System.out::println);

        System.out.println("----------------------");

        //Альтернативная реализация с итеративным выводом
        integerAltStream.sorted(Collections.reverseOrder())
            .skip(2)
            .limit(1)
            .forEach(System.out::println);

        System.out.println("----------------------");

        //Найдите в списке целых чисел 3-е наибольшее «уникальное» число (пример: 5 2 10 9 4 3 10 1 13 => 9, в отличие от прошлой задачи здесь разные 10 считает за одно число)
        Optional<Integer> findDistinctFirst = integerDistinctStream.distinct().sorted(Collections.reverseOrder()).skip(2).findFirst();
        findDistinctFirst.ifPresent(System.out::println);

        System.out.println("----------------------");

        //Имеется список объектов типа Сотрудник (имя, возраст, должность), необходимо получить список имен 3 самых старших сотрудников с должностью «Инженер», в порядке убывания возраста
        personList.stream()
                .filter(filter -> filter.getPosition() == Person.Position.Engineer)
                .sorted(Comparator.comparingInt(Person::getAge).reversed())
                .limit(3)
                .map(Person::getName)
                .forEach(System.out::println);

        System.out.println("----------------------");

        //Имеется список объектов типа Сотрудник (имя, возраст, должность), посчитайте средний возраст сотрудников с должностью «Инженер»
        OptionalDouble average =  personList.stream()
                .filter(filter -> filter.getPosition() == Person.Position.Engineer)
                .mapToInt(Person::getAge).average();

        average.ifPresent(System.out::println);

        System.out.println("----------------------");

        //Найдите в списке слов самое длинное
        Optional maxLengthOfName = personList.stream()
                .map(Person::getName)
                .max(Comparator.comparingInt(String::length));

        maxLengthOfName.ifPresent(System.out::println);

        System.out.println("----------------------");

        //Имеется строка с набором слов в нижнем регистре, разделенных пробелом. Постройте хеш-мапы, в которой будут хранится пары: слово - сколько раз оно встречается во входной строке
        String exampleWordSet = "радио увб-76 буеропрыщ радио жердь хрякохрыч раекокрах спидошлиц нарциссовый зацветение кранокарп хрякохрыч фондошурф вьедливый усикозалп";
        Stream<String> wordSet = Arrays.stream(exampleWordSet.split(" "));

        Map<String, Long> groupByWord = wordSet.collect(
                Collectors.groupingBy(Function.identity(), Collectors.counting())
        );

        System.out.println(groupByWord);

        System.out.println("----------------------");

        //Отпечатайте в консоль строки из списка в порядке увеличения длины слова, если слова имеют одинаковую длины, то должен быть сохранен алфавитный порядок
        String exampleWordSet2 = "ух слово1 словоово2 оченьдлинноеслово3 слово2 слово3 словоово3";
        Stream<String> wordSet2 = Arrays.stream(exampleWordSet2.split(" "));

        wordSet2.sorted(Comparator.comparingInt(String::length))
                .forEach(System.out::println);

        System.out.println("----------------------");

        //Имеется массив строк, в каждой из которых лежит набор из 5 слов, разделенных пробелом, найдите среди всех слов самое длинное, если таких слов несколько, получите любое из них
        List<String> wordSet3 = new ArrayList<>(
                Arrays.asList(
                        "Слово СловоДлинное Слово3 СловоДлинное Слово5",
                        "Машина Колесо Руль Багажник Фара",
                        "Ухо Горло Нос Палец Глаз"
                )
        );

        wordSet3.stream()
                .flatMap(word -> Arrays.stream(word.split(" ")))
                .sorted(Comparator.comparingInt(String::length).reversed())
                .limit(1)
                .forEach(System.out::println);
    }
}
