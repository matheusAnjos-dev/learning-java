public class Desenvolvedor extends  Funcionario{

    Desenvolvedor(String nome,double salario){
        super(nome,salario);
    }

    @Override
    public double calcularBonus(){
        return getSalario() * 0.1;
    }

}
