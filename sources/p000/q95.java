package p000;

import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class q95 extends xb5 {

    /* JADX INFO: renamed from: u */
    public final /* synthetic */ int f14009u = 1;

    /* JADX INFO: renamed from: v */
    public final String f14010v;

    /* JADX INFO: renamed from: w */
    public final Object f14011w;

    public q95(String str, C1508h5 c1508h5, String str2, String str3, String str4) {
        super(4);
        lh0.m7226i(str, "email cannot be null or empty");
        mj4 mj4Var = new mj4(c1508h5.f6362x);
        this.f14011w = mj4Var;
        lh0.m7225h(str);
        mj4Var.f10652b = str;
        mj4Var.f10655e = c1508h5;
        mj4Var.f10656f = str2;
        mj4Var.f10657v = str3;
        this.f14010v = str4;
    }

    @Override // p000.xb5
    /* JADX INFO: renamed from: a */
    public final String mo1352a() {
        switch (this.f14009u) {
            case 0:
                return "linkEmailAuthCredential";
            default:
                return this.f14010v;
        }
    }

    @Override // p000.xb5
    /* JADX INFO: renamed from: d */
    public final void mo1353d(TaskCompletionSource taskCompletionSource, ua5 ua5Var) {
        int i = this.f14009u;
        m75 m75Var = this.f18862b;
        Object obj = this.f14011w;
        int i2 = 19;
        switch (i) {
            case 0:
                this.f18867g = new wx4(i2, this, taskCompletionSource);
                lq0 lq0Var = (lq0) obj;
                String str = lq0Var.f10131a;
                String str2 = lq0Var.f10132b;
                lh0.m7225h(str2);
                String strM10377j = ((i95) this.f18864d).f7078a.m10377j();
                String strMo4875i = this.f18864d.mo4875i();
                ua5Var.getClass();
                lh0.m7225h(str);
                lh0.m7225h(str2);
                lh0.m7225h(strM10377j);
                lh0.m7228k(m75Var);
                m75 m75Var2 = ua5Var.f16862a;
                va5 va5Var = new va5(m75Var, ua5.f16861c);
                m75Var2.getClass();
                lh0.m7225h(str);
                lh0.m7225h(str2);
                lh0.m7225h(strM10377j);
                C0017ab c0017ab = new C0017ab();
                c0017ab.f179a = str;
                c0017ab.f180b = str2;
                c0017ab.f181c = strMo4875i;
                c0017ab.f182d = this.f14010v;
                c0017ab.f183e = va5Var;
                Objects.requireNonNull(m75Var2);
                c0017ab.f184f = m75Var2;
                m75Var2.m7408r(strM10377j, c0017ab);
                break;
            default:
                this.f18867g = new wx4(i2, this, taskCompletionSource);
                mj4 mj4Var = (mj4) obj;
                ua5Var.getClass();
                lh0.m7228k(mj4Var);
                lh0.m7225h((String) mj4Var.f10652b);
                lh0.m7228k(m75Var);
                m75 m75Var3 = ua5Var.f16862a;
                va5 va5Var2 = new va5(m75Var, ua5.f16861c);
                m75Var3.getClass();
                lh0.m7225h((String) mj4Var.f10652b);
                ((sb5) m75Var3.f10401b).m9805a(mj4Var, new h75(m75Var3, va5Var2, 1));
                break;
        }
    }

    @Override // p000.xb5
    /* JADX INFO: renamed from: h */
    public final void mo1354h() {
        switch (this.f14009u) {
            case 0:
                i95 i95VarM6975C = kx4.m6975C(this.f18863c, this.f18871k);
                ((fv5) this.f18865e).mo3967b(this.f18870j, i95VarM6975C);
                m11243i(new wc6(i95VarM6975C));
                break;
            default:
                m11243i(null);
                break;
        }
    }

    public q95(lq0 lq0Var, String str) {
        super(2);
        lh0.m7229l(lq0Var, "credential cannot be null");
        this.f14011w = lq0Var;
        lh0.m7226i(lq0Var.f10131a, "email cannot be null");
        lh0.m7226i(lq0Var.f10132b, "password cannot be null");
        this.f14010v = str;
    }
}
