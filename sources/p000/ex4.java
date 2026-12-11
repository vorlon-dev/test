package p000;

import android.content.Context;
import android.os.Build;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class ex4 implements Runnable {

    /* JADX INFO: renamed from: v */
    public static final String f4648v = xc2.m11247j("WorkForegroundRunnable");

    /* JADX INFO: renamed from: a */
    public final b04 f4649a = new b04();

    /* JADX INFO: renamed from: b */
    public final Context f4650b;

    /* JADX INFO: renamed from: c */
    public final tx4 f4651c;

    /* JADX INFO: renamed from: d */
    public final v82 f4652d;

    /* JADX INFO: renamed from: e */
    public final fx4 f4653e;

    /* JADX INFO: renamed from: f */
    public final jf4 f4654f;

    public ex4(Context context, tx4 tx4Var, v82 v82Var, fx4 fx4Var, jf4 jf4Var) {
        this.f4650b = context;
        this.f4651c = tx4Var;
        this.f4652d = v82Var;
        this.f4653e = fx4Var;
        this.f4654f = jf4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (!this.f4651c.f16575q || Build.VERSION.SDK_INT >= 31) {
            this.f4649a.m1304i(null);
            return;
        }
        b04 b04Var = new b04();
        jf4 jf4Var = this.f4654f;
        ((rf1) jf4Var.f8405d).execute(new ul2(20, this, b04Var));
        b04Var.mo2193a(new eo3(this, b04Var, 10, false), (rf1) jf4Var.f8405d);
    }
}
