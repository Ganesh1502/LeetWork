package Practice;

import java.util.Arrays;

public class CustomStack<T> {

    protected Object[] data;
    private static final int DEFAULT_SIZE = 3;

    CustomStack(){
        this(DEFAULT_SIZE);
    }

    CustomStack(int size){
        this.data= new Object[size];
    }
    int size =-1;

    @Override
    public String toString() {
        return "CustomStack{" +
                "data=" + Arrays.toString(data) +
                ", pointer=" + size +
                '}';
    }

    public boolean push(T item){
        if(isFull()){
            resize();
        }
        if(size == data.length-1){
            throw new StackOverflowError("Array out of bound");
        }
        size++;
        data[size]=item;
        return true;
    }

    public T pop(){
        if(size==-1){
            throw new NegativeArraySizeException("Stack is empty");
        }
        T value = (T) data[size];
        data[size]=null;
        size--;
        return value;
    }

    public T peek(){
        if(size==-1){
            throw new NegativeArraySizeException("Stack is empty");
        }
        return (T) data[size];
    }

    private void resize() {
        Object[] temp = new Object[data.length*2];
        System.arraycopy(data, 0, temp, 0, data.length);
        data = temp;
    }

    private boolean isFull() {
        return size == data.length-1;
    }

    public static void main(String[] args) throws Exception {
        CustomStack<String> stk = new CustomStack<>();
        stk.push("name");
        stk.push("Ganesh");
        stk.push("Techie");
        stk.push("Entry after doubling");
        stk.push("nailed it");
        String removed = stk.pop();
        stk.pop();
        System.out.println("removed: " +removed);
        System.out.println(stk.toString());
        System.out.println(stk.peek());

        System.out.println("Size is " + stk.size);
    }

}
