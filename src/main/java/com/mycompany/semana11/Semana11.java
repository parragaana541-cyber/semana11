/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.semana11;

/**
 *
 * @author Usuario
 */
public class Semana11 {

    public static void main(String[] args) {
        int [][] m = {{8,6,10}, {12,15,8},{11,8,8}};
        int x= 8,c = 0;
        StringBuilder sb= new StringBuilder("posiciones: ");
        for (int i = 0; i< m.length; i++){
            for (int j = 0; j< m.length; j++){
                if (m[i][j] == x) {
                    c++;
           //ab.apped("[).apped(i).apped(",").apped("]")
           System.out.println("Valor"+ x + " aparece" + c +"veces." );
                }
            }
            
        }
                
                
                
                
                
                
       
    }
}
