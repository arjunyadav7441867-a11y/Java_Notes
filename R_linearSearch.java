import java.util.ArrayList;

public class R_linearSearch {

    public static void main(String[] args) {
        int[] arr = { 1, 5, 4, 2, 7, 8, 9, 3, 4 };
        int target = 4;
        int index = 0;
        // System.out.println(Ans(arr,target,index));
        // System.out.println(find_index(arr, target, index));
        // System.out.println(find_L_index(arr, target, arr.length-1));
        // ArrayList<Integer> list=findallIndex(arr, target, index,new ArrayList<>());
        ArrayList<Integer> list = findallIndex2(arr, target, index);
        System.out.print(list);

    }

    static boolean Ans(int[] arr, int target, int index) {
        if (index == arr.length) {
            return false;
        }
        return arr[index] == target || Ans(arr, target, index + 1);
    }

    static int find_index(int[] arr, int target, int index) {
        if (index == arr.length) {
            return -1;
        }
        if (arr[index] == target) {
            return index;
        }
        return find_index(arr, target, index + 1);
    }

    static int find_L_index(int[] arr, int target, int index) {
        if (index == -1) {
            return -1;
        }
        if (arr[index] == target) {
            return index;
        }
        return find_L_index(arr, target, index - 1);
    }

    static ArrayList<Integer> findallIndex(int[] arr, int target, int index, ArrayList<Integer> list) {
        if (index == arr.length) {
            return list;
        }
        if (arr[index] == target) {
            list.add(index);
        }
        return findallIndex(arr, target, index + 1, list);
    }

    // return list this isnot otimal question but better for understanding.
    static ArrayList<Integer> findallIndex2(int[] arr, int target, int index) {
        ArrayList<Integer> list = new ArrayList<>();
        if (index == arr.length) {
            return list;
        }
        if (arr[index] == target) {
            list.add(index);
        }
        ArrayList<Integer> AnsFrombelow_calls = findallIndex2(arr, target, index + 1);
        list.addAll(AnsFrombelow_calls);
        return list;
    }
}
