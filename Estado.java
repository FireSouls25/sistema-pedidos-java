package model;

public class Estado {
    private boolean creado;
    private boolean enviado;
    private boolean entregado;
    private boolean cancelado;
    private Pedido pedido;

    public Estado() {
        this.creado = true;
        this.enviado = false;
        this.entregado = false;
        this.cancelado = false;
    }

    public boolean isCreado() {
        return creado;
    }

    public void setCreado(boolean creado) {
        this.creado = creado;
    }

    public boolean isEnviado() {
        return enviado;
    }

    public void setEnviado(boolean enviado) {
        this.enviado = enviado;
    }

    public boolean isEntregado() {
        return entregado;
    }

    public void setEntregado(boolean entregado) {
        this.entregado = entregado;
    }

    public boolean isCancelado() {
        return cancelado;
    }

    public void setCancelado(boolean cancelado) {
        this.cancelado = cancelado;
    }

    public Pedido getPedido() {
        return pedido;
    }

    public void setPedido(Pedido pedido) {
        this.pedido = pedido;
    }

    @Override
    public String toString() {
        if (cancelado) return "Cancelado";
        if (entregado) return "Entregado";
        if (enviado) return "Enviado";
        if (creado) return "Creado";
        return "Desconocido";
    }
}
