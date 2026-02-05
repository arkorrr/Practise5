import java.util.Arrays;
import java.util.Random;

public class Task1
{
    public static int[] fillArray(int size, int bound)
    {
        int[] arr = new int[size];
        Random rand = new Random();
        for (int i = 0; i < size; i++)
        {
            arr[i] = rand.nextInt(bound);
        }
        return arr;
    }

    public static void printArray(int[] arr)
    {
        for (int i : arr)
        {
            System.out.println(i);
        }
    }

    public static void main(String[] args)
    {
        int[] numbers = fillArray(10,100);

        System.out.println("Парные: ");
        Arrays.stream(numbers).filter(x -> x % 2 == 0).forEach(System.out::println);
        System.out.println("Непарные: ");
        Arrays.stream(numbers).filter(x -> x % 2 != 0).forEach(System.out::println);

        System.out.println("--------------------: ");
        Arrays.stream(numbers).filter(x -> x == 22).forEach(System.out::println);
    }
}
