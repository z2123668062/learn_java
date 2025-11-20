package basics.day03;

import java.util.*;

//创建一个ArrayList<String>，添加5个水果名称（如"Apple"、"Banana"）。要求：
//遍历输出所有元素。
//移除指定元素（如"Banana"）。
//将列表转换为只读集合。
public class exercise1 {
    public static void main(String[] args){
        ArrayList<String> list1=new ArrayList<>();
        Scanner read=new Scanner(System.in);
        while (true) {
            String fruit = read.nextLine();
            if(fruit.equals("out")){
                break;
            }
            list1.add(fruit);
            System.out.println("继续添加水果或者输入“out”退出");
        }
        for(String fruit : list1){
            System.out.println(fruit);
        }
        System.out.println("请输入你要移除的水果：");
        String fruit=read.nextLine();
        System.out.println("是否成功移除："+list1.remove(fruit));
        List<String> only_read= Collections.unmodifiableList(list1);

    }
}
