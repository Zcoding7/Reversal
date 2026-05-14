import java.util.Arrays;

public class ReversePairs {

    public static int reversePairs(int[] nums) {
        return mergeSort(nums, 0, nums.length - 1);
    }

    private static int mergeSort(int[] nums, int l, int r) {
        if (l >= r) return 0;

        int mid = l + (r - l) / 2;
        int count = mergeSort(nums, l, mid) + mergeSort(nums, mid + 1, r);

        // Count reverse pairs across the two sorted halves
        int j = mid + 1;
        for (int i = l; i <= mid; i++) {
            while (j <= r && nums[i] > 2L * nums[j]) j++;
            count += j - (mid + 1);
        }

        
        merge(nums, l, mid, r);
        return count;
    }

    private static void merge(int[] nums, int l, int mid, int r) {
        int[] tmp = Arrays.copyOfRange(nums, l, r + 1);
        int i = 0, j = mid - l + 1, k = l;

        while (i <= mid - l && j <= r - l) {
            if (tmp[i] <= tmp[j]) nums[k++] = tmp[i++];
            else nums[k++] = tmp[j++];
        }
        while (i <= mid - l) nums[k++] = tmp[i++];
        while (j <= r - l) nums[k++] = tmp[j++];
    }

    public static void main(String[] args) {
        int[][] testCases = {
            {1, 3, 2, 3, 1},
            {2, 4, 3, 5, 1},
            {0},
            {-1, -2, -3}
        };

        for (int[] nums : testCases) {
            int[] copy = Arrays.copyOf(nums, nums.length);
            System.out.println("Input:  " + Arrays.toString(copy));
            System.out.println("Pairs:  " + reversePairs(copy));
            System.out.println();
        }
    }
}