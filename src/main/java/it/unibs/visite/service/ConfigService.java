package it.unibs.visite.service;
import it.unibs.visite.core.Preconditions;
import it.unibs.visite.model.DataStore;
import it.unibs.visite.model.ParametriSistema;
import it.unibs.visite.persistence.FilePersistence;

public class ConfigService {
    private final FilePersistence fp;
    private DataStore ds;

    public ConfigService(FilePersistence fp) {
        this.fp = fp; fp.ensureDirs();
        this.ds = fp.loadDataOrNew();
    }

    public DataStore getSnapshot() { return ds; }

    public void setAmbitoUnaTantum(String ambito) {
        Preconditions.notBlank(ambito, "Ambito non può essere vuoto");
        ParametriSistema p = ds.getParametri();
        p.setAmbitoTerritorialeUnaTantum(ambito);
        save();
    }

    public void setMaxPersone(int max) {
        ds.getParametri().setMaxPersonePerIscrizione(max);
        save();
    }

    public boolean isInitialized() { return ds.getParametri().isInitialized(); }

    public void markInitialized() { ds.getParametri().markInitialized(); save(); }

    public void save() { fp.saveData(ds); }

    // + eventuali metodi di sola lettura
}
