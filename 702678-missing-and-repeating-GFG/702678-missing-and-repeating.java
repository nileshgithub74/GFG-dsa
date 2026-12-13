
class Solution {
    ArrayList<Integer> findTwoElement(int arr[]) {

        int n = arr.length;

        int xor = 0;

        for(int i = 0; i < n; i++){
            xor ^= arr[i];
            xor ^= (i + 1);
        }

        // Rightmost set bit
        int bits = xor & -xor;

        int group0 = 0;
        int group1 = 0;

        for(int i = 0; i < n; i++){

            if((arr[i] & bits) == 0){
                group0 ^= arr[i];
            }else{
                group1 ^= arr[i];
            }

            if(((i + 1) & bits) == 0){
                group0 ^= (i + 1);
            }else{
                group1 ^= (i + 1);
            }
        }

        int rep = 0;
        int missing = 0;

        boolean found = false;

        for(int x : arr){
            if(x == group0){
                found = true;
                break;
            }
        }

        if(found){
            rep = group0;
            missing = group1;
        }else{
            rep = group1;
            missing = group0;
        }

        return new ArrayList<>(List.of(rep, missing));
    }
}


// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna