package p008j$.time;

import p008j$.nio.file.C2207k;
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
/* JADX INFO: renamed from: j$.time.d */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes2.dex */
public final class EnumC2266d implements InterfaceC2319m, InterfaceC2320n {
    public static final EnumC2266d FRIDAY;
    public static final EnumC2266d MONDAY;
    public static final EnumC2266d SATURDAY;
    public static final EnumC2266d SUNDAY;
    public static final EnumC2266d THURSDAY;
    public static final EnumC2266d TUESDAY;
    public static final EnumC2266d WEDNESDAY;

    /* JADX INFO: renamed from: a */
    public static final EnumC2266d[] f7888a;

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ EnumC2266d[] f7889b;

    static {
        EnumC2266d enumC2266d = new EnumC2266d("MONDAY", 0);
        MONDAY = enumC2266d;
        EnumC2266d enumC2266d2 = new EnumC2266d("TUESDAY", 1);
        TUESDAY = enumC2266d2;
        EnumC2266d enumC2266d3 = new EnumC2266d("WEDNESDAY", 2);
        WEDNESDAY = enumC2266d3;
        EnumC2266d enumC2266d4 = new EnumC2266d("THURSDAY", 3);
        THURSDAY = enumC2266d4;
        EnumC2266d enumC2266d5 = new EnumC2266d("FRIDAY", 4);
        FRIDAY = enumC2266d5;
        EnumC2266d enumC2266d6 = new EnumC2266d("SATURDAY", 5);
        SATURDAY = enumC2266d6;
        EnumC2266d enumC2266d7 = new EnumC2266d("SUNDAY", 6);
        SUNDAY = enumC2266d7;
        f7889b = new EnumC2266d[]{enumC2266d, enumC2266d2, enumC2266d3, enumC2266d4, enumC2266d5, enumC2266d6, enumC2266d7};
        f7888a = values();
    }

    /* JADX INFO: renamed from: s */
    public static EnumC2266d m6069s(int i) {
        if (i >= 1 && i <= 7) {
            return f7888a[i - 1];
        }
        C2207k.m5928b("Invalid value for DayOfWeek: ", i);
        return null;
    }

    public static EnumC2266d valueOf(String str) {
        return (EnumC2266d) Enum.valueOf(EnumC2266d.class, str);
    }

    public static EnumC2266d[] values() {
        return (EnumC2266d[]) f7889b.clone();
    }

    @Override // p008j$.time.temporal.InterfaceC2319m
    /* JADX INFO: renamed from: b */
    public final Object mo5947b(C2331y c2331y) {
        return c2331y == AbstractC2324r.f8022c ? ChronoUnit.DAYS : super.mo5947b(c2331y);
    }

    @Override // p008j$.time.temporal.InterfaceC2320n
    /* JADX INFO: renamed from: e */
    public final InterfaceC2318l mo5950e(InterfaceC2318l interfaceC2318l) {
        return interfaceC2318l.mo5948c(getValue(), EnumC2307a.DAY_OF_WEEK);
    }

    @Override // p008j$.time.temporal.InterfaceC2319m
    /* JADX INFO: renamed from: g */
    public final int mo5951g(InterfaceC2323q interfaceC2323q) {
        return interfaceC2323q == EnumC2307a.DAY_OF_WEEK ? getValue() : super.mo5951g(interfaceC2323q);
    }

    public final int getValue() {
        return ordinal() + 1;
    }

    @Override // p008j$.time.temporal.InterfaceC2319m
    /* JADX INFO: renamed from: h */
    public final boolean mo5952h(InterfaceC2323q interfaceC2323q) {
        if (interfaceC2323q instanceof EnumC2307a) {
            return interfaceC2323q == EnumC2307a.DAY_OF_WEEK;
        }
        return interfaceC2323q != null && interfaceC2323q.mo6172s(this);
    }

    @Override // p008j$.time.temporal.InterfaceC2319m
    /* JADX INFO: renamed from: i */
    public final long mo5953i(InterfaceC2323q interfaceC2323q) {
        if (interfaceC2323q == EnumC2307a.DAY_OF_WEEK) {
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
        return interfaceC2323q == EnumC2307a.DAY_OF_WEEK ? interfaceC2323q.mo6167N() : super.mo5967l(interfaceC2323q);
    }
}
