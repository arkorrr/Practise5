import java.time.LocalDate;
import java.time.Period;
import java.util.List;

public class Task3 {
    public static void main(String[] args) {
        Firm firm1 = new Firm(
                "TechVision",
                LocalDate.of(2010, 5, 12),
                "IT",
                "Іваненко Петро Сергійович",
                120,
                "м. Київ, вул. Хрещатик, 15"
        );
        Firm firm2 = new Firm(
                "MarketPro",
                LocalDate.of(2015, 3, 1),
                "Маркетинг",
                "Коваленко Олена Михайлівна",
                45,
                "м. Львів, проспект Свободи, 22"
        );
        Firm firm3 = new Firm(
                "AgroFuture",
                LocalDate.of(2000, 9, 20),
                "Агробізнес",
                "Сидоренко Андрій Павлович",
                300,
                "м. Одеса, вул. Дерибасівська, 7"
        );

        List<Firm> firms = List.of(firm1, firm2, firm3);

        System.out.println("Все фирмы: ");
        firms.forEach(System.out::println);

        System.out.println("Все фирмы который имеют название Food: ");
        firms.stream().filter(x -> x.name().equals("Food")).forEach(System.out::println);

        System.out.println("Все фирмы маркетинг: ");
        firms.stream().filter(x -> x.businessProfile().equals("Маркетинг")).forEach(System.out::println);

        System.out.println("Все фирмы маркетинг или IT: ");
        firms.stream().filter(x -> x.businessProfile().equals("Маркетинг") || x.businessProfile().equals("IT")).forEach(System.out::println);

        System.out.println("Все фирмы работников больше 100: ");
        firms.stream().filter(x -> x.employeesCount() > 100).forEach(System.out::println);

        System.out.println("Все фирмы работников от 100 до 300: ");
        firms.stream().filter(x -> x.employeesCount() > 100).forEach(System.out::println);

        System.out.println("Все фирмы находяться в Лондоне: ");
        firms.stream().filter(x -> x.address().contains("Лондон")).forEach(System.out::println);

        System.out.println("Все фирмы имя директора White: ");
        firms.stream().filter(x -> x.directorFullName().contains("White")).forEach(System.out::println);

        System.out.println("Все фирмы созданые более двух лет назад: ");
        firms.stream().filter(x -> Period.between(x.founded(), LocalDate.now()).getYears() > 2).forEach(System.out::println);

        System.out.println("Все фирмы созданые более 150 дней назад: ");
        firms.stream().filter(x -> Period.between(x.founded(), LocalDate.now()).getDays() > 150 || Period.between(x.founded(), LocalDate.now()).getYears() > 0).forEach(System.out::println);

        System.out.println("Все фирмы с именем директора Black а название фирмы White: ");
        firms.stream().filter(x -> x.directorFullName().contains("Black") && x.name().contains("White")).forEach(System.out::println);

    }
}
