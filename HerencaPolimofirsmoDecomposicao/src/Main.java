//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Desenvolvedor d = new Desenvolvedor("Matheus",1000);
        Gerente g = new Gerente("Julio",2000);

        System.out.println(d.getNome() + ":" + d.calcularBonus());
        System.out.println(g.getNome() + ":" + g.calcularBonus());

        }
}