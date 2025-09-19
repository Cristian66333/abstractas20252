package edu.uptc.entidades;

import java.util.ArrayList;

public abstract class FiguraGeometrica {
    private Double area;
    private Double perimetro;
    public FiguraGeometrica(Double area, Double perimetro) {
        this.area = area;
        this.perimetro = perimetro;
    }
    public FiguraGeometrica() {
    }

    public abstract Double calcularArea(Double datoUno, Double datoDos);

    public abstract Double calcularPerimetro(ArrayList<Double> datos);
    
    public Double getArea() {
        return area;
    }
    public void setArea(Double area) {
        this.area = area;
    }
    public Double getPerimetro() {
        return perimetro;
    }
    public void setPerimetro(Double perimetro) {
        this.perimetro = perimetro;
    }

    
}
