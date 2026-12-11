package p000;

import java.nio.charset.Charset;

/* JADX INFO: renamed from: my */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class C2542my {

    /* JADX INFO: renamed from: a */
    public static final C2542my f10864a = new C2542my();

    /* JADX INFO: renamed from: b */
    public static final Charset f10865b;

    /* JADX INFO: renamed from: c */
    public static final Charset f10866c;

    /* JADX INFO: renamed from: d */
    public static final Charset f10867d;

    /* JADX INFO: renamed from: e */
    public static final Charset f10868e;

    /* JADX INFO: renamed from: f */
    public static volatile Charset f10869f;

    /* JADX INFO: renamed from: g */
    public static volatile Charset f10870g;

    static {
        Charset charsetForName = Charset.forName("UTF-8");
        charsetForName.getClass();
        f10865b = charsetForName;
        Charset.forName("UTF-16").getClass();
        Charset charsetForName2 = Charset.forName("UTF-16BE");
        charsetForName2.getClass();
        f10866c = charsetForName2;
        Charset charsetForName3 = Charset.forName("UTF-16LE");
        charsetForName3.getClass();
        f10867d = charsetForName3;
        Charset.forName("US-ASCII").getClass();
        Charset charsetForName4 = Charset.forName("ISO-8859-1");
        charsetForName4.getClass();
        f10868e = charsetForName4;
    }
}
