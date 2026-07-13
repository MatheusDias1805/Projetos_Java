public class Carro{
    //Atributos do carro (caracteristicas)
    private final String modelo; //Como é um private final, ele é imutável após ser criado.
    private int velocidade; 

    // Construtor (ajuda a criar o carro já com os dados preenchidos)
    public Carro(String modelo, int velocidade){
        this.modelo = modelo;
        this.velocidade = velocidade;
    }
    
    //Getters permitem somente ler um valor.
        public String getModelo(){
            return this.modelo;
        }
        public int getVelocidade(){
            return this.velocidade;
}

public void setVelocidade(int novaVelocidade) {
    if (novaVelocidade >= 0) {
        this.velocidade = novaVelocidade;
    } else {
        System.out.println("Erro: Velocidade não pode ser negativa!");
    }
}

    // metodo (Conportamento para verificar se o veículo ta acima do limite)
    public boolean estaAcimaDoLimite(int limite) {
        return this.velocidade > limite;
    }
}