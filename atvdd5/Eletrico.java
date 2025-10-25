package atvdd5;

public class Eletrico extends Veiculo{
    
    public Eletrico(String placa, String modelo, String marca, double precoDiaria, double valorImposto){
        super(placa, modelo, marca, precoDiaria, valorImposto);
    };

     @Override
    public double calcularValorFinal(int diaria){
        return super.calcularValorAluguel(diaria) * 1.0;
    }
}
