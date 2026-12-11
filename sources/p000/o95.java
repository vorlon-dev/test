package p000;

import java.util.Collections;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class o95 {

    /* JADX INFO: renamed from: a */
    public static volatile o95 f11676a;

    /* JADX INFO: renamed from: b */
    public static final o95 f11677b;

    static {
        o95 o95Var = new o95();
        Map map = Collections.EMPTY_MAP;
        f11677b = o95Var;
    }

    /* JADX INFO: renamed from: a */
    public static o95 m8016a() {
        o95 o95Var = f11676a;
        if (o95Var != null) {
            return o95Var;
        }
        synchronized (o95.class) {
            try {
                o95 o95Var2 = f11676a;
                if (o95Var2 != null) {
                    return o95Var2;
                }
                int i = q85.f13994a;
                o95 o95VarM10918M = w95.m10918M();
                f11676a = o95VarM10918M;
                return o95VarM10918M;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
