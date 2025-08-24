import java.util.Scanner;
public class PractialTypeD4 {
public static void main(String[] args) {
System.out.println("Numbers That are divisible by 5:");
for (int i = 1; i <= 100; i++) {
if (i % 5 == 0) {
System.out.println("Numbers divisible by 5:");
}
}
System.out.println("Numbers That are divisible by 8:");
for (int i = 1; i <= 100; i++) {
if (i % 8 == 0) {
System.out.println("Numbers divisible by 8:"+i );
}
}
System.out.println("Numbers That are divisible by both 5 and 8 :");
for (int i = 1; i <= 100; i++) {
if (i % 5 == 0 && i % 8 == 0) {
System.out.println("Numbers divisible by both 5 and 8:"+i);
}
}
}
}
