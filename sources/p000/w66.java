package p000;

import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class w66 {

    /* JADX INFO: renamed from: a */
    public static final bm0 f18089a;

    /* JADX INFO: renamed from: b */
    public static final k46 f18090b;

    /* JADX INFO: renamed from: c */
    public static final g46 f18091c;

    /* JADX INFO: renamed from: d */
    public static final u26 f18092d;

    /* JADX INFO: renamed from: e */
    public static final n26 f18093e;

    static {
        kx4 kx4VarM1528E = bm0.m1528E();
        kx4VarM1528E.m6983D(wb6.SHA1, c66.f2069b);
        kx4VarM1528E.m6983D(wb6.SHA224, c66.f2070c);
        kx4VarM1528E.m6983D(wb6.SHA256, c66.f2071d);
        kx4VarM1528E.m6983D(wb6.SHA384, c66.f2072e);
        kx4VarM1528E.m6983D(wb6.SHA512, c66.f2073f);
        f18089a = kx4VarM1528E.m7002x();
        f18090b = new k46(d66.class, new p06(5));
        f18091c = new g46("type.googleapis.com/google.crypto.tink.HmacKey", new q26(4));
        f18092d = new u26(x56.class, new t06(5));
        f18093e = new n26("type.googleapis.com/google.crypto.tink.HmacKey", new s06(5));
    }

    /* JADX INFO: renamed from: a */
    public static ll5 m10847a(xm5 xm5Var) throws GeneralSecurityException {
        if (xm5Var == xm5.f19067e) {
            return ll5.f10054F;
        }
        if (xm5Var == xm5.f19065c) {
            return ll5.f10051C;
        }
        if (xm5Var == xm5.f19066d) {
            return ll5.f10053E;
        }
        if (xm5Var == xm5.f19068f) {
            return ll5.f10052D;
        }
        throw new GeneralSecurityException("unknown OutputPrefixType: ".concat(String.valueOf(xm5Var)));
    }

    /* JADX INFO: renamed from: b */
    public static xm5 m10848b(ll5 ll5Var) {
        if (ll5Var == ll5.f10054F) {
            return xm5.f19067e;
        }
        if (ll5Var == ll5.f10051C) {
            return xm5.f19065c;
        }
        if (ll5Var == ll5.f10053E) {
            return xm5.f19066d;
        }
        if (ll5Var == ll5.f10052D) {
            return xm5.f19068f;
        }
        throw new GeneralSecurityException("unknown variant: ".concat(String.valueOf(ll5Var)));
    }
}
