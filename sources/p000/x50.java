package p000;

import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class x50 {

    /* JADX INFO: renamed from: b */
    public static final x50 f18722b = new x50(new v00(1), v00.f17387b);

    /* JADX INFO: renamed from: a */
    public final ConcurrentHashMap f18723a = new ConcurrentHashMap();

    public x50(v00... v00VarArr) {
        for (v00 v00Var : v00VarArr) {
            this.f18723a.put(v00Var.m10552a(), v00Var);
        }
    }
}
