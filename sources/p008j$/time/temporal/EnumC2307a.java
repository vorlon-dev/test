package p008j$.time.temporal;

import androidx.media3.common.C0104C;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'NANO_OF_SECOND' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:422)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:351)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:153)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: renamed from: j$.time.temporal.a */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes2.dex */
public final class EnumC2307a implements InterfaceC2323q {
    public static final EnumC2307a ALIGNED_DAY_OF_WEEK_IN_MONTH;
    public static final EnumC2307a ALIGNED_DAY_OF_WEEK_IN_YEAR;
    public static final EnumC2307a ALIGNED_WEEK_OF_MONTH;
    public static final EnumC2307a ALIGNED_WEEK_OF_YEAR;
    public static final EnumC2307a AMPM_OF_DAY;
    public static final EnumC2307a CLOCK_HOUR_OF_AMPM;
    public static final EnumC2307a CLOCK_HOUR_OF_DAY;
    public static final EnumC2307a DAY_OF_MONTH;
    public static final EnumC2307a DAY_OF_WEEK;
    public static final EnumC2307a DAY_OF_YEAR;
    public static final EnumC2307a EPOCH_DAY;
    public static final EnumC2307a ERA;
    public static final EnumC2307a HOUR_OF_AMPM;
    public static final EnumC2307a HOUR_OF_DAY;
    public static final EnumC2307a INSTANT_SECONDS;
    public static final EnumC2307a MICRO_OF_DAY;
    public static final EnumC2307a MICRO_OF_SECOND;
    public static final EnumC2307a MILLI_OF_DAY;
    public static final EnumC2307a MILLI_OF_SECOND;
    public static final EnumC2307a MINUTE_OF_DAY;
    public static final EnumC2307a MINUTE_OF_HOUR;
    public static final EnumC2307a MONTH_OF_YEAR;
    public static final EnumC2307a NANO_OF_DAY;
    public static final EnumC2307a NANO_OF_SECOND;
    public static final EnumC2307a OFFSET_SECONDS;
    public static final EnumC2307a PROLEPTIC_MONTH;
    public static final EnumC2307a SECOND_OF_DAY;
    public static final EnumC2307a SECOND_OF_MINUTE;
    public static final EnumC2307a YEAR;
    public static final EnumC2307a YEAR_OF_ERA;

    /* JADX INFO: renamed from: c */
    public static final /* synthetic */ EnumC2307a[] f8002c;

    /* JADX INFO: renamed from: a */
    public final String f8003a;

    /* JADX INFO: renamed from: b */
    public final C2326t f8004b;

    static {
        ChronoUnit chronoUnit = ChronoUnit.NANOS;
        ChronoUnit chronoUnit2 = ChronoUnit.SECONDS;
        EnumC2307a enumC2307a = new EnumC2307a("NANO_OF_SECOND", 0, "NanoOfSecond", chronoUnit, chronoUnit2, C2326t.m6178f(0L, 999999999L));
        NANO_OF_SECOND = enumC2307a;
        ChronoUnit chronoUnit3 = ChronoUnit.DAYS;
        EnumC2307a enumC2307a2 = new EnumC2307a("NANO_OF_DAY", 1, "NanoOfDay", chronoUnit, chronoUnit3, C2326t.m6178f(0L, 86399999999999L));
        NANO_OF_DAY = enumC2307a2;
        ChronoUnit chronoUnit4 = ChronoUnit.MICROS;
        EnumC2307a enumC2307a3 = new EnumC2307a("MICRO_OF_SECOND", 2, "MicroOfSecond", chronoUnit4, chronoUnit2, C2326t.m6178f(0L, 999999L));
        MICRO_OF_SECOND = enumC2307a3;
        EnumC2307a enumC2307a4 = new EnumC2307a("MICRO_OF_DAY", 3, "MicroOfDay", chronoUnit4, chronoUnit3, C2326t.m6178f(0L, 86399999999L));
        MICRO_OF_DAY = enumC2307a4;
        ChronoUnit chronoUnit5 = ChronoUnit.MILLIS;
        EnumC2307a enumC2307a5 = new EnumC2307a("MILLI_OF_SECOND", 4, "MilliOfSecond", chronoUnit5, chronoUnit2, C2326t.m6178f(0L, 999L));
        MILLI_OF_SECOND = enumC2307a5;
        EnumC2307a enumC2307a6 = new EnumC2307a("MILLI_OF_DAY", 5, "MilliOfDay", chronoUnit5, chronoUnit3, C2326t.m6178f(0L, 86399999L));
        MILLI_OF_DAY = enumC2307a6;
        ChronoUnit chronoUnit6 = ChronoUnit.MINUTES;
        EnumC2307a enumC2307a7 = new EnumC2307a("SECOND_OF_MINUTE", 6, "SecondOfMinute", chronoUnit2, chronoUnit6, C2326t.m6178f(0L, 59L), 0);
        SECOND_OF_MINUTE = enumC2307a7;
        EnumC2307a enumC2307a8 = new EnumC2307a("SECOND_OF_DAY", 7, "SecondOfDay", chronoUnit2, chronoUnit3, C2326t.m6178f(0L, 86399L));
        SECOND_OF_DAY = enumC2307a8;
        ChronoUnit chronoUnit7 = ChronoUnit.HOURS;
        EnumC2307a enumC2307a9 = new EnumC2307a("MINUTE_OF_HOUR", 8, "MinuteOfHour", chronoUnit6, chronoUnit7, C2326t.m6178f(0L, 59L), 0);
        MINUTE_OF_HOUR = enumC2307a9;
        EnumC2307a enumC2307a10 = new EnumC2307a("MINUTE_OF_DAY", 9, "MinuteOfDay", chronoUnit6, chronoUnit3, C2326t.m6178f(0L, 1439L));
        MINUTE_OF_DAY = enumC2307a10;
        ChronoUnit chronoUnit8 = ChronoUnit.HALF_DAYS;
        EnumC2307a enumC2307a11 = new EnumC2307a("HOUR_OF_AMPM", 10, "HourOfAmPm", chronoUnit7, chronoUnit8, C2326t.m6178f(0L, 11L));
        HOUR_OF_AMPM = enumC2307a11;
        EnumC2307a enumC2307a12 = new EnumC2307a("CLOCK_HOUR_OF_AMPM", 11, "ClockHourOfAmPm", chronoUnit7, chronoUnit8, C2326t.m6178f(1L, 12L));
        CLOCK_HOUR_OF_AMPM = enumC2307a12;
        EnumC2307a enumC2307a13 = new EnumC2307a("HOUR_OF_DAY", 12, "HourOfDay", chronoUnit7, chronoUnit3, C2326t.m6178f(0L, 23L), 0);
        HOUR_OF_DAY = enumC2307a13;
        EnumC2307a enumC2307a14 = new EnumC2307a("CLOCK_HOUR_OF_DAY", 13, "ClockHourOfDay", chronoUnit7, chronoUnit3, C2326t.m6178f(1L, 24L));
        CLOCK_HOUR_OF_DAY = enumC2307a14;
        EnumC2307a enumC2307a15 = new EnumC2307a("AMPM_OF_DAY", 14, "AmPmOfDay", chronoUnit8, chronoUnit3, C2326t.m6178f(0L, 1L), 0);
        AMPM_OF_DAY = enumC2307a15;
        ChronoUnit chronoUnit9 = ChronoUnit.WEEKS;
        EnumC2307a enumC2307a16 = new EnumC2307a("DAY_OF_WEEK", 15, "DayOfWeek", chronoUnit3, chronoUnit9, C2326t.m6178f(1L, 7L), 0);
        DAY_OF_WEEK = enumC2307a16;
        EnumC2307a enumC2307a17 = new EnumC2307a("ALIGNED_DAY_OF_WEEK_IN_MONTH", 16, "AlignedDayOfWeekInMonth", chronoUnit3, chronoUnit9, C2326t.m6178f(1L, 7L));
        ALIGNED_DAY_OF_WEEK_IN_MONTH = enumC2307a17;
        EnumC2307a enumC2307a18 = new EnumC2307a("ALIGNED_DAY_OF_WEEK_IN_YEAR", 17, "AlignedDayOfWeekInYear", chronoUnit3, chronoUnit9, C2326t.m6178f(1L, 7L));
        ALIGNED_DAY_OF_WEEK_IN_YEAR = enumC2307a18;
        ChronoUnit chronoUnit10 = ChronoUnit.MONTHS;
        EnumC2307a enumC2307a19 = new EnumC2307a("DAY_OF_MONTH", 18, "DayOfMonth", chronoUnit3, chronoUnit10, C2326t.m6179g(28L, 31L), 0);
        DAY_OF_MONTH = enumC2307a19;
        ChronoUnit chronoUnit11 = ChronoUnit.YEARS;
        EnumC2307a enumC2307a20 = new EnumC2307a("DAY_OF_YEAR", 19, "DayOfYear", chronoUnit3, chronoUnit11, C2326t.m6179g(365L, 366L));
        DAY_OF_YEAR = enumC2307a20;
        ChronoUnit chronoUnit12 = ChronoUnit.FOREVER;
        EnumC2307a enumC2307a21 = new EnumC2307a("EPOCH_DAY", 20, "EpochDay", chronoUnit3, chronoUnit12, C2326t.m6178f(-365243219162L, 365241780471L));
        EPOCH_DAY = enumC2307a21;
        EnumC2307a enumC2307a22 = new EnumC2307a("ALIGNED_WEEK_OF_MONTH", 21, "AlignedWeekOfMonth", chronoUnit9, chronoUnit10, C2326t.m6179g(4L, 5L));
        ALIGNED_WEEK_OF_MONTH = enumC2307a22;
        EnumC2307a enumC2307a23 = new EnumC2307a("ALIGNED_WEEK_OF_YEAR", 22, "AlignedWeekOfYear", chronoUnit9, chronoUnit11, C2326t.m6178f(1L, 53L));
        ALIGNED_WEEK_OF_YEAR = enumC2307a23;
        EnumC2307a enumC2307a24 = new EnumC2307a("MONTH_OF_YEAR", 23, "MonthOfYear", chronoUnit10, chronoUnit11, C2326t.m6178f(1L, 12L), 0);
        MONTH_OF_YEAR = enumC2307a24;
        EnumC2307a enumC2307a25 = new EnumC2307a("PROLEPTIC_MONTH", 24, "ProlepticMonth", chronoUnit10, chronoUnit12, C2326t.m6178f(-11999999988L, 11999999999L));
        PROLEPTIC_MONTH = enumC2307a25;
        EnumC2307a enumC2307a26 = new EnumC2307a("YEAR_OF_ERA", 25, "YearOfEra", chronoUnit11, chronoUnit12, C2326t.m6179g(999999999L, C0104C.NANOS_PER_SECOND));
        YEAR_OF_ERA = enumC2307a26;
        EnumC2307a enumC2307a27 = new EnumC2307a("YEAR", 26, "Year", chronoUnit11, chronoUnit12, C2326t.m6178f(-999999999L, 999999999L), 0);
        YEAR = enumC2307a27;
        EnumC2307a enumC2307a28 = new EnumC2307a("ERA", 27, "Era", ChronoUnit.ERAS, chronoUnit12, C2326t.m6178f(0L, 1L), 0);
        ERA = enumC2307a28;
        EnumC2307a enumC2307a29 = new EnumC2307a("INSTANT_SECONDS", 28, "InstantSeconds", chronoUnit2, chronoUnit12, C2326t.m6178f(Long.MIN_VALUE, Long.MAX_VALUE));
        INSTANT_SECONDS = enumC2307a29;
        EnumC2307a enumC2307a30 = new EnumC2307a("OFFSET_SECONDS", 29, "OffsetSeconds", chronoUnit2, chronoUnit12, C2326t.m6178f(-64800L, 64800L));
        OFFSET_SECONDS = enumC2307a30;
        f8002c = new EnumC2307a[]{enumC2307a, enumC2307a2, enumC2307a3, enumC2307a4, enumC2307a5, enumC2307a6, enumC2307a7, enumC2307a8, enumC2307a9, enumC2307a10, enumC2307a11, enumC2307a12, enumC2307a13, enumC2307a14, enumC2307a15, enumC2307a16, enumC2307a17, enumC2307a18, enumC2307a19, enumC2307a20, enumC2307a21, enumC2307a22, enumC2307a23, enumC2307a24, enumC2307a25, enumC2307a26, enumC2307a27, enumC2307a28, enumC2307a29, enumC2307a30};
    }

    public EnumC2307a(String str, int i, String str2, ChronoUnit chronoUnit, ChronoUnit chronoUnit2, C2326t c2326t) {
        super(str, i);
        this.f8003a = str2;
        this.f8004b = c2326t;
    }

    public static EnumC2307a valueOf(String str) {
        return (EnumC2307a) Enum.valueOf(EnumC2307a.class, str);
    }

    public static EnumC2307a[] values() {
        return (EnumC2307a[]) f8002c.clone();
    }

    @Override // p008j$.time.temporal.InterfaceC2323q
    /* JADX INFO: renamed from: F */
    public final C2326t mo6166F(InterfaceC2319m interfaceC2319m) {
        return interfaceC2319m.mo5967l(this);
    }

    @Override // p008j$.time.temporal.InterfaceC2323q
    /* JADX INFO: renamed from: N */
    public final C2326t mo6167N() {
        return this.f8004b;
    }

    @Override // p008j$.time.temporal.InterfaceC2323q
    /* JADX INFO: renamed from: V */
    public final long mo6168V(InterfaceC2319m interfaceC2319m) {
        return interfaceC2319m.mo5953i(this);
    }

    @Override // p008j$.time.temporal.InterfaceC2323q
    /* JADX INFO: renamed from: b0 */
    public final InterfaceC2318l mo6169b0(InterfaceC2318l interfaceC2318l, long j) {
        return interfaceC2318l.mo5948c(j, this);
    }

    /* JADX INFO: renamed from: d0 */
    public final void m6170d0(long j) {
        this.f8004b.m6181b(j, this);
    }

    /* JADX INFO: renamed from: e0 */
    public final boolean m6171e0() {
        return ordinal() < DAY_OF_WEEK.ordinal();
    }

    @Override // p008j$.time.temporal.InterfaceC2323q
    public final boolean isDateBased() {
        return ordinal() >= DAY_OF_WEEK.ordinal() && ordinal() <= ERA.ordinal();
    }

    @Override // p008j$.time.temporal.InterfaceC2323q
    /* JADX INFO: renamed from: s */
    public final boolean mo6172s(InterfaceC2319m interfaceC2319m) {
        return interfaceC2319m.mo5952h(this);
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.f8003a;
    }

    public EnumC2307a(String str, int i, String str2, ChronoUnit chronoUnit, ChronoUnit chronoUnit2, C2326t c2326t, int i2) {
        super(str, i);
        this.f8003a = str2;
        this.f8004b = c2326t;
    }
}
