package model;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class SistemaPedidos {
    private List<Cliente> clientes;
    private List<Producto> productos;
    private List<Pedido> pedidos;
    private Inventario inventario;
    
    public SistemaPedidos() {
        this.clientes = new ArrayList<>();
        this.productos = new ArrayList<>();
        this.pedidos = new ArrayList<>();
        this.inventario = new Inventario(1000, true, "General");
        this.inventario.setProductos(this.productos);
    }
    
    public Cliente registrarCliente(String id, String nombre, String genero, String correo, String direccion) {
        Cliente cliente = new Cliente(id, genero, nombre, correo, direccion);
        cliente.setPedidos(new ArrayList<>());
        clientes.add(cliente);
        System.out.println("✓ Cliente registrado: " + nombre);
        return cliente;
    }
    
    public Producto registrarProducto(String id, int cantidad, String resena, Categoria categoria) {
        Producto producto = new Producto(id, cantidad, resena);
        producto.setCategoria(categoria);
        categoria.setProducto(producto);
        productos.add(producto);
        System.out.println("✓ Producto registrado: " + id + " (Stock: " + cantidad + ")");
        return producto;
    }
    
    public Pedido crearPedido(Cliente cliente, Producto producto, double precio, String lugarEntrega) {
        if (!inventario.verificarDisponibilidad()) {
            System.out.println("✗ No hay disponibilidad en inventario");
            return null;
        }
        
        if (producto.getCantidad() <= 0) {
            System.out.println("✗ Producto sin stock");
            return null;
        }
        
        Pedido pedido = new Pedido("PED-" + System.currentTimeMillis(), precio, 
                                   producto.getCategoria() != null ? "General" : "Sin categoría", 
                                   lugarEntrega);
        
        pedido.setClientes(new ArrayList<>());
        pedido.getClientes().add(cliente);
        pedido.setProducto(producto);
        producto.setPedido(pedido);
        
        FechaPedido fechaPedido = new FechaPedido(new Date(), null, null);
        fechaPedido.calcularFechaEstimada(5);
        pedido.setFechaPedido(fechaPedido);
        
        cliente.getPedidos().add(pedido);
        pedidos.add(pedido);
        
        producto.setCantidad(producto.getCantidad() - 1);
        inventario.setCantidad(inventario.getCantidad() - 1);
        
        System.out.println("✓ Pedido creado: " + pedido.getIdPedido());
        System.out.println("  Producto: " + producto.getIdProducto());
        System.out.println("  Cliente: " + cliente.getNombre());
        System.out.println("  Estado: " + pedido.getEstado());
        
        return pedido;
    }
    
    public boolean procesarPago(Cliente cliente, Pedido pedido, String metodoPago) {
        System.out.println("\n--- Procesando Pago ---");
        
        Pago pago = new Pago(pedido.getPrecio(), metodoPago, "PAY-" + System.currentTimeMillis());
        pago.setCliente(cliente);
        cliente.setPago(pago);
        
        if (!pago.validarMetodoPago()) {
            System.out.println("✗ Método de pago no válido");
            return false;
        }
        
        if (!cliente.verificarCorreo()) {
            System.out.println("✗ Correo del cliente no válido");
            return false;
        }
        
        boolean exito = pago.procesarPago();
        
        if (exito) {
            System.out.println("✓ Pago procesado exitosamente");
            System.out.println(pago.generarComprobante());
            pedido.cambiarEstado("creado");
        } else {
            System.out.println("✗ Error al procesar pago");
        }
        
        return exito;
    }
    
    public void enviarPedido(Pedido pedido) {
        System.out.println("\n--- Enviando Pedido ---");
        if (pedido.getEstado().isCancelado()) {
            System.out.println("✗ No se puede enviar un pedido cancelado");
            return;
        }
        
        pedido.cambiarEstado("enviado");
        System.out.println("✓ Pedido " + pedido.getIdPedido() + " enviado a: " + pedido.getLugarEntrega());
    }
    
    public void entregarPedido(Pedido pedido) {
        System.out.println("\n--- Entregando Pedido ---");
        if (!pedido.getEstado().isEnviado()) {
            System.out.println("✗ El pedido debe estar enviado primero");
            return;
        }
        
        pedido.cambiarEstado("entregado");
        pedido.getFechaPedido().setFechaRecibir(new Date());
        
        boolean retrasado = pedido.getFechaPedido().verificarRetrasoPedido();
        
        System.out.println("✓ Pedido " + pedido.getIdPedido() + " entregado");
        System.out.println("  Fecha estimada: " + pedido.getFechaPedido().getFechaEstimada());
        System.out.println("  Fecha real: " + pedido.getFechaPedido().getFechaRecibir());
        System.out.println("  ¿Retrasado?: " + (retrasado ? "Sí" : "No"));
    }
    
    public void cancelarPedido(Pedido pedido) {
        System.out.println("\n--- Cancelando Pedido ---");
        pedido.cancelarPedido();
        
        Producto producto = pedido.getProducto();
        if (producto != null) {
            producto.setCantidad(producto.getCantidad() + 1);
            inventario.setCantidad(inventario.getCantidad() + 1);
        }
        
        System.out.println("✓ Pedido " + pedido.getIdPedido() + " cancelado");
        System.out.println("  Stock restaurado");
    }
    
    public void listarPedidos() {
        System.out.println("\n=== LISTA DE PEDIDOS ===");
        if (pedidos.isEmpty()) {
            System.out.println("No hay pedidos");
            return;
        }
        
        for (Pedido pedido : pedidos) {
            System.out.println("- " + pedido.getIdPedido() + 
                             " | Estado: " + pedido.getEstado() +
                             " | Producto: " + (pedido.getProducto() != null ? pedido.getProducto().getIdProducto() : "N/A") +
                             " | Precio: $" + pedido.getPrecio());
        }
    }
    
    public void listarClientes() {
        System.out.println("\n=== LISTA DE CLIENTES ===");
        for (Cliente cliente : clientes) {
            System.out.println("- " + cliente.getNombre() + " (" + cliente.getCorreoElectronico() + ")" +
                             " | Pedidos: " + cliente.getPedidos().size());
        }
    }
    
    public void listarProductos() {
        System.out.println("\n=== LISTA DE PRODUCTOS ===");
        for (Producto producto : productos) {
            System.out.println("- " + producto.getIdProducto() + 
                             " | Stock: " + producto.getCantidad() +
                             " | Categoría: " + (producto.getCategoria() != null ? 
                                 (producto.getCategoria().isComida() ? "Comida" : 
                                  producto.getCategoria().isRopa() ? "Ropa" :
                                  producto.getCategoria().isElectrodomestico() ? "Electrodoméstico" : "Otra")
                                 : "N/A"));
        }
    }
}
