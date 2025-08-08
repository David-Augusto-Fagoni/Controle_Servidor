package view;
import java.io.*;
public class Principal {
	public static void main(String[] args) {
        try {
        	File pastaServidor = new File("C:\\Users\\david\\Downloads\\Servidor"); // caminho para o jar do servidor
            ProcessBuilder pb = new ProcessBuilder("java", "-jar", "server.jar", "nogui");
            pb.directory(pastaServidor);
            pb.redirectErrorStream(true);
            Process processo = pb.start();
            BufferedReader reader = new BufferedReader(new InputStreamReader(processo.getInputStream()));
            String linha;
            while ((linha = reader.readLine()) != null) {
            	System.out.println("[SERVIDOR] " + linha);
            }
            processo.waitFor();
        } catch (IOException | InterruptedException e) {
            e.printStackTrace();
        }
	}
}
