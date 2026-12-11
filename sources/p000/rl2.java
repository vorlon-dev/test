package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class rl2 {

    /* JADX INFO: renamed from: a */
    public static final rl2 f14862a;

    /* JADX INFO: renamed from: b */
    public static final rl2 f14863b;

    /* JADX INFO: renamed from: c */
    public static final rl2 f14864c;

    /* JADX INFO: renamed from: d */
    public static final /* synthetic */ rl2[] f14865d;

    static {
        rl2 rl2Var = new rl2("UNARY", 0);
        f14862a = rl2Var;
        rl2 rl2Var2 = new rl2("CLIENT_STREAMING", 1);
        rl2 rl2Var3 = new rl2("SERVER_STREAMING", 2);
        f14863b = rl2Var3;
        rl2 rl2Var4 = new rl2("BIDI_STREAMING", 3);
        f14864c = rl2Var4;
        f14865d = new rl2[]{rl2Var, rl2Var2, rl2Var3, rl2Var4, new rl2("UNKNOWN", 4)};
    }

    public static rl2 valueOf(String str) {
        return (rl2) Enum.valueOf(rl2.class, str);
    }

    public static rl2[] values() {
        return (rl2[]) f14865d.clone();
    }
}
