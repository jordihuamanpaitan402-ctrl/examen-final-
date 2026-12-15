import java.util.Scanner;
public class AnalizadorCifras {
public static void main(String[] args) {
Scanner teclado = new Scanner(System.in);
System.out.print("Ingrese un entero positivo: ");
int numero = teclado.nextInt();
while (numero <= 0) {
System.out.print("Ingrese un numero mayor que cero: ");
numero = teclado.nextInt();
}
int pares = 0;
int impares = 0;
int mayor = 0;
int copia = numero;
while (copia > 0) {
int cifra = copia % 10;
if (cifra % 2 == 0) {
pares++;
} else {
impares++;
}
if (cifra > mayor) {
mayor = cifra;
}
copia = copia / 10;
}
System.out.println("Digitos pares: " + pares);
System.out.println("Digitos impares: " + impares);
System.out.println("Digito mayor: " + mayor);
teclado.close();
}
}