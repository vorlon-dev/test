package p000;

import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class zk4 implements yk4 {

    /* JADX INFO: renamed from: a */
    public final Set f20600a;

    /* JADX INFO: renamed from: b */
    public final C1393em f20601b;

    /* JADX INFO: renamed from: c */
    public final bl4 f20602c;

    public zk4(Set set, C1393em c1393em, bl4 bl4Var) {
        this.f20600a = set;
        this.f20601b = c1393em;
        this.f20602c = bl4Var;
    }

    /* JADX INFO: renamed from: a */
    public final w92 m12010a(String str, wr0 wr0Var, hk4 hk4Var) {
        Set set = this.f20600a;
        if (set.contains(wr0Var)) {
            return new w92(this.f20601b, str, wr0Var, hk4Var, this.f20602c, 7);
        }
        qg1.m9204l("%s is not supported byt this factory. Supported encodings are: %s.", new Object[]{wr0Var, set});
        return null;
    }
}
