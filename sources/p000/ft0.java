package p000;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class ft0 implements ew0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f5392a;

    /* JADX INFO: renamed from: b */
    public final kl5 f5393b;

    public /* synthetic */ ft0(kl5 kl5Var, int i) {
        this.f5392a = i;
        this.f5393b = kl5Var;
    }

    @Override // p000.th3
    public final Object get() {
        int i = this.f5392a;
        kl5 kl5Var = this.f5393b;
        switch (i) {
            case 0:
                return new et0((uh3) kl5Var.f9339b);
            default:
                return new y92((Context) kl5Var.f9339b);
        }
    }
}
