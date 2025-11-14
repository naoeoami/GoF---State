public class Order {
    private OrderState estado;

    public Order() {
        this.estado = new NovoState();
        System.out.println("Novo pedido criado. Estado atual: " + estado.getEstado());
    }

    public void setEstado(OrderState estado) {
        this.estado = estado;
        System.out.println("Estado do pedido atualizado para: " + estado.getEstado());
    }

    public void pagar() {
        estado.pagar(this);
    }

    public void enviar() {
        estado.enviar(this);
    }

    public void entregar() {
        estado.entregar(this);
    }

    public void cancelar() {
        estado.cancelar(this);
    }

    public String getEstado() {
        return estado.getEstado();
    }
}
