package Java_pgrms_100;

public class bubble_sort {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int num[] = { 2, 8, 9, 5, 7, 6, 3 };
		int size = num.length;
		int temp = 0;
		System.out.println("before sorting");
		for (int num1 : num) {
			System.out.print(num1 + " ");
		}

		for (int i = 0; i < size; i++) {
			for (int j = 0; j < size - i - 1; j++) {

				if (num[j] > num[j + 1]) {
					temp = num[j];
					num[j] = num[j + 1];
					num[j + 1] = temp;
				}
			}

		}
		System.out.println();
		System.out.println("After sorting");
		for (int num1 : num) {
			System.out.print(num1 + " ");

		}

	}
}
