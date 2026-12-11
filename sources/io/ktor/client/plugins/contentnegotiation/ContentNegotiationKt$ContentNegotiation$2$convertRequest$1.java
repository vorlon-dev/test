package io.ktor.client.plugins.contentnegotiation;

import kotlin.coroutines.Continuation;
import p000.kh0;
import p000.z80;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@kh0(m6769c = "io.ktor.client.plugins.contentnegotiation.ContentNegotiationKt", m6770f = "ContentNegotiation.kt", m6771l = {231}, m6772m = "ContentNegotiation$lambda$16$convertRequest")
public final class ContentNegotiationKt$ContentNegotiation$2$convertRequest$1 extends z80 {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    int label;
    /* synthetic */ Object result;

    public ContentNegotiationKt$ContentNegotiation$2$convertRequest$1(Continuation<? super ContentNegotiationKt$ContentNegotiation$2$convertRequest$1> continuation) {
        super(continuation);
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return ContentNegotiationKt.ContentNegotiation$lambda$16$convertRequest(null, null, null, null, null, this);
    }
}
