import java.util.ArrayList;
import java.util.Scanner;

public class Atividade3 {
    ArrayList<Double> notas = new ArrayList<>();

    private void ArmazenarNotas() {
        Scanner scanner = new Scanner(System.in);
        Double nota = 0.0;

        do{
            System.out.print("Digite uma nota ou (-1) para encerrar: ");
            nota = scanner.nextDouble();
            System.out.println();

            if(nota == -1)
                break;

            notas.add(nota);

        }while(nota != -1);
        scanner.close();
    }

    public void MostrarResultado(){
        ArmazenarNotas();
        Double sum = notas.stream().mapToDouble(Double::doubleValue).sum();

        System.out.println("\n:A quantidade de notas armazenadas é: " + notas.size());
        System.out.print("\nAs notas armazenadas na ordem são: ");
        for(Double nota : notas){
            System.out.print(nota + " - ");
        }
        System.out.println();
        System.out.print("\nAs notas armazenadas na ordem inversa são: ");
        for(int i = notas.size() - 1; i >= 0; i--){
            System.out.print(notas.get(i) + " - ");
        }
        System.out.println();
        System.out.println("\n:A soma das notas armazenadas é: " + sum);
        System.out.println(":A média das notas armazenadas é: " + (sum / notas.size()));
        System.out.println("\n:A quantidade de notas acima da média é: " + notas.stream().filter(n -> n > (sum/notas.size())).count());
        System.out.println("\n:A quantidade de notas abaixo de 7 é: " + notas.stream().filter(n -> n < 7).count());
        System.out.println("\nPrograma encerrado!");
    }
}
