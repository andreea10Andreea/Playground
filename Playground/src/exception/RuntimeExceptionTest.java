package exception;

public class RuntimeExceptionTest {


    public static void main(String[] args) {
        RuntimeExceptionTest runtimeExceptionTest = new RuntimeExceptionTest();
        int avans = 3;
        int lichidare = -1;
        String nume = "Ion Popescu";

        try {
            runtimeExceptionTest.calculeaza(avans, lichidare);
        } catch (AndreeaRuntimeException | AndreeaRuntimeException2 e) {
            System.out.println("ceva e in neregula cu avansul si lichidarea userului " + nume);
        }

    }

    public void calculeaza(int a, int b) {
        RuntimeExceptionTest runtimeExceptionTest = new RuntimeExceptionTest();

        try {
            System.out.println(runtimeExceptionTest.sum(a, b));
            System.out.println(runtimeExceptionTest.multiply(a, b));
        } catch (AndreeaRuntimeException | AndreeaRuntimeException2 e) {
            throw e;
        }


        System.out.println("aceasta este ultima linie din program");
    }


    /**
     * Aceasta metoda face suma a doua numere. Daca unul dintre numere este mai mic sau egal cu 0, se arunca o exceptie
     *
     * @param a primul numar care se aduna
     * @param b al doilea numar care se aduna
     * @return suma celor 2 numere
     * @throws AndreeaRuntimeException
     */
    public int sum(int a, int b) {
        if (a <= 0 || b <= 0) {
            throw new AndreeaRuntimeException();
        }
        return a + b;
    }

    public int multiply(int a, int b) {
        if (a == 0 || b == 0) {
            throw new AndreeaRuntimeException2();
        }
        return a * b;
    }
}
