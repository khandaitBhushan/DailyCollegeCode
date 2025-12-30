package ClassAssignments.Assignments_10;
class Store {
    String name;
    int price;
    static boolean isProduced = false;
    Store(String name,int price){
        this.name=name;
        this.price=price;
    }
    public synchronized void produce()throws Exception{
        System.out.println("Product Name : "+this.name+"\nPrice : "+this.price);
        System.out.println("Product is produced...");
        isProduced = true;
        notifyAll();
    }
    public synchronized void consume()throws Exception{
        while (!isProduced) {
            wait();
        }
        System.out.println("Product Name : "+this.name+"\nPrice : "+this.price);
        System.out.println("Product is consumed.....");
        isProduced=false;
    }
}
public class ProducerConsumerProblem extends Thread{

    static Store obj = new Store("John",202);

    ProducerConsumerProblem(String name){
        super(name);
    }

    @Override
    public void run(){
        try {
            if (getName().equals("Consumer")) {
                obj.consume();
            } else {
                obj.produce();
            }
        }catch (Exception e){
            System.out.println(e.getMessage());
        }
    }
    public static void main(String[] args) {
        ProducerConsumerProblem producer = new ProducerConsumerProblem("Producer");
        ProducerConsumerProblem consumer = new ProducerConsumerProblem("Consumer");
        consumer.start();
        producer.start();
    }
}
