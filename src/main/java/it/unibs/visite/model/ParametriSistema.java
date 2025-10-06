package it.unibs.visite.model;
import java.io.Serializable;

public class ParametriSistema implements Serializable {
    private String ambitoTerritoriale;   // impostabile una sola volta
    private int maxPersonePerIscrizione; // modificabile
    private boolean initialized;         // true dopo wizard una tantum

    public String getAmbitoTerritoriale() { return ambitoTerritoriale; }
    public int getMaxPersonePerIscrizione() { return maxPersonePerIscrizione; }
    public boolean isInitialized() { return initialized; }

    public void setAmbitoTerritorialeUnaTantum(String ambito) {
        if (this.ambitoTerritoriale != null) throw new IllegalStateException("Ambito già impostato");
        this.ambitoTerritoriale = ambito;
    }
    public void setMaxPersonePerIscrizione(int max) {
        if (max <= 0) throw new IllegalArgumentException("Max deve essere > 0");
        this.maxPersonePerIscrizione = max;
    }
    public void markInitialized() { this.initialized = true; }
}
