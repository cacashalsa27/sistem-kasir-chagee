package model;

public final class Session {
    private static String token;
    private static String namaUser;

    private Session() { }

    public static void mulai(String tokenBaru, String nama) {
        token = tokenBaru;
        namaUser = nama;
    }

    public static void akhiri() {
        token = null;
        namaUser = null;
    }

    public static boolean aktif() { return token != null; }
    public static String getToken() { return token; }
    public static String getNamaUser() { return namaUser; }
}