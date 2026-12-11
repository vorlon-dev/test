package p000;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class ty5 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f16609a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ zy5 f16610b;

    public ty5(zy5 zy5Var, int i) {
        this.f16609a = i;
        switch (i) {
            case 1:
                Objects.requireNonNull(zy5Var);
                this.f16610b = zy5Var;
                break;
            default:
                Objects.requireNonNull(zy5Var);
                this.f16610b = zy5Var;
                break;
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f16609a;
        zy5 zy5Var = this.f16610b;
        switch (i) {
            case 0:
                zy5Var.f20853e = zy5Var.f20858y;
                break;
            default:
                zy5Var.f20858y = null;
                break;
        }
    }
}
