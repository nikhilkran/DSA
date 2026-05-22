class SortingAlgo{

    // Sorting algorhtym comes with multiple types:
    // Bubble Sort Technique - in this basically under each iteration i,e inner for loop we will gonna
    // compare start element with next element
    //i,e  Time Complexicity = O(n^2) and Space Complexicity = O(1) because we are not using any extra space for storing data
    public static int[] BubbleSort(int[] arr){
        int n = arr.length; // lenght is property not method under java for Arrays
        for(int i = 0; i < n - 1 ;i++){ // why -1 because of no equality
            for(int j = 0;j < n - i - 1 ;j++){
                 if(arr[j] > arr[j+1]){ // that means we are wrong, highest should come at last for asc order
                 // we need to swap
                    int temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;
                 }
            }

        }
        return arr;
    }
    // Selection Sort Technique
    // Insertion Sort Technique
    // Merge Sort Technique
    // Quick Sort Technique





public static void main (String[] args){
 int[] arr = new int[]{5,15,20,30,10};
  int[] resultArr = BubbleSort(arr);
    // for(int i = 0; i < resultArr.length;i++){
    //     System.out.print(arr[i] + " ");
    // }
        // print the sorted array to verify
        System.out.println(java.util.Arrays.toString(resultArr));
}
}