package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class lh3 {

    /* JADX INFO: renamed from: a */
    public static final lh3 f9944a;

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ lh3[] f9945b;

    static {
        lh3 lh3Var = new lh3("DEFAULT", 0);
        f9944a = lh3Var;
        f9945b = new lh3[]{lh3Var, new lh3("SIGNED", 1), new lh3("FIXED", 2)};
    }

    public static lh3 valueOf(String str) {
        return (lh3) Enum.valueOf(lh3.class, str);
    }

    public static lh3[] values() {
        return (lh3[]) f9945b.clone();
    }
}
