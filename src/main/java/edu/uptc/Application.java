package edu.uptc;

import java.util.ArrayList;
import java.util.Arrays;

import javax.swing.JOptionPane;

import edu.uptc.entidades.Circulo;
import edu.uptc.entidades.Rectangulo;
import edu.uptc.entidades.Triangulo;

public class Application {

    public static void main(String[] args) {
        Triangulo triangulo = new Triangulo();
        triangulo.setLadoUno(13.0);
        triangulo.setLadoDos(10.0);

        ArrayList<Double> datos = new ArrayList<>();
        datos.add(10.0);
        datos.add(13.0);
        datos.add(13.0);
        JOptionPane.showMessageDialog(null, triangulo.calcularArea(triangulo.getLadoUno(), triangulo.getLadoDos()));
        JOptionPane.showMessageDialog(null, triangulo.calcularPerimetro(datos));

        Rectangulo rectangulo = new Rectangulo();
        rectangulo.setBase(20.0);
        rectangulo.setAltura(10.0);

        datos.clear();
        datos.add(20.0);
        datos.add(20.0);
        datos.add(10.0);
        datos.add(10.0);
        JOptionPane.showMessageDialog(null, rectangulo.calcularArea(rectangulo.getBase(), rectangulo.getAltura()));
        JOptionPane.showMessageDialog(null, rectangulo.calcularPerimetro(datos));

        Circulo circulo = new Circulo();

        circulo.setDiametro(4.4);
        datos.clear();
        datos.add(circulo.getDiametro()/2);
        JOptionPane.showMessageDialog(null, circulo.calcularArea(circulo.getDiametro() / 2, circulo.getDiametro() / 2));
        JOptionPane.showMessageDialog(null, circulo.calcularPerimetro(datos));

    }
}
