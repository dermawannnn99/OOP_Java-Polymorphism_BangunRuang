public class Kubus extends BangunRuang {
    double sisi;

    //bikin konstrtukktor kubus
    public Kubus(double sisi) {
        this.sisi = sisi;
    }

    //override volume
    @Override
    public double volume() {
        return sisi * sisi * sisi;
    }

    //override luas permukaan
    @Override
    public double luasPermukaan() {
        return 6 * (sisi * sisi);
    }
}
