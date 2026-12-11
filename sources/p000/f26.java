package p000;

import android.os.Looper;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class f26 extends wq5 {

    /* JADX INFO: renamed from: c */
    public pm2 f4748c;

    /* JADX INFO: renamed from: d */
    public boolean f4749d;

    /* JADX INFO: renamed from: e */
    public final v45 f4750e;

    /* JADX INFO: renamed from: f */
    public final d26 f4751f;

    /* JADX INFO: renamed from: v */
    public final se3 f4752v;

    public f26(gu5 gu5Var) {
        super(gu5Var);
        this.f4749d = true;
        this.f4750e = new v45(this, 13);
        this.f4751f = new d26(this);
        this.f4752v = new se3(this);
    }

    @Override // p000.wq5
    /* JADX INFO: renamed from: R */
    public final boolean mo93R() {
        return false;
    }

    /* JADX INFO: renamed from: S */
    public final void m3518S() {
        mo1242N();
        if (this.f4748c == null) {
            this.f4748c = new pm2(Looper.getMainLooper(), 2);
        }
    }
}
