class Producto{

    String nombre;
    double precio;
    int stock;

    Producto(String nombre,double precio,int stock){

        this.nombre=nombre;
        this.precio=precio;
        this.stock=stock;

    }

    void mostrarInfo(){
        System.out.println("Nombre: "+nombre);
        System.out.println("Precio: "+precio);
    }

    void hayDisponible(){
        if(stock>0){
            System.out.println("Hay disponible");
        } else {
            System.out.println("No tien disponible");
        }
    }

    void calcularInventario(){

        double valor = precio*stock;
        System.out.println("Valor en dinero del inventario: "+valor);

    }

    void descuento(){

        if (precio>100){

            double desc = precio * 0.80;
            System.out.println(" Felicidades, alcanzaste el descuento ");
            System.out.println("Precio final: " + desc);

        }else{

        System.out.println("No alcanzaste descuento");
        System.out.println("Precio final: " + precio);


        }

    }






}

