import java.util.Scanner;
public class TrianguloHueco {
public static void main(String[] args) {
Scanner teclado = new Scanner(System.in);
System.out.print("Ingrese la altura (N >= 4): ");
int n = teclado.nextInt();
while (n < 4) {
System.out.print("La altura debe ser 4 o mayor: ");
n = teclado.nextInt();
}
for (int fila = 1; fila <= n; fila++) {
for (int columna = 1; columna <= fila; columna++) {
if (columna == 1 || columna == fila || fila == n) {
System.out.print("*");
} else {
System.out.print(" ");
}
}
System.out.println();
}
teclado.close();
}
}