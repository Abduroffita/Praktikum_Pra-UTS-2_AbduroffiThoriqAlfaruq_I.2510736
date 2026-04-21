package PraktikumAbstrack;

public class MakhlukHidupBeraksi {
    public static void main(String[] args) {
        MakhlukHidup manusia = new Manusia();
        MakhlukHidup hewan = new Hewan();

        manusia.bernapas();
        manusia.bergerak();

        hewan.bernapas();
        hewan.bergerak();
    }
}