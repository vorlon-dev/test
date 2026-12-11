package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class d00 {

    /* JADX INFO: renamed from: a */
    public static final d00 f3344a;

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ d00[] f3345b;

    /* JADX INFO: Fake field, exist only in values array */
    d00 EF0;

    static {
        d00 d00Var = new d00("UNKNOWN", 0);
        d00 d00Var2 = new d00("ANDROID_FIREBASE", 1);
        f3344a = d00Var2;
        f3345b = new d00[]{d00Var, d00Var2};
    }

    public static d00 valueOf(String str) {
        return (d00) Enum.valueOf(d00.class, str);
    }

    public static d00[] values() {
        return (d00[]) f3345b.clone();
    }
}
