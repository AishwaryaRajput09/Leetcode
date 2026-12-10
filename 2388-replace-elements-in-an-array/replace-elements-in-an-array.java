class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        int n = nums.length;
        int temp[]  = new int[n];
        int j = operations.length;
        int k =0;
        HashMap<Integer,Integer> map = new HashMap<>();
        for(int i = 0 ; i <n ; i++){
            map.put(nums[i], i);
        }
        for(int i = 0; i < j; i++){
                if(map.containsKey(operations[i][0])){
                    nums[map.get(operations[i][0])] = operations[i][1];
                    map.put(nums[map.get(operations[i][0])], map.get(operations[i][0]));
                    map.remove(operations[i][0]);
                }
            }
                    
        
        return nums;

    }
}