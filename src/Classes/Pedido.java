package Classes;

import StateStatus.Status;
import StateStatus.StatusRecebido;

import java.util.ArrayList;



public class Pedido {
    private int id;
    Cliente cliente;
    ArrayList<Item> itens = new ArrayList<>();
    Status status;
    double valorTotal;
    private String formaPagamento;

    public Pedido() {
    }

    public  Pedido(Cliente cliente){
        this.cliente = cliente;
        this.status = new StatusRecebido();
        this.valorTotal = 0;
    }

    public Pedido(int id, Cliente cliente, ArrayList<Item> itens, Status status, double valorTotal, String formaPagamento) {
        this.id = id;
        this.cliente = cliente;
        this.itens = itens;
        this.status = status;
        this.valorTotal = valorTotal;
        this.formaPagamento = formaPagamento;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public ArrayList<Item> getItens() {
        return itens;
    }

    public void setItens(ArrayList<Item> itens) {
        this.itens = itens;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    public double getValorTotal() {
        return valorTotal;
    }

    public void setValorTotal(double valorTotal) {
        this.valorTotal = valorTotal;
    }

    public String getFormaPagamento() {
        return formaPagamento;
    }

    public void setFormaPagamento(String formaPagamento) {
        this.formaPagamento = formaPagamento;
    }

    @Override
    public String toString() {
        return "Pedido{" +
                "id=" + id +
                ", cliente=" + cliente +
                ", itens=" + itens +
                ", status=" + status +
                ", valorTotal=" + valorTotal +
                ", formaPagamento='" + formaPagamento + '\'' +
                '}';
    }
}
