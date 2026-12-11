import java.util.*;
class duplicatevalinarr {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int arr[] = new int[n];
        for(int k=0; k<n;k++){
            arr[k] = sc.nextInt();
        }
        for(int i = 0; i<arr.length;i++){
            for(int j = i+1; j<arr.length; j++){
                if(arr[i] == arr[j]){
                    System.out.println(true);
                }
            }
        }
        System.out.println(false);
    }    
}