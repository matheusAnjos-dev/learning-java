//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Notificacao n1 = new Email();
        Notificacao n2 = new SMS();

        System.out.println(n1.enviarMensagem("Teste 1"));
        System.out.println(n2.enviarMensagem("Teste 2"));

    }
}