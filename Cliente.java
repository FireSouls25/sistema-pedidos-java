package model;

import java.util.List;

public class Cliente {
    private String idCliente;
    private String genero;
    private String nombre;
    private String correoElectronico;
    private String direccion;
    private Pago pago;
    private List<Pedido> pedidos;

    public Cliente() {}

    public Cliente(String idCliente, String genero, String nombre, String correoElectronico, String direccion) {
        this.idCliente = idCliente;
        this.genero = genero;
        this.nombre = nombre;
        this.correoElectronico = correoElectronico;
        this.direccion = direccion;
    }

    public Pedido hacerPedido(Producto producto, String lugarEntrega) {
        Pedido pedido = new Pedido();
        pedido.setIdPedido("PED-" + System.currentTimeMillis());
        pedido.setLugarEntrega(lugarEntrega);
        pedido.setProducto(producto);
        pedido.getClientes().add(this);
        this.pedidos.add(pedido);
        return pedido;
    }

    public boolean hacerPago(double monto, String metodoPago) {
        if (this.pago == null) {
            this.pago = new Pago();
        }
        this.pago.setPrecio(monto);
        this.pago.setMetodoPago(metodoPago);
        return this.pago.procesarPago();
    }

    public void actualizarDatos(String nombre, String correo, String direccion) {
        if (nombre != null) this.nombre = nombre;
        if (correo != null) this.correoElectronico = correo;
        if (direccion != null) this.direccion = direccion;
    }

    public boolean verificarCorreo() {
        return correoElectronico != null && 
               correoElectronico.contains("@") && 
               correoElectronico.contains(".");
    }

    public String getIdCliente() {
        return idCliente;
    }

    public void setIdCliente(String idCliente) {
        this.idCliente = idCliente;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCorreoElectronico() {
        return correoElectronico;
    }

    public void setCorreoElectronico(String correoElectronico) {
        this.correoElectronico = correoElectronico;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public Pago getPago() {
        return pago;
    }

    public void setPago(Pago pago) {
        this.pago = pago;
    }

    public List<Pedido> getPedidos() {
        return pedidos;
    }

    public void setPedidos(List<Pedido> pedidos) {
        this.pedidos = pedidos;
    }
}
