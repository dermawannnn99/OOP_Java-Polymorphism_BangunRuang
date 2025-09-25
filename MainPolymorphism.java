//class utama untuk menjalankan program
public class MainPolymorphism {
    public static void main(String[] args) {
        //var br bertipe BangunRuang
        //polymorphism: bisa berisi objek Balok atau Kubus
        BangunRuang br;

        //balok
        br = new Balok(5, 3, 2);  //buat objek balok dengan panjang=5, lebar=3, tinggi=2
        System.out.println("===================================");
        System.out.println("|        PERHITUNGAN BALOK        |");
        System.out.println("===================================");
        System.out.println("Panjang x Lebar x Tinggi : 5 x 3 x 2");
        System.out.println("-----------------------------------");
        System.out.println("> Volume Balok        : " + br.volume());
        System.out.println("> Luas Permukaan Balok: " + br.luasPermukaan());
        System.out.println("===================================\n");

        //kubus
        br = new Kubus(4); //objek kubus dengan sisi=4
        System.out.println("===================================");
        System.out.println("|        PERHITUNGAN KUBUS        |");
        System.out.println("===================================");
        System.out.println("Sisi : 4");
        System.out.println("-----------------------------------");
        System.out.println("> Volume Kubus        : " + br.volume());
        System.out.println("> Luas Permukaan Kubus: " + br.luasPermukaan());
        System.out.println("===================================");
    }
}
