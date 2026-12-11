package p000;

import android.text.TextUtils;
import io.ktor.http.auth.AuthScheme;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class o75 implements ic5 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f11651a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ va5 f11652b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ m75 f11653c;

    public o75(m75 m75Var, va5 va5Var, int i) {
        this.f11651a = i;
        switch (i) {
            case 1:
                this.f11652b = va5Var;
                Objects.requireNonNull(m75Var);
                this.f11653c = m75Var;
                break;
            case 2:
                this.f11652b = va5Var;
                Objects.requireNonNull(m75Var);
                this.f11653c = m75Var;
                break;
            default:
                this.f11652b = va5Var;
                Objects.requireNonNull(m75Var);
                this.f11653c = m75Var;
                break;
        }
    }

    @Override // p000.ic5
    /* JADX INFO: renamed from: m */
    public final void mo224m(pb5 pb5Var) {
        switch (this.f11651a) {
            case 0:
                og5 og5Var = (og5) pb5Var;
                boolean zIsEmpty = TextUtils.isEmpty(og5Var.f11814e);
                va5 va5Var = this.f11652b;
                if (!zIsEmpty) {
                    va5Var.mo7395c(new jf4(og5Var.f11814e, og5Var.f11813d, (Object) null, 6));
                } else {
                    this.f11653c.m7412w(new ue5(og5Var.f11811b, og5Var.f11810a, Long.valueOf(og5Var.f11812c), AuthScheme.Bearer), null, null, Boolean.FALSE, null, va5Var, this);
                }
                break;
            case 1:
                pg5 pg5Var = (pg5) pb5Var;
                this.f11653c.m7412w(new ue5(pg5Var.f13428b, pg5Var.f13427a, Long.valueOf(pg5Var.f13429c), AuthScheme.Bearer), null, null, Boolean.valueOf(pg5Var.f13430d), null, this.f11652b, this);
                break;
            default:
                String str = ((ue5) pb5Var).f16940b;
                zm5 zm5Var = new zm5(6);
                lh0.m7225h(str);
                zm5Var.f20644b = str;
                sb5 sb5Var = (sb5) this.f11653c.f10401b;
                bm0 bm0Var = new bm0(this, this.f11652b, this);
                sb5Var.getClass();
                jb5 jb5Var = sb5Var.f15332a;
                AbstractC3062yw.m11769E(jb5Var.m1192e("/deleteAccount", sb5Var.f15337f), zm5Var, bm0Var, null, (w92) jb5Var.f1023b);
                break;
        }
    }

    @Override // p000.ic5
    /* JADX INFO: renamed from: zza */
    public final void mo12158zza(String str) {
        int i = this.f11651a;
        va5 va5Var = this.f11652b;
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
