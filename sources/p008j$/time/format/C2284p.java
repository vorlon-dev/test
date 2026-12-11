package p008j$.time.format;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Objects;
import p008j$.time.ZoneId;
import p008j$.time.temporal.EnumC2307a;
import p008j$.time.temporal.InterfaceC2323q;

/* JADX INFO: renamed from: j$.time.format.p */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes2.dex */
public final class C2284p {

    /* JADX INFO: renamed from: a */
    public final DateTimeFormatter f7940a;

    /* JADX INFO: renamed from: b */
    public boolean f7941b = true;

    /* JADX INFO: renamed from: c */
    public boolean f7942c = true;

    /* JADX INFO: renamed from: d */
    public final ArrayList f7943d;

    public C2284p(DateTimeFormatter dateTimeFormatter) {
        ArrayList arrayList = new ArrayList();
        this.f7943d = arrayList;
        this.f7940a = dateTimeFormatter;
        arrayList.add(new C2289u());
    }

    /* JADX INFO: renamed from: b */
    public static boolean m6102b(char c, char c2) {
        return c == c2 || Character.toUpperCase(c) == Character.toUpperCase(c2) || Character.toLowerCase(c) == Character.toLowerCase(c2);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m6103a(char c, char c2) {
        if (this.f7941b) {
            return c == c2;
        }
        return m6102b(c, c2);
    }

    /* JADX INFO: renamed from: c */
    public final C2289u m6104c() {
        ArrayList arrayList = this.f7943d;
        return (C2289u) arrayList.get(arrayList.size() - 1);
    }

    /* JADX INFO: renamed from: d */
    public final Long m6105d(EnumC2307a enumC2307a) {
        return (Long) ((HashMap) m6104c().f7952a).get(enumC2307a);
    }

    /* JADX INFO: renamed from: e */
    public final void m6106e(ZoneId zoneId) {
        Objects.requireNonNull(zoneId, "zone");
        m6104c().f7953b = zoneId;
    }

    /* JADX INFO: renamed from: f */
    public final int m6107f(InterfaceC2323q interfaceC2323q, long j, int i, int i2) {
        Objects.requireNonNull(interfaceC2323q, "field");
        Long l = (Long) ((HashMap) m6104c().f7952a).put(interfaceC2323q, Long.valueOf(j));
        return (l == null || l.longValue() == j) ? i2 : ~i;
    }

    /* JADX INFO: renamed from: g */
    public final boolean m6108g(CharSequence charSequence, int i, CharSequence charSequence2, int i2, int i3) {
        if (i + i3 <= charSequence.length() && i2 + i3 <= charSequence2.length()) {
            if (this.f7941b) {
                for (int i4 = 0; i4 < i3; i4++) {
                    if (charSequence.charAt(i + i4) == charSequence2.charAt(i2 + i4)) {
                    }
                }
                return true;
            }
            for (int i5 = 0; i5 < i3; i5++) {
                char cCharAt = charSequence.charAt(i + i5);
                char cCharAt2 = charSequence2.charAt(i2 + i5);
                if (cCharAt == cCharAt2 || Character.toUpperCase(cCharAt) == Character.toUpperCase(cCharAt2) || Character.toLowerCase(cCharAt) == Character.toLowerCase(cCharAt2)) {
                }
            }
            return true;
        }
        return false;
    }

    public final String toString() {
        return m6104c().toString();
    }
}
