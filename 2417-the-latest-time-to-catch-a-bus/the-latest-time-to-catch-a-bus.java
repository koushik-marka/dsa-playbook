class Solution {
    public int latestTimeCatchTheBus(int[] buses, int[] arr, int capacity) {
        Arrays.sort(arr);
        Arrays.sort(buses);
        int i=0;
        int j=0;
        int ans=0;
        while(i<buses.length){
            int temp=capacity;
            while(j<arr.length &&arr[j]<=buses[i] &&temp>0){
                temp--;
                j++;
            }
            if(i==buses.length-1){
                if(temp>0) ans=buses[i];
                else ans=arr[j-1]-1;
            }
            i++;
            
        }
        for(int k=arr.length-1;k>=0;k--){
                if(ans==arr[k]) ans--;
            }
        return ans;
    }
}