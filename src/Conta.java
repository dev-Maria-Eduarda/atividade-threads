import java.util.concurrent.locks.ReentrantLock;

public class Conta {

    private int saldo = 0;

    private ReentrantLock lock = new ReentrantLock();

    public void depositar(int valor) {

        lock.lock(); // tranca

        try {
            saldo += valor; // região crítica
        } finally {
            lock.unlock(); // libera
        }
    }

    public int getSaldo() {
        return saldo;
    }
}