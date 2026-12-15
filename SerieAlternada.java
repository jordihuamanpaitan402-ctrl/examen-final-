import java.util.Scanner;
public class SerieAlternada {
public static void main(String[] args) {
Scanner teclado = new Scanner(System.in);
System.out.print("Ingrese la cantidad de terminos (N): ");
int n = teclado.nextInt();
while (n < 1) {
System.out.print("Ingrese un valor positivo: ");
n = teclado.nextInt();
}
long suma = 0;
System.out.print("Desarrollo: ");
for (int i = 1; i <= n; i++) {
long cuadrado = (long) i * i;
if (i % 2 != 0) {
suma += cuadrado;
System.out.print("+" + cuadrado);
} else {
suma -= cuadrado;
System.out.print("-" + cuadrado);
}
if (i < n) {
System.out.print(" ");
}
}
System.out.println();
System.out.println("Resultado total de la serie: " + suma);
teclado.close();
}
}