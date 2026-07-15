package PR1.week05.tutorial;

public class SelectionSortDemo {
	static void main(String[] args) {
		int[] arr = {9, 5, 2 ,7 ,41, 23, 16, 1, 0, -5, -9, -3, 10, 100};
		SelectionSort.printArr(arr);
		System.out.println("\nAfter sorted...");
//		int[] result = SelectionSort.sort(arr);
//		SelectionSort.printArr(result);
//		System.out.println();
//		SelectionSort.printArr(arr);
//		System.out.println("\nAfter s sorted...");
		int[] result2 = selectionSort(arr);
		SelectionSort.printArr(result2);
	}

	public static int[] selectionSort(int[] arr) {
		int[] sortedArr = new int[arr.length];
		for (int i = 0; i < sortedArr.length; i++) {
			int minPosition = i;
			for (int j = i + 1; j < sortedArr.length; j++) {
				if (arr[j] < arr[minPosition]) {
					minPosition = j;
				}
			}
			sortedArr[i] = arr[minPosition];
			arr[minPosition] = arr[i];
//			SelectionSort.printArr(arr);
		}
		return sortedArr;
	}
}
