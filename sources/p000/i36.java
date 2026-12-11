package p000;

import com.google.android.gms.measurement.internal.C0538b;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class i36 extends v26 {

    /* JADX INFO: renamed from: c */
    public boolean f6948c;

    public i36(C0538b c0538b) {
        super(c0538b);
        this.f17438b.f2464G++;
    }

    /* JADX INFO: renamed from: P */
    public final void m4804P() {
        if (this.f6948c) {
            return;
        }
        C0522cg.m1953m("Not initialized");
    }

    /* JADX INFO: renamed from: Q */
    public final void m4805Q() {
        if (this.f6948c) {
            C0522cg.m1953m("Can't initialize twice");
            return;
        }
        mo2853R();
        this.f17438b.f2465H++;
        this.f6948c = true;
    }

    /* JADX INFO: renamed from: R */
    public abstract void mo2853R();
}
