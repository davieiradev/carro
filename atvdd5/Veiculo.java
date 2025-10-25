package atvdd5;

public class Veiculo {
    private String placa;
    private String modelo;
    private String marca;
    private double precoDiaria;
    private double valorImposto;
    private boolean statusAluguel;

    public Veiculo(String placa, String modelo, String marca, double precoDiaria, double valorImposto){
        this.placa = placa;
        this.modelo = modelo;
        this.marca = marca;
        this.precoDiaria = precoDiaria;
        this.valorImposto = valorImposto;
        this.statusAluguel = false;
    };

    public String getPlaca(){
        return this.placa;
    }

    public void setPlaca(String placa){
        this.placa = placa;        
    }

    public String getModelo(){
        return this.modelo;
    }

    public double getPrecoDiaria() {
        return precoDiaria;
    }

    public void setPrecoDiaria(double precoDiaria) {
        this.precoDiaria = precoDiaria;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public void setModelo(String modelo){
        this.modelo = modelo;
    }

    public double getValorImposto(){
        return this.valorImposto;
    }

    public void setValorImposto(double valorImposto){
        this.valorImposto = valorImposto;
    }
    

    public boolean getStatusAluguel(){
        return this.statusAluguel;
    }

    public void setStatusAluguel(boolean statusAluguel){
        this.statusAluguel = statusAluguel;
    }

    public double calcularValorAluguel(int diaria){
        return diaria * this.precoDiaria;
    }

    public double calcularValorFinal(int diaria){
        return diaria * this.precoDiaria;
    }

    public void exibirDados(){
        System.out.println(this.marca);
        System.out.println(this.placa);
        System.out.println(this.modelo);
        System.out.println(this.precoDiaria);
        System.out.println(this.valorImposto);
        System.out.println(this.statusAluguel);
    }
}
