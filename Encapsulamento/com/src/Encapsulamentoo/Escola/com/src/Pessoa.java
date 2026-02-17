package Encapsulamentoo.Escola.com.src;
//SuperClasse

public class Pessoa {
    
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

        public String cor() {
            return cor;
        }
        
}
