package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class xl4 {

    /* JADX INFO: renamed from: a */
    public static final xl4 f19055a = new xl4();

    /* JADX INFO: renamed from: b */
    public static final rm3 f19056b = new rm3("^\\d{6}(-[^/\\s]+)?$");

    private xl4() {
    }

    /* JADX INFO: renamed from: a */
    public static String m11349a(String str) {
        str.getClass();
        byte[] bArrM10597K0 = v74.m10597K0(str);
        StringBuilder sb = new StringBuilder(bArrM10597K0.length * 3);
        for (byte b : bArrM10597K0) {
            int i = b & 255;
            f19055a.getClass();
            if ((65 > i || i >= 91) && ((97 > i || i >= 123) && !((48 <= i && i < 58) || i == 45 || i == 46 || i == 95 || i == 126))) {
                sb.append('%');
                sb.append("0123456789ABCDEF".charAt(i >> 4));
                sb.append("0123456789ABCDEF".charAt(b & 15));
            } else {
                sb.append((char) i);
            }
        }
        return sb.toString();
    }
}
