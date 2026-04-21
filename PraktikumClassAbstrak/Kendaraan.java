package PraktikumClassAbstrak;

public abstract class Kendaraan {
    abstract void bergerak();
}

class Mobil extends Kendaraan {
    void bergerak() {
        System.out.println("Mobil bergerak dengan roda dan terisi bensin.");
    }
}

class Sepeda extends Kendaraan {
    void bergerak() {
        System.out.println("Sepeda bergerak dengan roda dan pedal,digerakkan oleh tenaga manusia, tanpa etanol.");
    }
}
