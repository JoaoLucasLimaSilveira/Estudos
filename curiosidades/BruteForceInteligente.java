package curiosidades;

import java.util.ArrayList;
import java.util.List;

public class BruteForceInteligente {
    public static void main(String[] args) {
        // Dados brutos - o código vai gerar as variações para você
        List<String> base = List.of("16102002","22102022", "S", "j", "1105", "joao");
        
        // Expande a lista com variações (ex: "S" vira "S" e "s")
        List<String> fragmentos = expandirVariacoes(base);
        
        String senhaAlvo = "joao16102002"; 

        System.out.println("Iniciando busca precisa...");
        
        String encontrada = encontrarSenha("", fragmentos, senhaAlvo);
        
        if (encontrada != null) {
            System.out.println("SUCESSO! A senha encontrada foi: " + encontrada);
        } else {
            System.out.println("Nenhuma combinação encontrada.");
        }
    }

    // Função que cria automaticamente tanto a versão maiúscula quanto minúscula
    public static List<String> expandirVariacoes(List<String> base) {
        List<String> lista = new ArrayList<>();
        for (String s : base) {
            lista.add(s);
            lista.add(s.toLowerCase());
            lista.add(s.toUpperCase());
        }
        return lista;
    }

    public static String encontrarSenha(String atual, List<String> fragmentos, String alvo) {
        if (atual.equals(alvo)) return atual; // Aqui a comparação é EXATA
        if (atual.length() >= alvo.length()) return null;

        for (String f : fragmentos) {
            String resultado = encontrarSenha(atual + f, fragmentos, alvo);
            if (resultado != null) return resultado;
        }
        return null;
    }
}