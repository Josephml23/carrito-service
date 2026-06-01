package pe.tecsup.carrito;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

@DisplayName("CartService - reglas de negocio del carrito")
class CartServiceTest {

    private CartService cart;

    @BeforeEach
    void setUp() {
        cart = new CartService();
    }

    @Test
    @DisplayName("R1: Carrito vacío tiene total = 0.0")
    void getTotal_carritoVacio_retornaCero() {
        double total = cart.getTotal();
        assertEquals(0.0, total);
    }

    @Test
    @DisplayName("R2: Agregar producto: total refleja el precio del producto")
    void addProduct_unProducto_totalIgualAlPrecio() {
        Product laptop = new Product("Laptop", 850.0);
        cart.addProduct(laptop);
        assertEquals(850.0, cart.getTotal());
    }

    @Test
    @DisplayName("R3: Agregar mismo producto dos veces: total es precio × 2")
    void addProduct_mismoProductoDosVeces_totalEsDoble() {
        Product mouse = new Product("Mouse", 25.0);
        cart.addProduct(mouse);
        cart.addProduct(mouse);
        assertEquals(50.0, cart.getTotal());
    }

    @Test
    @DisplayName("R4: Precio negativo: debe lanzar IllegalArgumentException")
    void addProduct_precioNegativo_lanzaExcepcion() {
        Product invalido = new Product("Item inválido", -10.0);
        assertThrows(IllegalArgumentException.class,
                () -> cart.addProduct(invalido));
    }

    @Test
    @DisplayName("R5: Producto nulo: debe lanzar NullPointerException")
    void addProduct_productoNulo_lanzaExcepcion() {
        assertThrows(NullPointerException.class,
                () -> cart.addProduct(null));
    }
    @Test
    @DisplayName("R6: Total mayor a 100: aplica descuento del 10%")
    void getTotalWithDiscount_totalMayorACien_aplicaDescuento() {
        cart.addProduct(new Product("TV", 120.0));
        double totalConDescuento = cart.getTotalWithDiscount();
        assertEquals(108.0, totalConDescuento);
    }

    @Test
    @DisplayName("R7: Total igual a 100: NO aplica descuento")
    void getTotalWithDiscount_totalExactamenteCien_sinDescuento() {
        cart.addProduct(new Product("Audífonos", 100.0));
        double totalConDescuento = cart.getTotalWithDiscount();
        assertEquals(100.0, totalConDescuento);
    }
    @Test
    @DisplayName("R8: Eliminar producto existente: total se reduce correctamente")
    void removeProduct_productoExistente_totalSeReduce() {
        Product libro = new Product("Libro", 40.0);
        cart.addProduct(libro);
        cart.addProduct(new Product("Cuaderno", 15.0));
        cart.removeProduct(libro);
        assertEquals(15.0, cart.getTotal());
    }

    @Test
    @DisplayName("R9: Eliminar producto inexistente: no lanza excepción")
    void removeProduct_productoNoExiste_sinExcepcion() {
        Product fantasma = new Product("Fantasma", 99.0);
        assertDoesNotThrow(() -> cart.removeProduct(fantasma));
    }
    @Test
    @DisplayName("R11: Cantidad de productos: retorna el tamaño exacto de la lista")
    void getProductCount_conProductos_retornaCantidadCorrecta() {
        cart.addProduct(new Product("Item 1", 10.0));
        cart.addProduct(new Product("Item 2", 20.0));
        assertEquals(2, cart.getProductCount());
    }
    @Test
    @DisplayName("R10: Límite de productos: lanzar IllegalStateException al intentar agregar el undécimo producto distinto")
    void addProduct_masDeDiezProductos_lanzaIllegalStateException() {
        for (int i = 1; i <= 10; i++) {
            cart.addProduct(new Product("Producto " + i, 10.0));
        }
        Product undecimo = new Product("Producto 11", 15.0);
        assertThrows(IllegalStateException.class, () -> cart.addProduct(undecimo));
    }
    @Test
    @DisplayName("R12: Vaciar carrito: deja el total en 0.0 y la cantidad en 0")
    void clear_carritoConProductos_reiniciaValores() {
        cart.addProduct(new Product("Item", 50.0));
        cart.clear();
        assertEquals(0.0, cart.getTotal());
        assertEquals(0, cart.getProductCount());
    }
}