package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class lf4 {

    /* JADX INFO: renamed from: a */
    public static final lf4 f9879a;

    /* JADX INFO: renamed from: b */
    public static final lf4 f9880b;

    /* JADX INFO: renamed from: c */
    public static final /* synthetic */ lf4[] f9881c;

    /* JADX INFO: Fake field, exist only in values array */
    lf4 EF0;

    static {
        lf4 lf4Var = new lf4("FAKE", 0);
        lf4 lf4Var2 = new lf4("MTLS", 1);
        f9879a = lf4Var2;
        lf4 lf4Var3 = new lf4("CUSTOM_MANAGERS", 2);
        f9880b = lf4Var3;
        f9881c = new lf4[]{lf4Var, lf4Var2, lf4Var3};
    }

    public static lf4 valueOf(String str) {
        return (lf4) Enum.valueOf(lf4.class, str);
    }

    public static lf4[] values() {
        return (lf4[]) f9881c.clone();
    }
}
