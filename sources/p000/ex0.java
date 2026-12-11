package p000;

import com.onesignal.core.internal.application.impl.ViewTreeObserverOnGlobalLayoutListenerC1093a;
import java.util.List;
import kotlin.AbstractC2425a;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class ex0 implements fp1, bk1, ep1 {
    public static final C1406a Companion = new C1406a(null);

    /* JADX INFO: renamed from: a */
    public final ck1 f4637a;

    /* JADX INFO: renamed from: b */
    public final g60 f4638b;

    /* JADX INFO: renamed from: c */
    public final cl1 f4639c;

    /* JADX INFO: renamed from: d */
    public n54 f4640d;

    /* JADX INFO: renamed from: e */
    public String f4641e;

    public ex0(ck1 ck1Var, g60 g60Var, cl1 cl1Var) {
        ck1Var.getClass();
        g60Var.getClass();
        cl1Var.getClass();
        this.f4637a = ck1Var;
        this.f4638b = g60Var;
        this.f4639c = cl1Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    /* JADX INFO: renamed from: a */
    public static final Object m3476a(ex0 ex0Var, String str, z80 z80Var) {
        fx0 fx0Var;
        ex0Var.getClass();
        if (z80Var instanceof fx0) {
            fx0Var = (fx0) z80Var;
            int i = fx0Var.f5438d;
            if ((i & Integer.MIN_VALUE) != 0) {
                fx0Var.f5438d = i - Integer.MIN_VALUE;
            } else {
                fx0Var = new fx0(ex0Var, z80Var);
            }
        } else {
            fx0Var = new fx0(ex0Var, z80Var);
        }
        Object objM10749a = fx0Var.f5436b;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = fx0Var.f5438d;
        if (i2 == 0) {
            AbstractC2425a.m6890b(objM10749a);
            cl1 cl1Var = ex0Var.f4639c;
            fx0Var.f5435a = ex0Var;
            fx0Var.f5438d = 1;
            objM10749a = ((vw0) cl1Var).m10749a(str, fx0Var);
            if (objM10749a == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ex0Var = fx0Var.f5435a;
            AbstractC2425a.m6890b(objM10749a);
        }
        hn3 hn3Var = (hn3) objM10749a;
        if (!hn3Var.f6724a) {
            return Unit.INSTANCE;
        }
        in3 in3Var = hn3Var.f6725b;
        if (in3Var == null) {
            return Unit.INSTANCE;
        }
        List list = in3Var.f7324a;
        e60 e60Var = (e60) ex0Var.f4638b.m10556a();
        String str2 = in3Var.f7325b;
        if (h10.m4391g1(list).equals(h10.m4391g1(e60Var.getSdkRemoteFeatureFlags())) && nz1.m7903b(str2, e60Var.getSdkRemoteFeatureFlagMetadata())) {
            return Unit.INSTANCE;
        }
        fm2.m3687x(e60Var, "sdkRemoteFeatureFlags", list, 8);
        fm2.m3678D(e60Var, "sdkRemoteFeatureFlagMetadata", str2, "REMOTE_FEATURE_FLAGS", 8);
        return Unit.INSTANCE;
    }

    @Override // p000.ep1
    /* JADX INFO: renamed from: b */
    public final void mo3433b(gm2 gm2Var, String str) {
        gm2Var.getClass();
        str.getClass();
        if (gm2Var.f6023c.equals("appId") && ((ViewTreeObserverOnGlobalLayoutListenerC1093a) this.f4637a).m2608e()) {
            m3477c();
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m3477c() {
        synchronized (this) {
            try {
                String appId = ((e60) this.f4638b.m10556a()).getAppId();
                if (appId.length() == 0) {
                    n54 n54Var = this.f4640d;
                    if (n54Var != null) {
                        n54Var.cancel(null);
                    }
                    this.f4640d = null;
                    this.f4641e = null;
                    return;
                }
                if (nz1.m7903b(this.f4641e, appId)) {
                    return;
                }
                n54 n54Var2 = this.f4640d;
                if (n54Var2 != null) {
                    n54Var2.cancel(null);
                }
                this.f4641e = appId;
                b43 b43Var = b43.f1297a;
                ix0 ix0Var = new ix0(this, null);
                b43Var.getClass();
                this.f4640d = b43.m1326c(ix0Var);
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p000.bk1
    /* JADX INFO: renamed from: o */
    public final void mo324o() {
        xd4.m11263e(new hx0(this));
    }

    @Override // p000.ep1
    /* JADX INFO: renamed from: p */
    public final void mo3434p(fm2 fm2Var, String str) {
        e60 e60Var = (e60) fm2Var;
        e60Var.getClass();
        str.getClass();
        if ((str.equals("HYDRATE") || str.equals("NORMAL")) && e60Var.getAppId().length() > 0 && ((ViewTreeObserverOnGlobalLayoutListenerC1093a) this.f4637a).m2608e()) {
            m3477c();
        }
    }

    @Override // p000.fp1
    public final void start() {
        ((ViewTreeObserverOnGlobalLayoutListenerC1093a) this.f4637a).m2605b(this);
        this.f4638b.f17448b.mo237d(this);
    }

    @Override // p000.bk1
    /* JADX INFO: renamed from: z */
    public final void mo325z(boolean z) {
        xd4.m11263e(new gx0(this));
    }

    /* JADX INFO: renamed from: ex0$a */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class C1406a {
        public /* synthetic */ C1406a(si0 si0Var) {
            this();
        }

        private C1406a() {
        }
    }
}
