import java.util.concurrent.Semaphore;

class ProducerConcurrent extends Thread{
    private final BufferConcurrent buffer;
    private final int maxItems;
    private final int sleepTime;
    private final int id;
    private final Semaphore spaceFull, spaceEmpty, mutex;
    
    public ProducerConcurrent(int id, BufferConcurrent buffer, int maxItems, int sleepTime, Semaphore spaceFull, Semaphore spaceEmpty, Semaphore mutex) {
        this.id = id;
        this.buffer = buffer;
        this.maxItems = maxItems;
        this.sleepTime = sleepTime;
        this.spaceFull = spaceFull;
        this.spaceEmpty = spaceEmpty;
        this.mutex = mutex;
    }
    
    @Override
    public void run() {
        for (int i = 0; i < maxItems; i++) {
            try {
                Thread.sleep(sleepTime);
                int item = (int) (Math.random() * 100);

                spaceEmpty.acquire();
                mutex.acquire();
                System.out.println("Producer " + id + " produced item " + item);
                buffer.put(item);
                mutex.release();
                spaceFull.release();

            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }
}
