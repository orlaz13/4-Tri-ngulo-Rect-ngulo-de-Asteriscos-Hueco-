import java.util.Scanner;

public class TrianguloHueco {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Ingrese la altura N (>= 4): ");
        int n = sc.nextInt();
        
        if (n < 4) {
            System.out.println("La altura debe ser mayor o igual a 4.");
        } else {
            for (int i = 1; i <= n; i++) {
                for (int j = 1; j <= i; j++) {
                    // Borde izquierdo (j == 1), hipotenusa (j == i), base inferior (i == n)
                    if (j == 1 || j == i || i == n) {
                        System.out.print("* ");
                    } else {
                        System.out.print("  ");
                    }
                }
                System.out.println();
            }
        }
        
        sc.close();
    }
}