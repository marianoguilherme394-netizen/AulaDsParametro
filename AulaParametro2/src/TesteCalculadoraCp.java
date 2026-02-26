/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Admin
 */
public class TesteCalculadoraCp {
    public static void main (String [] args){
        
        CalculadoraCp calc1 = new CalculadoraCp();
        
        System.out.println("Soma: " + calc1.soma(2, 5));
        System.out.println("Subtracao: " + calc1.subtracao(3, 2));
        System.out.println("Divisao: " + calc1.divisao(10, 5));
        System.out.println("Multiplicacao: " + calc1.multiplicacao(20, 5));
    }
    
}
