package basics.day01;

import java.util.Scanner;

//判断是否是闰年
public class exercise2 {
    public static void main(String[] args) {
        //处理输入
        int years;
        Scanner read = new Scanner(System.in);
        while(read.hasNextInt()) {
            years=read.nextInt();
            if(years==-1){
                break;
            }
            //判断逻辑，是4的倍数但不是100的倍数，或者能被四百整除的年份是闰年
            if (years % 4 == 0 && years % 100 != 0 || years % 400 == 0) {
                System.out.println("YES!");
            } else {
                System.out.println("NO!");
            }
            System.out.println("继续输入或者按-1退出");
        }
    }
}
