package p008j$.time.temporal;

import androidx.media3.common.C0104C;
import p008j$.time.C2267e;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes2.dex */
public enum ChronoUnit implements TemporalUnit {
    NANOS(0),
    MICROS(1),
    MILLIS(2),
    SECONDS(3),
    MINUTES(4),
    HOURS(5),
    HALF_DAYS(6),
    DAYS(7),
    WEEKS(8),
    MONTHS(9),
    YEARS(10),
    DECADES(11),
    CENTURIES(12),
    MILLENNIA(13),
    ERAS(14),
    FOREVER(15);


    /* JADX INFO: renamed from: a */
    public final String f8001a;

    static {
        C2267e.m6071K(1L);
        C2267e.m6071K(1000L);
        C2267e.m6071K(1000000L);
        C2267e.m6070F(1L, 0);
        C2267e.m6070F(60L, 0);
        C2267e.m6070F(3600L, 0);
        C2267e.m6070F(43200L, 0);
        C2267e.m6070F(86400L, 0);
        C2267e.m6070F(604800L, 0);
        C2267e.m6070F(2629746L, 0);
        C2267e.m6070F(31556952L, 0);
        C2267e.m6070F(315569520L, 0);
        C2267e.m6070F(3155695200L, 0);
        C2267e.m6070F(31556952000L, 0);
        C2267e.m6070F(31556952000000000L, 0);
        C2267e.m6070F(Math.addExact(Long.MAX_VALUE, Math.floorDiv(999999999L, C0104C.NANOS_PER_SECOND)), (int) Math.floorMod(999999999L, C0104C.NANOS_PER_SECOND));
    }

    ChronoUnit(int i) {
        this.f8001a = str;
    }

    @Override // p008j$.time.temporal.TemporalUnit
    /* JADX INFO: renamed from: s */
    public final InterfaceC2318l mo6165s(InterfaceC2318l interfaceC2318l, long j) {
        return interfaceC2318l.mo5949d(j, this);
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.f8001a;
    }
}
