public class S_pivot {
    public static void main(String[] args) {
        int[] arr={6,7,0,1,2,3,4,5};
        System.out.println(search(arr, 0));
    }

    static int search(int[] nums, int t) {
    int s = 0, e = nums.length - 1;
    while (s <= e) {
        int m = s + (e - s) / 2;
        if (nums[m] == t) return m;

        if (nums[s] <= nums[m]) {              // left half [s..m] is sorted
            if (nums[s] <= t && t < nums[m]) e = m - 1;
            else s = m + 1;
        } else {                               // right half [m..e] is sorted
            if (nums[m] < t && t <= nums[e]) s = m + 1;
            else e = m - 1;
        }
    }
    return -1;
}
}
