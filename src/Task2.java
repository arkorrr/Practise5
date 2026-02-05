import java.util.Arrays;

public class Task2
{
    public static void main(String[] args)
    {
        String[] cities = { "Киев", "Харьков", "Одесса", "Днепр", "Львов", "Киев" };

        System.out.println("Все места: ");
        Arrays.stream(cities).forEach(System.out::println);

        System.out.println("Больше 6 символов: ");
        Arrays.stream(cities).filter(x -> x.length() > 6).forEach(System.out::println);


        var count = Arrays.stream(cities).filter(x -> x.equals("Киев")).count();
        System.out.println("Дубликаты мест: " + count);

        System.out.println("Все места на букву: ");
        Arrays.stream(cities).filter(city -> city.startsWith("К")).forEach(System.out::println);
    }
}
