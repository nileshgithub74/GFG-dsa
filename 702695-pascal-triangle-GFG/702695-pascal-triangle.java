class Solution {
    ArrayList<Integer> nthRowOfPascalTriangle(int n) {
        // code here
        ArrayList<Integer> result = new ArrayList<>();
        long ans =1;
      
        
        for(int i =1; i <= n; i++){
            result.add((int)ans);
            
            ans = ans * (n-i)/(i);
        }
        return result;
        
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna