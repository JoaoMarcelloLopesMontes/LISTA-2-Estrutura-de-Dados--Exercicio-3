

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Metodo;

public class Metodo {
    public Metodo(){
    super();
    
    }
    
    public int Contagem(int[] vetor,int tamanho,int Pares){
    if(vetor[tamanho] % 2 == 0) Pares++;
    if(tamanho == 0)return Pares;
    return Contagem(vetor,tamanho - 1,Pares);
    
    
    }
}