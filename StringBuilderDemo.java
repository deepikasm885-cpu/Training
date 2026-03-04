package day6;
import java.util.Scanner;
public class StringBuilderDemo {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String input=sc.nextLine();
        StringBuilder sb=new StringBuilder(input);
        sb.append("Alien force");
        System.out.println(sb);
        sb.insert(1,"XLR8");
        System.out.println(sb);
        sb.delete(1,5);
        System.out.println(sb);
        sb.replace(6,11,"ultimate alien");
        System.out.println(sb);
        sb.reverse();
        System.out.println(sb);

    }
}
