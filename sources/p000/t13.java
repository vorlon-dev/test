package p000;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class t13 implements zn1 {
    public static final C2818a Companion = new C2818a(null);

    /* JADX INFO: renamed from: a */
    public final bl1 f15793a;

    /* JADX INFO: renamed from: b */
    public final lm1 f15794b;

    /* JADX INFO: renamed from: c */
    public final int f15795c;

    /* JADX INFO: renamed from: d */
    public final int f15796d;

    /* JADX INFO: renamed from: e */
    public final qa0 f15797e;

    /* JADX INFO: renamed from: f */
    public final wb3 f15798f;

    /* JADX INFO: renamed from: g */
    public im1 f15799g;

    /* JADX INFO: renamed from: h */
    public final ArrayList f15800h;

    /* JADX INFO: renamed from: i */
    public int f15801i;

    public t13(bl1 bl1Var, lm1 lm1Var, int i, int i2, qa0 qa0Var) {
        bl1Var.getClass();
        lm1Var.getClass();
        qa0Var.getClass();
        this.f15793a = bl1Var;
        this.f15794b = lm1Var;
        this.f15795c = i;
        this.f15796d = i2;
        this.f15797e = qa0Var;
        this.f15798f = new wb3();
        this.f15800h = new ArrayList();
    }

    /* JADX INFO: renamed from: a */
    public final void m9924a(im1 im1Var) {
        Object objInvoke;
        im1Var.getClass();
        try {
            wb3 wb3Var = this.f15798f;
            u13 u13Var = new u13(this, im1Var);
            synchronized (wb3Var) {
                objInvoke = u13Var.invoke();
            }
            List list = (List) objInvoke;
            m9925b("remote telemetry attached, flushing " + list.size() + " queued event(s)");
            if (list.isEmpty()) {
                return;
            }
            ym4.m11704s(this.f15797e, null, new w13(list, im1Var, this, null), 3);
        } catch (Throwable th) {
            m9927d("failed to attach remote telemetry: " + th.getMessage());
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m9925b(String str) {
        try {
            lm1 lm1Var = this.f15794b;
            String strConcat = "ObservabilityEventRecorder: ".concat(str);
            ((C2991x8) lm1Var).getClass();
            qd2 qd2Var = qd2.f14085a;
            qd2.m9188c(gc2.DEBUG, strConcat, null);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m9926c(im1 im1Var) {
        im1Var.getClass();
        m9925b(((Boolean) this.f15798f.m10974a(new v13(this, im1Var))).booleanValue() ? "remote telemetry detached" : "ignored a detach of telemetry that is not attached");
    }

    /* JADX INFO: renamed from: d */
    public final void m9927d(String str) {
        try {
            lm1 lm1Var = this.f15794b;
            String strConcat = "ObservabilityEventRecorder: ".concat(str);
            ((C2991x8) lm1Var).getClass();
            qd2.m9189d(strConcat);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: t13$a */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class C2818a {
        public /* synthetic */ C2818a(si0 si0Var) {
            this();
        }

        private C2818a() {
        }
    }

    public t13(bl1 bl1Var, lm1 lm1Var, int i, int i2, qa0 qa0Var, int i3, si0 si0Var) {
        this(bl1Var, lm1Var, (i3 & 4) != 0 ? 20 : i, (i3 & 8) != 0 ? 20 : i2, (i3 & 16) != 0 ? u30.m10266a(rl5.m9600t(lh0.m7221a(), in0.f7320a)) : qa0Var);
    }
}
