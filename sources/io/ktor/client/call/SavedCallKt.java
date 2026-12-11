package io.ktor.client.call;

import io.ktor.utils.p007io.ByteReadChannel;
import io.ktor.utils.p007io.ByteReadChannelOperationsKt;
import kotlin.AbstractC2425a;
import kotlin.coroutines.Continuation;
import p000.C0522cg;
import p000.g36;
import p000.i44;
import p000.kh0;
import p000.vz1;
import p000.z80;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class SavedCallKt {

    /* JADX INFO: renamed from: io.ktor.client.call.SavedCallKt$save$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.ktor.client.call.SavedCallKt", m6770f = "SavedCall.kt", m6771l = {36}, m6772m = "save")
    public static final class C18081 extends z80 {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C18081(Continuation<? super C18081> continuation) {
            super(continuation);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SavedCallKt.save(null, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object save(HttpClientCall httpClientCall, Continuation<? super HttpClientCall> continuation) {
        C18081 c18081;
        if (continuation instanceof C18081) {
            c18081 = (C18081) continuation;
            int i = c18081.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c18081.label = i - Integer.MIN_VALUE;
            } else {
                c18081 = new C18081(continuation);
            }
        } else {
            c18081 = new C18081(continuation);
        }
        Object remaining = c18081.result;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = c18081.label;
        if (i2 == 0) {
            AbstractC2425a.m6890b(remaining);
            ByteReadChannel rawContent = httpClientCall.getResponse().getRawContent();
            c18081.L$0 = httpClientCall;
            c18081.label = 1;
            remaining = ByteReadChannelOperationsKt.readRemaining(rawContent, c18081);
            if (remaining == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            httpClientCall = (HttpClientCall) c18081.L$0;
            AbstractC2425a.m6890b(remaining);
        }
        return new SavedHttpCall(httpClientCall.getClient(), httpClientCall.getRequest(), httpClientCall.getResponse(), g36.m4028n((i44) remaining));
    }
}
