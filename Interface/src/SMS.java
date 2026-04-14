public class SMS implements Notificacao {
    @Override
    public String enviarMensagem(String msg) {
        return "SMS:\n" + msg;
    }
}
