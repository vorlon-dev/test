package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class g02 {

    /* JADX INFO: renamed from: a */
    public static final g02 f5483a;

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ g02[] f5484b;

    static {
        g02 g02Var = new g02("AUTO", 0);
        f5483a = g02Var;
        f5484b = new g02[]{g02Var, new g02("IPV4", 1), new g02("IPV6", 2)};
    }

    public static g02 valueOf(String str) {
        return (g02) Enum.valueOf(g02.class, str);
    }

    public static g02[] values() {
        return (g02[]) f5484b.clone();
    }
}
