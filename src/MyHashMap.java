import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import static java.lang.Math.abs;

public class MyHashMap<T, V> {
    List<Box>[] arr = new List[9];
    int p = 0;

    public void put(T key, V volume) {
        int i = abs(key.hashCode() % arr.length);

        if (arr[i] == null) {
            arr[i] = new LinkedList<>();
            arr[i].add(new Box(key, volume));
        } else {
            arr[i].add(new Box(key, volume));
        }
        p++;
        if (p > arr.length * 0.75) {
            createNewSize();
        }
    }

    public V get(T key) {
        V volume = null;
        int i = abs(key.hashCode() % arr.length);
        if (arr[i] != null) {
            for (int j = 0; j < arr[i].size(); j++) {
                if (arr[i].get(j).getKey().equals(key)) {
                    volume = (V) arr[i].get(j).getVolume();
                }
            }
        } else System.out.println("Значение по данному ключу не созданно, либо было удалено");
        return volume;
    }

    public void remove(T key) {
        int i = abs(key.hashCode() % arr.length);
        if (arr[i] != null) {
            for (int j = 0; j < arr[i].size(); j++) {
                if (arr[i].get(j).getKey().equals(key)) {
                    arr[i].remove(j);
                    break;
                }
            }
        } else {
            System.out.println("Удаление невозможно так, как значение по данному ключу не было созданно, либо было удалено");
        }
    }

    public void createNewSize() {
        List<Box> boxes = new ArrayList<>();
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != null) {
                for (int j = 0; j < arr[i].size(); j++) {
                    boxes.add(arr[i].get(j));
                }
            }
        }
        System.out.println(this.arr.length);
        List<Box>[] arr = new List[this.arr.length *2];
        this.arr = arr;
        for (int i = 0; i < boxes.size(); i++) {
            put((T) boxes.get(i).getKey(), (V) boxes.get(i).getVolume());
        }
    }
}

class Box<T, V> {
    private final T key;
    private final V volume;

    public Box(T key, V volume) {
        this.key = key;
        this.volume = volume;
    }

    public T getKey() {
        return key;
    }

    public V getVolume() {
        return volume;
    }
}