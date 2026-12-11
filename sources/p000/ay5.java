package p000;

import android.content.Context;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class ay5 {

    /* JADX INFO: renamed from: j */
    public static final Object f1212j = new Object();

    /* JADX INFO: renamed from: k */
    public static final AtomicReference f1213k = new AtomicReference();

    /* JADX INFO: renamed from: l */
    public static volatile ay5 f1214l = null;

    /* JADX INFO: renamed from: m */
    public static final x94 f1215m = jd1.m6414T(if1.f7170b);

    /* JADX INFO: renamed from: a */
    public final jf4 f1216a = new jf4(29);

    /* JADX INFO: renamed from: b */
    public final Context f1217b;

    /* JADX INFO: renamed from: c */
    public final x94 f1218c;

    /* JADX INFO: renamed from: d */
    public final x94 f1219d;

    /* JADX INFO: renamed from: e */
    public final x94 f1220e;

    /* JADX INFO: renamed from: f */
    public final x94 f1221f;

    /* JADX INFO: renamed from: g */
    public final y56 f1222g;

    /* JADX INFO: renamed from: h */
    public final x94 f1223h;

    /* JADX INFO: renamed from: i */
    public final y46 f1224i;

    public ay5(Context context, x94 x94Var, x94 x94Var2, x94 x94Var3, x94 x94Var4, x94 x94Var5) {
        Context applicationContext = context.getApplicationContext();
        applicationContext.getClass();
        x94Var.getClass();
        x94Var2.getClass();
        x94Var3.getClass();
        x94Var4.getClass();
        x94Var5.getClass();
        x94 x94VarM6414T = jd1.m6414T(x94Var);
        x94 x94VarM6414T2 = jd1.m6414T(x94Var2);
        x94 x94VarM6414T3 = jd1.m6414T(new ky5(x94Var3, 0));
        x94 x94VarM6414T4 = jd1.m6414T(x94Var4);
        x94 x94VarM6414T5 = jd1.m6414T(x94Var5);
        this.f1217b = applicationContext;
        this.f1218c = x94VarM6414T;
        this.f1219d = x94VarM6414T2;
        this.f1220e = x94VarM6414T3;
        this.f1221f = x94VarM6414T4;
        this.f1222g = new y56(applicationContext, x94VarM6414T, x94VarM6414T4, x94VarM6414T2);
        this.f1223h = x94VarM6414T5;
        this.f1224i = new y46(applicationContext, x94VarM6414T, x94VarM6414T3, x94VarM6414T2);
    }

    /* JADX INFO: renamed from: b */
    public static void m1296b() {
        synchronized (w95.f18175f) {
        }
        if (f1213k.get() == null && w95.f18176g == null) {
            w95.f18176g = new ow3(2);
        }
    }

    /* JADX INFO: renamed from: a */
    public final um2 m1297a() {
        return (um2) this.f1218c.get();
    }
}
