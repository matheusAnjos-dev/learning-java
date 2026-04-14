package questao01;

public class Dicionario {
	
	private Palavra[] palavras;
    private int quantPalavra;
    public Dicionario(int quantPalavra){
        this.quantPalavra = quantPalavra;
        palavras = new Palavra[this.quantPalavra];
    }
    public void inserePalavra(Palavra palavra){
        for(int i= 0; i< quantPalavra; i++){
            if(palavras[i]==null){
                palavras[i] = palavra;
                break;
            }
        }
    }
    public void excluiPalavra(int posicao){
        palavras[posicao] = null;
    }
    public void imprimeDicionario(){
        for(int i=0; i< quantPalavra; i++){
            if(palavras[i]!= null){
                System.out.println(palavras[i].getTermo());
                for(int j=0; j<palavras[i].getQuantSignificado();j++){
                    if(palavras[i].getSignificado()[j] != ""){
                        System.out.println((j+1)+": "+
                                palavras[i].getSignificado()[j]);
                    }
                }
            }
        }
    }
    //GET - ACESSO AO VALOR
    public int getQuantPalavra(){
        return quantPalavra;
    }
    //SET - ALTERA O VALOR
    public void setQuantPalavra(int quantPalavra){
        this.quantPalavra = quantPalavra;
    }

    public Palavra[] getPalavras() {
        return palavras;
    }

    public void setPalavras(Palavra[] palavras) {
        this.palavras = palavras;
    }

}
