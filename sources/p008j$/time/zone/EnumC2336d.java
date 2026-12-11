package p008j$.time.zone;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: j$.time.zone.d */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes2.dex */
public final class EnumC2336d {
    public static final EnumC2336d STANDARD;
    public static final EnumC2336d UTC;
    public static final EnumC2336d WALL;

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ EnumC2336d[] f8051a;

    static {
        EnumC2336d enumC2336d = new EnumC2336d("UTC", 0);
        UTC = enumC2336d;
        EnumC2336d enumC2336d2 = new EnumC2336d("WALL", 1);
        WALL = enumC2336d2;
        EnumC2336d enumC2336d3 = new EnumC2336d("STANDARD", 2);
        STANDARD = enumC2336d3;
        f8051a = new EnumC2336d[]{enumC2336d, enumC2336d2, enumC2336d3};
    }

    public static EnumC2336d valueOf(String str) {
        return (EnumC2336d) Enum.valueOf(EnumC2336d.class, str);
    }

    public static EnumC2336d[] values() {
        return (EnumC2336d[]) f8051a.clone();
    }
}
