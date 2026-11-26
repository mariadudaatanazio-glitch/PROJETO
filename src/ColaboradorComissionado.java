public class ColaboradorComissionado extends Colaborador {

    private double valorVendas;
    private double percentualComissao;

    public ColaboradorComissionado(int matricula, String nome, double salarioBase, double valorVendas, double percentualComissao) {
        super(matricula, nome, salarioBase);
        this.valorVendas = valorVendas;
        this.percentualComissao = percentualComissao;
    }

    public double getValorVendas() {
        return valorVendas;
    }

    public void setValorVendas(double valorVendas) {
        this.valorVendas = valorVendas;
    }

    public double getPercentualComissao() {
        return percentualComissao;
    }

    public void setPercentualComissao(double percentualComissao) {
        this.percentualComissao = percentualComissao;
    }

    public double calcularComissao() {
        return (valorVendas * percentualComissao) / 100.0;
    }

    @Override
    public double calcularSalarioFinal() {
        return getSalarioBase() + calcularComissao();
    }

    @Override
    public void exibirDados() {
        System.out.println("--- Colaborador Comissionado ---");
        super.exibirDados();
        System.out.printf("Valor em Vendas: R$ %.2f%n", valorVendas);
        System.out.printf("Percentual de Comissão: %.2f%%%n", percentualComissao);
        System.out.printf("Comissão Recebida: R$ %.2f%n", calcularComissao());
    }
}

