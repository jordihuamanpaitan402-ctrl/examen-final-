import java.util.Scanner;
public class CajeroMenu {
public static void main(String[] args) {
Scanner teclado = new Scanner(System.in);
double saldo = 1000.00;
int operaciones = 0;
int opcion = 0;
while (opcion != 4) {
System.out.println("\n--- CAJERO AUTOMATICO ---");
System.out.println("1. Consultar saldo");
System.out.println("2. Depositar dinero");
System.out.println("3. Retirar dinero");
System.out.println("4. Salir");
System.out.print("Elija una opcion: ");
opcion = teclado.nextInt();
if (opcion == 1) {
System.out.printf("Saldo disponible: S/ %.2f%n", saldo);
} else if (opcion == 2) {
System.out.print("Monto a depositar: S/ ");
double monto = teclado.nextDouble();
if (monto > 0) {
saldo += monto;
operaciones++;
System.out.println("Deposito exitoso.");
} else {
System.out.println("El monto debe ser mayor que cero.");
}
} else if (opcion == 3) {
System.out.print("Monto a retirar: S/ ");
double monto = teclado.nextDouble();
if (monto > 0 && monto <= saldo) {
saldo -= monto;
operaciones++;
System.out.println("Retiro exitoso.");
} else {
System.out.println("Retiro no valido o saldo insuficiente.");
}
} else if (opcion != 4) {
System.out.println("Opcion no valida.");
}
}
System.out.println("Sesion finalizada.");
System.out.println("Operaciones exitosas: " + operaciones);
System.out.printf("Saldo final: S/ %.2f%n", saldo);
teclado.close();
}
}