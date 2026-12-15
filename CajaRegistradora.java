public static void main(String[] args) {
Scanner teclado = new Scanner(System.in);
double subtotal = 0;
System.out.print("Precio producto (0 para salir): ");
double precio = teclado.nextDouble();
while (precio != 0) {
if (precio > 0) {
System.out.print("Cantidad: ");
int cantidad = teclado.nextInt();
while (cantidad <= 0) {
System.out.print("Ingrese una cantidad mayor que cero: ");
cantidad = teclado.nextInt();
}
subtotal += precio * cantidad;
} else {
System.out.println("El precio no puede ser negativo.");
}
System.out.print("Precio producto (0 para salir): ");
precio = teclado.nextDouble();
}
double descuento = 0;
if (subtotal > 200) {
descuento = subtotal * 0.10;
}
double total = subtotal - descuento;
System.out.printf("Subtotal: S/ %.2f%n", subtotal);
System.out.printf("Descuento: S/ %.2f%n", descuento);
System.out.printf("Total a pagar: S/ %.2f%n", total);
teclado.close();
}
}