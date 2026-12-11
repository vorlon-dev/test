package io.ktor.util.cio;

import io.ktor.utils.p007io.ByteReadChannel;
import io.ktor.utils.p007io.ByteReadChannelOperationsKt;
import io.ktor.utils.p007io.ByteWriteChannel;
import io.ktor.utils.p007io.ByteWriteChannelKt;
import io.ktor.utils.p007io.ByteWriteChannelOperationsKt;
import kotlin.AbstractC2425a;
import kotlin.coroutines.Continuation;
import p000.C0522cg;
import p000.g36;
import p000.i44;
import p000.kh0;
import p000.n91;
import p000.vz1;
import p000.z80;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class ReadersKt {

    /* JADX INFO: renamed from: io.ktor.util.cio.ReadersKt$toByteArray$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.ktor.util.cio.ReadersKt", m6770f = "Readers.kt", m6771l = {19}, m6772m = "toByteArray")
    public static final class C20371 extends z80 {
        int label;
        /* synthetic */ Object result;

        public C20371(Continuation<? super C20371> continuation) {
            super(continuation);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ReadersKt.toByteArray(null, 0, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object toByteArray(ByteReadChannel byteReadChannel, int i, Continuation<? super byte[]> continuation) {
        C20371 c20371;
        if (continuation instanceof C20371) {
            c20371 = (C20371) continuation;
            int i2 = c20371.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c20371.label = i2 - Integer.MIN_VALUE;
            } else {
                c20371 = new C20371(continuation);
            }
        } else {
            c20371 = new C20371(continuation);
        }
        Object remaining = c20371.result;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i3 = c20371.label;
        if (i3 == 0) {
            AbstractC2425a.m6890b(remaining);
            c20371.label = 1;
            remaining = ByteReadChannelOperationsKt.readRemaining(byteReadChannel, i, c20371);
            if (remaining == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            AbstractC2425a.m6890b(remaining);
        }
        return g36.m4028n((i44) remaining);
    }

    public static /* synthetic */ Object toByteArray$default(ByteReadChannel byteReadChannel, int i, Continuation continuation, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = Integer.MAX_VALUE;
        }
        return toByteArray(byteReadChannel, i, continuation);
    }

    public static final void use(ByteWriteChannel byteWriteChannel, n91 n91Var) {
        byteWriteChannel.getClass();
        n91Var.getClass();
        try {
            n91Var.invoke(byteWriteChannel);
            ByteWriteChannelKt.close(byteWriteChannel);
        } catch (Throwable th) {
            try {
                ByteWriteChannelOperationsKt.close(byteWriteChannel, th);
                throw th;
            } catch (Throwable th2) {
                ByteWriteChannelKt.close(byteWriteChannel);
                throw th2;
            }
        }
    }
}
