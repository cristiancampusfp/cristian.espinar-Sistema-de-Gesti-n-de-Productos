import java.util.ArrayList;

public class Inventario {
    public static void main(String[] args) {
        ArrayList<Producto> inventario = new ArrayList<>();

        inventario.add(new Producto("P001", "Portátil", 899.99));
        inventario.add(new Producto("P002", "Ratón", 25.50));
        inventario.add(new Producto("P003", "Teclado", 45.00));
        inventario.add(new Producto("P004", "Monitor", 199.99));
        inventario.add(new Producto("P005", "Webcam", 59.90));
        inventario.add(new Producto("P006", "Altavoces ", 35.00));

        System.out.println("Cantidad de productos en el inventario: " + inventario.size());

        // 4. MODIFICAR elementos (.set)
        inventario.set(3, new Producto("P004", "Monitor", 179.99));
        System.out.println("\nDespués de modificar: " + inventario);

        // 5. ELIMINAR elementos: buscar por código y eliminar si existe
        int indiceWebcam = -1;
        for (int i = 0; i < inventario.size(); i++) {
            if ("P005".equals(inventario.get(i).getCodigo())) {
                indiceWebcam = i;
                break;
            }
        }
        if (indiceWebcam != -1) {
            inventario.remove(indiceWebcam);
            System.out.println("\nDespués de eliminar: " + inventario);
        } else {
            System.out.println("\nWebcam (P005) no encontrada para eliminar.");
        }

        System.out.println("Este es el inventario con el producto P003 mostrado:");
        boolean existeRaton = false;

        for (Producto producto : inventario) {
            if ("P003".equals(producto.getCodigo())) {
                System.out.println(producto);
            }
            if ("Ratón".equals(producto.getNombre())) {
                existeRaton = true;
            }
        }

        if (existeRaton) {
            System.out.println("El producto 'Ratón' existe en el inventario.");
        } else {
            System.out.println("El producto 'Ratón' no existe en el inventario.");
        }

        // Calcular precio total y encontrar el más caro
        double totalPrecio = 0.0;
        Producto masCaro = null;

        for (Producto producto : inventario) {
            totalPrecio += producto.getPrecio();
            if (masCaro == null || producto.getPrecio() > masCaro.getPrecio()) {
                masCaro = producto;
            }
        }

        System.out.printf("\nPrecio total del inventario: %.2f€%n", totalPrecio);
        if (masCaro != null) {
            System.out.printf("Producto más caro: %s - %s - %.2f€%n",
                    masCaro.getCodigo(), masCaro.getNombre(), masCaro.getPrecio());
        }
        System.out.println("\nProductos con precio superior a 50€:");
        for (Producto p : inventario) {
            if (p.getPrecio() > 50.0) {
                System.out.printf("%s - %s - %.2f€%n", p.getCodigo(), p.getNombre(), p.getPrecio());
            }
        }
    }
}
