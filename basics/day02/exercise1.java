package basics.day02;
//类与对象 定义一个Car类，包含属性brand（品牌）、model（型号），方法startEngine()（输出“引擎启动”）
//创建两个Car对象并调用方法
class Car{
    String brand;
    String model;

    public void startEngine(){
        System.out.println(brand+model+"引擎启动");
    }
    public Car(String brand,String model){
        this.brand=brand;
        this.model=model;
    }
}

public class exercise1 {
    public static void main(String[] args){
        String brand1="bmw";
        String model1="a1";
        Car car1 = new Car(brand1,model1);
        Car car2=new Car("aodi","b1");
        car1.startEngine();
        car2.startEngine();
    }
}
