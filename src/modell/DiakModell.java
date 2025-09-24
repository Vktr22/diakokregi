package modell;

public class DiakModell {
    private int ID;
    private String targy;
    private int jegy;
    private boolean bukas;

    public DiakModell(int ID, String targy, int jegy, boolean bukas) {
        this.ID = ID;
        this.targy = targy;
        this.jegy = jegy;
        this.bukas = bukas;
    }

    public DiakModell(String sor) {
        String[] adatok = sor.split(";");
        ID = Integer.parseInt(adatok[0]);
        targy = adatok[1];
        jegy = Integer.parseInt(adatok[2]);
        bukas = Boolean.parseBoolean(adatok[3]);
    }

    public int getID() {
        return ID;
    }

    public String getTargy() {
        return targy;
    }

    public int getJegy() {
        return jegy;
    }

    public boolean isBukas() {
        return bukas;
    }

    @Override
    public String toString() {
        return "DiakModell{" + "ID=" + ID + ", targy=" + targy + ", jegy=" + jegy + ", bukas=" + bukas + '}';
    }
    
    
}
