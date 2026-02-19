package model;

public class Main {
    public static void main(String[] args) {
        System.out.println("╔════════════════════════════════════════╗");
        System.out.println("║     SISTEMA DE GESTIÓN DE PEDIDOS      ║");
        System.out.println("╚════════════════════════════════════════╝\n");
        
        SistemaPedidos sistema = new SistemaPedidos();
        
        System.out.println("▶ Registrando clientes...");
        Cliente cliente1 = sistema.registrarCliente("C001", "Juan Pérez", "Masculino", 
                                                     "juan@email.com", "Calle 123");
        Cliente cliente2 = sistema.registrarCliente("C002", "María García", "Femenino", 
                                                     "maria@email.com", "Avenida 456");
        
        System.out.println("\n▶ Registrando productos...");
        Categoria catComida = new Categoria(true, false, false, "");
        Categoria catRopa = new Categoria(false, true, false, "");
        Categoria catElectro = new Categoria(false, false, true, "");
        
        Producto producto1 = sistema.registrarProducto("P001", 10, "Excelente producto", catComida);
        Producto producto2 = sistema.registrarProducto("P002", 5, "Muy buena calidad", catRopa);
        Producto producto3 = sistema.registrarProducto("P003", 3, "Recomendado", catElectro);
        
        sistema.listarClientes();
        sistema.listarProductos();
        
        System.out.println("\n▶ Creando pedidos...");
        Pedido pedido1 = sistema.crearPedido(cliente1, producto1, 150.00, "Calle 123, Ciudad");
        Pedido pedido2 = sistema.crearPedido(cliente2, producto2, 89.99, "Avenida 456, Ciudad");
        Pedido pedido3 = sistema.crearPedido(cliente1, producto3, 299.99, "Calle 123, Ciudad");
        
        sistema.listarPedidos();
        
        System.out.println("\n▶ Procesando pagos...");
        sistema.procesarPago(cliente1, pedido1, "tarjeta");
        sistema.procesarPago(cliente2, pedido2, "paypal");
        sistema.procesarPago(cliente1, pedido3, "efectivo");
        
        System.out.println("\n▶ Enviando pedidos...");
        sistema.enviarPedido(pedido1);
        sistema.enviarPedido(pedido2);
        
        System.out.println("\n▶ Entregando pedidos...");
        sistema.entregarPedido(pedido1);
        
        System.out.println("\n▶ Cancelando un pedido...");
        sistema.cancelarPedido(pedido3);
        
        System.out.println("\n▶ Estado final del sistema:");
        sistema.listarClientes();
        sistema.listarProductos();
        sistema.listarPedidos();
        
        System.out.println("\n═══════════════════════════════════════");
        System.out.println("  Sistema ejecutado correctamente");
        System.out.println("═══════════════════════════════════════");
    }
}
