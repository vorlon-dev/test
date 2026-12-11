package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class uv3 {

    /* JADX INFO: renamed from: a */
    public static final uv3 f17275a;

    /* JADX INFO: renamed from: b */
    public static final uv3 f17276b;

    /* JADX INFO: renamed from: c */
    public static final /* synthetic */ uv3[] f17277c;

    static {
        uv3 uv3Var = new uv3("NONE", 0);
        f17275a = uv3Var;
        uv3 uv3Var2 = new uv3("INTEGRITY", 1);
        uv3 uv3Var3 = new uv3("PRIVACY_AND_INTEGRITY", 2);
        f17276b = uv3Var3;
        f17277c = new uv3[]{uv3Var, uv3Var2, uv3Var3};
    }

    public static uv3 valueOf(String str) {
        return (uv3) Enum.valueOf(uv3.class, str);
    }

    public static uv3[] values() {
        return (uv3[]) f17277c.clone();
    }
}
