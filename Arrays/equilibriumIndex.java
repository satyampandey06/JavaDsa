package Arrays;

import java.util.Scanner;

public class equilibriumIndex {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Number of Elements: ");
        int n = sc.nextInt();
        int [] arr = new int[n];
        System.out.println("Enter Elements: ");
        for(int i=0; i<n; i++){
            arr[i] = sc.nextInt();
        }
        int flag = 0;
        int index = -1;

        for(int i = 0; i < n; i++){

            int sumLeft = 0;
            int sumRight = 0;

            for(int j = 0; j < i; j++){
                sumLeft += arr[j];
            }
            
            for(int j = i + 1; j < n; j++){
                sumRight += arr[j];
            }

            if(sumLeft == sumRight){
                index = i;
                flag = 1;
                break;
            }
        }

        if(flag == 1){
            System.out.println("Equilibrium Index: " + index);
        }
        else{
            System.out.println("No Equilibrium Index Found");
        }
        sc.close();
    }
}
