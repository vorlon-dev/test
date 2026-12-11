package io.ktor.http;

import io.ktor.util.date.Month;
import p000.AbstractC1340e1;
import p000.C0455b1;
import p000.da1;
import p000.l91;
import p000.n91;
import p000.v74;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class CookieUtilsKt {
    public static final void handleToken(CookieDateBuilder cookieDateBuilder, String str) {
        cookieDateBuilder.getClass();
        str.getClass();
        if (cookieDateBuilder.getHours() == null || cookieDateBuilder.getMinutes() == null || cookieDateBuilder.getSeconds() == null) {
            StringLexer stringLexer = new StringLexer(str);
            int index = stringLexer.getIndex();
            if (stringLexer.accept(CookieUtilsKt$tryParseTime$hour$1$1.INSTANCE)) {
                stringLexer.accept(CookieUtilsKt$tryParseTime$hour$1$3.INSTANCE);
                int i = Integer.parseInt(stringLexer.getSource().substring(index, stringLexer.getIndex()));
                if (stringLexer.accept(C19481.INSTANCE)) {
                    int index2 = stringLexer.getIndex();
                    if (stringLexer.accept(CookieUtilsKt$tryParseTime$minute$1$1.INSTANCE)) {
                        stringLexer.accept(CookieUtilsKt$tryParseTime$minute$1$3.INSTANCE);
                        int i2 = Integer.parseInt(stringLexer.getSource().substring(index2, stringLexer.getIndex()));
                        if (stringLexer.accept(C19493.INSTANCE)) {
                            int index3 = stringLexer.getIndex();
                            if (stringLexer.accept(CookieUtilsKt$tryParseTime$second$1$1.INSTANCE)) {
                                stringLexer.accept(CookieUtilsKt$tryParseTime$second$1$3.INSTANCE);
                                int i3 = Integer.parseInt(stringLexer.getSource().substring(index3, stringLexer.getIndex()));
                                if (stringLexer.accept(C19505.INSTANCE)) {
                                    stringLexer.acceptWhile(C19516.INSTANCE);
                                }
                                cookieDateBuilder.setHours(Integer.valueOf(i));
                                cookieDateBuilder.setMinutes(Integer.valueOf(i2));
                                cookieDateBuilder.setSeconds(Integer.valueOf(i3));
                                return;
                            }
                        }
                    }
                }
            }
        }
        if (cookieDateBuilder.getDayOfMonth() == null) {
            StringLexer stringLexer2 = new StringLexer(str);
            int index4 = stringLexer2.getIndex();
            if (stringLexer2.accept(CookieUtilsKt$tryParseDayOfMonth$day$1$1.INSTANCE)) {
                stringLexer2.accept(CookieUtilsKt$tryParseDayOfMonth$day$1$3.INSTANCE);
                int i4 = Integer.parseInt(stringLexer2.getSource().substring(index4, stringLexer2.getIndex()));
                if (stringLexer2.accept(C19461.INSTANCE)) {
                    stringLexer2.acceptWhile(C19472.INSTANCE);
                }
                cookieDateBuilder.setDayOfMonth(Integer.valueOf(i4));
                return;
            }
        }
        int i5 = 0;
        if (cookieDateBuilder.getMonth() == null && str.length() >= 3) {
            AbstractC1340e1 abstractC1340e1 = (AbstractC1340e1) Month.getEntries();
            abstractC1340e1.getClass();
            C0455b1 c0455b1 = new C0455b1(abstractC1340e1, i5);
            while (c0455b1.hasNext()) {
                Month month = (Month) c0455b1.next();
                if (v74.m10604R0(str, month.getValue(), true)) {
                    cookieDateBuilder.setMonth(month);
                    return;
                }
            }
        }
        if (cookieDateBuilder.getYear() == null) {
            StringLexer stringLexer3 = new StringLexer(str);
            int index5 = stringLexer3.getIndex();
            for (int i6 = 0; i6 < 2; i6++) {
                if (!stringLexer3.accept(CookieUtilsKt$tryParseYear$year$1$1$1.INSTANCE)) {
                    return;
                }
            }
            while (i5 < 2) {
                stringLexer3.accept(CookieUtilsKt$tryParseYear$year$1$2$1.INSTANCE);
                i5++;
            }
            int i7 = Integer.parseInt(stringLexer3.getSource().substring(index5, stringLexer3.getIndex()));
            if (stringLexer3.accept(C19521.INSTANCE)) {
                stringLexer3.acceptWhile(C19532.INSTANCE);
            }
            cookieDateBuilder.setYear(Integer.valueOf(i7));
        }
    }

    public static final boolean isDelimiter(char c) {
        if (c == '\t') {
            return true;
        }
        if (' ' <= c && c < '0') {
            return true;
        }
        if (';' <= c && c < 'A') {
            return true;
        }
        if ('[' > c || c >= 'a') {
            return '{' <= c && c < 127;
        }
        return true;
    }

    public static final boolean isDigit(char c) {
        return '0' <= c && c < ':';
    }

    public static final boolean isNonDelimiter(char c) {
        if (c >= 0 && c < '\t') {
            return true;
        }
        if ('\n' <= c && c < ' ') {
            return true;
        }
        if (('0' <= c && c < ':') || c == ':') {
            return true;
        }
        if ('a' <= c && c < '{') {
            return true;
        }
        if ('A' > c || c >= '[') {
            return 127 <= c && c < 256;
        }
        return true;
    }

    public static final boolean isNonDigit(char c) {
        if (c < 0 || c >= '0') {
            return 'J' <= c && c < 256;
        }
        return true;
    }

    public static final boolean isOctet(char c) {
        return c >= 0 && c < 256;
    }

    public static final void otherwise(boolean z, l91 l91Var) {
        l91Var.getClass();
        if (z) {
            return;
        }
        l91Var.invoke();
    }

    public static final void tryParseDayOfMonth(String str, n91 n91Var) {
        str.getClass();
        n91Var.getClass();
        StringLexer stringLexer = new StringLexer(str);
        int index = stringLexer.getIndex();
        if (stringLexer.accept(CookieUtilsKt$tryParseDayOfMonth$day$1$1.INSTANCE)) {
            stringLexer.accept(CookieUtilsKt$tryParseDayOfMonth$day$1$3.INSTANCE);
            int i = Integer.parseInt(stringLexer.getSource().substring(index, stringLexer.getIndex()));
            if (stringLexer.accept(C19461.INSTANCE)) {
                stringLexer.acceptWhile(C19472.INSTANCE);
            }
            n91Var.invoke(Integer.valueOf(i));
        }
    }

    public static final void tryParseMonth(String str, n91 n91Var) {
        str.getClass();
        n91Var.getClass();
        if (str.length() < 3) {
            return;
        }
        AbstractC1340e1 abstractC1340e1 = (AbstractC1340e1) Month.getEntries();
        abstractC1340e1.getClass();
        C0455b1 c0455b1 = new C0455b1(abstractC1340e1, 0);
        while (c0455b1.hasNext()) {
            Month month = (Month) c0455b1.next();
            if (v74.m10604R0(str, month.getValue(), true)) {
                n91Var.invoke(month);
                return;
            }
        }
    }

    public static final void tryParseTime(String str, da1 da1Var) {
        str.getClass();
        da1Var.getClass();
        StringLexer stringLexer = new StringLexer(str);
        int index = stringLexer.getIndex();
        if (stringLexer.accept(CookieUtilsKt$tryParseTime$hour$1$1.INSTANCE)) {
            stringLexer.accept(CookieUtilsKt$tryParseTime$hour$1$3.INSTANCE);
            int i = Integer.parseInt(stringLexer.getSource().substring(index, stringLexer.getIndex()));
            if (stringLexer.accept(C19481.INSTANCE)) {
                int index2 = stringLexer.getIndex();
                if (stringLexer.accept(CookieUtilsKt$tryParseTime$minute$1$1.INSTANCE)) {
                    stringLexer.accept(CookieUtilsKt$tryParseTime$minute$1$3.INSTANCE);
                    int i2 = Integer.parseInt(stringLexer.getSource().substring(index2, stringLexer.getIndex()));
                    if (stringLexer.accept(C19493.INSTANCE)) {
                        int index3 = stringLexer.getIndex();
                        if (stringLexer.accept(CookieUtilsKt$tryParseTime$second$1$1.INSTANCE)) {
                            stringLexer.accept(CookieUtilsKt$tryParseTime$second$1$3.INSTANCE);
                            int i3 = Integer.parseInt(stringLexer.getSource().substring(index3, stringLexer.getIndex()));
                            if (stringLexer.accept(C19505.INSTANCE)) {
                                stringLexer.acceptWhile(C19516.INSTANCE);
                            }
                            da1Var.invoke(Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3));
                        }
                    }
                }
            }
        }
    }

    public static final void tryParseYear(String str, n91 n91Var) {
        str.getClass();
        n91Var.getClass();
        StringLexer stringLexer = new StringLexer(str);
        int index = stringLexer.getIndex();
        for (int i = 0; i < 2; i++) {
            if (!stringLexer.accept(CookieUtilsKt$tryParseYear$year$1$1$1.INSTANCE)) {
                return;
            }
        }
        for (int i2 = 0; i2 < 2; i2++) {
            stringLexer.accept(CookieUtilsKt$tryParseYear$year$1$2$1.INSTANCE);
        }
        int i3 = Integer.parseInt(stringLexer.getSource().substring(index, stringLexer.getIndex()));
        if (stringLexer.accept(C19521.INSTANCE)) {
            stringLexer.acceptWhile(C19532.INSTANCE);
        }
        n91Var.invoke(Integer.valueOf(i3));
    }

    /* JADX INFO: renamed from: io.ktor.http.CookieUtilsKt$tryParseDayOfMonth$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class C19461 implements n91 {
        public static final C19461 INSTANCE = new C19461();

        @Override // p000.n91
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return invoke(((Character) obj).charValue());
        }

        public final Boolean invoke(char c) {
            return Boolean.valueOf(CookieUtilsKt.isNonDigit(c));
        }
    }

    /* JADX INFO: renamed from: io.ktor.http.CookieUtilsKt$tryParseDayOfMonth$2 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class C19472 implements n91 {
        public static final C19472 INSTANCE = new C19472();

        @Override // p000.n91
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return invoke(((Character) obj).charValue());
        }

        public final Boolean invoke(char c) {
            return Boolean.valueOf(CookieUtilsKt.isOctet(c));
        }
    }

    /* JADX INFO: renamed from: io.ktor.http.CookieUtilsKt$tryParseTime$5 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class C19505 implements n91 {
        public static final C19505 INSTANCE = new C19505();

        @Override // p000.n91
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return invoke(((Character) obj).charValue());
        }

        public final Boolean invoke(char c) {
            return Boolean.valueOf(CookieUtilsKt.isNonDigit(c));
        }
    }

    /* JADX INFO: renamed from: io.ktor.http.CookieUtilsKt$tryParseTime$6 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class C19516 implements n91 {
        public static final C19516 INSTANCE = new C19516();

        @Override // p000.n91
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return invoke(((Character) obj).charValue());
        }

        public final Boolean invoke(char c) {
            return Boolean.valueOf(CookieUtilsKt.isOctet(c));
        }
    }

    /* JADX INFO: renamed from: io.ktor.http.CookieUtilsKt$tryParseYear$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class C19521 implements n91 {
        public static final C19521 INSTANCE = new C19521();

        @Override // p000.n91
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return invoke(((Character) obj).charValue());
        }

        public final Boolean invoke(char c) {
            return Boolean.valueOf(CookieUtilsKt.isNonDigit(c));
        }
    }

    /* JADX INFO: renamed from: io.ktor.http.CookieUtilsKt$tryParseYear$2 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class C19532 implements n91 {
        public static final C19532 INSTANCE = new C19532();

        @Override // p000.n91
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return invoke(((Character) obj).charValue());
        }

        public final Boolean invoke(char c) {
            return Boolean.valueOf(CookieUtilsKt.isOctet(c));
        }
    }

    /* JADX INFO: renamed from: io.ktor.http.CookieUtilsKt$tryParseTime$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class C19481 implements n91 {
        public static final C19481 INSTANCE = new C19481();

        public final Boolean invoke(char c) {
            return Boolean.valueOf(c == ':');
        }

        @Override // p000.n91
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return invoke(((Character) obj).charValue());
        }
    }

    /* JADX INFO: renamed from: io.ktor.http.CookieUtilsKt$tryParseTime$3 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class C19493 implements n91 {
        public static final C19493 INSTANCE = new C19493();

        public final Boolean invoke(char c) {
            return Boolean.valueOf(c == ':');
        }

        @Override // p000.n91
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return invoke(((Character) obj).charValue());
        }
    }
}
