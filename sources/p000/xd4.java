package p000;

import android.os.Looper;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.AbstractC2425a;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class xd4 {

    /* JADX INFO: renamed from: a */
    public static final AtomicBoolean f18916a = new AtomicBoolean(false);

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public static final Object m11259a(String str, n91 n91Var, z80 z80Var) {
        gd4 gd4Var;
        if (z80Var instanceof gd4) {
            gd4Var = (gd4) z80Var;
            int i = gd4Var.f5809c;
            if ((i & Integer.MIN_VALUE) != 0) {
                gd4Var.f5809c = i - Integer.MIN_VALUE;
            } else {
                gd4Var = new gd4(z80Var);
            }
        } else {
            gd4Var = new gd4(z80Var);
        }
        Object obj = gd4Var.f5808b;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = gd4Var.f5809c;
        try {
            if (i2 == 0) {
                AbstractC2425a.m6890b(obj);
                gd4Var.f5807a = str;
                gd4Var.f5809c = 1;
                Object objInvoke = n91Var.invoke(gd4Var);
                str = objInvoke;
                if (objInvoke == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                String str2 = gd4Var.f5807a;
                AbstractC2425a.m6890b(obj);
                str = str2;
            }
        } catch (Exception e) {
            String strM7632h = n32.m7632h("Exception in ", str);
            qd2 qd2Var = qd2.f14085a;
            qd2.m9188c(gc2.ERROR, strM7632h, e);
        } catch (LinkageError e2) {
            String strM7632h2 = n32.m7632h("LinkageError in ", str);
            qd2 qd2Var2 = qd2.f14085a;
            qd2.m9188c(gc2.ERROR, strM7632h2, e2);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: b */
    public static final n54 m11260b(n91 n91Var) {
        b43 b43Var = b43.f1297a;
        id4 id4Var = new id4(n91Var, null);
        b43Var.getClass();
        return b43.m1326c(id4Var);
    }

    /* JADX INFO: renamed from: c */
    public static final ha0 m11261c() {
        jd4.f8363a.getClass();
        try {
            kj0 kj0Var = in0.f7320a;
            pf1 pf1Var = mf2.f10544a;
            try {
                if (pf1Var.f13405c) {
                    nz1.m7903b(Looper.myLooper(), pf1Var.f13404b.getLooper());
                }
                return pf1Var;
            } catch (IllegalStateException e) {
                m11262d(e);
                return null;
            } catch (LinkageError e2) {
                m11262d(e2);
                return null;
            }
        } catch (LinkageError e3) {
            m11262d(e3);
            return null;
        }
    }

    /* JADX INFO: renamed from: d */
    public static final void m11262d(Throwable th) {
        if (f18916a.compareAndSet(false, true)) {
            qd2 qd2Var = qd2.f14085a;
            qd2.m9188c(gc2.ERROR, "Dispatchers.Main unavailable, skipping main thread work", th);
        } else {
            qd2 qd2Var2 = qd2.f14085a;
            qd2.m9188c(gc2.DEBUG, "Dispatchers.Main unavailable, skipping main thread work", null);
        }
    }

    /* JADX INFO: renamed from: e */
    public static final void m11263e(l91 l91Var) {
        kd4 kd4Var = new kd4(l91Var, null);
        b43 b43Var = b43.f1297a;
        ud4 ud4Var = new ud4(kd4Var, null);
        b43Var.getClass();
        ym4.m11704s(b43.m1324a().mo3149e(), null, new z33(ud4Var, null), 3);
    }

    /* JADX INFO: renamed from: f */
    public static final void m11264f(boolean z, n91 n91Var) {
        (z ? new nd4(b43.f1297a) : new od4(b43.f1297a)).invoke(new md4(n91Var, null));
    }

    /* JADX INFO: renamed from: g */
    public static final void m11265g(n91 n91Var) {
        b43 b43Var = b43.f1297a;
        sd4 sd4Var = new sd4(n91Var, null);
        b43Var.getClass();
        b43.m1326c(sd4Var);
    }

    /* JADX INFO: renamed from: h */
    public static final Object m11266h(ba1 ba1Var, z80 z80Var) {
        ha0 ha0VarM11261c = m11261c();
        if (ha0VarM11261c == null) {
            return null;
        }
        return ym4.m11678K(ha0VarM11261c, ba1Var, z80Var);
    }
}
