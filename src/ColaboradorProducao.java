public class ColaboradorProducao extends Colaborador {

    private int quantidadePecas;
    private double valorPorPeca;


    public ColaboradorProducao(int matricula, String nome, double salarioBase, int quantidadePecas, double valorPorPeca) {
        super(matricula, nome, salarioBase);
        this.quantidadePecas = quantidadePecas;
        this.valorPorPeca = valorPorPeca;
    }

    public int getQuantidadePecas() {
        return quantidadePecas;
    }

    public void setQuantidadePecas(int quantidadePecas) {
        this.quantidadePecas = quantidadePecas;
    }

    public double getValorPorPeca() {
        return valorPorPeca;
    }

    public void setValorPorPeca(double valorPorPeca) {
        this.valorPorPeca = valorPorPeca;
    }

    public double calcularProdutividade() {
        return quantidadePecas * valorPorPeca;
    }

    @Override
    public double calcularSalarioFinal() {
        return getSalarioBase() + calcularProdutividade();
    }

    @Override
    public void exibirDados() {
        System.out.println("--- Colaborador de Produção ---");
        super.exibirDados();
        System.out.println("Quantidade de Peças: " + quantidadePecas);
        System.out.printf("Valor por Peça: R$ %.2f%n", valorPorPeca);
        System.out.printf("Bônus de Produtividade: R$ %.2f%n", calcularProdutividade());
    }
}

