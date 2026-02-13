package synchronization;

public class Main {
    public static void main(String[] args) {
        Stack stack = new Stack(10);

        new Thread(()->{
           int counter = 0;
           while(++counter < 10){
               System.out.println("Pushed: "+ stack.push(counter) + ", Thread Name: "+ Thread.currentThread());
           }
        }, "Push").start();

        new Thread(() -> {
            int counter = 0;
            while(++counter < 10){
                System.out.println("Poped: "+ stack.pop() + ", Thread Name: "+ Thread.currentThread());
            }
        }, "Pop").start();
    }
}
