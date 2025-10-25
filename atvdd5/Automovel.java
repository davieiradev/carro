package atvdd5;

public class Automovel extends Veiculo{
    
public Automovel(String placa, String modelo, String marca, double precoDiaria, double valorImposto ){
    super(placa, modelo, marca, precoDiaria, valorImposto);

};

@Override
public double calcularValorFinal(int diaria){
        return super.calcularValorAluguel(diaria) * 1.05;
    }

}
