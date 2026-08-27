package siga;

public class Aluno {

    // Atributos privados para evitar acesso direto de fora da classe
    private String nome;
    private String matricula;
    private double media;
    private boolean ativo;

    // Construtor obriga a passar os dados ao criar o aluno
    public Aluno(String nome, String matricula, double media, boolean ativo) {
        this.nome = nome;
        this.matricula = matricula;
        setMedia(media); // Manda a média pro setter para ser testada
        this.ativo = ativo;
    }

    // Metodos para pegar e alterar os valores com segurança
    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getMatricula() {
        return matricula;
    }

    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }

    public double getMedia() {
        return media;
    }

    // So aceita media valida entre 0 e 10
    public void setMedia(double media) {
        if (media >= 0.0 && media <= 10.0) {
            this.media = media;
        } else {
            System.out.println("Erro: A media deve estar entre 0.0 e 10.0!");
        }
    }

    public boolean isAtivo() {
        return ativo;
    }

    public void setAtivo(boolean ativo) {
        this.ativo = ativo;
    }
}