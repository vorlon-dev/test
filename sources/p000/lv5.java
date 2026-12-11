package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class lv5 extends xj0 {

    /* JADX INFO: renamed from: b */
    public boolean f10211b;

    public lv5(gu5 gu5Var) {
        super(gu5Var);
        ((gu5) this.f19021a).f6160P++;
    }

    /* JADX INFO: renamed from: P */
    public abstract boolean mo1243P();

    /* JADX INFO: renamed from: Q */
    public final void m7308Q() {
        if (this.f10211b) {
            return;
        }
        C0522cg.m1953m("Not initialized");
    }

    /* JADX INFO: renamed from: R */
    public final void m7309R() {
        if (this.f10211b) {
            C0522cg.m1953m("Can't initialize twice");
        } else {
            if (mo1243P()) {
                return;
            }
            ((gu5) this.f19021a).f6162R.incrementAndGet();
            this.f10211b = true;
        }
    }
}
