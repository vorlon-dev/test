package io.ktor.http;

import java.util.Arrays;
import java.util.List;
import p000.c93;
import p000.jd1;
import p000.jh2;
import p000.n91;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class HeadersKt {
    public static final Headers headers(n91 n91Var) {
        n91Var.getClass();
        Headers.Companion companion = Headers.Companion;
        HeadersBuilder headersBuilder = new HeadersBuilder(0, 1, null);
        n91Var.invoke(headersBuilder);
        return headersBuilder.build();
    }

    public static final Headers headersOf(c93... c93VarArr) {
        c93VarArr.getClass();
        List listAsList = Arrays.asList(c93VarArr);
        listAsList.getClass();
        return new HeadersImpl(jh2.m6513S(listAsList));
    }

    public static final Headers headersOf(String str, String str2) {
        str.getClass();
        str2.getClass();
        return new HeadersSingleImpl(str, jd1.m6413S(str2));
    }

    public static final Headers headersOf(String str, List<String> list) {
        str.getClass();
        list.getClass();
        return new HeadersSingleImpl(str, list);
    }

    public static final Headers headersOf() {
        return Headers.Companion.getEmpty();
    }
}
