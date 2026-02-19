package model;

import java.util.Date;

public class FechaPedido {
    private Date fechaPedir;
    private Date fechaRecibir;
    private Date fechaEstimada;
    private Pedido pedido;

    public FechaPedido() {}

    public FechaPedido(Date fechaPedir, Date fechaRecibir, Date fechaEstimada) {
        this.fechaPedir = fechaPedir;
        this.fechaRecibir = fechaRecibir;
        this.fechaEstimada = fechaEstimada;
    }

    public Date calcularFechaEstimada(int diasEstimados) {
        if (fechaPedir == null) return null;
        java.util.Calendar cal = java.util.Calendar.getInstance();
        cal.setTime(fechaPedir);
        cal.add(java.util.Calendar.DAY_OF_MONTH, diasEstimados);
        this.fechaEstimada = cal.getTime();
        return this.fechaEstimada;
    }

    public void actualizarFechaRecibo(Date nuevaFecha) {
        this.fechaRecibir = nuevaFecha;
    }

    public boolean verificarRetrasoPedido() {
        if (fechaRecibir == null || fechaEstimada == null) return false;
        return fechaRecibir.after(fechaEstimada);
    }

    public Date getFechaPedir() {
        return fechaPedir;
    }

    public void setFechaPedir(Date fechaPedir) {
        this.fechaPedir = fechaPedir;
    }

    public Date getFechaRecibir() {
        return fechaRecibir;
    }

    public void setFechaRecibir(Date fechaRecibir) {
        this.fechaRecibir = fechaRecibir;
    }

    public Date getFechaEstimada() {
        return fechaEstimada;
    }

    public void setFechaEstimada(Date fechaEstimada) {
        this.fechaEstimada = fechaEstimada;
    }

    public Pedido getPedido() {
        return pedido;
    }

    public void setPedido(Pedido pedido) {
        this.pedido = pedido;
    }
}
