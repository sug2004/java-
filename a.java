import java.util.Arrays;

class a {
	public static void main(String[] args) {
		// int[] arr = {2,3,5,9,14,16,18};
		// int target = 15;
		// int ans = ceiling(arr,target);
		// System.out.println(ans+"->"+arr[ans]);
		// String str = "Today is Friday";
		// System.out.println(reverse(str));

		int arr[] = { 21, 100 };
		int[] ans = arrProd(arr);
		for (int i = 0; i < arr.length; i++) {
			System.out.print(ans[i] + " ");
		}
	}

	static int ceiling(int[] arr, int target) {
		int start = 0;
		int end = arr.length - 1;
		while (start < end) {
			int mid = start + (end - start) / 2;
			if (target < arr[mid])
				end = mid - 1;
			else if (target > arr[mid])
				start = mid + 1;
		}
		return end;
	}

	static String reverse(String str) {
		String arr[] = str.split(" ");
		StringBuilder result = new StringBuilder();
		for (int i = arr.length - 1; i >= 0; i--) {
			result.append(arr[i] + " ");
		}

		return result.toString();
	}

	static int[] arrProd(int[] arr) {
		int[] result = new int[arr.length];
		for (int i = 0; i < arr.length; i++) {
			result[i] = 1; // Initialize to 1
			for (int j = 0; j < arr.length; j++) {
				if (j != i) {
					result[i] *= arr[j];
				}
			}
		}
		return result;
	}

}
