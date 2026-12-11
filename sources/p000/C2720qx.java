package p000;

/* JADX INFO: renamed from: qx */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class C2720qx {

    /* JADX INFO: renamed from: a */
    public static final char[] f14429a = new char[117];

    /* JADX INFO: renamed from: b */
    public static final byte[] f14430b = new byte[126];

    static {
        for (int i = 0; i < 32; i++) {
        }
        m9409a('b', 8);
        m9409a('t', 9);
        m9409a('n', 10);
        m9409a('f', 12);
        m9409a('r', 13);
        m9409a('/', 47);
        m9409a('\"', 34);
        m9409a('\\', 92);
        byte[] bArr = f14430b;
        for (int i2 = 0; i2 < 33; i2++) {
            bArr[i2] = 127;
        }
        bArr[9] = 3;
        bArr[10] = 3;
        bArr[13] = 3;
        bArr[32] = 3;
        bArr[44] = 4;
        bArr[58] = 5;
        bArr[123] = 6;
        bArr[125] = 7;
        bArr[91] = 8;
        bArr[93] = 9;
        bArr[34] = 1;
        bArr[92] = 2;
    }

    /* JADX INFO: renamed from: a */
    public static void m9409a(char c, int i) {
        if (c != 'u') {
            f14429a[c] = (char) i;
        }
    }
}
