public class Main {
    public static void main(String[] args) {
        Figura f1 = new Circulo(5);
        Figura f2 = new Triangulo(4, 6);
        Figura f3 = new Cuadrado(3);

        f1.mostrarNombre();
        System.out.println("Área: " + f1.calcularArea());

        f2.mostrarNombre();
        System.out.println("Área: " + f2.calcularArea());

        f3.mostrarNombre();
        System.out.println("Área: " + f3.calcularArea());
    }
}
