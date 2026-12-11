package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class xz0 {

    /* JADX INFO: renamed from: a */
    public static final xz0 f19284a;

    /* JADX INFO: renamed from: b */
    public static final xz0 f19285b;

    /* JADX INFO: renamed from: c */
    public static final xz0 f19286c;

    /* JADX INFO: renamed from: d */
    public static final xz0 f19287d;

    /* JADX INFO: renamed from: e */
    public static final /* synthetic */ xz0[] f19288e;

    static {
        xz0 xz0Var = new xz0("AD_STORAGE", 0);
        f19284a = xz0Var;
        xz0 xz0Var2 = new xz0("ANALYTICS_STORAGE", 1);
        f19285b = xz0Var2;
        xz0 xz0Var3 = new xz0("AD_USER_DATA", 2);
        f19286c = xz0Var3;
        xz0 xz0Var4 = new xz0("AD_PERSONALIZATION", 3);
        f19287d = xz0Var4;
        f19288e = new xz0[]{xz0Var, xz0Var2, xz0Var3, xz0Var4};
    }

    public static xz0 valueOf(String str) {
        return (xz0) Enum.valueOf(xz0.class, str);
    }

    public static xz0[] values() {
        return (xz0[]) f19288e.clone();
    }
}
