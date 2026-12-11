package p008j$.time.format;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: j$.time.format.v */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes2.dex */
public final class EnumC2290v {
    public static final EnumC2290v LENIENT;
    public static final EnumC2290v SMART;
    public static final EnumC2290v STRICT;

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ EnumC2290v[] f7960a;

    static {
        EnumC2290v enumC2290v = new EnumC2290v("STRICT", 0);
        STRICT = enumC2290v;
        EnumC2290v enumC2290v2 = new EnumC2290v("SMART", 1);
        SMART = enumC2290v2;
        EnumC2290v enumC2290v3 = new EnumC2290v("LENIENT", 2);
        LENIENT = enumC2290v3;
        f7960a = new EnumC2290v[]{enumC2290v, enumC2290v2, enumC2290v3};
    }

    public static EnumC2290v valueOf(String str) {
        return (EnumC2290v) Enum.valueOf(EnumC2290v.class, str);
    }

    public static EnumC2290v[] values() {
        return (EnumC2290v[]) f7960a.clone();
    }
}
