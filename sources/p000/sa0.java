package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class sa0 {

    /* JADX INFO: renamed from: a */
    public static final sa0 f15290a;

    /* JADX INFO: renamed from: b */
    public static final sa0 f15291b;

    /* JADX INFO: renamed from: c */
    public static final sa0 f15292c;

    /* JADX INFO: renamed from: d */
    public static final sa0 f15293d;

    /* JADX INFO: renamed from: e */
    public static final /* synthetic */ sa0[] f15294e;

    static {
        sa0 sa0Var = new sa0("DEFAULT", 0);
        f15290a = sa0Var;
        sa0 sa0Var2 = new sa0("LAZY", 1);
        f15291b = sa0Var2;
        sa0 sa0Var3 = new sa0("ATOMIC", 2);
        f15292c = sa0Var3;
        sa0 sa0Var4 = new sa0("UNDISPATCHED", 3);
        f15293d = sa0Var4;
        f15294e = new sa0[]{sa0Var, sa0Var2, sa0Var3, sa0Var4};
    }

    public static sa0 valueOf(String str) {
        return (sa0) Enum.valueOf(sa0.class, str);
    }

    public static sa0[] values() {
        return (sa0[]) f15294e.clone();
    }
}
