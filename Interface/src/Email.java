public class Email implements Notificacao {
    @Override
    public String enviarMensagem(String msg) {
        return "EMAIL:\n" + msg;
    }
}
