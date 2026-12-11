package p000;

import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ya6 extends pa6 {

    /* JADX INFO: renamed from: f */
    public final dc6 f19562f;

    public ya6(String str, pa6 pa6Var, dc6 dc6Var, lc6 lc6Var) {
        super(str, pa6Var, lc6Var);
        jd1.m6441n(dc6Var.f3590c);
        this.f19562f = dc6Var;
    }

    @Override // p000.nc6
    public final dc6 zzh() {
        return dc6.m3040a(this.f19562f, zzl());
    }

    public ya6(String str, UUID uuid, String str2, dc6 dc6Var, lc6 lc6Var) {
        super(str, uuid, str2, lc6Var);
        jd1.m6441n(dc6Var.f3590c);
        this.f19562f = dc6Var;
    }
}
