import com.sun.jdi.Value;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        //Доп задачи на массивы
        //Задача1
//        int n = sc.nextInt();
//        float summ=0;
//        int[] matrix = new int [n];
//        for (int i=0;i<n;i++){
//            matrix[i]= sc.nextInt();
//            summ+=matrix[i];
//        }
//        System.out.printf(summ+" "+"%.2f %n",(summ/n));





        //Задача2
//        int n = sc.nextInt();
//        int max=Integer.MIN_VALUE;
//        int min=Integer.MAX_VALUE;
//        int indexmax=0;
//        int indexmin=0;
//        int[] matrix=new int[n];
//        for (int i=0;i<n;i++){
//            matrix[i]= sc.nextInt();
//            if (matrix[i]>max){
//                max=matrix[i];
//                indexmax=i;
//            }
//            if (matrix[i]<min){
//                min=matrix[i];
//                indexmin=i;
//            }
//        }
//        System.out.println("max "+max+" "+"min "+min+" "+"index: "+indexmax+" "+indexmin);





        //Задача3
//        int n = sc.nextInt();
//        int polog=0;
//        int otric=0;
//        int zero=0;
//        int[] matrix = new int[n];
//        for (int i=0;i<n;i++){
//            matrix[i]= sc.nextInt();
//            if (matrix[i]>0){
//                polog++;
//            }
//            else if (matrix[i]<0){
//                otric++;
//            }
//            else {
//                zero++;
//            }
//        }
//        System.out.println(">0 "+polog+" "+"<0 "+otric+" "+"==0 "+zero);








        //Задачи из сборника
        //Задача 8.5
//        for (int i=1;i<10;i++){
//            for (int j=1;j<10;j++){
//                System.out.print(j+"+"+i+"="+(i+j)+" ");
//            }
//            System.out.println();
//        }




        //Задача 8.6
//                for (int i=1;i<10;i++){
//            for (int j=1;j<10;j++){
//                System.out.print(i+"+"+j+"="+(i+j)+" ");
//            }
//            System.out.println();
//        }




        //Задача 8.7
//                for (int i=1;i<10;i++){
//            for (int j=1;j<10;j++){
//                System.out.print(i+"x"+j+"="+(i*j)+" ");
//            }
//            System.out.println();
//        }





        //Задача 8.8
//                for (int i=1;i<10;i++){
//            for (int j=1;j<10;j++){
//                System.out.print(j+"*"+i+"="+(i*j)+" ");
//            }
//            System.out.println();
//        }







        //Задача 8.9
        //Первая часть задачи
//        int[] matrix=new int[3];
//        for (int i=1;i<=18;i++){
//            System.out.print("Ученик"+i);
//            for (int j=0;j<3;j++){
//                matrix[j]= sc.nextInt();
//            }
//            System.out.println("Ученик "+i);
//            for (int j=0;j<3;j++){
//                System.out.print(matrix[j]+" ");
//            }
//            System.out.println();
//        }
//        //Вторая часть задачи
//                int[] matrix=new int[18];
//                int k;
//                for (int i=1;i<=3;i++){
//                    System.out.println("предмет номер "+i);
//                    for (int j=1;j<=18;j++){
//                        System.out.print("Ученик"+j+"-");
//                        matrix[j-1]= sc.nextInt();
//                    }
//                }
        //Не могу решить, устал.......(




        //Задача 8.15
//        int[][] matrix= new int[8][5];
//        int summ1=0;
//        int max=Integer.MIN_VALUE;
//        int max1=Integer.MIN_VALUE;
//        for (int i=0;i<8;i++){
//            System.out.println("Спортсмен"+" "+(i+1));
//            for (int j=0;j<5;j++){
//                int b = sc.nextInt();
//                summ1+= b;
//                if (b>max1){
//                    max1=b;
//                }
//            }
//            if (summ1>max){
//                max=summ1;
//            }
//            summ1=0;
//        }
//        System.out.println(max1+" "+max);






    }
}