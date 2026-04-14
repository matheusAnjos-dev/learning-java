package questao01;

public class Palavra {

	private String termo;
    private String[] significado;
    private int quantSignificado;
    
    public Palavra(String termo, int quantSignificado){
        this.termo = termo;
        this.quantSignificado = quantSignificado;
        significado = new String[this.quantSignificado];
    }
    public void incluiSignificado(String significado){
        for(int i=0; i < quantSignificado; i++){
            if(this.significado[i].equals("")){
                this.significado[i] = significado;
                break;
            }
        }
    }
    public void alteraSignificado(String significado, int posicao){
        this.significado[posicao] = significado;
    }
    //GET - ACESSO AO VALOR
    public String[] getSignificado(){
        return significado;
    }
    //SET - MODIFICAR O VALOR
    public void setSignificado(String[] significado){
        this.significado = significado;
    }

    public String getTermo() {
        return termo;
    }

    public void setTermo(String termo) {
        this.termo = termo;
    }

    public int getQuantSignificado() {
        return quantSignificado;
    }

    public void setQuantSignificado(int quantSignificado) {
        this.quantSignificado = quantSignificado;
    }
}
