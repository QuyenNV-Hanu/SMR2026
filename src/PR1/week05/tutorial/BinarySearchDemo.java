package PR1.week05.tutorial;

public class BinarySearchDemo {
	static void main(String[] args) {
		int[] arr = {-5, -3, 0, 1, 2, 5, 7, 9, 10, 16, 23, 41, 100};
		int targetPosition = BinarySearch.search(arr, 100, 0, arr.length);
		System.out.println(targetPosition);
		int targetPosition2 = binSearch(arr, 100, 0, arr.length);
		System.out.println(targetPosition2);
	}

	public static int binSearch(int[] arr, int keyword, int leftPosition, int rightPosition) {
		if (leftPosition >= rightPosition) {
			return -1;
		}
		int mid = (leftPosition + rightPosition) / 2;
		if (arr[mid] == keyword) {
			return mid;
		} else if (arr[mid] > keyword) {
			return binSearch(arr, keyword, leftPosition, mid - 1);
		}else {
			return binSearch(arr, keyword, mid + 1, rightPosition);
		}
	}
}
