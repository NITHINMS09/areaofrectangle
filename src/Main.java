import java.util.Scanner;
public class Main {

    public static void main(String[] arg) {
        String name="bro code";
        int gta=6;
        double pi=3.14;
        char gender='m';
        boolean isAdmin=true;

        //calculate area of a rectangle
        double width=0;
        double height=0;
        double area=0;
        Scanner scanner=new Scanner(System.in);
        System.out.println("enter the width:");
        width=scanner.nextDouble();
        System.out.println("enter the height:");
        height=scanner.nextDouble();
        area = width * height;
        System.out.println("the area is : "+ area);
        scanner.close();



    }
    }
