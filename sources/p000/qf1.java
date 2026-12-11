package p000;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.Choreographer;
import java.lang.reflect.InvocationTargetException;
import kotlin.Result;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class qf1 {
    private static volatile Choreographer choreographer;

    static {
        Object objM1370i;
        try {
            objM1370i = Result.m12273constructorimpl(new pf1(m9193a(Looper.getMainLooper()), false));
        } catch (Throwable th) {
            objM1370i = ba0.m1370i(th);
        }
        if (Result.m12279isFailureimpl(objM1370i)) {
            objM1370i = null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final Handler m9193a(Looper looper) throws IllegalAccessException, InvocationTargetException {
        if (Build.VERSION.SDK_INT < 28) {
            try {
                return (Handler) Handler.class.getDeclaredConstructor(Looper.class, Handler.Callback.class, Boolean.TYPE).newInstance(looper, null, Boolean.TRUE);
            } catch (NoSuchMethodException unused) {
                return new Handler(looper);
            }
        }
        Object objInvoke = Handler.class.getDeclaredMethod("createAsync", Looper.class).invoke(null, looper);
        objInvoke.getClass();
        return (Handler) objInvoke;
    }
}
