package L1.Q1;

public class Main {
    public static void main(String[] args) {
        Aluno aluno1 = new Aluno("2026001", "Ana Silva", 8.0, 7.5, 9.0);
        Aluno aluno2 = new Aluno("2026002", "Bruno Costa", 5.0, 6.0, 5.5);

        exibirResumo(aluno1);
        System.out.println("-----------------------------------");
        exibirResumo(aluno2);
    }

    private static void exibirResumo(Aluno aluno) {
        double media = aluno.media();
        double notaFinal = aluno.finalNecessaria();

        System.out.printf("Média: %.2f%n", media);
        if (notaFinal == 0.0) {
            System.out.println("Situação: Aprovado (não precisa de final)");
        } else {
            System.out.printf("Situação: Final necessária: %.2f%n", notaFinal);
        }
    }
}