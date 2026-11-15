package java_mandiri.belajar_4;

abstract class AlatMusic {
    void berusara() {
        System.out.println("Alat music ini bersuara");
    }
}

class Gitar extends AlatMusic {
    @Override
    void berusara() {
        System.out.println("jreng jereng");
    }
}

class piano extends AlatMusic {
    @Override
    void berusara() {
        System.out.println("teng ting tungg");
    }
}

class drum extends AlatMusic {
    @Override
    void berusara() {
        System.out.println("dung dung dung");
    }
}

class terompet extends AlatMusic {
    @Override
    void berusara() {
        System.out.println("tuuut tuuut");
    }
}

class sexophone extends AlatMusic {
    @Override
    void berusara() {
        System.out.println("sreeeet pumm punn steeet");
    }
}

public class Main {
    public static void main(String[] args) {
        
        AlatMusic[] alatMusik = {
            new Gitar(),
            new piano(),
            new drum(),
            new terompet(),
            new sexophone()
        };

        for (AlatMusic alat : alatMusik) {
            alat.berusara();
        }
    }
}
