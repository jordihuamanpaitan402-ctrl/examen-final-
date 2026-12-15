 java.util.Scanner
public class AnalizadorDivisores {
public static void main(String[] args) {
Scanner teclado = new Scanner(System.in);
System.out.print("Ingrese un numero entero (> 1): ");
int n = teclado.nextInt();
while (n <= 1) {
System.out.print("Ingrese un numero mayor que 1: ");
n = teclado.nextInt();
}
int contador = 0;
System.out.print("Divisores de " + n + ": ");
for (int i = 1; i <= n; i++) {
if (n % i == 0) {
System.out.print(i + " ");
contador++;
}
}
System.out.println();
System.out.println("Total de divisores: " + contador);
if (contador == 2) {
System.out.println("Clasificacion: Numero primo");
} else {
System.out.println("Clasificacion: Numero compuesto");
}
teclado.close();
}
}