package p000;

import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class kk5 implements ok5 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f9319a;

    /* JADX INFO: renamed from: b */
    public final lb4 f9320b;

    /* JADX INFO: renamed from: c */
    public final String f9321c;

    public /* synthetic */ kk5(lb4 lb4Var, String str, int i) {
        this.f9319a = i;
        this.f9320b = lb4Var;
        this.f9321c = str;
    }

    @Override // p000.ok5
    /* JADX INFO: renamed from: d */
    public final lb4 mo1550d(mi5 mi5Var) {
        int i = this.f9319a;
        String str = this.f9321c;
        lb4 lb4Var = this.f9320b;
        switch (i) {
            case 0:
                lb4 lb4VarM7135u = lb4Var.m7135u();
                lb4VarM7135u.m7140z(str, mi5Var);
                ((HashMap) lb4VarM7135u.f9773e).put(str, Boolean.TRUE);
                return lb4VarM7135u;
            default:
                lb4Var.m7140z(str, mi5Var);
                return lb4Var;
        }
    }
}
