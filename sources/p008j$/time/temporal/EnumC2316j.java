package p008j$.time.temporal;

import io.ktor.sse.ServerSentEventKt;
import java.util.Map;
import p008j$.nio.file.C2207k;
import p008j$.time.C2228b;
import p008j$.time.chrono.InterfaceC2251l;
import p008j$.time.format.C2289u;
import p008j$.time.format.EnumC2290v;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'JULIAN_DAY' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:422)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:351)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:153)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: renamed from: j$.time.temporal.j */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes2.dex */
public final class EnumC2316j implements InterfaceC2323q {
    public static final EnumC2316j JULIAN_DAY;
    public static final EnumC2316j MODIFIED_JULIAN_DAY;
    public static final EnumC2316j RATA_DIE;

    /* JADX INFO: renamed from: d */
    public static final /* synthetic */ EnumC2316j[] f8013d;
    private static final long serialVersionUID = -7501623920830201812L;

    /* JADX INFO: renamed from: a */
    public final transient String f8014a;

    /* JADX INFO: renamed from: b */
    public final transient C2326t f8015b;

    /* JADX INFO: renamed from: c */
    public final transient long f8016c;

    static {
        ChronoUnit chronoUnit = ChronoUnit.DAYS;
        ChronoUnit chronoUnit2 = ChronoUnit.FOREVER;
        EnumC2316j enumC2316j = new EnumC2316j("JULIAN_DAY", 0, "JulianDay", chronoUnit, chronoUnit2, 2440588L);
        JULIAN_DAY = enumC2316j;
        EnumC2316j enumC2316j2 = new EnumC2316j("MODIFIED_JULIAN_DAY", 1, "ModifiedJulianDay", chronoUnit, chronoUnit2, 40587L);
        MODIFIED_JULIAN_DAY = enumC2316j2;
        EnumC2316j enumC2316j3 = new EnumC2316j("RATA_DIE", 2, "RataDie", chronoUnit, chronoUnit2, 719163L);
        RATA_DIE = enumC2316j3;
        f8013d = new EnumC2316j[]{enumC2316j, enumC2316j2, enumC2316j3};
    }

    public EnumC2316j(String str, int i, String str2, ChronoUnit chronoUnit, ChronoUnit chronoUnit2, long j) {
        super(str, i);
        this.f8014a = str2;
        this.f8015b = C2326t.m6178f((-365243219162L) + j, 365241780471L + j);
        this.f8016c = j;
    }

    public static EnumC2316j valueOf(String str) {
        return (EnumC2316j) Enum.valueOf(EnumC2316j.class, str);
    }

    public static EnumC2316j[] values() {
        return (EnumC2316j[]) f8013d.clone();
    }

    @Override // p008j$.time.temporal.InterfaceC2323q
    /* JADX INFO: renamed from: F */
    public final C2326t mo6166F(InterfaceC2319m interfaceC2319m) {
        if (interfaceC2319m.mo5952h(EnumC2307a.EPOCH_DAY)) {
            return this.f8015b;
        }
        C2207k.m5934h("Unsupported field: ", this);
        return null;
    }

    @Override // p008j$.time.temporal.InterfaceC2323q
    /* JADX INFO: renamed from: K */
    public final InterfaceC2319m mo6173K(Map map, C2289u c2289u, EnumC2290v enumC2290v) {
        long jLongValue = ((Long) map.remove(this)).longValue();
        InterfaceC2251l interfaceC2251lM6048r = InterfaceC2251l.m6048r(c2289u);
        EnumC2290v enumC2290v2 = EnumC2290v.LENIENT;
        long j = this.f8016c;
        if (enumC2290v == enumC2290v2) {
            return interfaceC2251lM6048r.mo6016p(Math.subtractExact(jLongValue, j));
        }
        this.f8015b.m6181b(jLongValue, this);
        return interfaceC2251lM6048r.mo6016p(jLongValue - j);
    }

    @Override // p008j$.time.temporal.InterfaceC2323q
    /* JADX INFO: renamed from: N */
    public final C2326t mo6167N() {
        return this.f8015b;
    }

    @Override // p008j$.time.temporal.InterfaceC2323q
    /* JADX INFO: renamed from: V */
    public final long mo6168V(InterfaceC2319m interfaceC2319m) {
        return interfaceC2319m.mo5953i(EnumC2307a.EPOCH_DAY) + this.f8016c;
    }

    @Override // p008j$.time.temporal.InterfaceC2323q
    /* JADX INFO: renamed from: b0 */
    public final InterfaceC2318l mo6169b0(InterfaceC2318l interfaceC2318l, long j) {
        if (this.f8015b.m6184e(j)) {
            return interfaceC2318l.mo5948c(Math.subtractExact(j, this.f8016c), EnumC2307a.EPOCH_DAY);
        }
        throw new C2228b("Invalid value: " + this.f8014a + ServerSentEventKt.SPACE + j);
    }

    @Override // p008j$.time.temporal.InterfaceC2323q
    public final boolean isDateBased() {
        return true;
    }

    @Override // p008j$.time.temporal.InterfaceC2323q
    /* JADX INFO: renamed from: s */
    public final boolean mo6172s(InterfaceC2319m interfaceC2319m) {
        return interfaceC2319m.mo5952h(EnumC2307a.EPOCH_DAY);
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.f8014a;
    }
}
