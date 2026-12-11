package p000;

import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class jw5 {

    /* JADX INFO: renamed from: a */
    public static final k46 f8757a = new k46(yv5.class, new ep5(22));

    /* JADX INFO: renamed from: b */
    public static final g46 f8758b = new g46("type.googleapis.com/google.crypto.tink.AesSivKey", new bp5(22));

    /* JADX INFO: renamed from: c */
    public static final u26 f8759c = new u26(qv5.class, new bp5(23));

    /* JADX INFO: renamed from: d */
    public static final n26 f8760d = new n26("type.googleapis.com/google.crypto.tink.AesSivKey", new fp5(22));

    /* JADX INFO: renamed from: e */
    public static final Map f8761e;

    static {
        HashMap map = new HashMap();
        map.put(zm5.f20633H, xm5.f19067e);
        map.put(zm5.f20631F, xm5.f19065c);
        map.put(zm5.f20632G, xm5.f19068f);
        f8761e = Collections.unmodifiableMap(map);
    }

    /* JADX INFO: renamed from: a */
    public static zm5 m6606a(xm5 xm5Var) throws GeneralSecurityException {
        zm5 zm5Var = zm5.f20632G;
        if (xm5Var == xm5.f19067e) {
            return zm5.f20633H;
        }
        if (xm5Var == xm5.f19065c) {
            return zm5.f20631F;
        }
        if (xm5Var == xm5.f19068f || xm5Var == xm5.f19066d) {
            return zm5Var;
        }
        throw new GeneralSecurityException("Unable to parse OutputPrefixType: ".concat(String.valueOf(xm5Var)));
    }
}
