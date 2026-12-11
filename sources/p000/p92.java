package p000;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class p92 {
    /* JADX INFO: renamed from: a */
    public abstract String mo4726a();

    /* JADX INFO: renamed from: b */
    public abstract o92 mo4727b(gk5 gk5Var);

    /* JADX INFO: renamed from: c */
    public abstract jr2 mo4728c(Map map);

    public final boolean equals(Object obj) {
        return this == obj;
    }

    public final String toString() {
        u11 u11VarM9565A = rl5.m9565A(this);
        u11VarM9565A.m10230b(mo4726a(), "policy");
        u11VarM9565A.m10232d("priority", String.valueOf(5));
        u11VarM9565A.m10231c("available", true);
        return u11VarM9565A.toString();
    }
}
