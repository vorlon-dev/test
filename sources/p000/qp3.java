package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class qp3 {
    public static final pp3 Companion;

    /* JADX INFO: renamed from: a */
    public static final qp3 f14305a;

    /* JADX INFO: renamed from: b */
    public static final qp3 f14306b;

    /* JADX INFO: renamed from: c */
    public static final qp3 f14307c;

    /* JADX INFO: renamed from: d */
    public static final /* synthetic */ qp3[] f14308d;

    static {
        qp3 qp3Var = new qp3("DELIVER", 0);
        f14305a = qp3Var;
        qp3 qp3Var2 = new qp3("CANCEL", 1);
        f14306b = qp3Var2;
        qp3 qp3Var3 = new qp3("FAIL", 2);
        f14307c = qp3Var3;
        f14308d = new qp3[]{qp3Var, qp3Var2, qp3Var3};
        Companion = new pp3();
    }

    public static qp3 valueOf(String str) {
        return (qp3) Enum.valueOf(qp3.class, str);
    }

    public static qp3[] values() {
        return (qp3[]) f14308d.clone();
    }
}
