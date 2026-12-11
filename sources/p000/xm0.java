package p000;

import java.util.concurrent.Executor;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class xm0 implements Executor {

    /* JADX INFO: renamed from: a */
    public static final xm0 f19057a;

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ xm0[] f19058b;

    static {
        xm0 xm0Var = new xm0("INSTANCE", 0);
        f19057a = xm0Var;
        f19058b = new xm0[]{xm0Var};
    }

    public static xm0 valueOf(String str) {
        return (xm0) Enum.valueOf(xm0.class, str);
    }

    public static xm0[] values() {
        return (xm0[]) f19058b.clone();
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        runnable.getClass();
        runnable.run();
    }

    @Override // java.lang.Enum
    public final String toString() {
        return "DirectExecutor";
    }
}
