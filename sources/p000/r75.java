package p000;

import android.text.TextUtils;
import io.ktor.http.auth.AuthScheme;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class r75 implements ic5 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f14644a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ va5 f14645b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ m75 f14646c;

    public r75(m75 m75Var, va5 va5Var, int i) {
        this.f14644a = i;
        switch (i) {
            case 1:
                this.f14645b = va5Var;
                Objects.requireNonNull(m75Var);
                this.f14646c = m75Var;
                break;
            case 2:
                this.f14645b = va5Var;
                Objects.requireNonNull(m75Var);
                this.f14646c = m75Var;
                break;
            default:
                this.f14645b = va5Var;
                this.f14646c = m75Var;
                break;
        }
    }

    @Override // p000.ic5
    /* JADX INFO: renamed from: m */
    public final void mo224m(pb5 pb5Var) {
        switch (this.f14644a) {
            case 0:
                ud5 ud5Var = (ud5) pb5Var;
                boolean zIsEmpty = TextUtils.isEmpty(ud5Var.f16929f);
                va5 va5Var = this.f14645b;
                if (!zIsEmpty) {
                    va5Var.mo7395c(new jf4(ud5Var.f16929f, ud5Var.f16928e, (Object) null, 6));
                } else {
                    this.f14646c.m7412w(new ue5(ud5Var.f16925b, ud5Var.f16924a, Long.valueOf(ud5Var.f16927d), AuthScheme.Bearer), null, null, Boolean.valueOf(ud5Var.f16926c), null, va5Var, this);
                }
                break;
            case 1:
                mg5 mg5Var = (mg5) pb5Var;
                boolean zIsEmpty2 = TextUtils.isEmpty(mg5Var.f10579E);
                va5 va5Var2 = this.f14645b;
                if (!zIsEmpty2) {
                    va5Var2.mo7395c(new jf4(mg5Var.f10579E, mg5Var.f10578D, mg5Var.m7476a(), 6));
                } else {
                    m75.m7393s(this.f14646c, mg5Var, va5Var2, this);
                }
                break;
            default:
                rf5 rf5Var = (rf5) pb5Var;
                this.f14646c.m7412w(new ue5(rf5Var.f14732b, rf5Var.f14731a, Long.valueOf(rf5Var.f14733c), AuthScheme.Bearer), null, null, Boolean.TRUE, null, this.f14645b, this);
                break;
        }
    }

    @Override // p000.ic5
    /* JADX INFO: renamed from: zza */
    public final void mo12158zza(String str) {
        int i = this.f14644a;
        va5 va5Var = this.f14645b;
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
