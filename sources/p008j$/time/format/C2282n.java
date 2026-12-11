package p008j$.time.format;

import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import p008j$.time.chrono.C2258s;
import p008j$.time.chrono.InterfaceC2251l;
import p008j$.time.chrono.InterfaceC2252m;
import p008j$.time.temporal.AbstractC2324r;
import p008j$.time.temporal.EnumC2307a;
import p008j$.time.temporal.InterfaceC2323q;

/* JADX INFO: renamed from: j$.time.format.n */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes2.dex */
public final class C2282n implements InterfaceC2273e {

    /* JADX INFO: renamed from: a */
    public final InterfaceC2323q f7930a;

    /* JADX INFO: renamed from: b */
    public final EnumC2292x f7931b;

    /* JADX INFO: renamed from: c */
    public final C2269a f7932c;

    /* JADX INFO: renamed from: d */
    public volatile C2276h f7933d;

    public C2282n(InterfaceC2323q interfaceC2323q, EnumC2292x enumC2292x, C2269a c2269a) {
        this.f7930a = interfaceC2323q;
        this.f7931b = enumC2292x;
        this.f7932c = c2269a;
    }

    @Override // p008j$.time.format.InterfaceC2273e
    /* JADX INFO: renamed from: F */
    public final int mo6074F(C2284p c2284p, CharSequence charSequence, int i) {
        C2269a c2269a = this.f7932c;
        InterfaceC2323q interfaceC2323q = this.f7930a;
        int length = charSequence.length();
        if (i < 0 || i > length) {
            throw new IndexOutOfBoundsException();
        }
        boolean z = c2284p.f7942c;
        DateTimeFormatter dateTimeFormatter = c2284p.f7940a;
        Iterator it = null;
        EnumC2292x enumC2292x = z ? this.f7931b : null;
        InterfaceC2251l interfaceC2251l = c2284p.m6104c().f7954c;
        if (interfaceC2251l == null && (interfaceC2251l = c2284p.f7940a.f7900e) == null) {
            interfaceC2251l = C2258s.f7872c;
        }
        if (interfaceC2251l == null || interfaceC2251l == C2258s.f7872c) {
            Locale locale = dateTimeFormatter.f7897b;
            List list = (List) ((HashMap) ((Map) c2269a.f7902a.f7796c)).get(enumC2292x);
            if (list != null) {
                it = list.iterator();
            }
        } else {
            Locale locale2 = dateTimeFormatter.f7897b;
            List list2 = (List) ((HashMap) ((Map) c2269a.f7902a.f7796c)).get(enumC2292x);
            if (list2 != null) {
                it = list2.iterator();
            }
        }
        Iterator it2 = it;
        if (it2 != null) {
            while (it2.hasNext()) {
                Map.Entry entry = (Map.Entry) it2.next();
                String str = (String) entry.getKey();
                if (c2284p.m6108g(str, 0, charSequence, i, str.length())) {
                    return c2284p.m6107f(this.f7930a, ((Long) entry.getValue()).longValue(), i, str.length() + i);
                }
            }
            if (interfaceC2323q == EnumC2307a.ERA && !c2284p.f7942c) {
                for (InterfaceC2252m interfaceC2252m : interfaceC2251l.mo6009E()) {
                    String string = interfaceC2252m.toString();
                    if (c2284p.m6108g(string, 0, charSequence, i, string.length())) {
                        return c2284p.m6107f(this.f7930a, interfaceC2252m.getValue(), i, string.length() + i);
                    }
                }
            }
            if (c2284p.f7942c) {
                return ~i;
            }
        }
        if (this.f7933d == null) {
            this.f7933d = new C2276h(this.f7930a, 1, 19, EnumC2291w.NORMAL);
        }
        return this.f7933d.mo6074F(c2284p, charSequence, i);
    }

    @Override // p008j$.time.format.InterfaceC2273e
    /* JADX INFO: renamed from: s */
    public final boolean mo6075s(C2286r c2286r, StringBuilder sb) {
        String strM5943a;
        Long lM6109a = c2286r.m6109a(this.f7930a);
        DateTimeFormatter dateTimeFormatter = c2286r.f7949b;
        if (lM6109a == null) {
            return false;
        }
        InterfaceC2251l interfaceC2251l = (InterfaceC2251l) c2286r.f7948a.mo5947b(AbstractC2324r.f8021b);
        if (interfaceC2251l == null || interfaceC2251l == C2258s.f7872c) {
            C2269a c2269a = this.f7932c;
            long jLongValue = lM6109a.longValue();
            EnumC2292x enumC2292x = this.f7931b;
            Locale locale = dateTimeFormatter.f7897b;
            strM5943a = c2269a.f7902a.m5943a(jLongValue, enumC2292x);
        } else {
            C2269a c2269a2 = this.f7932c;
            long jLongValue2 = lM6109a.longValue();
            EnumC2292x enumC2292x2 = this.f7931b;
            Locale locale2 = dateTimeFormatter.f7897b;
            strM5943a = c2269a2.f7902a.m5943a(jLongValue2, enumC2292x2);
        }
        if (strM5943a != null) {
            sb.append(strM5943a);
            return true;
        }
        if (this.f7933d == null) {
            this.f7933d = new C2276h(this.f7930a, 1, 19, EnumC2291w.NORMAL);
        }
        return this.f7933d.mo6075s(c2286r, sb);
    }

    public final String toString() {
        EnumC2292x enumC2292x = EnumC2292x.FULL;
        EnumC2292x enumC2292x2 = this.f7931b;
        InterfaceC2323q interfaceC2323q = this.f7930a;
        if (enumC2292x2 == enumC2292x) {
            return "Text(" + interfaceC2323q + ")";
        }
        return "Text(" + interfaceC2323q + "," + enumC2292x2 + ")";
    }
}
