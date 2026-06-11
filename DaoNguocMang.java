import java.util.Scanner;

public class DaoNguocMang {

    public static void main(String[] args) {
       int size;
       int arr[];
       Scanner scanner = new Scanner(System.in);
       do {
           System.out.println("Nhập độ dài mảng");
           size = scanner.nextInt();
           if(size > 20){
               System.out.println("Vui lòng nhập số từ 20 trở xuống");
           }
       }
       while (size > 20);
       arr = new int[size];
       int i = 0;
       while (i < arr.length){
           System.out.print("Nhập phần tử thứ "+(i+1)+": ");
           arr[i] = scanner.nextInt();
           i++;
       }
        System.out.printf("%-20s%s", "Các phần tử ban đầu là : ", "");
        for (int j = 0; j < arr.length; j++) {
            System.out.print(arr[j] + "\t");
        }
        for (int j = 0; j < arr.length / 2; j++) {
            int temp = arr[j];
            arr[j] = arr[size - 1 - j];
            arr[size - 1 - j] = temp;
        }
        System.out.printf("\n%-20s%s", "Sau khi đảo ngược là R: ", "");
        for (int j = 0; j < arr.length; j++) {
            System.out.print(arr[j] + "\t");
        }
    }
}