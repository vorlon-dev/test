package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class x60 {

    /* JADX INFO: renamed from: a */
    public static final x60 f18733a;

    /* JADX INFO: renamed from: b */
    public static final x60 f18734b;

    /* JADX INFO: renamed from: c */
    public static final x60 f18735c;

    /* JADX INFO: renamed from: d */
    public static final x60 f18736d;

    /* JADX INFO: renamed from: e */
    public static final x60 f18737e;

    /* JADX INFO: renamed from: f */
    public static final /* synthetic */ x60[] f18738f;

    static {
        x60 x60Var = new x60("CONNECTING", 0);
        f18733a = x60Var;
        x60 x60Var2 = new x60("READY", 1);
        f18734b = x60Var2;
        x60 x60Var3 = new x60("TRANSIENT_FAILURE", 2);
        f18735c = x60Var3;
        x60 x60Var4 = new x60("IDLE", 3);
        f18736d = x60Var4;
        x60 x60Var5 = new x60("SHUTDOWN", 4);
        f18737e = x60Var5;
        f18738f = new x60[]{x60Var, x60Var2, x60Var3, x60Var4, x60Var5};
    }

    public static x60 valueOf(String str) {
        return (x60) Enum.valueOf(x60.class, str);
    }

    public static x60[] values() {
        return (x60[]) f18738f.clone();
    }
}
