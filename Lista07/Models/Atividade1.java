import java.util.ArrayList;
import java.util.Scanner;

public class Atividade1 {
    ArrayList<Double> mediaTemperaturas = new ArrayList<Double>();
    String[] meses = {"Janeiro", "Fevereiro", "Março", "Abril", "Maio", "Junho", "Julho", "Agosto", "Setembro", "Outubro", "Novembro", "Dezembro"};
    double mediaAnual = 0;
    Scanner scanner = new Scanner(System.in);

    public void receberValores(){
        for (int i = 0; i < 12; i++) {
            System.out.print("Digite a temperatura do mês " + (i+1) + ":");
            double temperatura = scanner.nextDouble();
            mediaTemperaturas.add(temperatura);
            System.out.println("");
        }
        scanner.close();
    }

    public double calcularMedia(){
        double soma = 0;
        for (double temperatura : mediaTemperaturas) {
            soma += temperatura;
        }
        mediaAnual = soma / mediaTemperaturas.size();
        return mediaAnual;
    }

    public void mostrarMesesAcimaMedia(){
        System.out.println("Mêses com temperatura acima da média anual:");
        for (int i = 0; i < mediaTemperaturas.size(); i++) {
            if (mediaTemperaturas.get(i) > mediaAnual) {
                System.out.println(meses[i]  + " - " + mediaTemperaturas.get(i) + "°C");
            }
        }
    }
}
