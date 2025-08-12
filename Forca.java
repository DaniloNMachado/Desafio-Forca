public class Forca {

    public void desenhar(int numeroErros) {
        System.out.println("  _______");
        System.out.println(" |/      |");

        switch (numeroErros) {
            case 0:
                System.out.println(" |");
                System.out.println(" |");
                System.out.println(" |");
                break;
            case 1: // Cabeça
                System.out.println(" |      O");
                System.out.println(" |");
                System.out.println(" |");
                break;
            case 2: // Tronco
                System.out.println(" |      O");
                System.out.println(" |      |");
                System.out.println(" |");
                break;
            case 3: // Braço Esquerdo
                System.out.println(" |      O");
                System.out.println(" |     /|");
                System.out.println(" |");
                break;
            case 4: // Braço Direito
                System.out.println(" |      O");
                System.out.println(" |     /|\\");
                System.out.println(" |");
                break;
            case 5: // Perna Esquerda
                System.out.println(" |      O");
                System.out.println(" |     /|\\");
                System.out.println(" |     /");
                break;
            case 6: // Perna Direita (Fim de Jogo)
                System.out.println(" |      O");
                System.out.println(" |     /|\\");
                System.out.println(" |     / \\");
                break;
        }

        System.out.println(" |");
        System.out.println("_|___");
        System.out.println();
    }
}