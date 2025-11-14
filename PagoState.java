public class PagoState implements OrderState {
    public void pagar(Order order) {
        System.out.println("O pedido já foi pago.");
    }

    public void enviar(Order order) {
        System.out.println("Pedido enviado para o cliente.");
        order.setEstado(new EnviadoState());
    }

    public void entregar(Order order) {
        System.out.println("Não é possível entregar um pedido que ainda não foi enviado.");
    }

    public void cancelar(Order order) {
        System.out.println("Pedido cancelado.");
        order.setEstado(new CanceladoState());
    }

    public String getEstado() {
        return "Pago";
    }
}
