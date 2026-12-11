package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class rq1 implements fp1, ep1 {

    /* JADX INFO: renamed from: a */
    public final el1 f14941a;

    /* JADX INFO: renamed from: b */
    public final g60 f14942b;

    /* JADX INFO: renamed from: c */
    public final Object f14943c;

    /* JADX INFO: renamed from: d */
    public j63 f14944d;

    public rq1(el1 el1Var, g60 g60Var) {
        el1Var.getClass();
        g60Var.getClass();
        this.f14941a = el1Var;
        this.f14942b = g60Var;
        this.f14943c = new Object();
    }

    /* JADX INFO: renamed from: a */
    public final boolean m9628a() {
        return ((e60) this.f14942b.m10556a()).getUseIdentityVerification$com_onesignal_core() == w32.REQUIRED;
    }

    @Override // p000.ep1
    /* JADX INFO: renamed from: b */
    public final void mo3433b(gm2 gm2Var, String str) {
        gm2Var.getClass();
        str.getClass();
    }

    /* JADX INFO: renamed from: c */
    public final boolean m9629c() {
        return ((jx0) this.f14941a).m6608a(uw0.SDK_IDENTITY_VERIFICATION) || m9628a();
    }

    @Override // p000.ep1
    /* JADX INFO: renamed from: p */
    public final void mo3434p(fm2 fm2Var, String str) {
        j63 j63Var;
        e60 e60Var = (e60) fm2Var;
        e60Var.getClass();
        str.getClass();
        if (str.equals("HYDRATE")) {
            synchronized (this.f14943c) {
                j63Var = this.f14944d;
            }
            if (j63Var != null) {
                j63Var.invoke(Boolean.valueOf(e60Var.getUseIdentityVerification$com_onesignal_core() == w32.REQUIRED));
            }
        }
    }

    @Override // p000.fp1
    public final void start() {
        this.f14942b.f17448b.mo237d(this);
    }
}
