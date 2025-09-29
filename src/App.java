import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class App {

    public static void main(String[] args) throws Exception {
        long start = System.currentTimeMillis();

        try (BufferedReader br = new BufferedReader(new FileReader("dados.txt"))) {
            String linha;
            while ((linha = br.readLine()) != null) {
                processarLinha(linha);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        long end = System.currentTimeMillis();
        System.out.println("Tempo total: " + (end - start) + " ms");
    }

    private static void processarLinha(String registro) {
        try {
            Thread.sleep(500); //Simulando demora de processamento
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        System.out.println("Processado: " + registro);
    }
}
