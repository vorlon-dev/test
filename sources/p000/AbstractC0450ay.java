package p000;

/* JADX INFO: renamed from: ay */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0450ay implements je3 {
    /* JADX INFO: renamed from: a */
    public static String m1286a(char c) {
        char[] cArr = new char[6];
        cArr[0] = '\\';
        cArr[1] = 'u';
        cArr[2] = 0;
        cArr[3] = 0;
        cArr[4] = 0;
        cArr[5] = 0;
        for (int i = 0; i < 4; i++) {
            cArr[5 - i] = "0123456789ABCDEF".charAt(c & 15);
            c = (char) (c >> 4);
        }
        return String.copyValueOf(cArr);
    }

    /* JADX INFO: renamed from: b */
    public static AbstractC0450ay m1287b(String str) {
        int length = str.length();
        if (length == 0) {
            return C2812sx.f15735f;
        }
        int i = 0;
        if (length != 1) {
            return length != 2 ? new C2851tx(str) : new C2978wx(str.charAt(0), str.charAt(1));
        }
        return new C2936vx(str.charAt(0), i);
    }

    /* JADX INFO: renamed from: c */
    public abstract boolean mo1288c(char c);

    /* JADX INFO: renamed from: d */
    public AbstractC0450ay mo1289d() {
        return new C2851tx(this);
    }
}
