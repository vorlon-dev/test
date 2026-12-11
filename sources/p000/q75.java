package p000;

import io.ktor.http.auth.AuthScheme;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class q75 implements ic5 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f13957a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ va5 f13958b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ m75 f13959c;

    public q75(m75 m75Var, va5 va5Var, int i) {
        this.f13957a = i;
        switch (i) {
            case 1:
                this.f13958b = va5Var;
                Objects.requireNonNull(m75Var);
                this.f13959c = m75Var;
                break;
            case 2:
                this.f13958b = va5Var;
                this.f13959c = m75Var;
                break;
            default:
                this.f13958b = va5Var;
                Objects.requireNonNull(m75Var);
                this.f13959c = m75Var;
                break;
        }
    }

    @Override // p000.ic5
    /* JADX INFO: renamed from: m */
    public final void mo224m(pb5 pb5Var) {
        switch (this.f13957a) {
            case 0:
                rf5 rf5Var = (rf5) pb5Var;
                this.f13959c.m7412w(new ue5(rf5Var.f14732b, rf5Var.f14731a, Long.valueOf(rf5Var.f14733c), AuthScheme.Bearer), null, null, Boolean.TRUE, null, this.f13958b, this);
                break;
            case 1:
                ue5 ue5Var = (ue5) pb5Var;
                C2527ml c2527ml = new C2527ml();
                String str = ue5Var.f16940b;
                lh0.m7225h(str);
                c2527ml.f10671b = str;
                ((List) ((v45) c2527ml.f10677w).f17465b).add("EMAIL");
                ((List) ((v45) c2527ml.f10677w).f17465b).add("PASSWORD");
                m75.m7392q(c2527ml, this.f13959c, this.f13958b, this, ue5Var);
                break;
            default:
                be5 be5Var = (be5) pb5Var;
                this.f13959c.m7412w(new ue5(be5Var.f1492b, be5Var.f1491a, Long.valueOf(yk3.m11654q(be5Var.f1491a)), AuthScheme.Bearer), null, null, Boolean.FALSE, null, this.f13958b, this);
                break;
        }
    }

    @Override // p000.ic5
    /* JADX INFO: renamed from: zza */
    public final void mo12158zza(String str) {
        int i = this.f13957a;
        va5 va5Var = this.f13958b;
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
