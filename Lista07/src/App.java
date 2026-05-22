public class App {
    static void atividade1() {
        Atividade1 atividade1 = new Atividade1();
        atividade1.receberValores();
        atividade1.calcularMedia();
        atividade1.mostrarMesesAcimaMedia();
    }

    static void atividade2() {
        Atividade2 atividade2 = new Atividade2();
        atividade2.Questions();
        System.out.println("\n\nClassificação: " + atividade2.classify());
    }

    static void atividade3() {
        Atividade3 atividade3 = new Atividade3();
        atividade3.MostrarResultado();
    }
    public static void main(String[] args) throws Exception {
    }
}
