import java.util.Objects;

public class ArrayGroup implements Group{

    String[] array;
    int current = 0;

    public ArrayGroup(int capacity) {
        this.array = new String[capacity];
    }

    public boolean add(String toAdd) {
        if (this.current == this.array.length){
            return false;
        }
        for (int i = 0; i<=this.current; i++){
            if (Objects.equals(this.array[i], toAdd)){
                return false;
            }
        }
        this.array[this.current] = toAdd;
        this.current++;
        return true;
    }

    public boolean contains(String toContain) {
        for (int i = 0; i<=this.current; i++){
            if (Objects.equals(this.array[i], toContain)){
                return true;
            }
        }
        return false;
    }

    public int size() {
        return this.current;
    }
}
