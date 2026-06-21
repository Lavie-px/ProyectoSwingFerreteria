
package Controller;


public class Operacion {
    public double CalcularVuelto(double Importe, double Total){
        double Vuelto = Importe-Total ;
        return Vuelto;  
    }
    
    public double CalcularTotal(String TipoCliente, int Precio, int Cantidad) {

        double SubTotal = Precio * Cantidad;
        double Descuento = 0;
        double Total = 0;

        switch (TipoCliente) {

            case "Cliente Vip":
                Descuento = SubTotal * 0.05;
                break;

            case "Empresa":
                Descuento = SubTotal * 0.10;
                break;

            case "Mayorista":
                Descuento = SubTotal * 0.15;
                break;

            default:
                Descuento = 0; 
                break;
        }

        Total = SubTotal - Descuento;
        return Total;
}

}
