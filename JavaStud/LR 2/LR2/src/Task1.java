/*
Будут использованны: 
Массивы, перебор массива
Сканер
*/
import java.util.Scanner;
// import java.io.Console;
public class Task1 {
    public static void main(String[] args) {
        int arr[];
        arr = new int[10];

        System.out.println("Введите 10 символов:");
        Scanner in = new Scanner(System.in);
        for(int n = 0; n <arr.length;n++){
            arr[n] = in.nextInt();
        }
        in.close(); // закрыл поток in

        int zero_id = -1;
        for(int m = 0; m<arr.length; m++){
            if(arr[m] == 0){
                zero_id = m;
            }
        }

        int summ = 0;
        for(int i = zero_id+1; i < arr.length; i++ ){
            summ += arr[i];
        }
        System.out.println("сумма = " +  summ); 
        
    }
}
