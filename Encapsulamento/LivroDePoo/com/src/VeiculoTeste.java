
public class VeiculoTeste extends Veiculo{

    private String nomeCarro;

    //Construtor
    public VeiculoTeste(String nomeCarro, String marca, String modelo, int ano) {

        super(marca, modelo, ano);
        this.nomeCarro = nomeCarro;

        System.out.println("Criando Objetos Carro");
    }

    @Override
    public void Mover() {
        System.out.println("Se movendo a mais de 30km/h");
   }
}
