package okhttp3;

import java.util.Date;
import java.util.GregorianCalendar;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import okhttp3.internal._UtilJvmKt;
import okhttp3.internal.http.DateFormattingKt;
import p000.C0522cg;
import p000.ba0;
import p000.n32;
import p000.nz1;
import p000.o74;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class Cookie {
    public static final Companion Companion = new Companion();

    /* JADX INFO: renamed from: k */
    public static final Pattern f11993k = Pattern.compile("(\\d{2,4})[^\\d]*");

    /* JADX INFO: renamed from: l */
    public static final Pattern f11994l = Pattern.compile("(?i)(jan|feb|mar|apr|may|jun|jul|aug|sep|oct|nov|dec).*");

    /* JADX INFO: renamed from: m */
    public static final Pattern f11995m = Pattern.compile("(\\d{1,2})[^\\d]*");

    /* JADX INFO: renamed from: n */
    public static final Pattern f11996n = Pattern.compile("(\\d{1,2}):(\\d{1,2}):(\\d{1,2})[^\\d]*");

    /* JADX INFO: renamed from: a */
    public final String f11997a;

    /* JADX INFO: renamed from: b */
    public final String f11998b;

    /* JADX INFO: renamed from: c */
    public final long f11999c;

    /* JADX INFO: renamed from: d */
    public final String f12000d;

    /* JADX INFO: renamed from: e */
    public final String f12001e;

    /* JADX INFO: renamed from: f */
    public final boolean f12002f;

    /* JADX INFO: renamed from: g */
    public final boolean f12003g;

    /* JADX INFO: renamed from: h */
    public final boolean f12004h;

    /* JADX INFO: renamed from: i */
    public final boolean f12005i;

    /* JADX INFO: renamed from: j */
    public final String f12006j;

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Builder {
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Companion {
        /* JADX INFO: renamed from: a */
        public static int m8192a(String str, int i, int i2, boolean z) {
            while (i < i2) {
                char cCharAt = str.charAt(i);
                if (((cCharAt < ' ' && cCharAt != '\t') || cCharAt >= 127 || ('0' <= cCharAt && cCharAt < ':') || (('a' <= cCharAt && cCharAt < '{') || (('A' <= cCharAt && cCharAt < '[') || cCharAt == ':'))) == (!z)) {
                    return i;
                }
                i++;
            }
            return i2;
        }

        /* JADX WARN: Code duplicated, block: B:18:0x009a  */
        /* JADX INFO: renamed from: b */
        public static long m8193b(int i, String str) {
            int iM8192a = m8192a(str, 0, i, false);
            Matcher matcher = Cookie.f11996n.matcher(str);
            int i2 = -1;
            int i3 = -1;
            int i4 = -1;
            int iM7984e1 = -1;
            int i5 = -1;
            int i6 = -1;
            while (iM8192a < i) {
                int iM8192a2 = m8192a(str, iM8192a + 1, i, true);
                matcher.region(iM8192a, iM8192a2);
                if (i3 == -1 && matcher.usePattern(Cookie.f11996n).matches()) {
                    String strGroup = matcher.group(1);
                    strGroup.getClass();
                    i3 = Integer.parseInt(strGroup);
                    String strGroup2 = matcher.group(2);
                    strGroup2.getClass();
                    i5 = Integer.parseInt(strGroup2);
                    String strGroup3 = matcher.group(3);
                    strGroup3.getClass();
                    i6 = Integer.parseInt(strGroup3);
                } else if (i4 == -1 && matcher.usePattern(Cookie.f11995m).matches()) {
                    String strGroup4 = matcher.group(1);
                    strGroup4.getClass();
                    i4 = Integer.parseInt(strGroup4);
                } else if (iM7984e1 == -1) {
                    Pattern pattern = Cookie.f11994l;
                    if (matcher.usePattern(pattern).matches()) {
                        String strGroup5 = matcher.group(1);
                        strGroup5.getClass();
                        Locale locale = Locale.US;
                        locale.getClass();
                        String lowerCase = strGroup5.toLowerCase(locale);
                        lowerCase.getClass();
                        String strPattern = pattern.pattern();
                        strPattern.getClass();
                        iM7984e1 = o74.m7984e1(strPattern, lowerCase, 0, false, 6) / 4;
                    } else if (i2 != -1 && matcher.usePattern(Cookie.f11993k).matches()) {
                        String strGroup6 = matcher.group(1);
                        strGroup6.getClass();
                        i2 = Integer.parseInt(strGroup6);
                    }
                } else if (i2 != -1) {
                }
                iM8192a = m8192a(str, iM8192a2 + 1, i, false);
            }
            if (70 <= i2 && i2 < 100) {
                i2 += 1900;
            }
            if (i2 >= 0 && i2 < 70) {
                i2 += 2000;
            }
            if (i2 < 1601) {
                C0522cg.m1952l("Failed requirement.");
                return 0L;
            }
            if (iM7984e1 == -1) {
                C0522cg.m1952l("Failed requirement.");
                return 0L;
            }
            if (1 > i4 || i4 >= 32) {
                C0522cg.m1952l("Failed requirement.");
                return 0L;
            }
            if (i3 < 0 || i3 >= 24) {
                C0522cg.m1952l("Failed requirement.");
                return 0L;
            }
            if (i5 < 0 || i5 >= 60) {
                C0522cg.m1952l("Failed requirement.");
                return 0L;
            }
            if (i6 < 0 || i6 >= 60) {
                C0522cg.m1952l("Failed requirement.");
                return 0L;
            }
            GregorianCalendar gregorianCalendar = new GregorianCalendar(_UtilJvmKt.f12194a);
            gregorianCalendar.setLenient(false);
            gregorianCalendar.set(1, i2);
            gregorianCalendar.set(2, iM7984e1 - 1);
            gregorianCalendar.set(5, i4);
            gregorianCalendar.set(11, i3);
            gregorianCalendar.set(12, i5);
            gregorianCalendar.set(13, i6);
            gregorianCalendar.set(14, 0);
            return gregorianCalendar.getTimeInMillis();
        }
    }

    public Cookie(String str, String str2, long j, String str3, String str4, boolean z, boolean z2, boolean z3, boolean z4, String str5) {
        this.f11997a = str;
        this.f11998b = str2;
        this.f11999c = j;
        this.f12000d = str3;
        this.f12001e = str4;
        this.f12002f = z;
        this.f12003g = z2;
        this.f12004h = z3;
        this.f12005i = z4;
        this.f12006j = str5;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof Cookie)) {
            return false;
        }
        Cookie cookie = (Cookie) obj;
        return cookie.f11997a.equals(this.f11997a) && cookie.f11998b.equals(this.f11998b) && cookie.f11999c == this.f11999c && cookie.f12000d.equals(this.f12000d) && cookie.f12001e.equals(this.f12001e) && cookie.f12002f == this.f12002f && cookie.f12003g == this.f12003g && cookie.f12004h == this.f12004h && cookie.f12005i == this.f12005i && nz1.m7903b(cookie.f12006j, this.f12006j);
    }

    public final int hashCode() {
        int iM7626b = n32.m7626b(n32.m7626b(n32.m7626b(n32.m7626b(ba0.m1367f(ba0.m1367f((Long.hashCode(this.f11999c) + ba0.m1367f(ba0.m1367f(527, 31, this.f11997a), 31, this.f11998b)) * 31, 31, this.f12000d), 31, this.f12001e), 31, this.f12002f), 31, this.f12003g), 31, this.f12004h), 31, this.f12005i);
        String str = this.f12006j;
        return iM7626b + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f11997a);
        sb.append('=');
        sb.append(this.f11998b);
        if (this.f12004h) {
            long j = this.f11999c;
            if (j == Long.MIN_VALUE) {
                sb.append("; max-age=0");
            } else {
                sb.append("; expires=");
                String str = DateFormattingKt.f12431a.get().format(new Date(j));
                str.getClass();
                sb.append(str);
            }
        }
        if (!this.f12005i) {
            sb.append("; domain=");
            sb.append(this.f12000d);
        }
        sb.append("; path=");
        sb.append(this.f12001e);
        if (this.f12002f) {
            sb.append("; secure");
        }
        if (this.f12003g) {
            sb.append("; httponly");
        }
        String str2 = this.f12006j;
        if (str2 != null) {
            sb.append("; samesite=");
            sb.append(str2);
        }
        return sb.toString();
    }
}
