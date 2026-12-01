package Arrays;

import java.util.Scanner;

public class LargestElement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Number Of Elements: ");
        int n = sc.nextInt();
        int [] arr = new int[n];
        System.out.print("Enter Elements--> ");
        for(int i=0; i<n; i++){
            arr[i]= sc.nextInt();
        }
        int max = arr[0];
        int index = 0;
        for(int i=0; i<n; i++){
            if(max < arr[i]){
                max = arr[i];
                index = i;
            }
        }
        System.out.println("The Largest Of all elemets is : "+max + " At Index : " +index);
        sc.close();  
    }
}
