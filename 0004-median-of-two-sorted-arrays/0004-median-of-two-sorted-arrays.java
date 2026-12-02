class Solution {
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        int m=nums1.length;
        int n=nums2.length;
        int merge[]=new int[m+n];
        int i=0,j=0,k=0;
        double median=0.0;
        while(i<m && j<n){
            if(nums1[i]<nums2[j]){
                merge[k]=nums1[i];
                i++;
                k++;
            }
            else if(nums1[i]>nums2[j]){
                merge[k]=nums2[j];
                j++;
                k++;
            }
            else{
                merge[k++] = nums1[i++];
                merge[k++] = nums2[j++];
            }
        }
        while(i<m){
            merge[k++]=nums1[i++];
        }
        while(j<n){
            merge[k++]=nums2[j++];
        }
        int x=k/2;
        if(k%2==0)
            median=(merge[x]+merge[x-1])/2.0;
        else
            median=merge[x];
        return median;
    }
}