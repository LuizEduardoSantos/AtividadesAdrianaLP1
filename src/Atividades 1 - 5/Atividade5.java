import java.util.Scanner;





public class Atividade5 {
        public static void main(String[] args)

        {
            Scanner sc = new Scanner(System.in);

            double P1, E1, E2, X, SUB, API, EXF;
            double base, indicadorAPI, mediaFinal;

            do {

                System.out.print("Digite a nota de P1: ");
                P1 = sc.nextDouble();
            } while (P1 < 0 || P1 > 10);
            do {
                System.out.print("Digite a nota de E1: ");
                E1 = sc.nextDouble();
            } while (E1 < 0 || E1 > 10);
do {
    System.out.print("Digite a nota de E2: ");
    E2 = sc.nextDouble();
} while (E2 < 0 || E2 > 10);
do{
            System.out.print("Digite a nota de X: ");
            X = sc.nextDouble();
 } while  (X < 0 || X > 0.5);
do {
    System.out.print("Digite a nota de SUB: ");
    SUB = sc.nextDouble();
} while  (SUB < 0 || SUB >10);
do {

    System.out.print("Digite a nota de API: ");
    API = sc.nextDouble();
}while (API < 0 || API >10);
do {

    System.out.print("Digite a nota de EXF: ");
    EXF = sc.nextDouble();
} while (EXF < 0 || EXF >10);

            // Parte base da fórmula
            base = (P1 * 0.5) + (E1 * 0.2) + (E2 * 0.3) + X + (SUB * 0.15);

        /*
         Fórmula original:
         max(((base)*0.5) + (max(base - 5.9, 0) / (base - 5.9)) * API * 0.5, EXF)

         Problema:
         se base == 5.9, ocorre divisão por zero.
         Então tratamos assim:
         - se base > 5.9, indicadorAPI = 1
         - se base <= 5.9, indicadorAPI = 0
        */
            if (base > 5.9) {
                indicadorAPI = 1;
            } else {
                indicadorAPI = 0;
            }

            mediaFinal = Math.max((base * 0.5) + (indicadorAPI * API * 0.5), EXF);

            System.out.println("\nBase calculada: " + base);
            System.out.println("Média final: " + mediaFinal);

            if (mediaFinal >= 6.0) {
                System.out.println("Aluno aprovado.");
            } else {
                System.out.println("Aluno reprovado.");
            }

            sc.close();
        }
    }

