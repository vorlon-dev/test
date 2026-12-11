package io.ktor.client.plugins.cookies;

import kotlin.coroutines.Continuation;
import p000.kh0;
import p000.z80;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@kh0(m6769c = "io.ktor.client.plugins.cookies.HttpCookies", m6770f = "HttpCookies.kt", m6771l = {58}, m6772m = "captureHeaderCookies$ktor_client_core")
public final class HttpCookies$captureHeaderCookies$1 extends z80 {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ HttpCookies this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HttpCookies$captureHeaderCookies$1(HttpCookies httpCookies, Continuation<? super HttpCookies$captureHeaderCookies$1> continuation) {
        super(continuation);
        this.this$0 = httpCookies;
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.captureHeaderCookies$ktor_client_core(null, this);
    }
}
