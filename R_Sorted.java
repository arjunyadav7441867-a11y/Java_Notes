package Recursion;
public class R_Sorted{
    public static void main(String[] args) {
        int[] arr={1,2,8,4,5,6,7};
        System.out.println(sorted(arr,0));
    }
    static boolean sorted(int[] arr,int index){
        if(arr[index]==arr.length-1){
            return true;
        }
        return (arr[index]<arr[index+1] && sorted(arr, index+1)); 
    }
}