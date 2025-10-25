package atvdd5;
import java.util.*;

public class Main {
    public static void main(String[]args){
        Scanner scanner = new Scanner(System.in);
        List<Veiculo> veiculo = new ArrayList<>();

        while (true) {
            int opc = scanner.nextInt();
            
            switch (opc) {
                case 1:
            String placa = scanner.next();
            String modelo = scanner.nextLine();
            String marca = scanner.nextLine();
            double precoDiaria = scanner.nextDouble();
            double valorImposto = scanner.nextDouble();
            Automovel auto = new Automovel(placa, modelo, marca, precoDiaria, valorImposto);
            veiculo.add(auto);
            break;
                case 2:
            String placa2 = scanner.next();
            String modelo2 = scanner.nextLine();
            String marca2 = scanner.nextLine();
            double precoDiaria2 = scanner.nextDouble();
            double valorImposto2 = scanner.nextDouble();
            Caminhonete caminhonete= new Caminhonete(placa2, modelo2, marca2, precoDiaria2, valorImposto2);
            veiculo.add(caminhonete);
                    break;
                case 3:
            String placa3 = scanner.next();
            String modelo3 = scanner.nextLine();
            String marca3 = scanner.nextLine();
            double precoDiaria3 = scanner.nextDouble();
            double valorImposto3 = scanner.nextDouble();
            Eletrico eletrico= new Eletrico(placa3, modelo3, marca3, precoDiaria3, valorImposto3);
            veiculo.add(eletrico);
            break;
            case 4:
                System.out.println("placa: ");
                String placa4 = scanner.next();
                for (Veiculo c : veiculo) {
                    if (c.getPlaca().equals(placa4)) {
                        if (c.getStatusAluguel() == false) {
                            System.out.println("Veiculo disponivel");
                            c.setStatusAluguel(true);
                        }else{
                            System.out.println("Veiculo indisponivel");
                        }
                        
                    }
                }
                break;
            case 5:
             System.out.println("placa: ");
                String placa5 = scanner.next();
                for (Veiculo c : veiculo) {
                    if (c.getPlaca().equals(placa5)) {
                        c.setStatusAluguel(false);
                        System.out.println("dias de uso: ");
                        int uso = scanner.nextInt();
                        System.out.println(c.calcularValorFinal(uso)); 
                        
                    }
                }
            case 6:
            for (Veiculo veiculo2 : veiculo) {
                veiculo2.exibirDados();
            }

            case 7:
            return;
                default:
                    break;
            }
            

        }
    
    }
}
