package io.ktor.http;

import io.ktor.util.date.GMTDate;
import p000.C2440ky;
import p000.ey1;
import p000.l91;
import p000.n32;
import p000.v90;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class CookieDateParser {
    private final <T> void checkFieldNotNull(String str, String str2, T t) {
        if (t == null) {
            throw new InvalidCookieDateException(str, n32.m7632h("Could not find ", str2));
        }
    }

    private final void checkRequirement(String str, boolean z, l91 l91Var) {
        if (!z) {
            throw new InvalidCookieDateException(str, (String) l91Var.invoke());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String parse$lambda$5() {
        return "day-of-month not in [1,31]";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String parse$lambda$6() {
        return "year >= 1601";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String parse$lambda$7() {
        return "hours > 23";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String parse$lambda$8() {
        return "minutes > 59";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String parse$lambda$9() {
        return "seconds > 59";
    }

    public final GMTDate parse(String str) {
        str.getClass();
        StringLexer stringLexer = new StringLexer(str);
        CookieDateBuilder cookieDateBuilder = new CookieDateBuilder();
        stringLexer.acceptWhile(new C2440ky(7));
        while (stringLexer.getHasRemaining()) {
            if (stringLexer.test(new C2440ky(8))) {
                int index = stringLexer.getIndex();
                stringLexer.acceptWhile(new C2440ky(9));
                CookieUtilsKt.handleToken(cookieDateBuilder, stringLexer.getSource().substring(index, stringLexer.getIndex()));
                stringLexer.acceptWhile(new C2440ky(10));
            }
        }
        Integer year = cookieDateBuilder.getYear();
        ey1 ey1Var = new ey1(70, 99, 1);
        if (year == null || !ey1Var.m3482a(year.intValue())) {
            ey1 ey1Var2 = new ey1(0, 69, 1);
            if (year != null && ey1Var2.m3482a(year.intValue())) {
                Integer year2 = cookieDateBuilder.getYear();
                year2.getClass();
                cookieDateBuilder.setYear(Integer.valueOf(year2.intValue() + 2000));
            }
        } else {
            Integer year3 = cookieDateBuilder.getYear();
            year3.getClass();
            cookieDateBuilder.setYear(Integer.valueOf(year3.intValue() + 1900));
        }
        checkFieldNotNull(str, "day-of-month", cookieDateBuilder.getDayOfMonth());
        checkFieldNotNull(str, "month", cookieDateBuilder.getMonth());
        checkFieldNotNull(str, "year", cookieDateBuilder.getYear());
        checkFieldNotNull(str, "time", cookieDateBuilder.getHours());
        checkFieldNotNull(str, "time", cookieDateBuilder.getMinutes());
        checkFieldNotNull(str, "time", cookieDateBuilder.getSeconds());
        ey1 ey1Var3 = new ey1(1, 31, 1);
        Integer dayOfMonth = cookieDateBuilder.getDayOfMonth();
        checkRequirement(str, dayOfMonth != null && ey1Var3.m3482a(dayOfMonth.intValue()), new v90(2));
        Integer year4 = cookieDateBuilder.getYear();
        year4.getClass();
        checkRequirement(str, year4.intValue() >= 1601, new v90(3));
        Integer hours = cookieDateBuilder.getHours();
        hours.getClass();
        checkRequirement(str, hours.intValue() <= 23, new v90(4));
        Integer minutes = cookieDateBuilder.getMinutes();
        minutes.getClass();
        checkRequirement(str, minutes.intValue() <= 59, new v90(5));
        Integer seconds = cookieDateBuilder.getSeconds();
        seconds.getClass();
        checkRequirement(str, seconds.intValue() <= 59, new v90(6));
        return cookieDateBuilder.build();
    }
}
