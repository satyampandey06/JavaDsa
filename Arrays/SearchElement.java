package Arrays;

import java.util.Scanner;

public class SearchElement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Number of Elements: ");
        int n = sc.nextInt();
        int [] arr = new int[n];
        System.out.print("Enter The Array Elements: ");
        for(int i=0; i<n; i++){
            arr[i] = sc.nextInt();
        }
        System.out.print("Enter The Number To search : ");
        int search = sc.nextInt();
        int index = 0;
        for(int i=0; i<n; i++){
            if(search == arr[i]){
                index = i ;
                System.out.println(search+" Element Found At index : " + index);
            }
            
        }
        if(index == 0){
            System.out.println(" Not Found in the array");
        }
        
        sc.close();
    }
}
