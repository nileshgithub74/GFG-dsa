class Solution {
    static ArrayList<Integer> leaders(int arr[]) {
        // code here
        int max = Integer.MIN_VALUE;
        int n = arr.length;
        ArrayList<Integer> list = new ArrayList<>();
        
        for(int i= n-1; i>=0 ; i--){
            if(arr[i] >= max){
                max = arr[i];
                list.add(arr[i]);
            }
        }
        
        return   new ArrayList<>( list.reversed());
    }
}


// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna