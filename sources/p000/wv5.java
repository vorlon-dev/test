package p000;

import java.security.InvalidAlgorithmParameterException;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class wv5 {

    /* JADX INFO: renamed from: a */
    public static final v46 f18568a = new v46(qv5.class, bl5.class, new ep5(21));

    /* JADX INFO: renamed from: b */
    public static final w26 f18569b;

    /* JADX INFO: renamed from: c */
    public static final oo5 f18570c;

    /* JADX INFO: renamed from: d */
    public static final no5 f18571d;

    static {
        s96.m9781y();
        f18569b = new w26(2, bl5.class, "type.googleapis.com/google.crypto.tink.AesSivKey");
        f18570c = new oo5();
        f18571d = new no5(9);
    }

    /* JADX INFO: renamed from: a */
    public static void m11103a(yv5 yv5Var) {
        if (yv5Var.f20049a != 64) {
            throw new InvalidAlgorithmParameterException(vc4.m10662o(yv5Var.f20049a, "invalid key size: ", ". Valid keys must have 64 bytes."));
        }
    }
}
