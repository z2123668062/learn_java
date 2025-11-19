package basics.day01;

public class exercise3 {
    public static void main(String[] args){
        //A: ≥90，B: 80-89，C: 70-79，D: 60-69，F: <60
       int[] score={85, 92, 78, 61, 100,59};
        for (int j : score) {
            String grade = j >= 90 ? "A" : j >= 80 ? "B" : j >= 70 ? "C" :j >= 60 ? "D":"F";
            System.out.println(j+grade);
        }
    }
}
