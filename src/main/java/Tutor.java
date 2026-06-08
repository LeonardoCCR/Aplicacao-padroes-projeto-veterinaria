public class Tutor implements Observador {

    private String nome;

    public Tutor(String nome) {
        this.nome = nome;
    }

    @Override
    public void atualizar(String mensagem) {
        System.out.println("Tutor: " + mensagem);
    }
}