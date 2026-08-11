package library.utils;

import java.util.InputMismatchException;
import java.util.Scanner;

public class UtilScanner {

    public  static Scanner scannerNum=new Scanner(System.in);
    public  static Scanner scannerStr=new Scanner(System.in);

    public static String  getStr(String text){
        System.out.print(text+": ");
        return scannerStr.nextLine();
    }
    public static int  getNum(String text){
        System.out.print(text+": ");
        return scannerNum.nextInt();
    }
    public static double getDouble(String text){
        System.out.print(text+": ");
        return scannerNum.nextDouble();
    }
}
