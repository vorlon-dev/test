package p000;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class s14 {

    /* JADX INFO: renamed from: a */
    public final br3 f15122a;

    /* JADX INFO: renamed from: b */
    public final AtomicBoolean f15123b;

    /* JADX INFO: renamed from: c */
    public final bb4 f15124c;

    public s14(br3 br3Var) {
        br3Var.getClass();
        this.f15122a = br3Var;
        this.f15123b = new AtomicBoolean(false);
        this.f15124c = new bb4(new g91(this, 1));
    }

    /* JADX INFO: renamed from: a */
    public final j91 m9714a() {
        br3 br3Var = this.f15122a;
        br3Var.m1614a();
        if (this.f15123b.compareAndSet(false, true)) {
            return (j91) this.f15124c.getValue();
        }
        String strMo401b = mo401b();
        br3Var.getClass();
        br3Var.m1614a();
        br3Var.m1615b();
        return br3Var.m1617g().getWritableDatabase().m232o(strMo401b);
    }

    /* JADX INFO: renamed from: b */
    public abstract String mo401b();

    /* JADX INFO: renamed from: c */
    public final void m9715c(j91 j91Var) {
        j91Var.getClass();
        if (j91Var == ((j91) this.f15124c.getValue())) {
            this.f15123b.set(false);
        }
    }
}
