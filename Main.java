public class Main {
    public static void main(String[] args) {
        Carro carro1 = new Carro();
        carro1.marca = "Toyota";
        carro1.modelo = "Corolla";
        carro1.numPuertas = 4;

        Moto moto1 = new Moto();
        moto1.marca = "Yamaha";
        moto1.modelo = "R15";
        moto1.cilindraje = 150;

        System.out.println("=== Informacion del carro ===");
        carro1.mostrarInfo();

        System.out.println("\n=== Informacion de la moto ===");
        moto1.mostrarInfo();
    }
}
