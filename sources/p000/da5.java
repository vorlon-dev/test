package p000;

import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class da5 extends xb5 {

    /* JADX INFO: renamed from: u */
    public final /* synthetic */ int f3553u = 0;

    /* JADX INFO: renamed from: v */
    public final mj4 f3554v;

    public da5(String str, String str2, C1508h5 c1508h5) {
        super(6);
        lh0.m7225h(str);
        lh0.m7225h(str2);
        lh0.m7225h(str);
        lh0.m7225h(str2);
        mj4 mj4Var = new mj4();
        mj4Var.f10651a = mj4.m7513h(7);
        mj4Var.f10655e = c1508h5;
        mj4Var.f10652b = null;
        mj4Var.f10653c = str2;
        mj4Var.f10654d = str;
        mj4Var.f10656f = null;
        mj4Var.f10657v = null;
        this.f3554v = mj4Var;
    }

    @Override // p000.xb5
    /* JADX INFO: renamed from: a */
    public final String mo1352a() {
        switch (this.f3553u) {
            case 0:
                return "sendEmailVerification";
            default:
                return "verifyBeforeUpdateEmail";
        }
    }

    @Override // p000.xb5
    /* JADX INFO: renamed from: d */
    public final void mo1353d(TaskCompletionSource taskCompletionSource, ua5 ua5Var) {
        int i = this.f3553u;
        m75 m75Var = this.f18862b;
        mj4 mj4Var = this.f3554v;
        int i2 = 19;
        switch (i) {
            case 0:
                this.f18867g = new wx4(i2, this, taskCompletionSource);
                ua5Var.getClass();
                lh0.m7228k(mj4Var);
                lh0.m7225h((String) mj4Var.f10654d);
                lh0.m7228k(m75Var);
                m75 m75Var2 = ua5Var.f16862a;
                va5 va5Var = new va5(m75Var, ua5.f16861c);
                m75Var2.getClass();
                lh0.m7225h((String) mj4Var.f10654d);
                ((sb5) m75Var2.f10401b).m9805a(mj4Var, new v75(m75Var2, va5Var, 1));
                break;
            default:
                this.f18867g = new wx4(i2, this, taskCompletionSource);
                ua5Var.getClass();
                lh0.m7228k(mj4Var);
                m75 m75Var3 = ua5Var.f16862a;
                va5 va5Var2 = new va5(m75Var, ua5.f16861c);
                m75Var3.getClass();
                ((sb5) m75Var3.f10401b).m9805a(mj4Var, new v75(m75Var3, va5Var2, 1));
                break;
        }
    }

    @Override // p000.xb5
    /* JADX INFO: renamed from: h */
    public final void mo1354h() {
        switch (this.f3553u) {
            case 0:
                m11243i(null);
                break;
            default:
                m11243i(null);
                break;
        }
    }

    public da5(C1508h5 c1508h5, String str) {
        super(6);
        lh0.m7226i(str, "token cannot be null or empty");
        mj4 mj4Var = new mj4(4);
        this.f3554v = mj4Var;
        lh0.m7225h(str);
        mj4Var.f10654d = str;
        if (c1508h5 != null) {
            mj4Var.f10655e = c1508h5;
        }
    }
}
