package RelacionEjercicios;

public class Racional {
    
// Un número racional es num / den, con den != 0.\


private int num;
private int den;

    public Racional() {
        this.num = 0;
        this.den = 1;
    }
 
    
    public Racional(int num, int den) {
        asignaNum(num);
        asignaDen(den);
        simplificar();
    }
 
    
    public Racional(Racional otro) {
        this.num = otro.num;
        this.den = otro.den;
    }
 

    public void asignaNum(int x) {
        this.num = x;
    }
 
    public void asignaDen(int y) {
        if (y == 0) {
            throw new IllegalArgumentException("El den no puede ser 0");
        }
        this.den = y;
    }

public int getden() {
    return den;
}

public int getnum() {
    return num;
}

    // Racional
    public void imprimirRacional() {
        System.out.println(num + "/" + den);
    }

// Suma: a/b + c/d = (a*d + c*b) / (b*d)
 public Racional sumar(Racional r) {
        int num = this.num * r.den + r.num * this.den;
        int den = this.den * r.den;
        return new Racional(num, den);
    }

// Resta: a/b - c/d = (a*d - c*b) / (b*d)
 public Racional restar(Racional r) {
        int num = this.num * r.den - r.num * this.den;
        int den = this.den * r.den;
        return new Racional(num, den);
    }

// Producto: a/b * c/d = (a*c) / (b*d)
    public Racional multiplicar(Racional r) {
        return new Racional(this.num * r.num, this.den * r.den);
    }
 
    // División: (a/b) / (c/d) = (a*d) / (b*c)  -> multiplicar por el inverso.
    
    public Racional dividir(Racional r) {
        if (r.num == 0) {
            throw new ArithmeticException("No se puede dividir entre un racional que vale 0");
        }
 return new Racional(this.num * r.den, this.den * r.num);
    }


 // esIgual: a/b == c/d  <=>  a*d == c*b 
    public boolean esIgual(Racional b) {
        return this.num * b.den == b.num * this.den;
    }
 
    private void simplificar() {
        int mcd = mcd(Math.abs(num), Math.abs(den));
        if (mcd > 1) {
            num /= mcd;
            den /= mcd;
        }
        if (den < 0) {
            num = -num;
            den = -den;
        }
    }
 
    // Algoritmo de Euclides: mcd(a, b) = mcd(b, a % b) hasta que b sea 0
    private static int mcd(int a, int b) {
        while (b != 0) {
            int resto = a % b;
            a = b;
            b = resto;
        }
        return a == 0 ? 1 : a;
    }







//suma dos racionales

// public void sumar(Racional r){
// int den=mcm(this.den, r.getden());
// int num=((den/this.den)*this.num)+((den/r.getden())*r.getnum());
// System.out.println("El resultado de la suma es "+num+ "/" +den);

// }

// public int mcm(int num1, int num2){
// return num1*num2;
// }


}