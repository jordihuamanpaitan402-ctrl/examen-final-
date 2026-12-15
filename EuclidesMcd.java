import java.util.Scanner;
public class EuclidesMcd {
public static void main(String[] args) {
Scanner teclado = new Scanner(System.in);
System.out.print("Primer numero: ");
int a = teclado.nextInt();
System.out.print("Segundo numero: ");
int b = teclado.nextInt();
while (a <= 0 || b <= 0) {
System.out.println("Los dos numeros deben ser positivos.");
System.out.print("Primer numero: ");
a = teclado.nextInt();
System.out.print("Segundo numero: ");
b = teclado.nextInt();
}
while (b != 0) {
int residuo = a % b;
a = b;
b = residuo;
}
System.out.println("El Maximo Comun Divisor (MCD) es: " + a);
teclado.close();
}
}