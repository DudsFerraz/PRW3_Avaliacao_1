package Util;

import java.util.Scanner;

public class InputUtil {
    public static String readString(Scanner sc) {
        return sc.nextLine();
    }
    public static Integer readInt(Scanner sc, String str) {
        Integer n = null;
        while(n==null)
            try{
                System.out.print(str);
                n = Integer.parseInt(sc.nextLine());
            }catch(NumberFormatException e){
                System.out.println("Voce deve digitar um numero inteiro!\n");
            }

        return n;
    }

    public static Double readDouble(Scanner sc, String str) {
        Double n = null;
        while(n==null)
            try{
                System.out.print(str);
                n = Double.parseDouble(sc.nextLine());
            }catch (NumberFormatException e){
                System.out.println("Voce deve digitar um numero!\n");
            }

        return n;
    }

}
