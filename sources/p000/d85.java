package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class d85 {

    /* JADX INFO: renamed from: a */
    public static final String[] f3513a = {"com.google.common.flogger.util.StackWalkerStackGetter", "com.google.common.flogger.util.JavaLangAccessStackGetter"};

    /* JADX INFO: renamed from: b */
    public static final f85 f3514b;

    static {
        f85 f85Var;
        for (int i = 0; i < 2; i++) {
            f85Var = null;
            try {
                f85Var = (f85) Class.forName(f3513a[i]).asSubclass(f85.class).getDeclaredConstructor(null).newInstance(null);
            } catch (Throwable unused) {
            }
            if (f85Var != null) {
                f3514b = f85Var;
            }
        }
        f85Var = new f85();
        f3514b = f85Var;
    }
}
