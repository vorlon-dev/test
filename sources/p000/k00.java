package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class k00 {

    /* JADX INFO: renamed from: a */
    public static final k00 f8817a;

    /* JADX INFO: renamed from: b */
    public static final k00 f8818b;

    /* JADX INFO: renamed from: c */
    public static final k00 f8819c;

    /* JADX INFO: renamed from: d */
    public static final k00 f8820d;

    /* JADX INFO: renamed from: e */
    public static final /* synthetic */ k00[] f8821e;

    static {
        k00 k00Var = new k00("PROCESSED", 0);
        f8817a = k00Var;
        k00 k00Var2 = new k00("REFUSED", 1);
        f8818b = k00Var2;
        k00 k00Var3 = new k00("DROPPED", 2);
        f8819c = k00Var3;
        k00 k00Var4 = new k00("MISCARRIED", 3);
        f8820d = k00Var4;
        f8821e = new k00[]{k00Var, k00Var2, k00Var3, k00Var4};
    }

    public static k00 valueOf(String str) {
        return (k00) Enum.valueOf(k00.class, str);
    }

    public static k00[] values() {
        return (k00[]) f8821e.clone();
    }
}
