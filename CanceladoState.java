public class CanceladoState implements OrderState {
    public void pagar(Order order) {
        System.out.println("O pedido foi cancelado e não pode ser pago.");
    }

    public void enviar(Order order) {
        System.out.println("O pedido foi cancelado e não pode ser enviado.");
    }

    public void entregar(Order order) {
        System.out.println("O pedido foi cancelado e não pode ser entregue.");
    }

    public void cancelar(Order order) {
        System.out.println("O pedido já está cancelado.");
    }

    public String getEstado() {
        return "Cancelado";
    }
}
