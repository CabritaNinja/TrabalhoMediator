public abstract class Usuario {
    protected ChatMediator mediador;
    protected String nome;

    public Usuario(ChatMediator mediador, String nome) {
        this.mediador = mediador;
        this.nome = nome;
    }

    public abstract void enviar(String mensagem);
    public abstract void receber(String mensagem);
}