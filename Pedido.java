package model;

import java.util.List;

public class Pedido {
    private double precio;
    private String idPedido;
    private Estado estado;
    private String categoria;
    private String lugarEntrega;
    private FechaPedido fechaPedido;
    private Producto producto;
    private List<Cliente> clientes;

    public Pedido() {
        this.estado = new Estado();
    }

    public Pedido(String idPedido, double precio, String categoria, String lugarEntrega) {
        this.idPedido = idPedido;
        this.precio = precio;
        this.categoria = categoria;
        this.lugarEntrega = lugarEntrega;
        this.estado = new Estado();
        this.fechaPedido = new FechaPedido();
        this.fechaPedido.setPedido(this);
        this.estado.setPedido(this);
    }

    public void crearPedido(Cliente cliente, Producto producto) {
        this.producto = producto;
        if (this.clientes != null && !this.clientes.contains(cliente)) {
            this.clientes.add(cliente);
        }
    }

    public void cancelarPedido() {
        if (this.estado != null) {
            this.estado.setCancelado(true);
            this.estado.setCreado(false);
            this.estado.setEnviado(false);
            this.estado.setEntregado(false);
        }
    }

    public void cambiarEstado(String nuevoEstado) {
        if (this.estado == null) return;
        
        switch (nuevoEstado.toLowerCase()) {
            case "creado":
                this.estado.setCreado(true);
                break;
            case "enviado":
                this.estado.setEnviado(true);
                this.estado.setCreado(false);
                break;
            case "entregado":
                this.estado.setEntregado(true);
                this.estado.setEnviado(false);
                break;
            case "cancelado":
                this.estado.setCancelado(true);
                break;
        }
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public String getIdPedido() {
        return idPedido;
    }

    public void setIdPedido(String idPedido) {
        this.idPedido = idPedido;
    }

    public Estado getEstado() {
        return estado;
    }

    public void setEstado(Estado estado) {
        this.estado = estado;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public String getLugarEntrega() {
        return lugarEntrega;
    }

    public void setLugarEntrega(String lugarEntrega) {
        this.lugarEntrega = lugarEntrega;
    }

    public FechaPedido getFechaPedido() {
        return fechaPedido;
    }

    public void setFechaPedido(FechaPedido fechaPedido) {
        this.fechaPedido = fechaPedido;
        if (fechaPedido != null) {
            fechaPedido.setPedido(this);
        }
    }

    public Producto getProducto() {
        return producto;
    }

    public void setProducto(Producto producto) {
        this.producto = producto;
    }

    public List<Cliente> getClientes() {
        return clientes;
    }

    public void setClientes(List<Cliente> clientes) {
        this.clientes = clientes;
    }
}
