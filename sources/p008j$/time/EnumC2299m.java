package p008j$.time;

import p008j$.nio.file.C2207k;
import p008j$.time.chrono.C2258s;
import p008j$.time.chrono.InterfaceC2251l;
import p008j$.time.temporal.AbstractC2324r;
import p008j$.time.temporal.C2325s;
import p008j$.time.temporal.C2326t;
import p008j$.time.temporal.ChronoUnit;
import p008j$.time.temporal.EnumC2307a;
import p008j$.time.temporal.InterfaceC2318l;
import p008j$.time.temporal.InterfaceC2319m;
import p008j$.time.temporal.InterfaceC2320n;
import p008j$.time.temporal.InterfaceC2323q;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: j$.time.m */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes2.dex */
public final class EnumC2299m implements InterfaceC2319m, InterfaceC2320n {
    public static final EnumC2299m APRIL;
    public static final EnumC2299m AUGUST;
    public static final EnumC2299m DECEMBER;
    public static final EnumC2299m FEBRUARY;
    public static final EnumC2299m JANUARY;
    public static final EnumC2299m JULY;
    public static final EnumC2299m JUNE;
    public static final EnumC2299m MARCH;
    public static final EnumC2299m MAY;
    public static final EnumC2299m NOVEMBER;
    public static final EnumC2299m OCTOBER;
    public static final EnumC2299m SEPTEMBER;

    /* JADX INFO: renamed from: a */
    public static final EnumC2299m[] f7982a;

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ EnumC2299m[] f7983b;

    static {
        EnumC2299m enumC2299m = new EnumC2299m("JANUARY", 0);
        JANUARY = enumC2299m;
        EnumC2299m enumC2299m2 = new EnumC2299m("FEBRUARY", 1);
        FEBRUARY = enumC2299m2;
        EnumC2299m enumC2299m3 = new EnumC2299m("MARCH", 2);
        MARCH = enumC2299m3;
        EnumC2299m enumC2299m4 = new EnumC2299m("APRIL", 3);
        APRIL = enumC2299m4;
        EnumC2299m enumC2299m5 = new EnumC2299m("MAY", 4);
        MAY = enumC2299m5;
        EnumC2299m enumC2299m6 = new EnumC2299m("JUNE", 5);
        JUNE = enumC2299m6;
        EnumC2299m enumC2299m7 = new EnumC2299m("JULY", 6);
        JULY = enumC2299m7;
        EnumC2299m enumC2299m8 = new EnumC2299m("AUGUST", 7);
        AUGUST = enumC2299m8;
        EnumC2299m enumC2299m9 = new EnumC2299m("SEPTEMBER", 8);
        SEPTEMBER = enumC2299m9;
        EnumC2299m enumC2299m10 = new EnumC2299m("OCTOBER", 9);
        OCTOBER = enumC2299m10;
        EnumC2299m enumC2299m11 = new EnumC2299m("NOVEMBER", 10);
        NOVEMBER = enumC2299m11;
        EnumC2299m enumC2299m12 = new EnumC2299m("DECEMBER", 11);
        DECEMBER = enumC2299m12;
        f7983b = new EnumC2299m[]{enumC2299m, enumC2299m2, enumC2299m3, enumC2299m4, enumC2299m5, enumC2299m6, enumC2299m7, enumC2299m8, enumC2299m9, enumC2299m10, enumC2299m11, enumC2299m12};
        f7982a = values();
    }

    /* JADX INFO: renamed from: N */
    public static EnumC2299m m6157N(int i) {
        if (i >= 1 && i <= 12) {
            return f7982a[i - 1];
        }
        C2207k.m5928b("Invalid value for MonthOfYear: ", i);
        return null;
    }

    public static EnumC2299m valueOf(String str) {
        return (EnumC2299m) Enum.valueOf(EnumC2299m.class, str);
    }

    public static EnumC2299m[] values() {
        return (EnumC2299m[]) f7983b.clone();
    }

    /* JADX INFO: renamed from: F */
    public final int m6158F(boolean z) {
        int i = AbstractC2298l.f7981a[ordinal()];
        if (i != 1) {
            return (i == 2 || i == 3 || i == 4 || i == 5) ? 30 : 31;
        }
        return z ? 29 : 28;
    }

    /* JADX INFO: renamed from: K */
    public final int m6159K() {
        int i = AbstractC2298l.f7981a[ordinal()];
        if (i != 1) {
            return (i == 2 || i == 3 || i == 4 || i == 5) ? 30 : 31;
        }
        return 29;
    }

    @Override // p008j$.time.temporal.InterfaceC2319m
    /* JADX INFO: renamed from: b */
    public final Object mo5947b(C2331y c2331y) {
        if (c2331y == AbstractC2324r.f8021b) {
            return C2258s.f7872c;
        }
        return c2331y == AbstractC2324r.f8022c ? ChronoUnit.MONTHS : super.mo5947b(c2331y);
    }

    @Override // p008j$.time.temporal.InterfaceC2320n
    /* JADX INFO: renamed from: e */
    public final InterfaceC2318l mo5950e(InterfaceC2318l interfaceC2318l) {
        if (InterfaceC2251l.m6048r(interfaceC2318l).equals(C2258s.f7872c)) {
            return interfaceC2318l.mo5948c(getValue(), EnumC2307a.MONTH_OF_YEAR);
        }
        C2207k.m5933g("Adjustment only supported on ISO date-time");
        return null;
    }

    @Override // p008j$.time.temporal.InterfaceC2319m
    /* JADX INFO: renamed from: g */
    public final int mo5951g(InterfaceC2323q interfaceC2323q) {
        return interfaceC2323q == EnumC2307a.MONTH_OF_YEAR ? getValue() : super.mo5951g(interfaceC2323q);
    }

    public final int getValue() {
        return ordinal() + 1;
    }

    @Override // p008j$.time.temporal.InterfaceC2319m
    /* JADX INFO: renamed from: h */
    public final boolean mo5952h(InterfaceC2323q interfaceC2323q) {
        if (interfaceC2323q instanceof EnumC2307a) {
            return interfaceC2323q == EnumC2307a.MONTH_OF_YEAR;
        }
        return interfaceC2323q != null && interfaceC2323q.mo6172s(this);
    }

    @Override // p008j$.time.temporal.InterfaceC2319m
    /* JADX INFO: renamed from: i */
    public final long mo5953i(InterfaceC2323q interfaceC2323q) {
        if (interfaceC2323q == EnumC2307a.MONTH_OF_YEAR) {
            return getValue();
        }
        if (interfaceC2323q instanceof EnumC2307a) {
            throw new C2325s(AbstractC2229c.m5997a("Unsupported field: ", interfaceC2323q));
        }
        return interfaceC2323q.mo6168V(this);
    }

    @Override // p008j$.time.temporal.InterfaceC2319m
    /* JADX INFO: renamed from: l */
    public final C2326t mo5967l(InterfaceC2323q interfaceC2323q) {
        return interfaceC2323q == EnumC2307a.MONTH_OF_YEAR ? interfaceC2323q.mo6167N() : super.mo5967l(interfaceC2323q);
    }

    /* JADX INFO: renamed from: s */
    public final int m6160s(boolean z) {
        switch (AbstractC2298l.f7981a[ordinal()]) {
            case 1:
                return 32;
            case 2:
                return (z ? 1 : 0) + 91;
            case 3:
                return (z ? 1 : 0) + 152;
            case 4:
                return (z ? 1 : 0) + 244;
            case 5:
                return (z ? 1 : 0) + 305;
            case 6:
                return 1;
            case 7:
                return (z ? 1 : 0) + 60;
            case 8:
                return (z ? 1 : 0) + 121;
            case 9:
                return (z ? 1 : 0) + 182;
            case 10:
                return (z ? 1 : 0) + 213;
            case 11:
                return (z ? 1 : 0) + 274;
            default:
                return (z ? 1 : 0) + 335;
        }
    }
}
