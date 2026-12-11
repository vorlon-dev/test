package p000;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class xn4 implements Executor {

    /* JADX INFO: renamed from: a */
    public static final xn4 f19083a;

    /* JADX INFO: renamed from: b */
    public static final Handler f19084b;

    /* JADX INFO: renamed from: c */
    public static final /* synthetic */ xn4[] f19085c;

    static {
        xn4 xn4Var = new xn4("INSTANCE", 0);
        f19083a = xn4Var;
        f19085c = new xn4[]{xn4Var};
        f19084b = new Handler(Looper.getMainLooper());
    }

    public static xn4 valueOf(String str) {
        return (xn4) Enum.valueOf(xn4.class, str);
    }

    public static xn4[] values() {
        return (xn4[]) f19085c.clone();
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        f19084b.post(runnable);
    }
}
