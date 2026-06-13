public class Main {
    public static void main(String[] args) {
        ChatMediator sala = new SalaDeChat();

        Usuario user1 = new UsuarioChat(sala, "João");
        Usuario user2 = new UsuarioChat(sala, "Maria");
        Usuario user3 = new UsuarioChat(sala, "Pedro");
        Usuario user4 = new UsuarioChat(sala, "Jose");

        sala.adicionarUsuario(user1);
        sala.adicionarUsuario(user2);
        sala.adicionarUsuario(user3);
        sala.adicionarUsuario(user4);

        user1.enviar("E aí pessoal, tudo bem?");
        user3.enviar("Tudo, João");
        user4.enviar("Bora joga");
    }
}