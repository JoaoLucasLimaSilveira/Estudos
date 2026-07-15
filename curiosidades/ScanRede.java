package curiosidades;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

public class ScanRede {
    @SuppressWarnings("deprecation")
	public static void main(String[] args) {
        try {
            Process p = Runtime.getRuntime().exec("arp -a");
            BufferedReader input = new BufferedReader(new InputStreamReader(p.getInputStream()));
            
            String line;
            System.out.println("Dispositivos encontrados (com identificação de fabricante):");
            System.out.println("----------------------------------------------------------");
            
            while ((line = input.readLine()) != null) {
                line = line.trim();
                // O padrão do comando arp -a no Windows contém o endereço físico (MAC)
                if (line.contains("-")) { 
                    String[] partes = line.split("\\s+");
                    if (partes.length >= 2) {
                        String ip = partes[0];
                        String mac = partes[1];
                        
                        System.out.print("IP: " + ip + " | MAC: " + mac);
                        String fabricante = consultarFabricante(mac);
                        System.out.println(" -> " + fabricante);
                        
                        // Respeito ao limite da API para não ser bloqueado
                        Thread.sleep(1000); 
                    }
                }
            }
        } catch (Exception e) {
            System.err.println("Erro ao executar scanner: " + e.getMessage());
        }
    }

    @SuppressWarnings("deprecation")
	private static String consultarFabricante(String mac) {
        try {
            URL url = new URL("https://api.macvendors.com/" + mac);
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("GET");
            conn.setConnectTimeout(2000);
            
            if (conn.getResponseCode() == 200) {
                BufferedReader br = new BufferedReader(new InputStreamReader(conn.getInputStream()));
                return br.readLine(); // Retorna o nome do fabricante
            } else {
                return "Desconhecido";
            }
        } catch (Exception e) {
            return "Erro na consulta";
        }
    }
}