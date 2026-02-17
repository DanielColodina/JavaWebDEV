package Encapsulamentoo.Escola.com.src;

//Subclasse
public class Funcionario extends Pessoa {
    private double salario;


    public Funcionario(String nome, String cor, int idade, double salario) {

        super (nome, idade, cor);
        this.salario = salario;
    }

    public double getSalario() {
        return salario;
    }
    //geteers e seteers para salarios
    public void setSalario() {
        if(salario > 0) {
            this.salario = salario;
        } else {
            throw new IllegalArgumentException("O salário deve ser maior que 0");
        }
    }
}
