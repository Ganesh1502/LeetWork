import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

//import static jdk.nashorn.internal.objects.NativeArray.indexOf;


public class CustomArrayList<T> {

    public static void main(String[] args) {
//        CustomArrayList<String> list = new CustomArrayList<>();
//        list.add("Family");
//        list.add("Ganesh");
//        list.add("Poorni");
//        list.add("Iniya");
//        list.add("12");
//        System.out.println(list.toString() + " " +"Size: " + list.SIZE);

        test();
    }
    private Object[] data;
    private static int DEFAULT_SIZE = 3;
    private int SIZE = 0;

    public CustomArrayList() {
        this.data = new Object[DEFAULT_SIZE];
    }

    public void add(T element) {
        if (isFull()) {
            resize();
        }
        data[SIZE++]=element;
    }
    private int indexOf(T element) {
        for (int i = 0; i < SIZE; i++) {
            if ((element == null && data[i] == null) || (element != null && element.equals(data[i]))) {
                return i;
            }
        }
        return -1; // Element not found
    }
    public void remove(T element){
        int index = indexOf(element);
        for(int i=0; i<data.length; i++){
            data[i]=data[i+1];
        }
        data[--SIZE] = null;
    }
    private boolean isFull() {
        int s = data.length;
//        return data[s] != null;
        return SIZE == data.length;
    }

    public String toString() {
        return Arrays.toString(Arrays.copyOf(data, data.length)); // Converts only valid elements to a readable format
    }
    private void resize() {
        Object[] tmp = new Object[data.length * 2];
        System.arraycopy(data, 0, tmp, 0, data.length);
        data = tmp;
    }
public static void test() {
    ArrayList<Integer> listTest = new ArrayList<Integer>();
    listTest.add(1);
    listTest.add(2);
    List<Integer> filteredList = listTest.stream().filter(n-> n==2).collect(Collectors.toList());
    System.out.println("Filtered List " + filteredList.toString());
    ArrayList<Integer> cloneOne = new ArrayList<>(listTest);
    System.out.println("Clones list" + cloneOne.toString());
}
}
