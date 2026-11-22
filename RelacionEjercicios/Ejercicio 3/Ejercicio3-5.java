import java.util.ArrayList;

// Clase que representa el atributo compuesto domicilio.
class Domicilio {
    private String calle;
    private int numero;
    private String ciudad;

    public Domicilio() { this("", 0, ""); }

    public Domicilio(String calle, int numero, String ciudad) {
        this.calle = calle;
        this.numero = numero;
        this.ciudad = ciudad;
    }

    public Domicilio(Domicilio otro) {
        this(otro.calle, otro.numero, otro.ciudad);
    }

    public String getCalle() { return calle; }
    public void setCalle(String calle) { this.calle = calle; }
    public int getNumero() { return numero; }
    public void setNumero(int numero) { this.numero = numero; }
    public String getCiudad() { return ciudad; }
    public void setCiudad(String ciudad) { this.ciudad = ciudad; }

    public void imprimir() {
        System.out.println("Domicilio [calle=" + calle + ", numero=" + numero
                + ", ciudad=" + ciudad + "]");
    }
}

//  ENTIDAD Empleado (clave: legajo).
//  Dos atributos especiales del diagrama:
//   - telefonos es MULTIVALUADO (doble elipse) -> una lista de Strings.
//   - domicilio es COMPUESTO (calle, numero, ciudad) -> un objeto Domicilio.

class Empleado {
    private int legajo;
    private String dni;
    private String nombre;
    private ArrayList<String> telefonos;
    private Domicilio domicilio;

    public Empleado() { this(0, "", "", new ArrayList<>(), new Domicilio()); }

    public Empleado(int legajo, String dni, String nombre,
                    ArrayList<String> telefonos, Domicilio domicilio) {
        this.legajo = legajo; this.dni = dni; this.nombre = nombre;
        this.telefonos = telefonos; this.domicilio = domicilio;
    }

    // Copia profunda: lista nueva y Domicilio nuevo (si no, ambos empleados compartirían datos)
    public Empleado(Empleado o) {
        this(o.legajo, o.dni, o.nombre, new ArrayList<>(o.telefonos), new Domicilio(o.domicilio));
    }

    public int getLegajo() { return legajo; }
    public void setLegajo(int legajo) { this.legajo = legajo; }
    public String getDni() { return dni; }
    public void setDni(String dni) { this.dni = dni; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public ArrayList<String> getTelefonos() { return telefonos; }
    public void setTelefonos(ArrayList<String> telefonos) { this.telefonos = telefonos; }
    public Domicilio getDomicilio() { return domicilio; }
    public void setDomicilio(Domicilio domicilio) { this.domicilio = domicilio; }

    // Método extra para el atributo multivaluado
    public void agregarTelefono(String telefono) { telefonos.add(telefono); }

    public void imprimir() {
        System.out.println("Empleado [legajo=" + legajo + ", DNI=" + dni + ", nombre=" + nombre
                + ", telefonos=" + telefonos + "]");
        domicilio.imprimir();
    }
}