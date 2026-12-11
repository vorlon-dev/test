package p008j$.time.chrono;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: j$.time.chrono.t */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes2.dex */
public final class EnumC2259t implements InterfaceC2252m {
    public static final EnumC2259t BCE;

    /* JADX INFO: renamed from: CE */
    public static final EnumC2259t f7873CE;

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ EnumC2259t[] f7874a;

    static {
        EnumC2259t enumC2259t = new EnumC2259t("BCE", 0);
        BCE = enumC2259t;
        EnumC2259t enumC2259t2 = new EnumC2259t("CE", 1);
        f7873CE = enumC2259t2;
        f7874a = new EnumC2259t[]{enumC2259t, enumC2259t2};
    }

    public static EnumC2259t valueOf(String str) {
        return (EnumC2259t) Enum.valueOf(EnumC2259t.class, str);
    }

    public static EnumC2259t[] values() {
        return (EnumC2259t[]) f7874a.clone();
    }

    @Override // p008j$.time.chrono.InterfaceC2252m
    public final int getValue() {
        return ordinal();
    }
}
