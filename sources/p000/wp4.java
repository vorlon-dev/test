package p000;

import com.onesignal.core.internal.application.impl.ViewTreeObserverOnGlobalLayoutListenerC1093a;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class wp4 implements fp1, ap1 {

    /* JADX INFO: renamed from: a */
    public final ck1 f18495a;

    /* JADX INFO: renamed from: b */
    public final cp1 f18496b;

    /* JADX INFO: renamed from: c */
    public final co1 f18497c;

    /* JADX INFO: renamed from: d */
    public final g60 f18498d;

    /* JADX INFO: renamed from: e */
    public final mq1 f18499e;

    public wp4(ck1 ck1Var, cp1 cp1Var, co1 co1Var, g60 g60Var, mq1 mq1Var) {
        ck1Var.getClass();
        cp1Var.getClass();
        co1Var.getClass();
        g60Var.getClass();
        mq1Var.getClass();
        this.f18495a = ck1Var;
        this.f18496b = cp1Var;
        this.f18497c = co1Var;
        this.f18498d = g60Var;
        this.f18499e = mq1Var;
    }

    @Override // p000.ap1
    /* JADX INFO: renamed from: m */
    public final void mo243m() {
        tk1 tk1Var = tk1.f16166a;
        mq1 mq1Var = this.f18499e;
        String onesignalId = ((lq1) mq1Var.m10556a()).getOnesignalId();
        tk1Var.getClass();
        if (tk1.m10067b(onesignalId) || !((ViewTreeObserverOnGlobalLayoutListenerC1093a) this.f18495a).m2608e()) {
            return;
        }
        ((z53) this.f18497c).m11886d(new im3(((e60) this.f18498d.m10556a()).getAppId(), ((lq1) mq1Var.m10556a()).getOnesignalId(), ((lq1) mq1Var.m10556a()).getExternalId()), false);
    }

    @Override // p000.fp1
    public final void start() {
        ((kz3) this.f18496b).mo237d(this);
    }

    @Override // p000.ap1
    /* JADX INFO: renamed from: f */
    public final void mo239f() {
    }

    @Override // p000.ap1
    /* JADX INFO: renamed from: e */
    public final void mo238e(long j) {
    }
}
