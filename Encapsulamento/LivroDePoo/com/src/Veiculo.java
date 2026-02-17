public abstract class Veiculo {

    private String marca;
    private String modelo;
    private int ano;

    public Veiculo (String marca, String modelo, int ano) {
        this.marca = marca;
        this.modelo = modelo;
        this.ano = ano;
        System.out.println(" !Criando objeto que corre! ");
    }

    // MARCA
    public String getMarca() {
        return marca;
    }
    public void setMarca(String marca) {
        this.marca = marca;
    }

    // MODELOS
    public String getModelo() {
        return modelo;
    }
    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    // ANO
    public int getAno() {
        return ano;
    }

    public void setAno(int ano) {
        this.ano = ano;
    }

    //  METODOS
    public void Velocidade (){
        System.out.println("Se o " + modelo + " da marca " + marca + " Do ano " + ano + "Tiver correndo");
        System.out.println(" !Será multado! ");
    }

    public abstract void Mover();
}
