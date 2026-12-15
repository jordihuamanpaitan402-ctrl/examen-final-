import java.util.Scanner;
public class FibonacciPares {
public static void main(String[] args) {
Scanner teclado = new Scanner(System.in);
System.out.print("Cantidad de terminos (N >= 2): ");
int n = teclado.nextInt();
while (n < 2) {
System.out.print("Ingrese N igual o mayor que 2: ");
n = teclado.nextInt();
}
long a = 0;
long b = 1;
long sumaPares = 0;
System.out.print("Serie: ");
for (int i = 1; i <= n; i++) {
System.out.print(a + " ");
if (a % 2 == 0) {
sumaPares += a;
}
long siguiente = a + b;
a = b;
b = siguiente;
}
System.out.println();
System.out.println("Suma de terminos pares: " + sumaPares);
teclado.close();
}
}