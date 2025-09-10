public class Computador {
    private int memoriaRAM;
    private int SSD;
    private float operacoesPorSegundo;
    private int nucleos;

    public Computador(int memoriaRAM, int SSD, float operacoesPorSegundo, int nucleos) {
        this.memoriaRAM = memoriaRAM;
        this.SSD = SSD;
        this.operacoesPorSegundo = operacoesPorSegundo;
        this.nucleos = nucleos;
    }

    public int getMemoriaRAM() {
        return memoriaRAM;
    }

    public void setMemoriaRAM(int memoriaRAM) {
        this.memoriaRAM = memoriaRAM;
    }

    public int getSSD() {
        return SSD;
    }

    public void setSSD(int SSD) {
        this.SSD = SSD;
    }

    public float getOperacoesPorSegundo() {
        return operacoesPorSegundo;
    }

    public void setOperacoesPorSegundo(float operacoesPorSegundo) {
        this.operacoesPorSegundo = operacoesPorSegundo;
    }

    public int getNucleos() {
        return nucleos;
    }

    public void setNucleos(int nucleos) {
        this.nucleos = nucleos;
    }
}   

