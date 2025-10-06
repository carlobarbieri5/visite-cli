package it.unibs.visite.core;
import java.util.Objects;

public final class Preconditions {
    private Preconditions() {}
    public static void check(boolean cond, String msg) {
        if (!cond) throw new DomainException(msg);
    }
    public static <T> T notNull(T ref, String msg) {
        if (ref == null) throw new DomainException(msg);
        return ref;
    }
    public static String notBlank(String s, String msg) {
        if (s == null || s.isBlank()) throw new DomainException(msg);
        return s;
    }
}
