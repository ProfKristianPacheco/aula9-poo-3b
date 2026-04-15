public class ContaStreaming {
    //ATRIBUTOS
    private String nomeTitular;
    private String plano;
    private boolean contaAtiva;

    //MÉTODOS OBRIGATÓRIOS DO EXERCÍCIO
    public void ativarConta(){
        contaAtiva = true;
    }

    public void desativarConta(){
        contaAtiva = false;
    }

    public String exibirDadosConta(){
        return "Titular: \n" + nomeTitular + "\nPlano: " + plano;
    }

    //GETTERS E SETTERS
    public String getNomeTitular() {
        return nomeTitular;
    }

    public void setNomeTitular(String nomeTitular) {
        this.nomeTitular = nomeTitular;
    }

    public String getPlano() {
        return plano;
    }

    public void setPlano(String plano) {
        this.plano = plano;
    }

    public boolean isContaAtiva() {
        return contaAtiva;
    }

    public void setContaAtiva(boolean contaAtiva) {
        this.contaAtiva = contaAtiva;
    }
}
