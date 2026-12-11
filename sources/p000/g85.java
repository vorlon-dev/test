package p000;

import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class g85 implements ic5 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f5694a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f5695b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ va5 f5696c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ m75 f5697d;

    public g85(m75 m75Var, String str, va5 va5Var, int i) {
        this.f5694a = i;
        switch (i) {
            case 1:
                this.f5695b = str;
                this.f5696c = va5Var;
                Objects.requireNonNull(m75Var);
                this.f5697d = m75Var;
                break;
            case 2:
                this.f5695b = str;
                this.f5696c = va5Var;
                Objects.requireNonNull(m75Var);
                this.f5697d = m75Var;
                break;
            default:
                this.f5695b = str;
                this.f5696c = va5Var;
                Objects.requireNonNull(m75Var);
                this.f5697d = m75Var;
                break;
        }
    }

    @Override // p000.ic5
    /* JADX INFO: renamed from: m */
    public final void mo224m(pb5 pb5Var) {
        int i = this.f5694a;
        va5 va5Var = this.f5696c;
        String str = this.f5695b;
        m75 m75Var = this.f5697d;
        switch (i) {
            case 0:
                ue5 ue5Var = (ue5) pb5Var;
                ((sb5) m75Var.f10401b).m9807c(new qo5(ue5Var.f16940b, 8), new w92(this, this, ue5Var, this.f5695b, this.f5696c));
                break;
            case 1:
                ue5 ue5Var2 = (ue5) pb5Var;
                String str2 = ue5Var2.f16940b;
                C2527ml c2527ml = new C2527ml();
                lh0.m7225h(str2);
                c2527ml.f10671b = str2;
                if (str == null) {
                    ((List) ((v45) c2527ml.f10677w).f17465b).add("PASSWORD");
                } else {
                    c2527ml.f10675f = str;
                }
                m75.m7392q(c2527ml, m75Var, va5Var, this, ue5Var2);
                break;
            default:
                ue5 ue5Var3 = (ue5) pb5Var;
                C2527ml c2527ml2 = new C2527ml();
                String str3 = ue5Var3.f16940b;
                lh0.m7225h(str3);
                c2527ml2.f10671b = str3;
                if (str == null) {
                    ((List) ((v45) c2527ml2.f10677w).f17465b).add("EMAIL");
                } else {
                    c2527ml2.f10674e = str;
                }
                m75.m7392q(c2527ml2, m75Var, va5Var, this, ue5Var3);
                break;
        }
    }

    @Override // p000.ic5
    /* JADX INFO: renamed from: zza */
    public final void mo12158zza(String str) {
        int i = this.f5694a;
        va5 va5Var = this.f5696c;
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
