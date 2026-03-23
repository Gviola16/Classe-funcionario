public class Funcionario {

    private String primeiroNome;
    private String sobrenome;
    private double salario;

    public Funcionario(String primeiroNome, String sobrenome, double salario) {
        this.primeiroNome = primeiroNome;
        this.sobrenome = sobrenome;
        setSalario(salario); // usa validação
    }

    public String getPrimeiroNome() {
        return primeiroNome;
    }

    public String getSobrenome() {
        return sobrenome;
    }

    public double getSalario() {
        return salario;
    }

    public void setSalario(double salario) {
        if (salario >= 0 && salario <= 20000) {
            this.salario = salario;
        } else {
            throw new IllegalArgumentException("Salário inválido!");
        }
    }

    public void aplicarAumento(double porcentagem) {
        if (porcentagem > 0) {
            salario += salario * (porcentagem / 100);
        }
    }

    @Override
    public String toString() {
        return String.format("Nome: %s %s | Salário: R$ %.2f",
                primeiroNome, sobrenome, salario);
    }
}