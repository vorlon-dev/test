package p000;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class a85 implements ic5 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f152a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ va5 f153b;

    public a85(m75 m75Var, va5 va5Var, int i) {
        this.f152a = i;
        switch (i) {
            case 1:
                this.f153b = va5Var;
                Objects.requireNonNull(m75Var);
                break;
            case 2:
                this.f153b = va5Var;
                Objects.requireNonNull(m75Var);
                break;
            default:
                this.f153b = va5Var;
                Objects.requireNonNull(m75Var);
                break;
        }
    }

    @Override // p000.ic5
    /* JADX INFO: renamed from: m */
    public final void mo224m(pb5 pb5Var) {
        int i = this.f152a;
        va5 va5Var = this.f153b;
        switch (i) {
            case 0:
                va5Var.mo7399g((ff5) pb5Var);
                break;
            case 1:
                va5Var.mo7402j((pe5) pb5Var);
                break;
            default:
                va5Var.mo7401i(((pf5) pb5Var).f13407a);
                break;
        }
    }

    @Override // p000.ic5
    /* JADX INFO: renamed from: zza */
    public final void mo12158zza(String str) {
        int i = this.f152a;
        va5 va5Var = this.f153b;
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
