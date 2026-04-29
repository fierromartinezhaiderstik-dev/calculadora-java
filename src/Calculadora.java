/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
import javax.swing.*;
import java.awt.event.*;
/**
 *
 * @author Equipo
 */
public class Calculadora extends JFrame  {
    private JTextField num1;
    private JTextField num2;
    private JTextField resultado;
    private final JButton botonSumar;
    private final JButton botonMulti;
    private final JButton botonresta;
    private final JButton botondivi;
  public Calculadora(){
      setTitle("Calculaodora basica");
      setSize(500 , 500);
      setLayout(null);
  
num1 = new JTextField();
num1.setBounds(150, 20, 200,25);
add(num1);

num2 = new JTextField();
num2.setBounds(150,80,200,25);
add(num2);

botonSumar = new JButton("+");
botonSumar.setBounds(200,120,100,30);                                         
add(botonSumar);

botonresta = new JButton("-");
botonresta.setBounds(200,155,100,30);
add(botonresta);

botonMulti = new JButton("x");
botonMulti.setBounds(200,200,100,30);
add(botonMulti);

botondivi = new JButton("/");
botondivi.setBounds(200,230,100,30);
add(botondivi);

resultado = new JTextField("resultado");
resultado.setBounds(150,270,200,25);
resultado.setEditable(false);
add(resultado);

botonSumar.addActionListener((ActionEvent e) -> {
try{
double n1 =
        Double.parseDouble(num1.getText());
double n2 =
       Double.parseDouble(num2.getText()); 
double res = n1 + n2;
resultado.setText(String.valueOf(res));
}catch(Exception ex){
    resultado.setText("error");
}

      });
botonMulti.addActionListener((ActionEvent e) -> {
try{
double n1 =
        Double.parseDouble(num1.getText());
double n2 =
       Double.parseDouble(num2.getText()); 
double res = n1 * n2;
resultado.setText(String.valueOf(res));
}catch(Exception ex){
    resultado.setText("error");
}

      });
botonresta.addActionListener((ActionEvent e) -> {
try{
double n1 =
        Double.parseDouble(num1.getText());
double n2 =
       Double.parseDouble(num2.getText()); 
double res = n1 - n2;
resultado.setText(String.valueOf(res));
}catch(Exception ex){
    resultado.setText("error");
}

      });
botondivi.addActionListener((ActionEvent e) -> {
try{
double n1 =
        Double.parseDouble(num1.getText());
double n2 =
       Double.parseDouble(num2.getText()); 
double res = n1 / n2;
resultado.setText(String.valueOf(res));
}catch(Exception ex){
    resultado.setText("error");
}

      });


  }
  
  
  
  public static void main (String[]args){
      Calculadora ventana = new Calculadora();
      ventana.setVisible(true);
  }
}
