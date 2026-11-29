package ca.uottawa.labo10;

public final class Counter {
    private Counter() { }

    public static String message(int count) {
        if (count < 0) throw new IllegalArgumentException("Le compteur doit être positif ou nul");
        return count + (count == 1 ? " clic" : " clics");
    }
}
