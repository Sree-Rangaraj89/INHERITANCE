public class Animal {
    void eat() {
        System.out.println("eating...Animal class...eat method");
    }
}
public class Lion extends Animal {
    void roar() {
        System.out.println("Roar...Lion class...roar method");
    }
}

public class BabyLion extends Lion {
    void weep() {
        System.out.println("weeping...Babylion class...weep method");
    }
}

public class Main2 {
    public static void main(String[] args) {
        BabyLion obj = new BabyLion();
        obj.weep();
        obj.roar();
        obj.eat();
    }
}