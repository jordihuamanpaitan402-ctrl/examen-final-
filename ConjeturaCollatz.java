import java.util.Scanner;
public class ConjeturaCollatz {
public static void main(String[] args) {
Scanner teclado = new Scanner(System.in);
System.out.print("Numero inicial (> 1): ");
long n = teclado.nextLong();
while (n <= 1) {
System.out.print("Ingrese un numero mayor que 1: ");
n = teclado.nextLong();
}
int pasos = 0;
System.out.print("Secuencia: " + n);
while (n != 1) {
if (n % 2 == 0) {
n = n / 2;
} else {
n = 3 * n + 1;
}
pasos++;
System.out.print(" -> " + n);
}
System.out.println();
System.out.println("Total de pasos: " + pasos);
teclado.close();
}
}