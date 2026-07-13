import java.util.Scanner;

public class Radar {
    public static void main(String[] args) {
       try (Scanner scanner = new Scanner(System.in)) {

        // coletamos o modelo do veículo.
        System.out.println("Digite o modelo do seu carro: ");
        String modeloDigitado = scanner.nextLine();
            
        System.out.println("Digite a velocidade do " + modeloDigitado + ": ");
        // pegamos a velocidade digitada em int e armazenamos em uma variável.
        int velocidade = scanner.nextInt();
        
        // criamos um novo carro com o molde.
        Carro meuCarro = new Carro(modeloDigitado, velocidade);

        // definimos o limite da via.
        int limiteDaVia = 50;
        
        System.out.println("\n === Resultado do Radar ===");


        if (meuCarro.estaAcimaDoLimite(limiteDaVia)) {
        System.out.println("O carro " + meuCarro.getModelo() + " estava a " + meuCarro.getVelocidade() + " km/h.");
        System.out.println("Velocidade acima do permitido de " + limiteDaVia + " km/h, aplicando multa!");
         // Se a velocidade for superior a 50, ele sinaliza e aplica multa.
         }


         else {
        System.out.println("O carro " + meuCarro.getModelo() + " estava a " + meuCarro.getVelocidade() + " km/h.");
        System.out.println("Dentro do limite permitido, tenha uma boa viagem!");
        // Se a velocidade for abaixo de 50, ele sinaliza e agradece.
         }
        
    }
        
    
}
}
