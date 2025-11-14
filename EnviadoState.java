public class EnviadoState implements OrderState {
    public void pagar(Order order) {
        System.out.println("O pedido já foi pago.");
    }

    public void enviar(Order order) {
        System.out.println("O pedido já foi enviado.");
    }

    public void entregar(Order order) {
        System.out.println("Pedido entregue ao cliente.");
        order.setEstado(new EntregueState());
    }

    public void cancelar(Order order) {
        System.out.println("Não é possível cancelar um pedido que já foi enviado.");
    }

    public String getEstado() {
        return "Enviado";
    }
}
