import java.io.Console;
import java.util.Scanner; // библиотека для сканера
public class Task2 {
    public static void main(String[] args) {
        /* 9 задание
        Найти длинну окружности L и площадь круга S
        Задается радиус R и pi = 3.14
         */
        double L, S, pi = 3.14;
        int R=0;
        System.out.println("Введите радиус: ");

        Scanner in = new Scanner(System.in);
        R = in.nextInt();

        L = 2*pi*R;
        S = pi * (R*R);

        System.out.printf("при R= %d\nL= %.2f\nS= %.2f",R,L,S);
    }
}
