package edu.uptc.entidades;

import java.util.ArrayList;

public class Triangulo extends FiguraGeometrica{
    private Double ladoUno;
    private Double ladoDos;
    
    public Triangulo(Double area, Double perimetro, Double ladoUno, Double ladoDos) {
        super(area, perimetro);
        this.ladoUno = ladoUno;
        this.ladoDos = ladoDos;
    }

    public Triangulo(){

    }

    @Override
    public Double calcularArea(Double ladoUno, Double ladoDos){
        Double areaTriangulo = ladoDos * Math.sqrt(Math.pow(ladoUno, 2)-Math.pow(ladoDos/2, 2)) / 2;
        return areaTriangulo;
    }

    @Override
    public Double calcularPerimetro(ArrayList<Double> datos){
        Double suma = 0.0;
        for (Double double1 : datos) {
            suma += double1; 
        }
        return suma;
    }

    public Double getLadoUno() {
        return ladoUno;
    }

    public void setLadoUno(Double ladoUno) {
        this.ladoUno = ladoUno;
    }

    public Double getLadoDos() {
        return ladoDos;
    }

    public void setLadoDos(Double ladoDos) {
        this.ladoDos = ladoDos;
    }

    
    
}
