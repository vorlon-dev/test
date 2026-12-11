package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class a00 {

    /* JADX INFO: renamed from: a */
    public static final a00 f2a;

    /* JADX INFO: renamed from: b */
    public static final a00 f3b;

    /* JADX INFO: renamed from: c */
    public static final a00 f4c;

    /* JADX INFO: renamed from: d */
    public static final /* synthetic */ a00[] f5d;

    static {
        a00 a00Var = new a00("BLOCKING", 0);
        f2a = a00Var;
        a00 a00Var2 = new a00("FUTURE", 1);
        f3b = a00Var2;
        a00 a00Var3 = new a00("ASYNC", 2);
        f4c = a00Var3;
        f5d = new a00[]{a00Var, a00Var2, a00Var3};
    }

    public static a00 valueOf(String str) {
        return (a00) Enum.valueOf(a00.class, str);
    }

    public static a00[] values() {
        return (a00[]) f5d.clone();
    }
}
