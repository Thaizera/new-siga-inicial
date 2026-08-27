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