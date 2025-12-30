package Java8;

public class JavaThreads {
    public static void main(String[] args) {
        Runnable thread1 = ()->{
            for(int i =0;i<10;i++){
                System.out.println((i+1)*5);
                System.out.println(Thread.currentThread().getName());
            }
        };

        Thread t = new Thread(thread1);
        t.start();
    }
}
