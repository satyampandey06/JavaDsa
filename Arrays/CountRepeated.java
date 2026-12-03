package Arrays;
// Count how many times an element occurs in an array.
import java.util.Scanner;

public class CountRepeated {
    public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
       System.out.print("Enter Number of elements in array: ");
        int n = sc.nextInt();
        System.out.println("Enter all elements:  ");
        int [] arr = new int[n];
        for(int i=0; i<n; i++){
            arr[i] = sc.nextInt();
        }
        System.out.println("Enter target element : ");
        int target = sc.nextInt();
        int count = 0;
        for(int i=0; i<n; i++){
            if(target == arr[i]){
              count+=1;
            }
        }
        if(count!=0){
            System.out.println("The " + target + " Element is in array "+ count + " times.");
        }
        else{
            System.out.println(target+ " is not appeared in this array");
        }
       sc.close(); 
    }
    
}
