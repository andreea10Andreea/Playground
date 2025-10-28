package exception;

public class CheckedExceptionTest {

    public static void main(String[] args) {

        CheckedExceptionTest myObj = new CheckedExceptionTest();

        try {
            System.out.println("suma=" + myObj.sum(2, -8));
        } catch (AnedreeaCheckedException e) {
            System.out.println("unul dintre numere este mai mic ca 0");
        }
    }


    public int sum(int a, int b) throws AnedreeaCheckedException {
        if (a <= 0 || b <= 0) {
            throw new AnedreeaCheckedException();
        }
        return a + b;
    }

}
