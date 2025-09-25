public class Balok extends BangunRuang {
    double p, l, t; //panjang, lebar, tinggi

    //konstruktor balok
    public Balok(double p, double l, double t) {
        this.p = p;
        this.l = l;
        this.t = t;
    }

    //override dari volume bangun ruang
    @Override
    public double volume() {
        return p * l * t;
    }

    //override dari luas permukaan
    @Override
    public double luasPermukaan() {
        return 2 * ((p * l) + (p * t) + (l * t));
    }
}

