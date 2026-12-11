package p008j$.time.format;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: j$.time.format.l */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes2.dex */
public final class EnumC2280l implements InterfaceC2273e {
    public static final EnumC2280l INSENSITIVE;
    public static final EnumC2280l LENIENT;
    public static final EnumC2280l SENSITIVE;
    public static final EnumC2280l STRICT;

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ EnumC2280l[] f7928a;

    static {
        EnumC2280l enumC2280l = new EnumC2280l("SENSITIVE", 0);
        SENSITIVE = enumC2280l;
        EnumC2280l enumC2280l2 = new EnumC2280l("INSENSITIVE", 1);
        INSENSITIVE = enumC2280l2;
        EnumC2280l enumC2280l3 = new EnumC2280l("STRICT", 2);
        STRICT = enumC2280l3;
        EnumC2280l enumC2280l4 = new EnumC2280l("LENIENT", 3);
        LENIENT = enumC2280l4;
        f7928a = new EnumC2280l[]{enumC2280l, enumC2280l2, enumC2280l3, enumC2280l4};
    }

    public static EnumC2280l valueOf(String str) {
        return (EnumC2280l) Enum.valueOf(EnumC2280l.class, str);
    }

    public static EnumC2280l[] values() {
        return (EnumC2280l[]) f7928a.clone();
    }

    @Override // p008j$.time.format.InterfaceC2273e
    /* JADX INFO: renamed from: F */
    public final int mo6074F(C2284p c2284p, CharSequence charSequence, int i) {
        int iOrdinal = ordinal();
        if (iOrdinal == 0) {
            c2284p.f7941b = true;
            return i;
        }
        if (iOrdinal == 1) {
            c2284p.f7941b = false;
            return i;
        }
        if (iOrdinal == 2) {
            c2284p.f7942c = true;
            return i;
        }
        if (iOrdinal != 3) {
            return i;
        }
        c2284p.f7942c = false;
        return i;
    }

    @Override // p008j$.time.format.InterfaceC2273e
    /* JADX INFO: renamed from: s */
    public final boolean mo6075s(C2286r c2286r, StringBuilder sb) {
        return true;
    }

    @Override // java.lang.Enum
    public final String toString() {
        int iOrdinal = ordinal();
        if (iOrdinal == 0) {
            return "ParseCaseSensitive(true)";
        }
        if (iOrdinal == 1) {
            return "ParseCaseSensitive(false)";
        }
        if (iOrdinal == 2) {
            return "ParseStrict(true)";
        }
        if (iOrdinal == 3) {
            return "ParseStrict(false)";
        }
        throw new IllegalStateException("Unreachable");
    }
}
