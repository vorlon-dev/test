package p000;

import android.util.Log;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.AbstractC2425a;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class h04 {

    /* JADX INFO: renamed from: a */
    public final ue4 f6274a;

    /* JADX INFO: renamed from: b */
    public final vf0 f6275b;

    /* JADX INFO: renamed from: c */
    public final AtomicReference f6276c;

    public h04(fa0 fa0Var, ue4 ue4Var, vf0 vf0Var) {
        fa0Var.getClass();
        ue4Var.getClass();
        vf0Var.getClass();
        this.f6274a = ue4Var;
        this.f6275b = vf0Var;
        this.f6276c = new AtomicReference();
        ym4.m11704s(u30.m10266a(fa0Var), null, new f04(this, null, 0), 3);
    }

    /* JADX INFO: renamed from: a */
    public final dy3 m4353a() throws Throwable {
        AtomicReference atomicReference = this.f6276c;
        if (atomicReference.get() == null) {
            Object objM11671D = ym4.m11671D(jr0.f8629a, new f04(this, null, 1));
            while (!atomicReference.compareAndSet(null, objM11671D) && atomicReference.get() == null) {
            }
        }
        Object obj = atomicReference.get();
        obj.getClass();
        return (dy3) obj;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m4354b() {
        Long l = m4353a().f3974e;
        Integer num = m4353a().f3973d;
        if (l == null || num == null) {
            return true;
        }
        this.f6274a.getClass();
        return ue4.m10375a().f16064c - l.longValue() >= ((long) num.intValue());
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: c */
    public final Object m4355c(dy3 dy3Var, z80 z80Var) {
        g04 g04Var;
        if (z80Var instanceof g04) {
            g04Var = (g04) z80Var;
            int i = g04Var.f5487c;
            if ((i & Integer.MIN_VALUE) != 0) {
                g04Var.f5487c = i - Integer.MIN_VALUE;
            } else {
                g04Var = new g04(this, z80Var);
            }
        } else {
            g04Var = new g04(this, z80Var);
        }
        Object obj = g04Var.f5485a;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = g04Var.f5487c;
        try {
            if (i2 == 0) {
                AbstractC2425a.m6890b(obj);
                vf0 vf0Var = this.f6275b;
                dg0 dg0Var = new dg0(dy3Var, null);
                g04Var.f5487c = 1;
                if (vf0Var.mo10020a(dg0Var, g04Var) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                AbstractC2425a.m6890b(obj);
            }
        } catch (IOException e) {
            Log.w("FirebaseSessions", "Failed to update config values: " + e);
        }
        return Unit.INSTANCE;
    }
}
