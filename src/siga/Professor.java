package siga;

// Professor herda nome e ativo da classe Pessoa
public class Professor extends Pessoa {

    private String registro;

    public Professor(String nome, String registro, boolean ativo) {
        // Envia nome e ativo para a superclasse Pessoa
        super(nome, ativo);
        this.registro = registro;
    }

    public String getRegistro() {
        return registro;
    }

    public void setRegistro(String registro) {
        this.registro = registro;
    }
}