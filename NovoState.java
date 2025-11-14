public class NovoState implements OrderState {
    public void pagar(Order order) {
        System.out.println("Pagamento confirmado. Pedido agora está PAGO.");
        order.setEstado(new PagoState());
    }

    public void enviar(Order order) {
        System.out.println("Não é possível enviar um pedido que não foi pago.");
    }

    public void entregar(Order order) {
        System.out.println("Não é possível entregar um pedido que não foi pago.");
    }

    public void cancelar(Order order) {
        System.out.println("Pedido cancelado.");
        order.setEstado(new CanceladoState());
    }

    public String getEstado() {
        return "Novo";
    }
}
