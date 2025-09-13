package Java_pgrms_100;

public class fibonacci_series_pprogram {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n1 = 0;
		int n2 = 1;
		int n3;
		int count = 10;
		for (int i=2;i<count;i++) {
			n3 = n1+n2;
			System.out.println(n3);
			n1 = n2;
			n2= n3	;
			
		}

	}

}
