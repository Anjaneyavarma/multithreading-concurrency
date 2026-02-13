package thread;

public class Main {
    public static void main(String[] args) {
        Thread thread = new Thread1("thread1");
        thread.start();

        Thread thread2 = new Thread(new RunnableThread());
        thread2.start();

    }
}