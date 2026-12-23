/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package projeto;

import java.util.Scanner;
import javax.swing.JOptionPane;

/**
 *
 * @author Leonardo
 */
public class Projeto {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        //Scanner teclado = new Scanner (System.in);

        Guerreiro g = new Guerreiro ();
        Mago m = new Mago ();
        String escolha ;
        int e ;
        JOptionPane.showMessageDialog(null, "Olá seja bem vindo ao jogo de RPG de Turno");
        escolha = JOptionPane.showInputDialog("Qual o personagem que você deseja jogar \n 1- Guerreiro \n 2- Mago");
        e = Integer.parseInt(escolha) ;
        
        if (e == 1){
            JOptionPane.showMessageDialog(null, " Otimo você escolheu Guerreiro ");
            g.nome = JOptionPane.showInputDialog("  Qual nome que você deseja para o seu guerreiro : ? ");
            g.hp = 250;
          
            g.tipo = "Guerreiro";
            g.Sobre();
            g.atacar();
            
        }
        else if (e == 2){
              JOptionPane.showMessageDialog(null, " Otimo você escolheu Mago ");
              m.nome = JOptionPane.showInputDialog("  Qual nome que você deseja para o seu Mago ?  ");
              m.hp = 150 ;
              m.tipo = "Mago";
              m.Sobre();
              m.atacar();
              
            
            
        }
        
        
        
        
    }
    
}
