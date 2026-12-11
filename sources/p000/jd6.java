package p000;

import android.os.SystemClock;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class jd6 {

    /* JADX INFO: renamed from: a */
    public static final le4 f8365a;

    static {
        fd6 fd6Var;
        try {
            SystemClock.elapsedRealtimeNanos();
            fd6Var = new fd6(0);
        } catch (Throwable unused) {
            SystemClock.elapsedRealtime();
            fd6Var = new fd6(1);
        }
        f8365a = fd6Var;
    }
}
