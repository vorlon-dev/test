package p008j$.time.format;

import io.ktor.util.date.GMTDateParser;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import p008j$.nio.file.C2224y;
import p008j$.time.C2331y;
import p008j$.time.chrono.InterfaceC2251l;
import p008j$.time.temporal.AbstractC2315i;
import p008j$.time.temporal.AbstractC2317k;
import p008j$.time.temporal.EnumC2307a;
import p008j$.time.temporal.EnumC2313g;
import p008j$.time.temporal.InterfaceC2323q;

/* JADX INFO: renamed from: j$.time.format.o */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes2.dex */
public final class C2283o {

    /* JADX INFO: renamed from: f */
    public static final C2331y f7934f = new C2331y(1);

    /* JADX INFO: renamed from: a */
    public C2283o f7935a;

    /* JADX INFO: renamed from: b */
    public final C2283o f7936b;

    /* JADX INFO: renamed from: c */
    public final List f7937c;

    /* JADX INFO: renamed from: d */
    public final boolean f7938d;

    /* JADX INFO: renamed from: e */
    public int f7939e;

    static {
        HashMap map = new HashMap();
        map.put('G', EnumC2307a.ERA);
        map.put('y', EnumC2307a.YEAR_OF_ERA);
        map.put('u', EnumC2307a.YEAR);
        EnumC2313g enumC2313g = AbstractC2315i.f8010a;
        map.put('Q', enumC2313g);
        map.put('q', enumC2313g);
        Character chValueOf = Character.valueOf(GMTDateParser.MONTH);
        EnumC2307a enumC2307a = EnumC2307a.MONTH_OF_YEAR;
        map.put(chValueOf, enumC2307a);
        map.put('L', enumC2307a);
        map.put('D', EnumC2307a.DAY_OF_YEAR);
        map.put(Character.valueOf(GMTDateParser.DAY_OF_MONTH), EnumC2307a.DAY_OF_MONTH);
        map.put('F', EnumC2307a.ALIGNED_DAY_OF_WEEK_IN_MONTH);
        EnumC2307a enumC2307a2 = EnumC2307a.DAY_OF_WEEK;
        map.put('E', enumC2307a2);
        map.put('c', enumC2307a2);
        map.put('e', enumC2307a2);
        map.put('a', EnumC2307a.AMPM_OF_DAY);
        map.put('H', EnumC2307a.HOUR_OF_DAY);
        map.put('k', EnumC2307a.CLOCK_HOUR_OF_DAY);
        map.put('K', EnumC2307a.HOUR_OF_AMPM);
        map.put(Character.valueOf(GMTDateParser.HOURS), EnumC2307a.CLOCK_HOUR_OF_AMPM);
        map.put(Character.valueOf(GMTDateParser.MINUTES), EnumC2307a.MINUTE_OF_HOUR);
        map.put(Character.valueOf(GMTDateParser.SECONDS), EnumC2307a.SECOND_OF_MINUTE);
        EnumC2307a enumC2307a3 = EnumC2307a.NANO_OF_SECOND;
        map.put('S', enumC2307a3);
        map.put('A', EnumC2307a.MILLI_OF_DAY);
        map.put('n', enumC2307a3);
        map.put('N', EnumC2307a.NANO_OF_DAY);
        map.put('g', AbstractC2317k.f8017a);
    }

    public C2283o() {
        this.f7935a = this;
        this.f7937c = new ArrayList();
        this.f7939e = -1;
        this.f7936b = null;
        this.f7938d = false;
    }

    /* JADX INFO: renamed from: a */
    public final void m6090a(DateTimeFormatter dateTimeFormatter) {
        Objects.requireNonNull(dateTimeFormatter, "formatter");
        C2272d c2272d = dateTimeFormatter.f7896a;
        if (c2272d.f7906b) {
            c2272d = new C2272d(c2272d.f7905a, false);
        }
        m6091b(c2272d);
    }

    /* JADX INFO: renamed from: b */
    public final int m6091b(InterfaceC2273e interfaceC2273e) {
        Objects.requireNonNull(interfaceC2273e, "pp");
        C2283o c2283o = this.f7935a;
        c2283o.getClass();
        ((ArrayList) c2283o.f7937c).add(interfaceC2273e);
        C2283o c2283o2 = this.f7935a;
        c2283o2.f7939e = -1;
        return ((ArrayList) c2283o2.f7937c).size() - 1;
    }

    /* JADX INFO: renamed from: c */
    public final void m6092c(char c) {
        m6091b(new C2271c(c));
    }

    /* JADX INFO: renamed from: d */
    public final void m6093d(String str) {
        if (str.isEmpty()) {
            return;
        }
        if (str.length() == 1) {
            m6091b(new C2271c(str.charAt(0)));
        } else {
            m6091b(new C2281m(str));
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m6094e(EnumC2307a enumC2307a, Map map) {
        Objects.requireNonNull(enumC2307a, "field");
        LinkedHashMap linkedHashMap = new LinkedHashMap(map);
        EnumC2292x enumC2292x = EnumC2292x.FULL;
        m6091b(new C2282n(enumC2307a, enumC2292x, new C2269a(new C2224y(Collections.singletonMap(enumC2292x, linkedHashMap)))));
    }

    /* JADX INFO: renamed from: f */
    public final void m6095f(C2276h c2276h) {
        C2276h c2276hMo6077b;
        C2283o c2283o = this.f7935a;
        int i = c2283o.f7939e;
        if (i < 0) {
            c2283o.f7939e = m6091b(c2276h);
            return;
        }
        C2276h c2276h2 = (C2276h) ((ArrayList) c2283o.f7937c).get(i);
        int i2 = c2276h.f7913b;
        int i3 = c2276h.f7914c;
        if (i2 == i3 && c2276h.f7915d == EnumC2291w.NOT_NEGATIVE) {
            c2276hMo6077b = c2276h2.mo6078c(i3);
            m6091b(c2276h.mo6077b());
            this.f7935a.f7939e = i;
        } else {
            c2276hMo6077b = c2276h2.mo6077b();
            this.f7935a.f7939e = m6091b(c2276h);
        }
        ((ArrayList) this.f7935a.f7937c).set(i, c2276hMo6077b);
    }

    /* JADX INFO: renamed from: g */
    public final void m6096g(InterfaceC2323q interfaceC2323q, int i) {
        Objects.requireNonNull(interfaceC2323q, "field");
        if (i >= 1 && i <= 19) {
            m6095f(new C2276h(interfaceC2323q, i, i, EnumC2291w.NOT_NEGATIVE));
        } else {
            throw new IllegalArgumentException("The width must be from 1 to 19 inclusive but was " + i);
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m6097h(InterfaceC2323q interfaceC2323q, int i, int i2, EnumC2291w enumC2291w) {
        if (i == i2 && enumC2291w == EnumC2291w.NOT_NEGATIVE) {
            m6096g(interfaceC2323q, i2);
            return;
        }
        Objects.requireNonNull(interfaceC2323q, "field");
        Objects.requireNonNull(enumC2291w, "signStyle");
        if (i < 1 || i > 19) {
            throw new IllegalArgumentException("The minimum width must be from 1 to 19 inclusive but was " + i);
        }
        if (i2 < 1 || i2 > 19) {
            throw new IllegalArgumentException("The maximum width must be from 1 to 19 inclusive but was " + i2);
        }
        if (i2 >= i) {
            m6095f(new C2276h(interfaceC2323q, i, i2, enumC2291w));
            return;
        }
        throw new IllegalArgumentException("The maximum width must exceed or equal the minimum width but " + i2 + " < " + i);
    }

    /* JADX INFO: renamed from: i */
    public final void m6098i() {
        C2283o c2283o = this.f7935a;
        if (c2283o.f7936b == null) {
            throw new IllegalStateException("Cannot call optionalEnd() as there was no previous call to optionalStart()");
        }
        int size = ((ArrayList) c2283o.f7937c).size();
        C2283o c2283o2 = this.f7935a;
        if (size <= 0) {
            this.f7935a = c2283o2.f7936b;
            return;
        }
        C2272d c2272d = new C2272d(c2283o2.f7937c, c2283o2.f7938d);
        this.f7935a = this.f7935a.f7936b;
        m6091b(c2272d);
    }

    /* JADX INFO: renamed from: j */
    public final void m6099j() {
        C2283o c2283o = this.f7935a;
        c2283o.f7939e = -1;
        this.f7935a = new C2283o(c2283o);
    }

    /* JADX INFO: renamed from: k */
    public final DateTimeFormatter m6100k(EnumC2290v enumC2290v, InterfaceC2251l interfaceC2251l) {
        return m6101l(Locale.getDefault(), enumC2290v, interfaceC2251l);
    }

    /* JADX INFO: renamed from: l */
    public final DateTimeFormatter m6101l(Locale locale, EnumC2290v enumC2290v, InterfaceC2251l interfaceC2251l) {
        Objects.requireNonNull(locale, "locale");
        while (this.f7935a.f7936b != null) {
            m6098i();
        }
        C2272d c2272d = new C2272d(this.f7937c, false);
        C2288t c2288t = C2288t.f7951a;
        return new DateTimeFormatter(c2272d, locale, enumC2290v, interfaceC2251l);
    }

    public C2283o(C2283o c2283o) {
        this.f7935a = this;
        this.f7937c = new ArrayList();
        this.f7939e = -1;
        this.f7936b = c2283o;
        this.f7938d = true;
    }
}
