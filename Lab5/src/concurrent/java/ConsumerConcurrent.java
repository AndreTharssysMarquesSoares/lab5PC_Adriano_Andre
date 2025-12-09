import java.util.concurrent.Semaphore;

class ConsumerConcurrent extends Thread{
    private final BufferConcurrent buffer;
    private final int sleepTime;
    private final int id;
    private final Semaphore spaceFull, spaceEmpty, mutex;
    
    public ConsumerConcurrent(int id, BufferConcurrent buffer, int sleepTime, Semaphore spaceFull, Semaphore spaceEmpty, Semaphore mutex) {
        this.id = id;
        this.buffer = buffer;
        this.sleepTime = sleepTime;
        this.spaceFull = spaceFull;
        this.spaceEmpty = spaceEmpty;
        this.mutex = mutex;
    }
    
    @Override
    public void run() {
        while (true) {
            try {
                spaceFull.acquire();
                mutex.acquire();
                int item = buffer.remove();
                mutex.release();
                if (item == -1) break;
                spaceEmpty.release();
                System.out.println("Consumer " + id + " consumed item " + item);
                Thread.sleep(sleepTime);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }
}