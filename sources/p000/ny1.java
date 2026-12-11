package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class ny1 {

    /* JADX INFO: renamed from: a */
    public static final ny1 f11455a;

    /* JADX INFO: renamed from: b */
    public static final ny1 f11456b;

    /* JADX INFO: renamed from: c */
    public static final ny1 f11457c;

    /* JADX INFO: renamed from: d */
    public static final /* synthetic */ ny1[] f11458d;

    /* JADX INFO: Fake field, exist only in values array */
    ny1 EF0;

    static {
        ny1 ny1Var = new ny1("CT_UNKNOWN", 0);
        ny1 ny1Var2 = new ny1("CT_INFO", 1);
        f11455a = ny1Var2;
        ny1 ny1Var3 = new ny1("CT_WARNING", 2);
        f11456b = ny1Var3;
        ny1 ny1Var4 = new ny1("CT_ERROR", 3);
        f11457c = ny1Var4;
        f11458d = new ny1[]{ny1Var, ny1Var2, ny1Var3, ny1Var4};
    }

    public static ny1 valueOf(String str) {
        return (ny1) Enum.valueOf(ny1.class, str);
    }

    public static ny1[] values() {
        return (ny1[]) f11458d.clone();
    }
}
