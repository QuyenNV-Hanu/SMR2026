package PR1.week05.tutorial;

public class SelectionSort {

	// TODO: getters & setters; toString(), etc.

	public static int[] sort(int[] arr) {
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
		}
		return sortedArr;
	}

	public static void printArr(int[] arr) {
		for (int i = 0; i < arr.length; i++) {
			System.out.print(arr[i] + " ");
		}
		System.out.println();
	}
}
