package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class wq5 extends up5 {

    /* JADX INFO: renamed from: b */
    public boolean f18511b;

    public wq5(gu5 gu5Var) {
        super(gu5Var);
        ((gu5) this.f19021a).f6160P++;
    }

    /* JADX INFO: renamed from: P */
    public final void m11056P() {
        if (this.f18511b) {
            return;
        }
        C0522cg.m1953m("Not initialized");
    }

    /* JADX INFO: renamed from: Q */
    public final void m11057Q() {
        if (this.f18511b) {
            C0522cg.m1953m("Can't initialize twice");
        } else {
            if (mo93R()) {
                return;
            }
            ((gu5) this.f19021a).f6162R.incrementAndGet();
            this.f18511b = true;
        }
    }

    /* JADX INFO: renamed from: R */
    public abstract boolean mo93R();
}
