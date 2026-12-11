package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class lz3 {

    /* JADX INFO: renamed from: a */
    public static final lz3 f10277a;

    /* JADX INFO: renamed from: b */
    public static final lz3 f10278b;

    /* JADX INFO: renamed from: c */
    public static final /* synthetic */ lz3[] f10279c;

    static {
        lz3 lz3Var = new lz3("CRASHLYTICS", 0);
        f10277a = lz3Var;
        lz3 lz3Var2 = new lz3("PERFORMANCE", 1);
        f10278b = lz3Var2;
        f10279c = new lz3[]{lz3Var, lz3Var2, new lz3("MATT_SAYS_HI", 2)};
    }

    public static lz3 valueOf(String str) {
        return (lz3) Enum.valueOf(lz3.class, str);
    }

    public static lz3[] values() {
        return (lz3[]) f10279c.clone();
    }
}
