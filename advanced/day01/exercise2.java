package advanced.day01;
//创建 List<Integer> 和 List<Double>
//编写方法 printAllNumbers(List<? extends Number> list) 打印所有数字
//编写方法 addAllIntegers(List<? super Integer> dest) 向列表添加 1~5

import java.util.ArrayList;
import java.util.List;

public class exercise2 {
    public static void printAllNumbers(List<? extends Number> list){
        for(Number n : list){
            System.out.println(n);
        }
    }
    public static void addAllIntegers(List<? super Integer> dest){
        for(int i=0;i<=5;i++){
            dest.add(i);
        }
    }
    public static void main(String[] args){
        List<Integer> l1=new ArrayList<>();
        List<Double> d1=new ArrayList<>();
        addAllIntegers(l1);
        printAllNumbers(l1);
        Double a1= 1.0;
        d1.add(a1);
        printAllNumbers(d1);
    }
}
