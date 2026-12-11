package p008j$.time.temporal;

import p008j$.time.C2267e;

/* JADX INFO: renamed from: j$.time.temporal.h */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes2.dex */
public enum EnumC2314h implements TemporalUnit {
    WEEK_BASED_YEARS(0),
    QUARTER_YEARS(1);


    /* JADX INFO: renamed from: a */
    public final String f8009a;

    static {
        C2267e.m6070F(31556952L, 0);
        C2267e.m6070F(7889238L, 0);
    }

    EnumC2314h(int i) {
        this.f8009a = str;
    }

    @Override // p008j$.time.temporal.TemporalUnit
    /* JADX INFO: renamed from: s */
    public final InterfaceC2318l mo6165s(InterfaceC2318l interfaceC2318l, long j) {
        int i = AbstractC2308b.f8005a[ordinal()];
        if (i == 1) {
            EnumC2313g enumC2313g = AbstractC2315i.f8012c;
            return interfaceC2318l.mo5948c(Math.addExact(interfaceC2318l.mo5951g(enumC2313g), j), enumC2313g);
        }
        if (i == 2) {
            return interfaceC2318l.mo5949d(j / 4, ChronoUnit.YEARS).mo5949d((j % 4) * 3, ChronoUnit.MONTHS);
        }
        throw new IllegalStateException("Unreachable");
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.f8009a;
    }
}
