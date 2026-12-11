package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class x14 {

    /* JADX INFO: renamed from: a */
    public static final x14 f18671a;

    /* JADX INFO: renamed from: b */
    public static final x14 f18672b;

    /* JADX INFO: renamed from: c */
    public static final /* synthetic */ x14[] f18673c;

    static {
        x14 x14Var = new x14("GENERAL", 0);
        f18671a = x14Var;
        x14 x14Var2 = new x14("FALLBACK", 1);
        f18672b = x14Var2;
        f18673c = new x14[]{x14Var, x14Var2};
    }

    public static x14 valueOf(String str) {
        return (x14) Enum.valueOf(x14.class, str);
    }

    public static x14[] values() {
        return (x14[]) f18673c.clone();
    }
}
