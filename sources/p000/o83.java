package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class o83 extends m00 {

    /* JADX INFO: renamed from: a */
    public final i83 f11662a;

    /* JADX INFO: renamed from: b */
    public final m00 f11663b;

    public o83(i83 i83Var, m00 m00Var) {
        this.f11662a = i83Var;
        this.f11663b = m00Var;
    }

    @Override // p000.m00
    /* JADX INFO: renamed from: a */
    public final nz1 mo1603a(C1338e c1338e, fl2 fl2Var) {
        m00 m00Var = this.f11663b;
        return m00Var != null ? new m83(this, m00Var.mo1603a(c1338e, fl2Var)) : new n83(this);
    }
}
