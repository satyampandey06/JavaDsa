package Arrays;

import java.util.Scanner;

// Find the Leaders in an Array - An element is called a leader if it is greater than or equal to every element to its right.
public class Leaders {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Number of Elements: ");
        int n = sc.nextInt();
        int [] arr = new int[n];
        System.out.println("Enter Elements: ");
        for(int i=0; i<n; i++){
            arr[i] = sc.nextInt();
        }
        int [] Leaders = new int[n];
        int index =0;
        for(int i=0; i<n; i++){
            int flag = 0;
            for(int j=i+1; j<n; j++){
                if(arr[i]< arr[j]){ 
                    flag =1;  
                    break;                       
                }
            }
            if(flag == 0){
                Leaders[index] = arr[i];  
                index++; 
            }

            
        }
        for(int i=0; i<n; i++){
            System.out.print(Leaders[i] + " ");
        }
        sc.close();
    }
}
