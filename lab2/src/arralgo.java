public class arralgo {
    public int max(int[] arr){
    long start = System.nanoTime();
     int maxv=arr[0];
     for(int i=0;i<arr.length;i++){
        if(arr[i]>maxv)
          maxv=arr[i];     
     }
     long end = System.nanoTime();
     System.out.println(" maximum el time:"+(end - start));
     return maxv;
    }
    public int min(int[] arr){
     int minv=arr[0];
     long start = System.nanoTime();
     for(int i=0;i<arr.length;i++){
        if(arr[i]<minv)
          minv=arr[i];     
     }
     long end = System.nanoTime();
     System.out.println(" minimum el time:"+(end - start));
     return minv;
    }
     public int search(int[] arr,int val){
        long start = System.nanoTime();
        int low=arr[0];
        int high=arr[arr.length-1];
        while(low<=high){
        int mid=(low+high)/2;
       if (arr[mid] == val) {
                long end = System.nanoTime();
                System.out.println("binary search time: " + (end - start));
                return mid; 
            } else if (arr[mid] < val) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
    }
    long end = System.nanoTime();
     System.out.println("binary search time: "+(end - start));
    return -1;
     }
}
