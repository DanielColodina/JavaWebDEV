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
    // Corrige o setter para receber um valor e atribuí-lo corretamente
    public void setSalario(double salario) {
        if(salario > 0) {
            this.salario = salario;
        } else {
            throw new IllegalArgumentException("O salário deve ser maior que 0");
        }
    }

    @Override
    public void MostrarProfissao() {
        // Usa texto sem acentos para evitar problemas com codificação em alguns consoles
        System.out.println("Profissao: Funcionario de uma empresa");
    }

}
