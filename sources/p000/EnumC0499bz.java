package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: bz */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class EnumC0499bz {

    /* JADX INFO: renamed from: a */
    public static final EnumC0499bz f1885a;

    /* JADX INFO: renamed from: b */
    public static final EnumC0499bz f1886b;

    /* JADX INFO: renamed from: c */
    public static final /* synthetic */ EnumC0499bz[] f1887c;

    static {
        EnumC0499bz enumC0499bz = new EnumC0499bz("NONE", 0);
        f1885a = enumC0499bz;
        EnumC0499bz enumC0499bz2 = new EnumC0499bz("ALL_JSON_OBJECTS", 1);
        EnumC0499bz enumC0499bz3 = new EnumC0499bz("POLYMORPHIC", 2);
        f1886b = enumC0499bz3;
        f1887c = new EnumC0499bz[]{enumC0499bz, enumC0499bz2, enumC0499bz3};
    }

    public static EnumC0499bz valueOf(String str) {
        return (EnumC0499bz) Enum.valueOf(EnumC0499bz.class, str);
    }

    public static EnumC0499bz[] values() {
        return (EnumC0499bz[]) f1887c.clone();
    }
}
