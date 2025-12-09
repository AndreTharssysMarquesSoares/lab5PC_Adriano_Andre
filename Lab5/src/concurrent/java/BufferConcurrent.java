import java.util.ArrayList;
import java.util.List;

class BufferConcurrent {
    private final List<Integer> data = new ArrayList<>();
    
    public void put(int value) {
        data.add(value);
        System.out.println("Inserted: " + value + " | Buffer size: " + data.size());
    }
    
    public int remove() {
        if (!data.isEmpty()) {
            int value = data.remove(0);
            System.out.println("Removed: " + value + " | Buffer size: " + data.size());
            return value;
        }
        return -1;
    }

    public boolean isEmpty() {
        return data.isEmpty();
    }
}
