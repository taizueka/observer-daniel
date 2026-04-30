package main;

import model.Cliente;
import model.Pedido;
import service.*;

public class Main {
    public static void main(String[] args) {
        Cliente cliente = new Cliente("Miquéias", "miq@email.com");
        Pedido pedido = new Pedido("PED-001", "CRIADO", cliente);

        pedido.adicionarObserver(new EmailService());
        pedido.adicionarObserver(new LogService());
        pedido.adicionarObserver(new DashboardService());
        pedido.adicionarObserver(new EstoqueService());
        pedido.adicionarObserver(new FaturamentoService());

        pedido.atualizarStatus("PAGO");
        pedido.atualizarStatus("EM_SEPARACAO");
        pedido.atualizarStatus("ENVIADO");
        pedido.atualizarStatus("CANCELADO");
    }
}