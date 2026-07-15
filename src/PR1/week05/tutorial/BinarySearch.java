package PR1.week05.tutorial;

public class BinarySearch {
	// [1, 2, 3, 4, 5, 6, 7, 8, 9]

	public static int search(int[] arr, int keyword, int leftPosition, int rightPosition) {
		if (leftPosition >= rightPosition) {
			return -1;
		}
		int mid = (leftPosition + rightPosition) / 2;
		if (arr[mid] == keyword) {
			return mid;
		} else if (arr[mid] > keyword) {
			return search(arr, keyword, leftPosition, mid - 1);
		}else {
			return search(arr, keyword, mid + 1, rightPosition);
		}
	}
}
