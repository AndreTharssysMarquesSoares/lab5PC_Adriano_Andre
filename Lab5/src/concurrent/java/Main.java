import java.util.concurrent.Semaphore;

public class Main {

    public static void main(String[] args) {
        if (args.length != 5) {
            System.out.println("Use: java Main <num_producers> <max_items_per_producer> <producing_time> <num_consumers> <consuming_time>");
            return;
        }
        
        int numProducers = Integer.parseInt(args[0]);
        int maxItemsPerProducer = Integer.parseInt(args[1]);
        int producingTime = Integer.parseInt(args[2]);
        int numConsumers = Integer.parseInt(args[3]);
        int consumingTime = Integer.parseInt(args[4]);
        
        BufferConcurrent buffer = new BufferConcurrent();

        Semaphore spaceFull = new Semaphore(0);
        Semaphore spaceEmpty = new Semaphore(50);
        Semaphore mutex = new Semaphore(1);

        ProducerConcurrent[] producerConcurrents = new ProducerConcurrent[numProducers];

        
        for (int i = 1; i <= numProducers; i++) {
            ProducerConcurrent producer = new ProducerConcurrent(i, buffer, maxItemsPerProducer, producingTime, spaceFull, spaceEmpty, mutex);
            producerConcurrents[i-1] = producer; 
            producer.start();
        }
        
        for (int j = 1; j <= numConsumers; j++) {
            ConsumerConcurrent consumer = new ConsumerConcurrent(j, buffer, consumingTime, spaceFull, spaceEmpty, mutex);
            consumer.start();
        }

        try {
            for (ProducerConcurrent p : producerConcurrents) {
                p.join();
            }
    
            while (true) {
                mutex.acquire();
                if (buffer.isEmpty()) {
                    System.exit(0);
                }
                mutex.release();
            }

        } catch (Exception e) {
            System.err.println(e);
        }
    }
}
