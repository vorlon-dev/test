package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class oa0 {

    /* JADX INFO: renamed from: a */
    public static final oa0 f11680a;

    /* JADX INFO: renamed from: b */
    public static final oa0 f11681b;

    /* JADX INFO: renamed from: c */
    public static final oa0 f11682c;

    /* JADX INFO: renamed from: d */
    public static final oa0 f11683d;

    /* JADX INFO: renamed from: e */
    public static final oa0 f11684e;

    /* JADX INFO: renamed from: f */
    public static final /* synthetic */ oa0[] f11685f;

    static {
        oa0 oa0Var = new oa0("CPU_ACQUIRED", 0);
        f11680a = oa0Var;
        oa0 oa0Var2 = new oa0("BLOCKING", 1);
        f11681b = oa0Var2;
        oa0 oa0Var3 = new oa0("PARKING", 2);
        f11682c = oa0Var3;
        oa0 oa0Var4 = new oa0("DORMANT", 3);
        f11683d = oa0Var4;
        oa0 oa0Var5 = new oa0("TERMINATED", 4);
        f11684e = oa0Var5;
        f11685f = new oa0[]{oa0Var, oa0Var2, oa0Var3, oa0Var4, oa0Var5};
    }

    public static oa0 valueOf(String str) {
        return (oa0) Enum.valueOf(oa0.class, str);
    }

    public static oa0[] values() {
        return (oa0[]) f11685f.clone();
    }
}
