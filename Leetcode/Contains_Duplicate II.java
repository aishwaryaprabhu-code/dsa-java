import java.util.HashMap;
class solution{
  public boolean conatainsNearbyDublicate(int[] nums, int k){
    HashMap<Integer, Integer> last = new HashMap<>();
    for(int i = 0; i <  nums.length; i++){
      if(last.containsKey(nums[i]) && i - last.get(nums[i]) < = k){
        return true;
      }
      last.put(nums[i] , i);
    }
    return false;

  }
}

// complexities
Time: O(n). Space: O(n).
