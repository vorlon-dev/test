package p008j$.time.format;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: j$.time.format.w */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes2.dex */
public final class EnumC2291w {
    public static final EnumC2291w ALWAYS;
    public static final EnumC2291w EXCEEDS_PAD;
    public static final EnumC2291w NEVER;
    public static final EnumC2291w NORMAL;
    public static final EnumC2291w NOT_NEGATIVE;

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ EnumC2291w[] f7961a;

    static {
        EnumC2291w enumC2291w = new EnumC2291w("NORMAL", 0);
        NORMAL = enumC2291w;
        EnumC2291w enumC2291w2 = new EnumC2291w("ALWAYS", 1);
        ALWAYS = enumC2291w2;
        EnumC2291w enumC2291w3 = new EnumC2291w("NEVER", 2);
        NEVER = enumC2291w3;
        EnumC2291w enumC2291w4 = new EnumC2291w("NOT_NEGATIVE", 3);
        NOT_NEGATIVE = enumC2291w4;
        EnumC2291w enumC2291w5 = new EnumC2291w("EXCEEDS_PAD", 4);
        EXCEEDS_PAD = enumC2291w5;
        f7961a = new EnumC2291w[]{enumC2291w, enumC2291w2, enumC2291w3, enumC2291w4, enumC2291w5};
    }

    public static EnumC2291w valueOf(String str) {
        return (EnumC2291w) Enum.valueOf(EnumC2291w.class, str);
    }

    public static EnumC2291w[] values() {
        return (EnumC2291w[]) f7961a.clone();
    }
}
