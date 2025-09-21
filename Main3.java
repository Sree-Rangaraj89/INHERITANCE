public class Mammals {
    void mam(){
        System.out.println("Inside Mammals Class");
    }
}

public class Lion extends Mammals { 
    void roar() {
        System.out.println("Inside Lion class ");
    }
}

public class Human extends Mammals {
    void hum() {
        System.out.println("Inside Human");
    }
}

public class Main3 {
    public static void main(String[] args) {
        Lion obj = new Lion();
        obj.roar();
        obj.mam();
    }
}

