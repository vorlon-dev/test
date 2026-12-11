package p000;

import java.util.List;

/* JADX INFO: renamed from: ek */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C1391ek {

    /* JADX INFO: renamed from: a */
    public lc0 f4442a;

    /* JADX INFO: renamed from: b */
    public List f4443b;

    /* JADX INFO: renamed from: c */
    public List f4444c;

    /* JADX INFO: renamed from: d */
    public Boolean f4445d;

    /* JADX INFO: renamed from: e */
    public mc0 f4446e;

    /* JADX INFO: renamed from: f */
    public List f4447f;

    /* JADX INFO: renamed from: g */
    public int f4448g;

    /* JADX INFO: renamed from: h */
    public byte f4449h;

    /* JADX INFO: renamed from: a */
    public final C1444fk m3419a() {
        lc0 lc0Var;
        if (this.f4449h == 1 && (lc0Var = this.f4442a) != null) {
            return new C1444fk(lc0Var, this.f4443b, this.f4444c, this.f4445d, this.f4446e, this.f4447f, this.f4448g);
        }
        StringBuilder sb = new StringBuilder();
        if (this.f4442a == null) {
            sb.append(" execution");
        }
        if ((this.f4449h & 1) == 0) {
            sb.append(" uiOrientation");
        }
        C0522cg.m1953m(ba0.m1377p("Missing required properties:", sb));
        return null;
    }
}
