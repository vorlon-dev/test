package io.ktor.client.utils;

import io.ktor.http.Headers;
import io.ktor.http.HeadersBuilder;
import kotlin.Unit;
import p000.C2440ky;
import p000.n91;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class HeadersKt {
    public static final Headers buildHeaders(n91 n91Var) {
        n91Var.getClass();
        HeadersBuilder headersBuilder = new HeadersBuilder(0, 1, null);
        n91Var.invoke(headersBuilder);
        return headersBuilder.build();
    }

    public static /* synthetic */ Headers buildHeaders$default(n91 n91Var, int i, Object obj) {
        if ((i & 1) != 0) {
            n91Var = new C2440ky(28);
        }
        return buildHeaders(n91Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit buildHeaders$lambda$0(HeadersBuilder headersBuilder) {
        headersBuilder.getClass();
        return Unit.INSTANCE;
    }
}
