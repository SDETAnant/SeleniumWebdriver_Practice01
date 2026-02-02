package java;

public class JavaTest {

	public static void main(String[] args) {
		
		   String[] arr = {"ram", "sam", "nik"};
	        for (String str : arr) {
	            String rev = "";
	            for (int i = str.length() - 1; i >= 0; i--) {
	                rev = rev + str.charAt(i);
	            }

	            System.out.println(rev);
	        }


	}

}
