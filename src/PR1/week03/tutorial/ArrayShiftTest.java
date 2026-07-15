package PR1.week03.tutorial;

public class ArrayShiftTest {
	public static void main(String[] args) {
		int[] initArr = {2, 3, 5, 7, 11, 13}; // target: 3, 5, 7, 11, 13, 2
		int[] shiftedArr = shiftArrayLeft(initArr);
		for (int i = 0; i < shiftedArr.length; i++) {
			System.out.print(shiftedArr[i] + " - ");
		}
	}

	public static int[] shiftArrayLeft(int[] arr) {
		int[] result = new int[arr.length];
		for (int i = 1; i < arr.length; i++) {
			result[i-1] = arr[i];
		}
		result[arr.length-1] = arr[0];
		return result;
	}
}
