package advanced.day01;
//关于泛型
//编写一个泛型工具类 Box<T>，包含属性 T content 和方法 setContent(T) / getContent()。
//再编写一个泛型静态方法 <T> void swap(T[] array, int i, int j) 实现数组元素交换。
class Box<T>{
    private T content;

    public void setContent(T t1){
        this.content=t1;
    }

    public T getContent(){
        return content;
    }
}

public class exercise1 {
    public static <T> void swap(T[] array, int i, int j){
        T temp=array[i];
        array[i]=array[j];
        array[j]=temp;
    }
    public static void main(String[] args){
        Box<Integer> b1=new Box<>();
        int num=12;
        b1.setContent(num);
        System.out.println("数字是："+b1.getContent());
        //在这里注意，泛型不支持基本数据类型，只能是引用数据类型
        Integer[] a={1,2};
        swap(a,0,1);//否则会在这里报错
        System.out.println(a[0]+"和"+a[1]);
    }
}
