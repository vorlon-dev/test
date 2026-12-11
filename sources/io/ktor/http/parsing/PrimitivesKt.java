package io.ktor.http.parsing;

import io.ktor.util.date.GMTDateParser;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class PrimitivesKt {
    public static final Grammar getAlpha() {
        return ParserDslKt.m5665or(ParserDslKt.m5668to('a', GMTDateParser.ZONE), ParserDslKt.m5668to('A', 'Z'));
    }

    public static final Grammar getAlphaDigit() {
        return ParserDslKt.m5665or(getAlpha(), getDigit());
    }

    public static final Grammar getAlphas() {
        return ParserDslKt.atLeastOne(getAlpha());
    }

    public static final RawGrammar getDigit() {
        return new RawGrammar("\\d");
    }

    public static final Grammar getDigits() {
        return ParserDslKt.atLeastOne(getDigit());
    }

    public static final Grammar getHex() {
        return ParserDslKt.m5665or(ParserDslKt.m5665or(getDigit(), ParserDslKt.m5668to('A', 'F')), ParserDslKt.m5668to('a', 'f'));
    }

    public static final Grammar getLowAlpha() {
        return ParserDslKt.m5668to('a', GMTDateParser.ZONE);
    }
}
