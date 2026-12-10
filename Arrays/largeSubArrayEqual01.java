package Arrays;

public class largeSubArrayEqual01 {
    public static void main(String[] args) {
        int[] arr = {0, 1, 0, 1, 1, 0, 0};
        int n = arr.length;
        int maxLength = 0;
        int start = -1;
        int end = -1;
        for(int i = 0; i < n; i++){
            int countZero = 0;
            int countOne = 0;
            for(int j = i; j < n; j++){
                if(arr[j] == 0){
                    countZero++;
                }
                else{
                    countOne++;
                }        
                if(countZero == countOne){

                    int length = j - i + 1;

                    if(length > maxLength){
                        maxLength = length;
                        start = i;
                        end = j;
                    }
                }
            }
        }
        if(start != -1){
            System.out.println("Longest Subarray Length: " + maxLength);
            System.out.println("Starting Index: " + start);
            System.out.println("Ending Index: " + end);
            System.out.println("Subarray:");
            for(int i = start; i <= end; i++){
            System.out.print(arr[i] + " ");
            }
        }
        else{
            System.out.println("No Equal 0s and 1s Subarray Found");
        }
        }
    }
