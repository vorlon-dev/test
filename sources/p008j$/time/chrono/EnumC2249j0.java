package p008j$.time.chrono;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: j$.time.chrono.j0 */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes2.dex */
public final class EnumC2249j0 implements InterfaceC2252m {

    /* JADX INFO: renamed from: BE */
    public static final EnumC2249j0 f7849BE;
    public static final EnumC2249j0 BEFORE_BE;

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ EnumC2249j0[] f7850a;

    static {
        EnumC2249j0 enumC2249j0 = new EnumC2249j0("BEFORE_BE", 0);
        BEFORE_BE = enumC2249j0;
        EnumC2249j0 enumC2249j1 = new EnumC2249j0("BE", 1);
        f7849BE = enumC2249j1;
        f7850a = new EnumC2249j0[]{enumC2249j0, enumC2249j1};
    }

    public static EnumC2249j0 valueOf(String str) {
        return (EnumC2249j0) Enum.valueOf(EnumC2249j0.class, str);
    }

    public static EnumC2249j0[] values() {
        return (EnumC2249j0[]) f7850a.clone();
    }

    @Override // p008j$.time.chrono.InterfaceC2252m
    public final int getValue() {
        return ordinal();
    }
}
