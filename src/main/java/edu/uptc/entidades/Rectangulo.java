package edu.uptc.entidades;

import java.util.ArrayList;

public class Rectangulo extends FiguraGeometrica {

    private Double base;
    private Double altura;

    
    public Rectangulo(Double area, Double perimetro, Double base, Double altura) {
        super(area, perimetro);
        this.base = base;
        this.altura = altura;
    }

    public Rectangulo(){

    }

    

    public Rectangulo(Double base, Double altura) {
        this.base = base;
        this.altura = altura;
    }

    @Override
    public Double calcularArea(Double base, Double altura) {
        Double areaRectangulo = base * altura;
        return areaRectangulo; 
    }

    @Override
    public Double calcularPerimetro(ArrayList<Double> datos) {
        Double perimetroRectangulo = 0.0;
        for (Double lado : datos) {
            perimetroRectangulo += lado;
        }
        return perimetroRectangulo;
    }

    public Double getBase() {
        return base;
    }

    public void setBase(Double base) {
        this.base = base;
    }

    public Double getAltura() {
        return altura;
    }

    public void setAltura(Double altura) {
        this.altura = altura;
    }

    
    
}
