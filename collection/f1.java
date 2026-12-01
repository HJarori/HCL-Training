package collection;

public class f1{
    static class B<T>{
        T a;
        public void set(T a){
            this.a=a;
        }
        public T get(){
            return a;
        }
    }
    public static void main(String[] args) {
        B<String> obj=new B<>();
        obj.set("how are you");
        System.out.println(obj.get());
    }
}


