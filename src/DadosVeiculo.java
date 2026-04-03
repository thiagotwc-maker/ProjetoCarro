
import java.util.Scanner;

public class DadosVeiculo {

    public static void main(String[] args) {
        
        Scanner s = new Scanner(System.in);

        Carro carro1 = new Carro("Ford Mustang", 1980);
        carro1.getModelo();
        carro1.imprimir();
        
        System.out.println("-----------------------------------------------");
        
        Carro carro2 = new Carro("Ford Mustang",1980);
        carro2.setModelo("Nissan Skyline R34 GT-R");
        carro2.setAno(1999);
        carro2.imprimir();
        
        System.out.println("");
        System.out.println("");
        
        Carro carro3 = new Carro("Pontiac Fiero", 1988);
        carro3.getModelo();
        carro3.imprimir();
        
        System.out.println("-----------------------------------------------");
        
        Carro carro4 = new Carro("Pontiac Fiero", 1988);
        carro4.setModelo("Lamborguihni Gallardo");
        carro4.setAno(2003);
        carro4.imprimir();
        
        System.out.println("");
        System.out.println("");
        
        Carro carro5 = new Carro("Mercedes Benz SLS AMG", 2009);
        carro5.getModelo();
        carro5.imprimir();
        
        System.out.println("-----------------------------------------------");
        
        Carro carro6 = new Carro("Mercedes Benz SLS AMG", 2009);
        carro6.setModelo("Ferrari Maranello");
        carro6.setAno(2002);
        carro6.imprimir();
        
        System.out.println("");
        System.out.println("");
        
        Carro carro7 = new Carro("BMW I8", 2020);
        carro7.getModelo();
        carro7.imprimir();
        
        System.out.println("-----------------------------------------------");
        
        Carro carro8 = new Carro("BMW I8", 2020);
        carro8.setModelo("Dogde Charger/Dojão Americano");
        carro8.setAno(1970);
        carro8.imprimir();
        
        System.out.println("");
        System.out.println("");
        System.out.println("");
    }
}

