import java.util.Scanner;
public class Task2_2 {
    public static void main(String[] args) {
    /*
    Задание 24
    Шестиугольная призма
    вводится сторона основания a
    и высота h
    Найти: S площадь поверхности и V объем
     */
        int a = 0, h = 0;
        double S, V;

        Scanner in = new Scanner(System.in);
        System.out.println("введите сторону основания шестиугольной призмы:");
        a = in.nextInt();
        System.out.println("Введите высоту:");
        h = in.nextInt();

        double S_osn = (((3*Math.sqrt(3))/2) * Math.pow(a,2));
        S = S_osn * 2 + (6*a*h) ;
        V = S_osn * h;

        System.out.printf("Площадь основания = %.2f\nПлощадь поверхности = %.2f\nОбъем = %.2f",S_osn,S,V);
    }
}
