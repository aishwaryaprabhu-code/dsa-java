#import java.util.HashMap;
class solution{
    public int subarraySum(int[] nums, int k){
    HashMap<Integer, Integer> count = new HashMap<>();
    count.put(0, 1);
    int sum = 0;
    int result = 0;

    for(int n : nums){
       sum += n;
       if(count.containsKey(sum- k)){
          result += count.get(sum - k);
       }
      count.put(sum, count.gerOrDefault(sum, 0) + 1);
    }
      return result;
    }
}

// complexities
time = O(n)
space = O(n)
  
  
