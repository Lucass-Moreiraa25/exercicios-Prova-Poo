package L1.Q1;
public class Aluno {
    
    private String matricula;
    private String nome;
    private double n1;
    private double n2;
    private double trab;

    public Aluno(String matricula, String nome, double n1, double n2, double trab) {
        this.matricula = matricula;
        this.nome = nome;
        this.n1 = n1;
        this.n2 = n2;
        this.trab = trab;
    }

    public double media() {
        double somaNotas = (this.n1 * 2.5) + (this.n2 * 2.5) + (this.trab * 2.0);
        double somaPesos = 2.5 + 2.5 + 2.0;
        
        return somaNotas / somaPesos;
    }

    public double finalNecessaria() {
        double mediaAtual = this.media();
        
        if (mediaAtual >= 7.0) {
            return 0.0;
        } else {
            return 10.0 - mediaAtual;
        }
    }

}