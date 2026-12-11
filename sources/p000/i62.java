package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class i62 {

    /* JADX INFO: renamed from: a */
    public static final i62 f6985a;

    /* JADX INFO: renamed from: b */
    public static final i62 f6986b;

    /* JADX INFO: renamed from: c */
    public static final /* synthetic */ i62[] f6987c;

    /* JADX INFO: Fake field, exist only in values array */
    i62 EF0;

    static {
        i62 i62Var = new i62("SYNCHRONIZED", 0);
        i62 i62Var2 = new i62("PUBLICATION", 1);
        f6985a = i62Var2;
        i62 i62Var3 = new i62("NONE", 2);
        f6986b = i62Var3;
        f6987c = new i62[]{i62Var, i62Var2, i62Var3};
    }

    public static i62 valueOf(String str) {
        return (i62) Enum.valueOf(i62.class, str);
    }

    public static i62[] values() {
        return (i62[]) f6987c.clone();
    }
}
