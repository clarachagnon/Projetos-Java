package BancoCofrinho;

import java.util.ArrayList;

public class Cofrinho {
    ArrayList<Moeda> listaMoedas = new ArrayList<>();

    public void adicionarMoeda(Moeda moeda) {
        listaMoedas.add(moeda);
    }

    public void removerMoeda(int indice) {
        if (indice >= 0 && indice < listaMoedas.size()) {
            listaMoedas.remove(indice);
        }
    }
    
    public int tamanho() {
        return listaMoedas.size();
    }

    public void listarMoedas() {
        if (listaMoedas.isEmpty()) {
            System.out.println("Cofrinho vazio.\n");
            return;
        }

        System.out.println("Listando moedas no cofrinho:");
        for (int i = 0; i < listaMoedas.size(); i++) {
            System.out.print("[" + i + "] ");
            listaMoedas.get(i).info();
        }
    }

    public void totalConvertido() {
        double total = 0;
        for (Moeda moeda : listaMoedas) {
            total += moeda.converter();
        }
        System.out.printf("Total em reais: R$ %.2f\n", total);
    }


}