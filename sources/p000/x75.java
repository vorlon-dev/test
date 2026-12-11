package p000;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class x75 implements ic5 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f18784a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ va5 f18785b;

    public x75(m75 m75Var, va5 va5Var, int i) {
        this.f18784a = i;
        switch (i) {
            case 1:
                this.f18785b = va5Var;
                Objects.requireNonNull(m75Var);
                break;
            case 2:
                this.f18785b = va5Var;
                Objects.requireNonNull(m75Var);
                break;
            default:
                this.f18785b = va5Var;
                Objects.requireNonNull(m75Var);
                break;
        }
    }

    @Override // p000.ic5
    /* JADX INFO: renamed from: m */
    public final /* synthetic */ void mo224m(pb5 pb5Var) {
        int i = this.f18784a;
        va5 va5Var = this.f18785b;
        switch (i) {
            case 0:
                va5Var.mo7399g((ff5) pb5Var);
                break;
            case 1:
                va5Var.mo7406n((we5) pb5Var);
                break;
            default:
                va5Var.mo7397e((kf5) pb5Var);
                break;
        }
    }

    @Override // p000.ic5
    /* JADX INFO: renamed from: zza */
    public final void mo12158zza(String str) {
        int i = this.f18784a;
        va5 va5Var = this.f18785b;
        switch (i) {
            case 0:
                va5Var.mo7394a(g36.m4036w(str));
                break;
            case 1:
                va5Var.mo7394a(g36.m4036w(str));
                break;
            default:
                va5Var.mo7394a(g36.m4036w(str));
                break;
        }
    }
}
