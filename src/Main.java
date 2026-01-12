//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
  int arr[]={14,13,10,1};
  /*
  simulation for what happens in merge sort
  MergeSort.merge(arr,0,0,1);
    MergeSort.merge(arr,2,2,3);
    MergeSort.merge(arr, 0, 1, 3);
*/
    MergeSort.mergeSort(arr,0,arr.length-1);

    System.out.println(Arrays.toString(arr));
}
