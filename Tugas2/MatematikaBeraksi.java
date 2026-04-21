public class MatematikaBeraksi {
    public static void main(String[] args) {
        // Membuat objek dari class Matematika
        Matematika matematika = new Matematika();

        // Memanggil method dan menampilkan hasilnya
        System.out.println("Pertambahan: " + matematika.pertambahan(20, 20));
        System.out.println("Pengurangan: " + matematika.pengurangan(10, 5));
        System.out.println("Perkalian  : " + matematika.perkalian(10, 20));
        System.out.println("Pembagian  : " + matematika.pembagian(21, 2));
    }
}