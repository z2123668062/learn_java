package basics.day04;

import java.util.Arrays;

//创建一个二维数组int[][] matrix = {{3, 2, 1}, {6, 5, 4}}，将其转换为一维数组并按升序排序。
//查找排序后数组中值为4的元素索引。
public class exercise1 {
    public static void main(String[] args){
        int[][] matrix={{3,2,1},{6,5,4}};
        int[] a1= new int[6];
        int index=0;
        for(int[] i :matrix){
            for(int j : i){
                a1[index++]=j;
            }
        }
        Arrays.sort(a1);
        for(int i:a1){
            System.out.println(i);
        }
        for (int i=0;i<a1.length;i++){
            if(a1[i]==4){
                System.out.println(i);
            }
        }
        //查找
        System.out.println(Arrays.binarySearch(a1,4));
    }
}
