/*
бУдет использовано:
Рандом
Двумерные массивы
сканеры
*/
import java.util.Scanner;

public class Task2 {
    public static void main(String[] args){
        System.out.println("введите размеры двумерного массива nxm: ");
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int m = in.nextInt();
        in.close();
        int[][] arr2 = new int[n][m];

        int a = -10;
        int b = 10;
        for(int row = 0; row < n; row++){
            for(int col = 0; col < m; col++){
                // random (-10;10)
                arr2[row][col] =  a + (int)(Math.random() * (b - a + 1));;

            }
        }

        //демонстрация
        System.out.println("Матрица "+n+"x"+m); 
        for(int row = 0; row < n; row++){
            for(int col = 0; col < m; col++){
                System.out.print("["+arr2[row][col]+"]"); 
            }
            System.out.println("\n"); 
        }
        System.out.println("Матрица "+n+"x"+m); 
        for(int row = 0; row < n; row++){
            for(int col = 0; col < m; col++){
                System.out.print("["+row+","+col+"]"); 
            }
            System.out.println("\n"); 
        }

        // элементы под гл диагональю определяются тем, что n>m всегда. На диагонали лни равны, над m>n
        int sum_under_main_diagonal = 0;
        for(int row = 0; row < n; row++){
            for(int col = 0; col < m; col++){
                if(row > col){
                    sum_under_main_diagonal += arr2[row][col];
                } 
            } 
        }
        System.out.println("Сумма под главной диагональю: "+ sum_under_main_diagonal); 

    }
}
