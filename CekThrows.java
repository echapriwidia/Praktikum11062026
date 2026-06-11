/*
 * Nama: Echa Priwidia
 * Kelas: TK1B
 * Desk: materi Exception Handler bagian throw dan throws
 */
package Praktikum11062026;

import java.util.Scanner;

/**
 *
 * @author Echa2
 */
public class CekThrows {
    // method exception
    public static void CekAngka(int a)throws Exception{
        //body throw
        if(a<0){
            throw new Exception("Nilai tidak boleh negatif!");
        }else if(a>100) {
            throw new Exception("Nilai tidak boleh melebihi 100");
        }
    }
    
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        System.out.println("Masukan sebuah angka = ");
        int angka =in.nextInt();
        try {
               CekAngka(angka);  
       }catch(Exception ex){
           System.out.println("Error "+ex.getMessage());
       }
        
        
    }
    
}
