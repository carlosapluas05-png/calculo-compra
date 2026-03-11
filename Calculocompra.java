
package com.mycompany.calculocompra;

public class Calculocompra {
public static double CalcularTotal(double precio, int cantidad){
 double total=precio*cantidad;   
  return total;
}
    public static void main(String[] args) {
 
      double PrecioProducto=10;  
        int CantidadProductos=3;
          
          double ResultadoTotal = CalcularTotal(PrecioProducto, CantidadProductos);
        
        System.out.println("El total de la compra es:" + ResultadoTotal);
        
    }
}
    

