package io.ktor.client.plugins.sse;

import kotlin.coroutines.Continuation;
import p000.kh0;
import p000.z80;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@kh0(m6769c = "io.ktor.client.plugins.sse.BuildersKt", m6770f = "builders.kt", m6771l = {648, 650}, m6772m = "serverSentEvents-Mswn-_c")
public final class BuildersKt$serverSentEvents$8 extends z80 {
    Object L$0;
    int label;
    /* synthetic */ Object result;

    public BuildersKt$serverSentEvents$8(Continuation<? super BuildersKt$serverSentEvents$8> continuation) {
        super(continuation);
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return BuildersKt.m12167serverSentEventsMswn_c(null, null, null, null, null, null, null, this);
    }
}
