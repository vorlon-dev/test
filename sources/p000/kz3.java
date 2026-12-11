package p000;

import com.onesignal.core.internal.application.impl.ViewTreeObserverOnGlobalLayoutListenerC1093a;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class kz3 implements cp1, ik1, fp1, gk1, bk1 {

    /* JADX INFO: renamed from: a */
    public final ck1 f9555a;

    /* JADX INFO: renamed from: b */
    public final g60 f9556b;

    /* JADX INFO: renamed from: c */
    public final az3 f9557c;

    /* JADX INFO: renamed from: d */
    public final qt0 f9558d;

    /* JADX INFO: renamed from: e */
    public zy3 f9559e;

    /* JADX INFO: renamed from: f */
    public e60 f9560f;

    /* JADX INFO: renamed from: v */
    public boolean f9561v;

    /* JADX INFO: renamed from: w */
    public boolean f9562w;

    public kz3(ck1 ck1Var, g60 g60Var, az3 az3Var, mp1 mp1Var) {
        ck1Var.getClass();
        g60Var.getClass();
        az3Var.getClass();
        mp1Var.getClass();
        this.f9555a = ck1Var;
        this.f9556b = g60Var;
        this.f9557c = az3Var;
        this.f9558d = new qt0();
    }

    @Override // p000.gk1
    /* JADX INFO: renamed from: a */
    public final Long mo4084a() {
        e60 e60Var;
        zy3 zy3Var = this.f9559e;
        if (zy3Var == null || (e60Var = this.f9560f) == null || !zy3Var.isValid()) {
            return null;
        }
        return Long.valueOf(e60Var.getSessionFocusTimeout());
    }

    @Override // p000.gk1
    /* JADX INFO: renamed from: b */
    public final Unit mo4085b() {
        m7012e();
        return Unit.INSTANCE;
    }

    @Override // p000.al1
    /* JADX INFO: renamed from: d */
    public final void mo237d(Object obj) {
        ap1 ap1Var = (ap1) obj;
        this.f9558d.mo237d(ap1Var);
        if (this.f9561v) {
            ap1Var.mo243m();
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m7012e() {
        zy3 zy3Var = this.f9559e;
        if (zy3Var != null && zy3Var.isValid()) {
            long activeDuration = zy3Var.getActiveDuration();
            String strM1372k = ba0.m1372k(activeDuration, "SessionService.backgroundRun: Session ended. activeDuration: ");
            qd2 qd2Var = qd2.f14085a;
            qd2.m9188c(gc2.DEBUG, strM1372k, null);
            fm2.m3685v(zy3Var, "isValid", false, 12);
            this.f9558d.m9398a(new fz3(activeDuration));
            fm2.m3688y(zy3Var, "activeDuration", 0L);
        }
    }

    @Override // p000.ik1
    /* JADX INFO: renamed from: i */
    public final void mo4952i() {
        this.f9559e = (zy3) this.f9557c.m10556a();
        this.f9560f = (e60) this.f9556b.m10556a();
    }

    @Override // p000.bk1
    /* JADX INFO: renamed from: o */
    public final void mo324o() {
        xd4.m11263e(new jz3(this, System.currentTimeMillis()));
    }

    @Override // p000.fp1
    public final void start() {
        ((ViewTreeObserverOnGlobalLayoutListenerC1093a) this.f9555a).m2605b(this);
    }

    @Override // p000.bk1
    /* JADX INFO: renamed from: z */
    public final void mo325z(boolean z) {
        xd4.m11263e(new iz3(this, z, System.currentTimeMillis()));
    }
}
