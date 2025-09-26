public class DynamicArrays {
    int size;
    int capacity =10;
    Object[] array;
    public DynamicArrays(){
        this.array =new Object[capacity];
    }
    public DynamicArrays(int capacity){
        this.capacity =capacity;
        this.array =new Object[capacity];
    }
    public void add(Object data){

    }
    public void insert(int index,Object data){

    }
    public void delete(Object data){

    }
    public int search(Object data){
        return -1;
    }
    public void grow(){

    }
    private void shrink(){

    }
    public boolean isEmpty(){
        return size ==0;
    }
    public String toString(){
        return null;
    }
}
