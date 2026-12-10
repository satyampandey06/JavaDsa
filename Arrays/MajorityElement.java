package Arrays;

import java.util.Scanner;

public class MajorityElement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter Number of elements: ");
        int n = sc.nextInt();
        int [] arr = new int[n];
        System.out.println("enter elements: ");
        for(int i=0; i<n; i++){
            arr[i] = sc.nextInt();
        }
        int found =0;
        int element = 0;
        for(int i=0; i<n; i++){
            int count =1;
            for(int j=i+1;j<n; j++){
                if(arr[i]== arr[j]){
                    count++;
                }
            }
            if(count>n/2){
                    element = arr[i];
                    found = 1;
                    break;
                }

        }
        if(found==1){
            System.out.println("Majority elements is :" + element);
        }
        else{
            System.out.println("Not Found Majority Elements.");
        }
        
        sc.close();
    }
}
