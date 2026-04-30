import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

public class App {

    public static void main(String[] args) throws Exception {

        List<Apple> apples = List.of(
                new Apple(Color.GREEN, 120),
                new Apple(Color.RED, 170),
                new Apple(Color.GREEN, 150),
                new Apple(Color.RED, 110),
                new Apple(Color.GREEN, 89),
                new Apple(Color.RED, 75),
                new Apple(Color.GREEN, 180),
                new Apple(Color.RED, 115));

        // STEP 1 - Funzioni hard-coded

        System.out.println("--- STEP 1: hard-coded ---");

        List<Apple> greenApples = filterGreenApples(apples);
        for (Apple apple : greenApples) {
            System.out.println(apple.getColor());
        }

        List<Apple> redApples = filterRedApples(apples);
        for (Apple apple : redApples) {
            System.out.println(apple.getColor());
        }

        // STEP 2 - Parametrizzazione colore e peso

        System.out.println("--- STEP 2: parametrizzazione ---");

        List<Apple> greenApples2 = filterApplesByColor(apples, Color.GREEN);
        for (Apple apple : greenApples2) {
            System.out.println(apple.getColor());
        }

        List<Apple> heavyApples = filterApplesByWeight(apples, 150);
        for (Apple apple : heavyApples) {
            System.out.println(apple.getWeight());
        }

        // STEP 3 - Interfaccia Predicate custom + classi

        System.out.println("--- STEP 3: predicate interface ---");

        List<Apple> greenApples3 = filterApples(apples, new AppleGreenColorPredicate());
        for (Apple apple : greenApples3) {
            System.out.println(apple.getColor());
        }

        List<Apple> heavyApples3 = filterApples(apples, new AppleWeightPredicate());
        for (Apple apple : heavyApples3) {
            System.out.println(apple.getWeight());
        }

        List<Apple> redHeavyApples = filterApples(apples, new AppleRedHeavyPredicate());
        for (Apple apple : redHeavyApples) {
            System.out.println(apple.getColor() + " " + apple.getWeight());
        }

        // STEP 4 - Lambda inline + Predicate<T> di Java

        System.out.println("--- STEP 4: lambda ---");

        Predicate<Apple> isGreen = (Apple a) -> a.getColor().equals(Color.GREEN);
        Predicate<Apple> isHeavy = (Apple a) -> a.getWeight() > 150;
        Predicate<Apple> isRedHeavy = (Apple a) -> a.getColor().equals(Color.RED) && a.getWeight() > 150;

        List<Apple> greenApples4 = filterApples(apples, isGreen);
        for (Apple apple : greenApples4) {
            System.out.println(apple.getColor());
        }

        List<Apple> heavyApples4 = filterApples(apples, isHeavy);
        for (Apple apple : heavyApples4) {
            System.out.println(apple.getWeight());
        }

        List<Apple> redHeavyApples4 = filterApples(apples, isRedHeavy);
        for (Apple apple : redHeavyApples4) {
            System.out.println(apple.getColor() + " " + apple.getWeight());
        }

        // Lambda passate direttamente inline, senza variabile
        List<Apple> greenApples5 = filterApples(apples, a -> a.getColor().equals(Color.GREEN));
        for (Apple apple : greenApples5) {
            System.out.println(apple.getColor());
        }
    }

    // STEP 1 - Funzioni hard-coded

    public static List<Apple> filterGreenApples(List<Apple> apples) {
        List<Apple> result = new ArrayList<>();
        for (Apple apple : apples) {
            if (apple.getColor().equals(Color.GREEN)) {
                result.add(apple);
            }
        }
        return result;
    }

    public static List<Apple> filterRedApples(List<Apple> apples) {
        List<Apple> result = new ArrayList<>();
        for (Apple apple : apples) {
            if (apple.getColor().equals(Color.RED)) {
                result.add(apple);
            }
        }
        return result;
    }

    // STEP 2 - Parametrizzazione colore e peso

    public static List<Apple> filterApplesByColor(List<Apple> apples, Color color) {
        List<Apple> result = new ArrayList<>();
        for (Apple apple : apples) {
            if (color.equals(apple.getColor())) {
                result.add(apple);
            }
        }
        return result;
    }

    public static List<Apple> filterApplesByWeight(List<Apple> apples, int weight) {
        List<Apple> result = new ArrayList<>();
        for (Apple apple : apples) {
            if (apple.getWeight() > weight) {
                result.add(apple);
            }
        }
        return result;
    }

    // STEP 3 - Interfaccia Predicate custom + classi

    interface ApplePredicateInterface extends Predicate<Apple> {
        boolean test(Apple apple);
    }

    static class AppleGreenColorPredicate implements ApplePredicateInterface {
        public boolean test(Apple apple) {
            return Color.GREEN.equals(apple.getColor());
        }
    }

    static class AppleRedColorPredicate implements ApplePredicateInterface {
        public boolean test(Apple apple) {
            return Color.RED.equals(apple.getColor());
        }
    }

    static class AppleWeightPredicate implements ApplePredicateInterface {
        public boolean test(Apple apple) {
            return apple.getWeight() > 150;
        }
    }

    static class AppleLightPredicate implements ApplePredicateInterface {
        public boolean test(Apple apple) {
            return apple.getWeight() <= 150;
        }
    }

    static class AppleRedHeavyPredicate implements ApplePredicateInterface {
        public boolean test(Apple apple) {
            return Color.RED.equals(apple.getColor()) && apple.getWeight() > 150;
        }
    }

    public static List<Apple> filterApples(List<Apple> apples, ApplePredicateInterface predicate) {
        List<Apple> result = new ArrayList<>();
        for (Apple apple : apples) {
            if (predicate.test(apple)) {
                result.add(apple);
            }
        }
        return result;
    }

    // STEP 4 - Lambda inline + Predicate<T> di Java

    public static List<Apple> filterApples(List<Apple> apples, Predicate<Apple> predicate) {
        List<Apple> result = new ArrayList<>();
        for (Apple apple : apples) {
            if (predicate.test(apple)) {
                result.add(apple);
            }
        }
        return result;
    }

}