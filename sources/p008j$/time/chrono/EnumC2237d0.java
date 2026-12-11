package p008j$.time.chrono;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: j$.time.chrono.d0 */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes2.dex */
public final class EnumC2237d0 implements InterfaceC2252m {
    public static final EnumC2237d0 BEFORE_ROC;
    public static final EnumC2237d0 ROC;

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ EnumC2237d0[] f7832a;

    static {
        EnumC2237d0 enumC2237d0 = new EnumC2237d0("BEFORE_ROC", 0);
        BEFORE_ROC = enumC2237d0;
        EnumC2237d0 enumC2237d1 = new EnumC2237d0("ROC", 1);
        ROC = enumC2237d1;
        f7832a = new EnumC2237d0[]{enumC2237d0, enumC2237d1};
    }

    public static EnumC2237d0 valueOf(String str) {
        return (EnumC2237d0) Enum.valueOf(EnumC2237d0.class, str);
    }

    public static EnumC2237d0[] values() {
        return (EnumC2237d0[]) f7832a.clone();
    }

    @Override // p008j$.time.chrono.InterfaceC2252m
    public final int getValue() {
        return ordinal();
    }
}
