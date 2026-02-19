package model;

import java.util.Date;

public class Pago {
    private double precio;
    private String metodoPago;
    private String idPago;
    private Cliente cliente;
    private boolean procesado;

    public Pago() {}

    public Pago(double precio, String metodoPago, String idPago) {
        this.precio = precio;
        this.metodoPago = metodoPago;
        this.idPago = idPago;
        this.procesado = false;
    }

    public boolean procesarPago() {
        if (validarMetodoPago() && precio > 0) {
            this.procesado = true;
            return true;
        }
        return false;
    }

    public boolean validarMetodoPago() {
        String[] metodosValidos = {"tarjeta", "efectivo", "transferencia", "paypal"};
        if (metodoPago == null) return false;
        
        for (String metodo : metodosValidos) {
            if (metodo.equalsIgnoreCase(metodoPago)) {
                return true;
            }
        }
        return false;
    }

    public void cancelarPago() {
        this.procesado = false;
    }

    public String generarComprobante() {
        if (!procesado) return "Pago no procesado";
        
        return String.format("Comprobante de Pago\n" +
                "ID Pago: %s\n" +
                "Monto: $%.2f\n" +
                "Método: %s\n" +
                "Fecha: %s\n" +
                "Cliente: %s",
                idPago, precio, metodoPago, new Date().toString(),
                cliente != null ? cliente.getNombre() : "N/A");
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public String getMetodoPago() {
        return metodoPago;
    }

    public void setMetodoPago(String metodoPago) {
        this.metodoPago = metodoPago;
    }

    public String getIdPago() {
        return idPago;
    }

    public void setIdPago(String idPago) {
        this.idPago = idPago;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public boolean isProcesado() {
        return procesado;
    }
}
