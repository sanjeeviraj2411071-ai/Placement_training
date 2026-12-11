import java.util.*;
class arraysecmax {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int arr[] = new int[n];
        int secmx = Integer.MIN_VALUE;
        for(int k=0; k<n;k++){
            arr[k] = sc.nextInt();
        }
        int val = Integer.MIN_VALUE;
        for(int i=0; i<arr.length;i++){
            if(arr[i] > val){
                secmx = val;
                val = arr[i];
            }
          else if(arr[i]>secmx && arr[i]!=val){
            secmx = arr[i];
          }
        }
        System.out.println(secmx);
    }
}