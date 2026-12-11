package p008j$.time.chrono;

import androidx.media3.extractor.text.ttml.TtmlNode;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.ServiceConfigurationError;
import java.util.ServiceLoader;
import java.util.concurrent.ConcurrentHashMap;
import p008j$.nio.file.C2207k;
import p008j$.time.C2228b;
import p008j$.time.C2297k;
import p008j$.time.Instant;
import p008j$.time.LocalDateTime;
import p008j$.time.ZoneId;
import p008j$.time.format.EnumC2290v;
import p008j$.time.temporal.AbstractC2324r;
import p008j$.time.temporal.C2326t;
import p008j$.time.temporal.EnumC2307a;
import p008j$.time.temporal.InterfaceC2319m;

/* JADX INFO: renamed from: j$.time.chrono.l */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes2.dex */
public interface InterfaceC2251l extends Comparable {
    /* JADX INFO: renamed from: of */
    static InterfaceC2251l m6047of(String str) {
        ConcurrentHashMap concurrentHashMap = AbstractC2230a.f7826a;
        Objects.requireNonNull(str, TtmlNode.ATTR_ID);
        while (true) {
            ConcurrentHashMap concurrentHashMap2 = AbstractC2230a.f7826a;
            InterfaceC2251l interfaceC2251l = (InterfaceC2251l) concurrentHashMap2.get(str);
            if (interfaceC2251l == null) {
                interfaceC2251l = (InterfaceC2251l) AbstractC2230a.f7827b.get(str);
            }
            if (interfaceC2251l != null) {
                return interfaceC2251l;
            }
            if (concurrentHashMap2.get("ISO") != null) {
                for (InterfaceC2251l interfaceC2251l2 : ServiceLoader.load(InterfaceC2251l.class)) {
                    if (str.equals(interfaceC2251l2.getId()) || str.equals(interfaceC2251l2.mo6017w())) {
                        return interfaceC2251l2;
                    }
                }
                C2207k.m5933g("Unknown chronology: ".concat(str));
                return null;
            }
            C2254o c2254o = C2254o.f7855l;
            c2254o.getClass();
            AbstractC2230a.m6001F(c2254o, "Hijrah-umalqura");
            C2261v c2261v = C2261v.f7876c;
            c2261v.getClass();
            AbstractC2230a.m6001F(c2261v, "Japanese");
            C2231a0 c2231a0 = C2231a0.f7828c;
            c2231a0.getClass();
            AbstractC2230a.m6001F(c2231a0, "Minguo");
            C2243g0 c2243g0 = C2243g0.f7839c;
            c2243g0.getClass();
            AbstractC2230a.m6001F(c2243g0, "ThaiBuddhist");
            try {
                for (AbstractC2230a abstractC2230a : Arrays.asList(new AbstractC2230a[0])) {
                    if (!abstractC2230a.getId().equals("ISO")) {
                        AbstractC2230a.m6001F(abstractC2230a, abstractC2230a.getId());
                    }
                }
                C2258s c2258s = C2258s.f7872c;
                c2258s.getClass();
                AbstractC2230a.m6001F(c2258s, "ISO");
            } catch (Throwable th) {
                throw new ServiceConfigurationError(th.getMessage(), th);
            }
        }
    }

    /* JADX INFO: renamed from: r */
    static InterfaceC2251l m6048r(InterfaceC2319m interfaceC2319m) {
        Objects.requireNonNull(interfaceC2319m, "temporal");
        InterfaceC2251l interfaceC2251l = (InterfaceC2251l) interfaceC2319m.mo5947b(AbstractC2324r.f8021b);
        C2258s c2258s = C2258s.f7872c;
        if (interfaceC2251l != null) {
            return interfaceC2251l;
        }
        Objects.requireNonNull(c2258s, "defaultObj");
        return c2258s;
    }

    /* JADX INFO: renamed from: D */
    C2326t mo6008D(EnumC2307a enumC2307a);

    /* JADX INFO: renamed from: E */
    List mo6009E();

    /* JADX INFO: renamed from: G */
    InterfaceC2252m mo6010G(int i);

    /* JADX INFO: renamed from: H */
    int mo6011H(InterfaceC2252m interfaceC2252m, int i);

    /* JADX INFO: renamed from: L */
    InterfaceC2232b mo6012L(InterfaceC2319m interfaceC2319m);

    /* JADX INFO: renamed from: M */
    default InterfaceC2238e mo6049M(LocalDateTime localDateTime) {
        try {
            return mo6012L(localDateTime).mo6020Q(C2297k.m6141K(localDateTime));
        } catch (C2228b e) {
            throw new C2228b("Unable to obtain ChronoLocalDateTime from TemporalAccessor: " + LocalDateTime.class, e);
        }
    }

    /* JADX INFO: renamed from: R */
    InterfaceC2232b mo6013R();

    /* JADX INFO: renamed from: W */
    InterfaceC2232b mo6014W(int i, int i2, int i3);

    /* JADX INFO: renamed from: Y */
    InterfaceC2232b mo6006Y(Map map, EnumC2290v enumC2290v);

    /* JADX INFO: renamed from: Z */
    ChronoZonedDateTime mo6015Z(Instant instant, ZoneId zoneId);

    boolean equals(Object obj);

    String getId();

    int hashCode();

    /* JADX INFO: renamed from: p */
    InterfaceC2232b mo6016p(long j);

    String toString();

    /* JADX INFO: renamed from: w */
    String mo6017w();

    /* JADX INFO: renamed from: y */
    InterfaceC2232b mo6018y(int i, int i2);
}
