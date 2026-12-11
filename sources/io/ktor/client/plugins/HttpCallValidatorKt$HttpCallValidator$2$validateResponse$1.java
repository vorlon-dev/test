package io.ktor.client.plugins;

import kotlin.coroutines.Continuation;
import p000.kh0;
import p000.z80;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@kh0(m6769c = "io.ktor.client.plugins.HttpCallValidatorKt", m6770f = "HttpCallValidator.kt", m6771l = {110}, m6772m = "HttpCallValidator$lambda$2$validateResponse")
public final class HttpCallValidatorKt$HttpCallValidator$2$validateResponse$1 extends z80 {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;

    public HttpCallValidatorKt$HttpCallValidator$2$validateResponse$1(Continuation<? super HttpCallValidatorKt$HttpCallValidator$2$validateResponse$1> continuation) {
        super(continuation);
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return HttpCallValidatorKt.HttpCallValidator$lambda$2$validateResponse(null, null, this);
    }
}
