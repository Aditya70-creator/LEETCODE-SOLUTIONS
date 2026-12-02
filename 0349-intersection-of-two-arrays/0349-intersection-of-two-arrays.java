import java.util.Arrays;
class Solution {
    public int[] intersection(int[] nums1, int[] nums2) {
        int c = 0, k = 0;

        int[] arr = new int[nums1.length];

        for (int i = 0; i < nums1.length; i++) {
            for (int j = 0; j < nums2.length; j++) {
                if (nums1[i] == nums2[j]) {
                    boolean found = false;

                    for (int x = 0; x < k; x++) {
                        if (arr[x] == nums1[i]) {
                            found = true;
                            break;
                        }
                    }

                    if (!found) {
                        arr[k++] = nums1[i];
                    }

                    break;
                }
            }
        }

        return Arrays.copyOf(arr, k);
    }
}