package Arrays;

import java.util.Scanner;

public class SumElement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Number Of Elements: ");
        int n = sc.nextInt();
        int sum = 0;
        int [] arr = new int[n];
        System.out.print("Enter Elements--> ");
        for(int i=0; i<n; i++){
            arr[i]= sc.nextInt();
        }
        for(int i=0; i<n; i++){
            sum += arr[i];
        }
        System.out.println("The Sum Of all elemets is : "+sum);
        sc.close();  
    }
    
}
