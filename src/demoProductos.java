public class demoProductos {

    public static void main(String[] args) {

        Producto producto1 = new Producto("Doritos", 100, 1000 );

        Producto producto2 = new Producto("Computadora ASER", 10000, 20 );

        Producto producto3 = new Producto("Mochila Vans", 500, 50 );

        producto1.mostrarInfo();
        System.out.println("-------------------------");
        producto1.hayDisponible();
        System.out.println("-------------------------");
        producto1.calcularInventario();
        System.out.println("-------------------------");
        producto1.descuento();

        System.out.println(" ");
        producto2.mostrarInfo();
        System.out.println("-------------------------");
        producto2.hayDisponible();
        System.out.println("-------------------------");
        producto2.calcularInventario();
        System.out.println("-------------------------");
        producto2.descuento();

        System.out.println(" ");
        producto3.mostrarInfo();
        System.out.println("-------------------------");
        producto3.hayDisponible();
        System.out.println("-------------------------");
        producto3.calcularInventario();
        System.out.println("-------------------------");
        producto3.descuento();

    }

}
