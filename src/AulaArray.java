public class AulaArray {
    public static void exibeArray(int[] num) {
        num[2] = 30;
        for (int n: num) {
            System.out.println(n);
        }
    }
    public static void main(String[] args) throws java.lang.Exception {
        int[] numeros = {1, 40, 15, 125, 136, 17, 3};
        exibeArray(numeros);
        System.out.println("--->" + numeros[2]);
    }
}
