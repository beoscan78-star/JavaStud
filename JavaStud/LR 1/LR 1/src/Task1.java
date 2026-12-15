/*
Определить:
расстояние S
скорость v

есть:
время t
постоянное ускорение a
скорость в нач. м. времени v0
*/

public class Task1 {
//    m+ Tab = создать точку входа
    public static void main(String[] args) {
        double S, v;
        int t = 10, a = 2, v0 = 2;
        v = v0 + (a*t);
        S = v0 * t + (a* (t*t) / 2);

        //%d - вывод значения
        //%f - число с дробными значениями
        System.out.printf("При имеющихся значениях: t= %d, a= %d, v0= %d",t,a,v0);
        System.out.printf("\nРасстояние S= %.2f\nСкорость V= %.2f",S,v);
    }
}