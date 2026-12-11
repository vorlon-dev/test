package p000;

import android.util.Log;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class vb0 {

    /* JADX INFO: renamed from: c */
    public static final sn5 f17570c = new sn5(12);

    /* JADX INFO: renamed from: a */
    public final mk0 f17571a;

    /* JADX INFO: renamed from: b */
    public final AtomicReference f17572b = new AtomicReference(null);

    public vb0(mk0 mk0Var) {
        this.f17571a = mk0Var;
        ((v63) mk0Var).m10588a(new C2608og(this, 5));
    }

    /* JADX INFO: renamed from: a */
    public final sn5 m10632a() {
        vb0 vb0Var = (vb0) this.f17572b.get();
        return vb0Var == null ? f17570c : vb0Var.m10632a();
    }

    /* JADX INFO: renamed from: b */
    public final boolean m10633b() {
        vb0 vb0Var = (vb0) this.f17572b.get();
        return vb0Var != null && vb0Var.m10633b();
    }

    /* JADX INFO: renamed from: c */
    public final boolean m10634c() {
        vb0 vb0Var = (vb0) this.f17572b.get();
        return vb0Var != null && vb0Var.m10634c();
    }

    /* JADX INFO: renamed from: d */
    public final void m10635d(String str, long j, C3096zl c3096zl) {
        String strM7632h = n32.m7632h("Deferring native open session: ", str);
        if (Log.isLoggable("FirebaseCrashlytics", 2)) {
            Log.v("FirebaseCrashlytics", strM7632h, null);
        }
        ((v63) this.f17571a).m10588a(new ub0(str, j, c3096zl));
    }
}
