package p000;

import android.content.Context;
import androidx.work.WorkerParameters;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class zx4 {

    /* JADX INFO: renamed from: a */
    public static final String f20811a = xc2.m11247j("WorkerFactory");

    /* JADX INFO: renamed from: a */
    public static v82 m12094a(Context context, String str, WorkerParameters workerParameters) {
        Class clsAsSubclass;
        v82 v82Var;
        String str2 = f20811a;
        try {
            clsAsSubclass = Class.forName(str).asSubclass(v82.class);
        } catch (Throwable th) {
            xc2.m11246h().m11251f(str2, "Invalid class: " + str, th);
            clsAsSubclass = null;
        }
        if (clsAsSubclass != null) {
            try {
                v82Var = (v82) clsAsSubclass.getDeclaredConstructor(Context.class, WorkerParameters.class).newInstance(context, workerParameters);
            } catch (Throwable th2) {
                xc2.m11246h().m11251f(str2, "Could not instantiate " + str, th2);
                v82Var = null;
            }
        } else {
            v82Var = null;
        }
        if (v82Var == null || !v82Var.f17532d) {
            return v82Var;
        }
        C0522cg.m1953m(vc4.m10664q("WorkerFactory (", zx4.class.getName(), ") returned an instance of a ListenableWorker (", str, ") which has already been invoked. createWorker() must always return a new instance of a ListenableWorker."));
        return null;
    }
}
