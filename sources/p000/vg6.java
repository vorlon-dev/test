package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class vg6 {

    /* JADX INFO: renamed from: a */
    public static final vg6 f17676a;

    /* JADX INFO: renamed from: b */
    public static final vg6 f17677b;

    /* JADX INFO: renamed from: c */
    public static final vg6 f17678c;

    /* JADX INFO: renamed from: d */
    public static final /* synthetic */ vg6[] f17679d;

    static {
        vg6 vg6Var = new vg6("NIST_P256", 0);
        f17676a = vg6Var;
        vg6 vg6Var2 = new vg6("NIST_P384", 1);
        f17677b = vg6Var2;
        vg6 vg6Var3 = new vg6("NIST_P521", 2);
        f17678c = vg6Var3;
        f17679d = new vg6[]{vg6Var, vg6Var2, vg6Var3};
    }

    public static vg6[] values() {
        return (vg6[]) f17679d.clone();
    }
}
