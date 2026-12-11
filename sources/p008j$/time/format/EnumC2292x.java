package p008j$.time.format;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: j$.time.format.x */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes2.dex */
public final class EnumC2292x {
    public static final EnumC2292x FULL;
    public static final EnumC2292x FULL_STANDALONE;
    public static final EnumC2292x NARROW;
    public static final EnumC2292x NARROW_STANDALONE;
    public static final EnumC2292x SHORT;
    public static final EnumC2292x SHORT_STANDALONE;

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ EnumC2292x[] f7962a;

    static {
        EnumC2292x enumC2292x = new EnumC2292x("FULL", 0);
        FULL = enumC2292x;
        EnumC2292x enumC2292x2 = new EnumC2292x("FULL_STANDALONE", 1);
        FULL_STANDALONE = enumC2292x2;
        EnumC2292x enumC2292x3 = new EnumC2292x("SHORT", 2);
        SHORT = enumC2292x3;
        EnumC2292x enumC2292x4 = new EnumC2292x("SHORT_STANDALONE", 3);
        SHORT_STANDALONE = enumC2292x4;
        EnumC2292x enumC2292x5 = new EnumC2292x("NARROW", 4);
        NARROW = enumC2292x5;
        EnumC2292x enumC2292x6 = new EnumC2292x("NARROW_STANDALONE", 5);
        NARROW_STANDALONE = enumC2292x6;
        f7962a = new EnumC2292x[]{enumC2292x, enumC2292x2, enumC2292x3, enumC2292x4, enumC2292x5, enumC2292x6};
    }

    public static EnumC2292x valueOf(String str) {
        return (EnumC2292x) Enum.valueOf(EnumC2292x.class, str);
    }

    public static EnumC2292x[] values() {
        return (EnumC2292x[]) f7962a.clone();
    }
}
