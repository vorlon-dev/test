package p000;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class cy4 {

    /* JADX INFO: renamed from: b */
    public static final cy4 f3325b;

    /* JADX INFO: renamed from: a */
    public y83 f3326a;

    static {
        cy4 cy4Var = new cy4();
        cy4Var.f3326a = null;
        f3325b = cy4Var;
    }

    /* JADX INFO: renamed from: a */
    public static y83 m2831a(Context context) {
        y83 y83Var;
        cy4 cy4Var = f3325b;
        synchronized (cy4Var) {
            try {
                if (cy4Var.f3326a == null) {
                    if (context.getApplicationContext() != null) {
                        context = context.getApplicationContext();
                    }
                    cy4Var.f3326a = new y83(context);
                }
                y83Var = cy4Var.f3326a;
            } catch (Throwable th) {
                throw th;
            }
        }
        return y83Var;
    }
}
