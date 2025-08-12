import java.util.Scanner;
import java.util.Set;
import java.util.HashSet;

public class JogoDaForca {

    private enum StatusJogo {
        JOGANDO,
        VITORIA,
        DERROTA
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        PalavraSecreta palavra = new PalavraSecreta("desenvolvedor");
        Forca forca = new Forca();

        int maxErros = 6;
        int erros = 0;
        Set<Character> letrasTentadas = new HashSet<>();
        StatusJogo status = StatusJogo.JOGANDO;

        System.out.println("--- Bem-vindo ao Jogo da Forca! ---");

        while (status == StatusJogo.JOGANDO) {

            System.out.println("Palavra: " + palavra.getPalavraExibida());
            forca.desenhar(erros);
            System.out.println("Letras tentadas: " + letrasTentadas);
            System.out.println("Erros: " + erros + "/" + maxErros);

            System.out.print("Digite uma letra: ");
            String entrada = scanner.nextLine().toLowerCase();

            if (entrada.length() != 1 || !Character.isLetter(entrada.charAt(0))) {
                System.out.println("Entrada inválida. Por favor, digite apenas uma letra.");
                continue;
            }

            char letra = entrada.charAt(0);

            if (letrasTentadas.contains(letra)) {
                System.out.println("Você já tentou essa letra. Tente outra.");
                continue;
            }

            letrasTentadas.add(letra);

            if (!palavra.tentarLetra(letra)) {
                erros++;
                System.out.println("Letra incorreta!");
            }

            if (palavra.isPalavraDescoberta()) {
                status = StatusJogo.VITORIA;
            } else if (erros >= maxErros) {
                status = StatusJogo.DERROTA;
            }
        }

        System.out.println("\n--- Fim de Jogo ---");
        if (status == StatusJogo.VITORIA) {
            System.out.println("Parabéns, você venceu! A palavra era: " + palavra.getPalavraCompleta()); // Precisaremos
                                                                                                         // criar este
                                                                                                         // getter
        } else {
            System.out.println("Que pena, você foi enforcado! A palavra era: " + palavra.getPalavraCompleta());
            forca.desenhar(erros); // Mostra o boneco completo
        }

        scanner.close();
    }
}