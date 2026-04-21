package PraktikumAbstrack;

public abstract class MakhlukHidup {
    abstract void bernapas();
    abstract void bergerak();
}

class Manusia extends MakhlukHidup {
    void bernapas() {
        System.out.println("Manusia bernapas dengan paru-paru");
    }
    void bergerak() {
        System.out.println("Manusia bergerak dengan berjalan");
    }
}

class Hewan extends MakhlukHidup {
    void bernapas() {
        System.out.println("Hewan bernapas dengan paru-paru atau insang");
    }
    void bergerak() {
        System.out.println("Hewan bergerak dengan berbagai cara seperti berjalan, terbang, atau berenang");
    }
}
