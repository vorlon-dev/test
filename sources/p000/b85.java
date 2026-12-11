package p000;

import io.ktor.http.auth.AuthScheme;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class b85 implements ic5 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f1382a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ va5 f1383b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ m75 f1384c;

    public b85(m75 m75Var, va5 va5Var, int i) {
        this.f1382a = i;
        switch (i) {
            case 1:
                this.f1383b = va5Var;
                Objects.requireNonNull(m75Var);
                this.f1384c = m75Var;
                break;
            default:
                this.f1383b = va5Var;
                Objects.requireNonNull(m75Var);
                this.f1384c = m75Var;
                break;
        }
    }

    @Override // p000.ic5
    /* JADX INFO: renamed from: m */
    public final void mo224m(pb5 pb5Var) {
        switch (this.f1382a) {
            case 0:
                ng5 ng5Var = (ng5) pb5Var;
                this.f1384c.m7412w(new ue5(ng5Var.f11145b, ng5Var.f11144a, Long.valueOf(ng5Var.f11146c), AuthScheme.Bearer), null, null, Boolean.valueOf(ng5Var.f11147d), null, this.f1383b, this);
                break;
            default:
                ue5 ue5Var = (ue5) pb5Var;
                ((sb5) this.f1384c.f10401b).m9807c(new qo5(ue5Var.f16940b, 8), new jf4(this, this, this.f1383b, ue5Var));
                break;
        }
    }

    @Override // p000.ic5
    /* JADX INFO: renamed from: zza */
    public final void mo12158zza(String str) {
        int i = this.f1382a;
        va5 va5Var = this.f1383b;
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
