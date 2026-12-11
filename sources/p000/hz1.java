package p000;

import java.text.MessageFormat;
import java.util.logging.Level;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class hz1 extends AbstractC3062yw {

    /* JADX INFO: renamed from: r */
    public vy1 f6870r;

    @Override // p000.AbstractC3062yw
    /* JADX INFO: renamed from: q */
    public final void mo4751q(int i, String str) {
        vy1 vy1Var = this.f6870r;
        Level levelM12091I = C3112zw.m12091I(i);
        if (C1499gx.f6221c.isLoggable(levelM12091I)) {
            C1499gx.m4345a(vy1Var, levelM12091I, str);
        }
    }

    @Override // p000.AbstractC3062yw
    /* JADX INFO: renamed from: r */
    public final void mo4752r(String str, Object[] objArr, int i) {
        vy1 vy1Var = this.f6870r;
        Level levelM12091I = C3112zw.m12091I(i);
        if (C1499gx.f6221c.isLoggable(levelM12091I)) {
            C1499gx.m4345a(vy1Var, levelM12091I, MessageFormat.format(str, objArr));
        }
    }
}
