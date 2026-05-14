public class Repulo {
    private String tipus;
    private double hossz;
    private int suly;
    private int ferohelyek;
    private int uzemanyag;

    public Repulo(String line) {
        String[] tomb = line.split(";");
        tipus = tomb[0];
        hossz = Double.parseDouble(tomb[1]);
        suly = Integer.parseInt(tomb[2]);
        ferohelyek = Integer.parseInt(tomb[3]);
        uzemanyag = Integer.parseInt(tomb[4]);
    }

    public String getTipus() {
        return tipus;
    }

    public double getHossz() {
        return hossz;
    }

    public int getSuly() {
        return suly;
    }

    public int getFerohelyek() {
        return ferohelyek;
    }

    public int getUzemanyag() {
        return uzemanyag;
    }

    @Override
    public String toString() {
        return String.format("%s / %d hely",tipus,ferohelyek);
    }
}