import java.util.ArrayList;
import java.util.List;

public class MusicPlayer {

    List<String> disco = new ArrayList<>();
    private int faixaAtual;

    //Método construtor para adicionar faixas
    public MusicPlayer() {
        disco.add("Faixa 1");
        disco.add("Faixa 2");
        disco.add("Faixa 3");
        disco.add("Faixa 4");
        disco.add("Faixa 5");
        disco.add("Faixa 6");
        disco.add("Faixa 7");
        disco.add("Faixa 8");
        disco.add("Faixa 9");
        disco.add("Faixa 10");
    }
    public String getFaixaAtual(){
        return disco.get(faixaAtual);
    }

    void play (){
        System.out.println("Tocando " + getFaixaAtual());
    }
    void pause(){
        System.out.println(getFaixaAtual() + " pausada");

    }
    void passarFaixa() {
        if (faixaAtual < disco.size() - 1){
            faixaAtual++;
            System.out.println("Avançando para: " + disco.get(faixaAtual));
        } else {
            System.out.println("Você está na última faixa! Não é possível avançar.");
        }
    }
    void voltarFaixa() {
        if (faixaAtual > 0){
            faixaAtual--;
            System.out.println("Voltando para: " + disco.get(faixaAtual));
        }else {
            System.out.println("Você já está na primeira faixa");
        }
    }
}


