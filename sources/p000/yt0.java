package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class yt0 {

    /* JADX INFO: renamed from: a */
    public static final yt0 f19994a;

    /* JADX INFO: renamed from: b */
    public static final yt0 f19995b;

    /* JADX INFO: renamed from: c */
    public static final yt0 f19996c;

    /* JADX INFO: renamed from: d */
    public static final /* synthetic */ yt0[] f19997d;

    static {
        yt0 yt0Var = new yt0("NOT_RUN", 0);
        f19994a = yt0Var;
        yt0 yt0Var2 = new yt0("CANCELLED", 1);
        f19995b = yt0Var2;
        yt0 yt0Var3 = new yt0("STARTED", 2);
        f19996c = yt0Var3;
        f19997d = new yt0[]{yt0Var, yt0Var2, yt0Var3};
    }

    public static yt0 valueOf(String str) {
        return (yt0) Enum.valueOf(yt0.class, str);
    }

    public static yt0[] values() {
        return (yt0[]) f19997d.clone();
    }
}
