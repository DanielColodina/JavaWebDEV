package Encapsulamentoo.Escola.com.src;
//SuperClasse

public abstract class Pessoa {
    
    //Atributos
    private String nome;
    private String cor;
    private int idade ;

    //Construtor
    public Pessoa (String nome, int idade, String cor) /* <- Parametos*/  {
        this.nome =  nome;  // <- Esse Objeto
        this.idade = idade;
        this.cor  = cor;
    }

        //GETTERS E SETTERS
        public void setNome(String nome) {
            this.nome = nome;
        }

        public String getNome() {
            return nome;
        }

        public void setIdade(int idade) {


            if  (idade > 0) {
                this.idade = idade;
            } else {
                throw new IllegalArgumentException("Todos devem ser maiores que zero!");
            }
        }

        public int getIdade() {
            return idade;
        }

        public void setCor(String cor) {
            this.cor = cor;
        }

        // Renomeado para o getter convencional getCor() para facilitar o uso
        public String getCor() {
            return cor;
        }

        //Metodo Abstrato(Sem corpo)
        public abstract void MostrarProfissao();

}
