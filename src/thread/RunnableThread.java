package thread;

public class RunnableThread implements Runnable {

    @Override
    public void run() {
        for (int i=0;i<5;i++){
            System.out.println("Inside thread 2: "+i);
        }
    }
}
