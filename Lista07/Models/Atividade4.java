import java.util.ArrayList;
import java.util.Scanner;

public class Atividade4 {
    // vendas de exemplo
        double[] vendas = {3000, 1500, 800, 10000, 2500, 700};

        // array de contadores
        int[] faixas = new int[9];

        public void CalcularSalario() {
          for (int i = 0; i < vendas.length; i++) {

            // calcula salário
            double salario = 200 + (vendas[i] * 0.09);

            // descobre índice da faixa
            int indice = ((int) salario - 200) / 100;

            // salários acima de 1000
            if (indice >= 8) {
                indice = 8;
            }

            // incrementa contador
            faixas[indice]++;
        }

        // mostra resultados
        System.out.println("$200 - $299: " + faixas[0]);
        System.out.println("$300 - $399: " + faixas[1]);
        System.out.println("$400 - $499: " + faixas[2]);
        System.out.println("$500 - $599: " + faixas[3]);
        System.out.println("$600 - $699: " + faixas[4]);
        System.out.println("$700 - $799: " + faixas[5]);
        System.out.println("$800 - $899: " + faixas[6]);
        System.out.println("$900 - $999: " + faixas[7]);
        System.out.println("$1000 em diante: " + faixas[8]);
    }
        }
