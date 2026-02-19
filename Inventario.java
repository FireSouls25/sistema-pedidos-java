package model;

import java.util.List;

public class Inventario {
    private int cantidad;
    private boolean disponibilidad;
    private String categoria;
    private List<Producto> productos;

    public Inventario() {}

    public Inventario(int cantidad, boolean disponibilidad, String categoria) {
        this.cantidad = cantidad;
        this.disponibilidad = disponibilidad;
        this.categoria = categoria;
    }

    public boolean verificarDisponibilidad() {
        return disponibilidad && cantidad > 0;
    }

    public void actualizarCantidad(int nuevaCantidad) {
        this.cantidad = nuevaCantidad;
        this.disponibilidad = nuevaCantidad > 0;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public boolean isDisponibilidad() {
        return disponibilidad;
    }

    public void setDisponibilidad(boolean disponibilidad) {
        this.disponibilidad = disponibilidad;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public List<Producto> getProductos() {
        return productos;
    }

    public void setProductos(List<Producto> productos) {
        this.productos = productos;
    }
}
