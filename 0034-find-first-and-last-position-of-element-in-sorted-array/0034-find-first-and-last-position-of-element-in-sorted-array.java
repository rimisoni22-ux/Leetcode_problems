class Solution {
    public int[] searchRange(int[] arr, int tar) {
        int first = findFirst(arr,tar);
        int last = findLast(arr,tar);
        return new int[]{first,last};
    }
    // find first occurence of tar
    private int findFirst(int[]arr,int tar){

 
     int lo =0,hi=arr.length-1;
        int idx = -1;
        while(lo<=hi){
            int mid =lo+(hi-lo)/2;
            if(arr[mid]>tar){
                hi = mid-1;
            }else if(arr[mid]<tar){
                lo =mid+1;
            }else{// arr[mid]==tar
                idx = mid;
                hi =mid -1;
            }
        }
            return idx;
}
//find last occurrence of tar
private int findLast(int []arr, int tar){
int lo = 0,hi=arr.length-1;
int idx= -1;
while(lo<=hi){
    int mid=lo+(hi-lo)/2;
    if(arr[mid]>tar){
        hi=mid-1;
    }else if(arr[mid]<tar){
        lo = mid+1;
    }else{
        idx=mid;
        lo=mid+1;
    }
}
return idx;   
}
}