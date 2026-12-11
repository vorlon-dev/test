package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class qh3 implements rq4 {

    /* JADX INFO: renamed from: a */
    public boolean f14154a = false;

    /* JADX INFO: renamed from: b */
    public boolean f14155b = false;

    /* JADX INFO: renamed from: c */
    public dy0 f14156c;

    /* JADX INFO: renamed from: d */
    public final ph3 f14157d;

    public qh3(ph3 ph3Var) {
        this.f14157d = ph3Var;
    }

    @Override // p000.rq4
    /* JADX INFO: renamed from: b */
    public final rq4 mo9216b(String str) {
        if (this.f14154a) {
            throw new xr0("Cannot encode a second value in the ValueEncoderContext");
        }
        this.f14154a = true;
        this.f14157d.m8904i(this.f14156c, str, this.f14155b);
        return this;
    }

    @Override // p000.rq4
    /* JADX INFO: renamed from: c */
    public final rq4 mo9217c(boolean z) {
        if (this.f14154a) {
            throw new xr0("Cannot encode a second value in the ValueEncoderContext");
        }
        this.f14154a = true;
        this.f14157d.m8902c(this.f14156c, z ? 1 : 0, this.f14155b);
        return this;
    }
}
