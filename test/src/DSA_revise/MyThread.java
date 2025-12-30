package DSA_revise;

public class MyThread extends Thread{
    static int count =0;
    public synchronized static void count(){
        count++;
    }
    public static void printCount(){
        System.out.println("This is count : "+count);
    }
    public void run(){
        for (int i = 0; i < 10000; i++) {
            count();
        }
    }

    public static void main(String[] args)throws Exception {
        MyThread t = new MyThread();
        MyThread t2 = new MyThread();
        t.start();
        t2.start();
//        try{
            t.join();
            t2.join();
//        }
//        catch (Exception e){}

        printCount();
    }
}
