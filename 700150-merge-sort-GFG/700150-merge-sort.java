class Solution {
  public void  merge(int[] arr, int low, int mid, int high) {
    int i = low;
    int j = mid + 1;
    int k = 0;
    int[] result = new int[high - low + 1];

    while (i <= mid && j <= high) {
      if (arr[i] <= arr[j]) {
        result[k++] = arr[i++];
      } else {
        result[k++] = arr[j++];
      }
    }

    while (i <= mid) {
      result[k++] = arr[i++];
    }

    while (j <= high) {
      result[k++] = arr[j++];
    }

    int index =low;
    for(int t =0; t < result.length; t++){
        arr[index++] = result[t];
    }
  }

  public void mergeSort(int arr[], int l, int r) {
    // code here
    int n = arr.length;

    if (l < r) {
      int mid = (l + r) / 2;

      mergeSort(arr, l, mid);
      mergeSort(arr, mid + 1, r);
      merge(arr, l, mid, r);
    }
  
    
    
  }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna