package Arrays;

public class onceAppeared {
    public static void main(String[] args) {
        int[] arr = {2, 2, 6, 3, 5, 4, 5, 3, 4};
        int notAppeared = 0;
        for(int i=0; i<arr.length; i++){
            int pointer = arr[i];
            int flag =0;
        
            for(int k = 0; k < i; k++){
                if(pointer == arr[k]){
                    flag = 1;
                    break;
                }
            }
             // If already appeared before, skip this element
            if(flag == 1){
                continue;
            }
            for(int j=i+1; j<arr.length; j++){
                if(pointer == arr[j]){
                    flag = 1;
                    break;
                }
            }
            if(flag == 0){
                notAppeared = arr[i];
                break;
            }  
        }
        System.out.println("Once Appeared : "+notAppeared);
    }
}
