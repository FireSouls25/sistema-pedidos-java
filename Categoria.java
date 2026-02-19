package model;

import java.util.List;

public class Categoria {
    private boolean comida;
    private boolean ropa;
    private boolean electrodomestico;
    private String etc;
    private Producto producto;

    public Categoria() {}

    public Categoria(boolean comida, boolean ropa, boolean electrodomestico, String etc) {
        this.comida = comida;
        this.ropa = ropa;
        this.electrodomestico = electrodomestico;
        this.etc = etc;
    }

    public boolean validarCategoria() {
        return comida || ropa || electrodomestico || (etc != null && !etc.isEmpty());
    }

    public List<String> listarCategorias() {
        java.util.List<String> categorias = new java.util.ArrayList<>();
        if (comida) categorias.add("Comida");
        if (ropa) categorias.add("Ropa");
        if (electrodomestico) categorias.add("Electrodoméstico");
        if (etc != null && !etc.isEmpty()) categorias.add(etc);
        return categorias;
    }

    public boolean isComida() {
        return comida;
    }

    public void setComida(boolean comida) {
        this.comida = comida;
    }

    public boolean isRopa() {
        return ropa;
    }

    public void setRopa(boolean ropa) {
        this.ropa = ropa;
    }

    public boolean isElectrodomestico() {
        return electrodomestico;
    }

    public void setElectrodomestico(boolean electrodomestico) {
        this.electrodomestico = electrodomestico;
    }

    public String getEtc() {
        return etc;
    }

    public void setEtc(String etc) {
        this.etc = etc;
    }

    public Producto getProducto() {
        return producto;
    }

    public void setProducto(Producto producto) {
        this.producto = producto;
    }
}
