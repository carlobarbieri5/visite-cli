package it.unibs.visite.security;
import it.unibs.visite.persistence.FilePersistence;

public class AuthService {
    private final FilePersistence fp;
    private CredentialsStore creds;

    public AuthService(FilePersistence fp) {
        this.fp = fp;
        Object saved = fp.loadCredentialsOrNull();
        if (saved == null) {
            this.creds = new CredentialsStore();
            // utente configuratore iniziale (default)
            creds.putNewUser("admin", "admin".toCharArray(), true);
            fp.saveCredentials(creds);
        } else {
            this.creds = (CredentialsStore) saved;
        }
    }

    public boolean login(String username, char[] password) {
        return creds.verify(username, password);
    }

    public boolean mustChangePassword(String username) {
        CredentialsStore.Entry e = creds.getUsers().get(username);
        return e != null && e.mustChangePassword;
    }

    public void changePassword(String username, char[] newPassword) {
        creds.changePassword(username, newPassword);
        fp.saveCredentials(creds);
    }

    public void createConfigurator(String username, char[] password) {
        creds.putNewUser(username, password, false);
        fp.saveCredentials(creds);
    }
}
