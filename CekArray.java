/*
 * Nama: Echa Priwidia
 * Kelas: TK1B
 * Desk: materi Exception Handler
 */
package Praktikum11062026;

import java.util.Arrays;
import java.util.InputMismatchException;
import java.util.Scanner;
///import java.util.*;

/**
 *
 * @author Echa2
 */
public class CekArray {
    
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        int[] angka = {10,20,30,40,50};
       try {
        System.out.println("mau ditampilkan nilai array indeks keberapa = ");
        int index = input.nextInt();
        System.out.println("nilai array adalah = "+angka[index]);
        System.out.println("mau dibagi berapa? ");
        int n = input.nextInt();
        int hasil = angka[index]/n;
        System.out.println("hasil pembagian = "+hasil);
       }catch(InputMismatchException ex){
           System.out.println("pastikan input berupa bilangan bulat!");
       }catch(ArithmeticException e){
           System.out.println("angka pembagian tidak boleh 0!");
       }catch(ArrayIndexOutOfBoundsException e){
           System.out.println("index diluar range array!");
       }finally {
           System.out.println("--------Tampilkan array-------");
           System.out.println("Cara 1 = ");
           /// cara 1 :
           for(int i=0;i<angka.length;i++)
               System.out.println(" "+angka[i]);
           System.out.println();
           System.out.println("Cara 2 = ");
           System.out.println("Isi array = "+Arrays.toString(angka));
       }
    }
    
}
