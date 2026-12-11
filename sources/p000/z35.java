package p000;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class z35 extends w35 implements ee1, fe1 {

    /* JADX INFO: renamed from: t */
    public static final p25 f20271t = d45.f3435a;

    /* JADX INFO: renamed from: b */
    public final Context f20272b;

    /* JADX INFO: renamed from: c */
    public final Handler f20273c;

    /* JADX INFO: renamed from: d */
    public final p25 f20274d = f20271t;

    /* JADX INFO: renamed from: e */
    public final Set f20275e;

    /* JADX INFO: renamed from: f */
    public final kz0 f20276f;

    /* JADX INFO: renamed from: r */
    public t24 f20277r;

    /* JADX INFO: renamed from: s */
    public n35 f20278s;

    public z35(Context context, pm2 pm2Var, kz0 kz0Var) {
        this.f20272b = context;
        this.f20273c = pm2Var;
        this.f20276f = kz0Var;
        this.f20275e = (Set) kz0Var.f9545b;
    }

    @Override // p000.w35
    /* JADX INFO: renamed from: Q */
    public final void mo10838Q(p45 p45Var) {
        this.f20273c.post(new eo3(this, p45Var, 15, false));
    }

    @Override // p000.fe1
    /* JADX INFO: renamed from: b */
    public final void mo3602b(n60 n60Var) {
        this.f20278s.m7649b(n60Var);
    }

    @Override // p000.ee1
    /* JADX INFO: renamed from: c */
    public final void mo3371c(int i) {
        n35 n35Var = this.f20278s;
        l35 l35Var = (l35) n35Var.f10957f.f6567y.get(n35Var.f10953b);
        if (l35Var != null) {
            if (l35Var.f9658t) {
                l35Var.m7084m(new n60(17, null, null));
            } else {
                l35Var.mo3371c(i);
            }
        }
    }

    @Override // p000.ee1
    /* JADX INFO: renamed from: u */
    public final void mo3372u(Bundle bundle) {
        this.f20277r.m9929x(this);
    }
}
