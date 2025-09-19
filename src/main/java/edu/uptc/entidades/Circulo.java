package edu.uptc.entidades;

import java.util.ArrayList;

public class Circulo extends FiguraGeometrica{

    private Double diametro;

    
    public Circulo(Double area, Double perimetro, Double diametro) {
        super(area, perimetro);
        this.diametro = diametro;
    }

    public Circulo(){

    }

    @Override
    public Double calcularArea(Double radio, Double radioDos) {
        Double areaCirculo = Math.PI * radio*radioDos;
        return areaCirculo;
    }

    @Override
    public Double calcularPerimetro(ArrayList<Double> datos) {
        Double perimetroCirculo = 2*datos.get(0) * Math.PI;
        return perimetroCirculo;
    }

    public Double getDiametro() {
        return diametro;
    }

    public void setDiametro(Double diametro) {
        this.diametro = diametro;
    }
    
    
}
