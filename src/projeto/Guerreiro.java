/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package projeto;

import java.util.Random;
import javax.swing.JOptionPane;

/**
 *
 * @author wagner
 */
public class Guerreiro extends Personagem {
    String nome_inimigo = "Malakor";
    int  hp_inimigo = 300;
    int danoInimigo = 50 ;
  
    String escolha ;
    int player ;
     int conta ;
     int conta2 ;
    @Override
    public void Sobre() {
        JOptionPane.showMessageDialog( null ," Nome "+ nome );
        JOptionPane.showMessageDialog( null  , " HP : " + hp );
        JOptionPane.showMessageDialog( null ,  " Ataque : 50 " );
        JOptionPane.showMessageDialog( null ,  " Tipo : " + tipo );

        

    }
    @Override
    public void atacar() {
                JOptionPane.showMessageDialog( null  , nome +  " VS " + nome_inimigo );
                
                while (true){
                      Random random = new Random ();
                      int escolhaDoInimigo = random.nextInt(3);
                    if (escolhaDoInimigo == 1) {
                        JOptionPane.showMessageDialog( null , nome_inimigo + " teve atitude de não atacar você, mas uma tentativa de se curar." );
                         conta = hp_inimigo += 20 ; 
                        JOptionPane.showMessageDialog( null , nome_inimigo + " tem hp : " + conta );

                        
                        
                          JOptionPane.showMessageDialog( null  , "SUA VEZ  !!!" );
                                    String escolha = JOptionPane.showInputDialog(null, " Qual será sua escolha ? \n 1- Atacar \n 2- Curar ");
                                    player = Integer.parseInt(escolha);
                                    if (player == 1){
                                         ataqueBase = hp_inimigo -= 50 ;
                                       JOptionPane.showMessageDialog( null , " Você atacou o seu inimigo ele tem agora HP : " + ataqueBase );   
                                    }else if (player == 2){
                                        int cura = hp += 50 ;
                                      JOptionPane.showMessageDialog( null , "Você curou seu HP " + cura );   
                                    } /*if (hp_inimigo <= 0){
                                         JOptionPane.showMessageDialog(null, nome_inimigo + " foi derrotado "  + " Parabéns pela vitoria" );
                                         System.exit(0);
                                    }if (hp <= 0){
                                         System.exit(0);
                                         JOptionPane.showMessageDialog(null, " GAME OVER " + nome_inimigo + "  VENCEU ");
                                    } */
                    }else if (escolhaDoInimigo == 2){
                           conta2 = hp -= 50 ;
                            JOptionPane.showMessageDialog( null , nome_inimigo + " te atacou " + " sua vida agora esta : " + conta2 );
                             JOptionPane.showMessageDialog( null  , "SUA VEZ  !!!" );
                                    String escolha = JOptionPane.showInputDialog(null, " Qual será sua escolha ? \n 1- Atacar \n 2- Curar ");
                                    player = Integer.parseInt(escolha);
                                    if (player == 1){
                                         ataqueBase = hp_inimigo -= 50 ;
                                       JOptionPane.showMessageDialog( null , " Você atacou o seu inimigo ele tem agora HP : " + ataqueBase );   
                                    }else if (player == 2){
                                        int cura = hp += 50 ;
                                      JOptionPane.showMessageDialog( null , "Você curou seu HP " + cura );
                                        
                                        
                                    }        
                    }
                    if (hp_inimigo <= 0){
                                         JOptionPane.showMessageDialog(null, nome_inimigo + " foi derrotado "  + " Parabéns pela vitoria" );
                                         System.exit(0);
                    }if (hp <= 0){
                        JOptionPane.showMessageDialog(null, " GAME OVER " + nome_inimigo + "  VENCEU ");
                        System.exit(0);
                    }
                
                }


        

    }
    
}
