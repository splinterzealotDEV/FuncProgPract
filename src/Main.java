import Models.Producto;

import java.util.*;
import java.util.stream.Collectors;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        System.out.printf("Hello and welcome!");
        List<Producto> productos = Arrays.asList(
                new Producto("Manzana", "frutas", 1, 2.5),
                new Producto("Leche", "lácteos", 2, 1.2),
                new Producto("Pan", "panadería", 5, 1.0),
                new Producto("Yogur", "lácteos", 3, 1.8),
                new Producto("Pera", "frutas", 4, 3.0),
                new Producto("Naranja", "frutas", 6, 2.0),
                new Producto("Queso", "lácteos", 2, 3.5),
                new Producto("Manteca", "lácteos", 1, 2.2),
                new Producto("Harina", "panadería", 3, 1.5),
                new Producto("Arroz", "alimentos", 4, 1.8),
                new Producto("Tomate", "frutas", 5, 1.2),
                new Producto("Lechuga", "verduras", 2, 0.9),
                new Producto("Pescado", "pescadería", 1, 4.0),
                new Producto("Pollo", "carnes", 3, 5.0),
                new Producto("Carne", "carnes", 2, 6.5)
        );
        Scanner teclaProd= new Scanner(System.in);
        System.out.println("Ingrese el nombre del producto que desea buscar: ");
        String nombre = teclaProd.nextLine();
        productos.parallelStream().filter(product->product.getCategoria().equals("frutas"))
                .filter(product->product.getNombre().toUpperCase().contains(nombre.toUpperCase())).forEach(System.out::println);

        System.out.println("___________________________");
        Double suma=productos.parallelStream().filter(p->p.getCategoria().equals("lácteos")).mapToDouble(Producto::getPrecio).sum();
        System.out.println("El total de los productos de la categoria lácteos es: "+suma);
        System.out.println("___________________________");
    productos.parallelStream().min(Comparator.comparing(Producto::getPrecio)).ifPresent(p-> System.out.println("el mas barato es: "+p.getPrecio()));

    Map<String,List <Producto>> grupos = productos.parallelStream().collect(Collectors.groupingBy(Producto::getCategoria));
        System.out.println(grupos);


    }
}