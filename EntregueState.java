public class EntregueState implements OrderState {
    public void pagar(Order order) {
        System.out.println("O pedido já foi pago.");
    }

    public void enviar(Order order) {
        System.out.println("O pedido já foi entregue.");
    }

    public void entregar(Order order) {
        System.out.println("O pedido já foi entregue.");
    }

    public void cancelar(Order order) {
        System.out.println("Não é possível cancelar um pedido entregue.");
    }

    public String getEstado() {
        return "Entregue";
    }
}
