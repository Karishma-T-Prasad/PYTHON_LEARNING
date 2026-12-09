import java.util.ArrayList;
import java.util.List;

class Solution {
    int[] count;
    int[] indexes;

    public List<Integer> countSmaller(int[] nums) {
        int n = nums.length;
        count = new int[n];
        indexes = new int[n];
        
        for (int i = 0; i < n; i++) {
            indexes[i] = i;
        }
        
        mergesort(nums, 0, n - 1);
        
        List<Integer> result = new ArrayList<>(n);
        for (int c : count) {
            result.add(c);
        }
        return result;
    }

    private void mergesort(int[] nums, int start, int end) {
        if (start >= end) {
            return;
        }
        int mid = start + (end - start) / 2;
        mergesort(nums, start, mid);
        mergesort(nums, mid + 1, end);
        merge(nums, start, mid, end);
    }

    private void merge(int[] nums, int start, int mid, int end) {
        int[] temp = new int[end - start + 1];
        int left = start;
        int right = mid + 1;
        int tIndex = 0;
        int rightCount = 0;

        while (left <= mid && right <= end) {
            if (nums[indexes[right]] < nums[indexes[left]]) {
                rightCount++;
                temp[tIndex++] = indexes[right++];
            } else {
                count[indexes[left]] += rightCount;
                temp[tIndex++] = indexes[left++];
            }
        }

        while (left <= mid) {
            count[indexes[left]] += rightCount;
            temp[tIndex++] = indexes[left++];
        }

        while (right <= end) {
            temp[tIndex++] = indexes[right++];
        }

        for (int i = start; i <= end; i++) {
            indexes[i] = temp[i - start];
        }
    }
}