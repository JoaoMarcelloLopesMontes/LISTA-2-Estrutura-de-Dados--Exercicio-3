/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Main;
import javax.swing.*;
import Metodo.Metodo;

public class Main {
    public static void main (String args[]){
    Metodo m = new Metodo();
    int Tam,i;
    do{
    Tam = Integer.parseInt(JOptionPane.showInputDialog("Digite o tamanho do seu vetor(>=1)"));
    
    }while(Tam <= 0);
    
    int vet[] = new int[Tam];
         
            for(i = 0; i < Tam; i++){
                do{
                vet[i] = Integer.parseInt(JOptionPane.showInputDialog("Digite um valor para o seu vetor: [" + i + "]"));
                }while(vet[i] <= 0);
            
            }
            
            
            int res = m.Contagem(vet,Tam -1,0);
            System.out.println(res);
        }
    }



