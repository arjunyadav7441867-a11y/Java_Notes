public class S_binary {
    public static void main(String[] args) {
        int[] arr={6,7,0,1,2,3,4,5};
        System.out.println(Search(arr,0));
    }

    static int Search(int[] arr,int t){
        int s=0;
        int e=arr.length-1;
        while (s<=e) {
            int mid=s+(e-s)/2;
            if(arr[mid]==t){
                return mid;
            }
            if(arr[mid]>t){
                e=mid-1;
            }else{
                s=mid+1;
            }
        }
        return -1;
    }

}
