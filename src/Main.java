import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        ContaStreaming minhaConta = new ContaStreaming();
        Filme filme1 = new Filme();
        Filme filme2 = new Filme();
        Filme filme3 = new Filme();
        //Filme filmeEscolhido = null; DESAFIO!
        Scanner teclado = new Scanner(System.in);
        String opcao;
        boolean continua;

        //CADASTRANDO CONTA E FILMES
        preencherDadosConta("José da Silva", "Básico", minhaConta);
        preencherDadosFilme("Matrix", "Ação", 18, "Básico", filme1);
        preencherDadosFilme("Interestelar", "Ficção", 16, "Básico", filme2);
        preencherDadosFilme("Velozes e Furiosos Desafio em Tokyo", "Ação", 18, "Premium", filme3);

        //EXIBIR OS DADOS DA CONTA SOMENTE SE ELA ESTIVER ATIVA
        if(minhaConta.isContaAtiva()){
            System.out.println(minhaConta.exibirDadosConta() );
            System.out.println(filme1.exibirDadosFilme() );
            System.out.println(filme2.exibirDadosFilme() );
            System.out.println(filme3.exibirDadosFilme());
        }

        do {
            System.out.print("Informe o filme que deseja assistir: ");
            opcao = teclado.nextLine();
            if(opcao.equalsIgnoreCase(filme1.getTitulo()) ||
                    opcao.equalsIgnoreCase(filme2.getTitulo()) ||
                    opcao.equalsIgnoreCase(filme3.getTitulo())){
                //VERIFICA SE ELE QUER ASSISTIR AO FILME 1
                if(opcao.equalsIgnoreCase(filme1.getTitulo())){
                    //VERIFICA SE PODE ASSISTIR AO FILME 1
                    if(verificarFilmeEscolhido(filme1, minhaConta)){
                        System.out.println("Iniciando filme " + filme1.getTitulo());
                        continua = false;
                    }else{
                        System.out.println("Filme indisponível no seu plano!");
                        continua = true;
                    }
               //VERIFICA SE ELE QUER ASSISTIR AO FILME 2
                }else if(opcao.equalsIgnoreCase(filme2.getTitulo())){
                    //VERIFICA SE PODE ASSISTIR AO FILME 2
                    if(verificarFilmeEscolhido(filme2, minhaConta)){
                        System.out.println("Iniciando filme " + filme2.getTitulo());
                        continua = false;
                    }else{
                        System.out.println("Filme indisponível no seu plano!");
                        continua = true;
                    }
                //SE NÃO QUER ASSISTIR AOS FILMES 1 E2, SÓ SOBROU O 3
                }else{
                    //VERIFICA SE PODE ASSISTIR AO FILME 3
                    if(verificarFilmeEscolhido(filme3, minhaConta)){
                        System.out.println("Iniciando filme " + filme3.getTitulo());
                        continua = false;
                    }else{
                        System.out.println("Filme indisponível no seu plano");
                        continua = true;
                    }
                }
                //DESAFIO! CRIAR UMA INSTÂNCIA NOVA DE FILME, CHAMADA filmeEscolhido PARA SIMPLIFICAR SEU CÓDIGO!
                //SE O DESAFIO ESTIVER COMPLETO, GANHA 0.5 NA P1

            }else{
                System.out.println("Filme inválido!");
                continua = true;
            }
        }while(continua);
    }

    public static void preencherDadosConta(String nome, String plano, ContaStreaming conta){
        conta.setNomeTitular(nome);
        conta.setPlano(plano);
        conta.ativarConta();
    }

    public static void preencherDadosFilme(String titulo, String genero, int classificacao,
                                           String plano, Filme filme){
        filme.setTitulo(titulo);
        filme.setGenero(genero);
        filme.setClassificacaoIndicativa(classificacao);
        filme.setPlano(plano);
    }

    public static boolean verificarFilmeEscolhido(Filme filme, ContaStreaming conta){
        if(conta.getPlano().equalsIgnoreCase("Premium")){
            return true;
        }else if(conta.getPlano().equalsIgnoreCase(filme.getPlano())){
            return true;
        }
        return false;

    }

}