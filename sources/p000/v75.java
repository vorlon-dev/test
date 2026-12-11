package p000;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class v75 implements ic5 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f17513a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ va5 f17514b;

    public v75(m75 m75Var, va5 va5Var, int i) {
        this.f17513a = i;
        switch (i) {
            case 1:
                this.f17514b = va5Var;
                break;
            default:
                this.f17514b = va5Var;
                Objects.requireNonNull(m75Var);
                break;
        }
    }

    @Override // p000.ic5
    /* JADX INFO: renamed from: m */
    public final /* synthetic */ void mo224m(pb5 pb5Var) {
        int i = this.f17513a;
        va5 va5Var = this.f17514b;
        switch (i) {
            case 0:
                va5Var.mo7405m((od5) pb5Var);
                break;
            default:
                va5Var.zzb();
                break;
        }
    }

    @Override // p000.ic5
    /* JADX INFO: renamed from: zza */
    public final void mo12158zza(String str) {
        int i = this.f17513a;
        va5 va5Var = this.f17514b;
        switch (i) {
            case 0:
                va5Var.mo7394a(g36.m4036w(str));
                break;
            default:
                va5Var.mo7394a(g36.m4036w(str));
                break;
        }
    }
}
