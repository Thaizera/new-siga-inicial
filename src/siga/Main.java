package siga;

public class Main {

    public static void main(String[] args) {
        System.out.println("--- Testando Sistema SIGA (Aula 1) ---");

        // Criando o professor
        Professor prof = new Professor("Vagner Santos", "REG123", true);

        // Criando alunos com teste de validação de média
        Aluno aluno1 = new Aluno("Thais", "2026001", 9.5, true);
        Aluno aluno2 = new Aluno("Carlos", "2026002", 15.0, true); // Deve disparar erro de validação!

        // Criando a turma e adicionando os alunos
        Turma turma = new Turma("TP2-2026", prof);
        turma.adicionarAluno(aluno1);

        System.out.println("\nTurma: " + turma.getCodigo());
        System.out.println("Professor: " + turma.getProfessor().getNome());
        System.out.println("Quantidade de alunos na turma: " + turma.getAlunos().size());
        System.out.println("Aluno 1: " + aluno1.getNome() + " | Média: " + aluno1.getMedia());
        System.out.println("Aluno 2: " + aluno2.getNome() + " | Média ajustada: " + aluno2.getMedia());
    }
}