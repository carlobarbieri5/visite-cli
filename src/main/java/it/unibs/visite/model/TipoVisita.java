package it.unibs.visite.model;
import java.io.Serializable;
import java.util.*;

public class TipoVisita implements Serializable {
    private final String id;
    private final String luogoId;
    private String titolo;
    private String descrizione;
    // vincolo: almeno 1 volontario
    private final Set<String> volontariNicknames = new HashSet<>();

    public TipoVisita(String luogoId, String titolo, String descrizione) {
        this.id = UUID.randomUUID().toString();
        this.luogoId = Objects.requireNonNull(luogoId);
        this.titolo = Objects.requireNonNull(titolo);
        this.descrizione = descrizione == null ? "" : descrizione;
    }
    public String getId() { return id; }
    public String getLuogoId() { return luogoId; }
    public String getTitolo() { return titolo; }
    public String getDescrizione() { return descrizione; }
    public Set<String> getVolontariNicknames() { return Collections.unmodifiableSet(volontariNicknames); }

    public void addVolontario(String nickname) {
        volontariNicknames.add(Objects.requireNonNull(nickname));
    }
    public void ensureInvariants() {
        if (volontariNicknames.isEmpty())
            throw new IllegalStateException("Ogni TipoVisita deve avere almeno un volontario");
    }
}
