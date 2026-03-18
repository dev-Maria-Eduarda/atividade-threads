public class Main {

    public static void main(String[] args) throws InterruptedException {

        Conta conta = new Conta();

        Thread[] threads = new Thread[1000];

        long inicio = System.currentTimeMillis(); // ⏱tempo

        for (int i = 0; i < 1000; i++) {
            threads[i] = new Thread(() -> {
                conta.depositar(10);
            });

            threads[i].start();
        }

        for (int i = 0; i < 1000; i++) {
            threads[i].join();
        }

        long fim = System.currentTimeMillis(); // ⏱tempo

        System.out.println("Saldo final: " + conta.getSaldo());
        System.out.println("Tempo: " + (fim - inicio) + " ms");
    }
}