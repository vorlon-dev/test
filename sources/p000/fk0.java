package p000;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import java.lang.reflect.InvocationTargetException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class fk0 extends yk3 {

    /* JADX INFO: renamed from: o */
    public final Object f5110o;

    /* JADX INFO: renamed from: p */
    public final ExecutorService f5111p;

    /* JADX INFO: renamed from: q */
    public volatile Handler f5112q;

    public fk0() {
        super(16);
        this.f5110o = new Object();
        this.f5111p = Executors.newFixedThreadPool(4, new ek0(0));
    }

    /* JADX INFO: renamed from: F */
    public static Handler m3660F(Looper looper) {
        if (Build.VERSION.SDK_INT >= 28) {
            return p80.m8766b(looper);
        }
        try {
            return (Handler) Handler.class.getDeclaredConstructor(Looper.class, Handler.Callback.class, Boolean.TYPE).newInstance(looper, null, Boolean.TRUE);
        } catch (IllegalAccessException | InstantiationException | NoSuchMethodException unused) {
            return new Handler(looper);
        } catch (InvocationTargetException unused2) {
            return new Handler(looper);
        }
    }
}
