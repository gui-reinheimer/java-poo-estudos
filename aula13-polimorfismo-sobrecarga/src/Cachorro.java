public class Cachorro extends Animal {
    public void emitirSom() {
        System.out.println("Au! Au! Au!");
    }

    public void reagir(String frase){
        if(frase.equals("Toma comida") || frase.equals("Olá")) {
            System.out.println("Abanar e latir");
        } else {
            System.out.println("Rosnar");
        }
    }

    public void reagir(int hora, int minuto){
        if (hora < 12) {
            System.out.println("Abanar");
        } else if (hora >= 18) {
            System.out.println("Ignorar");
        } else {
           this.emitirSom();
        }
    }

    public void reagir(boolean dono){
        if (dono) {
            System.out.println("Abanar");
        } else {
           this.emitirSom();
        }
    }


    public void reagir(int idade, double peso){
        if(idade < 5) {
            if(peso < 10) {
                System.out.println("Abanar");
            } else {
                System.out.println("latir");
            }
        } else {
            if (peso < 10) {
                System.out.println("Rosnar e latir");
            } else  {
                System.out.println("Ignorar");
            }
        }
    }
}
