package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class mh0 {

    /* JADX INFO: renamed from: a */
    public static final mh0 f10604a;

    /* JADX INFO: renamed from: b */
    public static final mh0 f10605b;

    /* JADX INFO: renamed from: c */
    public static final /* synthetic */ mh0[] f10606c;

    static {
        mh0 mh0Var = new mh0("WHITESPACE_SEPARATED", 0);
        f10604a = mh0Var;
        mh0 mh0Var2 = new mh0("ARRAY_WRAPPED", 1);
        f10605b = mh0Var2;
        f10606c = new mh0[]{mh0Var, mh0Var2, new mh0("AUTO_DETECT", 2)};
    }

    public static mh0 valueOf(String str) {
        return (mh0) Enum.valueOf(mh0.class, str);
    }

    public static mh0[] values() {
        return (mh0[]) f10606c.clone();
    }
}
