package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class wz0 {

    /* JADX INFO: renamed from: a */
    public static final wz0 f18614a;

    /* JADX INFO: renamed from: b */
    public static final wz0 f18615b;

    /* JADX INFO: renamed from: c */
    public static final /* synthetic */ wz0[] f18616c;

    static {
        wz0 wz0Var = new wz0("GRANTED", 0);
        f18614a = wz0Var;
        wz0 wz0Var2 = new wz0("DENIED", 1);
        f18615b = wz0Var2;
        f18616c = new wz0[]{wz0Var, wz0Var2};
    }

    public static wz0 valueOf(String str) {
        return (wz0) Enum.valueOf(wz0.class, str);
    }

    public static wz0[] values() {
        return (wz0[]) f18616c.clone();
    }
}
