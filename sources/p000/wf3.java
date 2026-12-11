package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class wf3 {

    /* JADX INFO: renamed from: a */
    public static final wf3 f18290a;

    /* JADX INFO: renamed from: b */
    public static final wf3 f18291b;

    /* JADX INFO: renamed from: c */
    public static final wf3 f18292c;

    /* JADX INFO: renamed from: d */
    public static final /* synthetic */ wf3[] f18293d;

    static {
        wf3 wf3Var = new wf3("DEFAULT", 0);
        f18290a = wf3Var;
        wf3 wf3Var2 = new wf3("VERY_LOW", 1);
        f18291b = wf3Var2;
        wf3 wf3Var3 = new wf3("HIGHEST", 2);
        f18292c = wf3Var3;
        f18293d = new wf3[]{wf3Var, wf3Var2, wf3Var3};
    }

    public static wf3 valueOf(String str) {
        return (wf3) Enum.valueOf(wf3.class, str);
    }

    public static wf3[] values() {
        return (wf3[]) f18293d.clone();
    }
}
