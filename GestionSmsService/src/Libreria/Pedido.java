
package Libreria;

public class Pedido {
    private String Npedido;
    private String productos;
    private String FechaLlegada;

    public Pedido(){
        Npedido="";
        productos="";
        FechaLlegada="";
    }
    
    public Pedido(String Npedido, String productos, String FechaLlegada) {
        this.Npedido = Npedido;
        this.productos = productos;
        this.FechaLlegada = FechaLlegada;
    }

    public String getNpedido() {
        return Npedido;
    }

    public void setNpedido(String Npedido) {
        this.Npedido = Npedido;
    }

    public String getProductos() {
        return productos;
    }

    public void setProductos(String productos) {
        this.productos = productos;
    }

    public String getFechaLlegada() {
        return FechaLlegada;
    }

    public void setFechaLlegada(String FechaLlegada) {
        this.FechaLlegada = FechaLlegada;
    }
    
    
    
}
