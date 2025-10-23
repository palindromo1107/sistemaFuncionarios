public class Funcionarios {

    private String nome;
    private double salario = 100;
    private double vendas = 0;
    private double bonus = 0.15;
    private double total = 0;

    public Funcionarios(String nome) {
        this.nome = nome;
    }

    public void salarioTotal() {
        this.total = this.salario + (this.vendas * this.bonus);
    }

    public double getBonus() {
        return bonus;
    }

    public String getNome() {
        return nome;
    }

    public double getSalario() {
        return salario;
    }

    public double getVendas() {
        return vendas;
    }

    public void setBonus(int bonus) {
        this.bonus = bonus;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setSalario(double salario) {
        this.salario = salario;
    }

    public void setVendas(double vendas) {
        this.vendas = vendas;
    }

    @Override
    public String toString() {
        salarioTotal();
        return "\nNome: " + nome + "\nSalario base: " + salario + "\nVendas totais: " + vendas + "\nTotal: "
                + (int) total;
    }

}