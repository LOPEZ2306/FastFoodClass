public class ObjFastfood {

    private String tipoComida;
    private String tamano;
    private String descripcion;
    private double precio;
    private boolean servicio;
    private boolean activo;

    //Constructor vacio
    public ObjFastfood() {
    }

    //Constructor
    public ObjFastfood(String tipoComida, String tamano, String descripcion, double precio) {
        this.tipoComida = tipoComida;
        this.tamano = tamano;
        this.descripcion = descripcion;
        this.precio = precio;
        this.servicio = false;
        this.activo = true;
    }

    //Getters and setters
    public String getTipoComida() {
        return tipoComida;
    }

    public void setTipoComida(String tipoComida) {
        this.tipoComida = tipoComida;
    }

    public String getTamano() {
        return tamano;
    }

    public void setTamano(String tamano) {
        this.tamano = tamano;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public boolean isServicio() {
        return servicio;
    }

    public void setServicio(boolean servicio) {
        this.servicio = servicio;
    }

    public boolean isActivo() {
        return activo;
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
    }

}
