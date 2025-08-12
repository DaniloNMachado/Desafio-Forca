import java.util.Set;
import java.util.HashSet;

public class PalavraSecreta {

    private String palavra;
    private Set<Character> letrasCorretas;

    public PalavraSecreta(String palavra) {
        this.palavra = palavra.toLowerCase();
        this.letrasCorretas = new HashSet<>();
    }

    public String getPalavraCompleta() {
        return this.palavra;
    }

    public String getPalavraExibida() {
        StringBuilder exibida = new StringBuilder();
        for (char letra : palavra.toCharArray()) {
            if (letrasCorretas.contains(letra)) {
                exibida.append(letra);
            } else {
                exibida.append('_');
            }
        }
        return exibida.toString();
    }

    public boolean tentarLetra(char letra) {
        if (palavra.indexOf(letra) != -1) {
            letrasCorretas.add(letra);
            return true;
        } else {
            return false;
        }
    }

    public boolean isPalavraDescoberta() {
        for (char letra : palavra.toCharArray()) {
            if (!letrasCorretas.contains(letra)) {
                return false;
            }
        }
        return true;
    }

}