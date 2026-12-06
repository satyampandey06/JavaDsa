package Arrays;

import java.util.Scanner;

public class secondLargest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Number of elements in array: ");
        int n = sc.nextInt();
        System.out.println("Enter all elements:  ");
        int [] arr = new int[n];
        for(int i=0; i<n; i++){
            arr[i] = sc.nextInt();
        }
        int Largest = arr[0];
        int secondLargest =arr[0];

        for(int i=0; i<n; i++){
            if(Largest< arr[i]){
                secondLargest = Largest;
                Largest = arr[i];
                
            }
            else if(Largest>arr[i] && secondLargest<arr[i]){
                secondLargest = arr[i];
            }
            
        }
        System.out.println("The Value Of Second Largest is : "+ secondLargest + " and Largest is :" + Largest);

        sc.close();
    }
}
