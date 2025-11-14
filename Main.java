public class Main {
    public static void main(String[] args) {
        Order pedido = new Order(); // Pedido novo

        pedido.pagar(); // Transição para Pago
        pedido.enviar(); // Transição para Enviado
        pedido.entregar(); // Transição para Entregue
        pedido.cancelar(); // Não pode cancelar um pedido entregue

        System.out.println("Estado final do pedido: " + pedido.getEstado());
    }
}
