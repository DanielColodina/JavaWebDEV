package Encapsulamentoo.Escola.com.src;

public class TestePolimorfismo {
    public static void main(String []args) {
        //Criando os objetos
        Funcionario pessoa1 = new Funcionario("Paulo", "Indigena", 12, 2500.0);
        Funcionario pessoa2 = new Funcionario ("Ze maria", "Indigena", 23, 4800);

        //Exibição de informações (polimorfismo);
        System.out.println("Pessoa1: Nome=" + pessoa1.getNome() +
                ", Idade=" + pessoa1.getIdade() +
                ", Cor=" + pessoa1.getCor() +
                ", Salario=" + pessoa1.getSalario());
        pessoa1.MostrarProfissao();

        System.out.println();

        System.out.println("Pessoa2: Nome=" + pessoa2.getNome() +
                ", Idade=" + pessoa2.getIdade() +
                ", Cor=" + pessoa2.getCor() +
                ", Salario=" + pessoa2.getSalario());
        pessoa2.MostrarProfissao();

        System.out.println("\n");
    }


}
