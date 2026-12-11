package p000;

import java.text.MessageFormat;
import java.util.logging.Level;

/* JADX INFO: renamed from: zw */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class C3112zw extends AbstractC3062yw {

    /* JADX INFO: renamed from: r */
    public final C1499gx f20779r;

    /* JADX INFO: renamed from: s */
    public final xp0 f20780s;

    public C3112zw(C1499gx c1499gx, xp0 xp0Var) {
        this.f20779r = c1499gx;
        jd1.m6448t(xp0Var, "time");
        this.f20780s = xp0Var;
    }

    /* JADX INFO: renamed from: I */
    public static Level m12091I(int i) {
        int iM1357C = ba0.m1357C(i);
        if (iM1357C != 1) {
            return (iM1357C == 2 || iM1357C == 3) ? Level.FINE : Level.FINEST;
        }
        return Level.FINER;
    }

    /* JADX INFO: renamed from: H */
    public final boolean m12092H(int i) {
        if (i == 1) {
            return false;
        }
        synchronized (this.f20779r.f6222a) {
        }
        return false;
    }

    @Override // p000.AbstractC3062yw
    /* JADX INFO: renamed from: q */
    public final void mo4751q(int i, String str) {
        ny1 ny1Var;
        C1499gx c1499gx = this.f20779r;
        vy1 vy1Var = c1499gx.f6223b;
        Level levelM12091I = m12091I(i);
        if (C1499gx.f6221c.isLoggable(levelM12091I)) {
            C1499gx.m4345a(vy1Var, levelM12091I, str);
        }
        if (!m12092H(i) || i == 1) {
            return;
        }
        int iM1357C = ba0.m1357C(i);
        if (iM1357C != 2) {
            ny1Var = iM1357C != 3 ? ny1.f11455a : ny1.f11457c;
        } else {
            ny1Var = ny1.f11456b;
        }
        ny1 ny1Var2 = ny1Var;
        long jM11360h = this.f20780s.m11360h();
        jd1.m6448t(str, "description");
        new oy1(str, ny1Var2, jM11360h, null);
        synchronized (c1499gx.f6222a) {
        }
    }

    @Override // p000.AbstractC3062yw
    /* JADX INFO: renamed from: r */
    public final void mo4752r(String str, Object[] objArr, int i) {
        mo4751q(i, (m12092H(i) || C1499gx.f6221c.isLoggable(m12091I(i))) ? MessageFormat.format(str, objArr) : null);
    }
}
