class Solution {
    ArrayList<Integer> findTwoElement(int arr[]) {
        // code here
        
        int n  = arr.length;
        int sum =0;
       
      
        HashSet<Integer> set = new HashSet<>();
        int rep =0;
        int max = Integer.MIN_VALUE;
        
        for(int x : arr){
           
            if(set.contains(x)){
                rep =  x;
                
            }
            
            set.add(x);
        }
        
       int missing =0;
        
        for(int i= 1; i <= n; i++){
            if(!set.contains(i)){
                missing =i;
                break;
            }
        }
       
       
       
        
        return new ArrayList<>(List.of(rep, missing));
        
        
        
    }
}


// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna