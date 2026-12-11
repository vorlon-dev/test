package p000;

import io.ktor.util.date.GMTDateParser;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public enum eg6 {
    /* JADX INFO: Fake field, exist only in values array */
    STRING(GMTDateParser.SECONDS, 1, "-#", true),
    /* JADX INFO: Fake field, exist only in values array */
    BOOLEAN('b', 2, "-", true),
    /* JADX INFO: Fake field, exist only in values array */
    CHAR('c', 3, "-", true),
    /* JADX INFO: Fake field, exist only in values array */
    DECIMAL(GMTDateParser.DAY_OF_MONTH, 4, "-0+ ,(", false),
    /* JADX INFO: Fake field, exist only in values array */
    OCTAL('o', 4, "-#0(", false),
    HEX('x', 4, "-#0(", true),
    /* JADX INFO: Fake field, exist only in values array */
    FLOAT('f', 5, "-#0+ ,(", false),
    /* JADX INFO: Fake field, exist only in values array */
    EXPONENT('e', 5, "-#0+ (", true),
    /* JADX INFO: Fake field, exist only in values array */
    GENERAL('g', 5, "-0+ ,(", true),
    /* JADX INFO: Fake field, exist only in values array */
    EXPONENT_HEX('a', 5, "-#0+ ", true);


    /* JADX INFO: renamed from: f */
    public static final eg6[] f4383f = new eg6[26];

    /* JADX INFO: renamed from: a */
    public final char f4385a;

    /* JADX INFO: renamed from: b */
    public final int f4386b;

    /* JADX INFO: renamed from: c */
    public final int f4387c;

    /* JADX INFO: renamed from: d */
    public final String f4388d;

    static {
        for (eg6 eg6Var : values()) {
            f4383f[(eg6Var.f4385a | ' ') - 97] = eg6Var;
        }
    }

    eg6(char c, int i, String str, boolean z) {
        this.f4385a = c;
        this.f4386b = i;
        kg6 kg6Var = kg6.f9197e;
        int i2 = true != z ? 0 : 128;
        for (int i3 = 0; i3 < str.length(); i3++) {
            int iCharAt = ((int) ((kg6.f9196d >>> ((str.charAt(i3) - ' ') * 3)) & 7)) - 1;
            if (iCharAt < 0) {
                C0522cg.m1952l("invalid flags: ".concat(str));
                throw null;
            }
            i2 |= 1 << iCharAt;
        }
        this.f4387c = i2;
        this.f4388d = ba0.m1379r(new StringBuilder(String.valueOf(c).length() + 1), "%", c);
    }
}
