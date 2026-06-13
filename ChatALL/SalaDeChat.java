import java.util.ArrayList;
import java.util.List;

public class SalaDeChat implements ChatMediator {
    private List<Usuario> usuarios;

    public SalaDeChat() {
        this.usuarios = new ArrayList<>();
    }

    @Override
    public void adicionarUsuario(Usuario usuario) {
        this.usuarios.add(usuario);
    }

    @Override
    public void enviarMensagem(String mensagem, Usuario remetente) {
        for (Usuario u : usuarios) {
            if (u != remetente) {
                u.receber(mensagem);
            }
        }
    }
}