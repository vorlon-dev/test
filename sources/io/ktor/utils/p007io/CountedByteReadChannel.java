package io.ktor.utils.p007io;

import androidx.media3.container.NalUnitUtil;
import kotlin.AbstractC2425a;
import kotlin.coroutines.Continuation;
import p000.C0522cg;
import p000.C2757rs;
import p000.kh0;
import p000.vz1;
import p000.z80;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class CountedByteReadChannel implements ByteReadChannel {
    private final C2757rs buffer;
    private long consumed;
    private final ByteReadChannel delegate;
    private long initial;

    /* JADX INFO: renamed from: io.ktor.utils.io.CountedByteReadChannel$awaitContent$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.ktor.utils.io.CountedByteReadChannel", m6770f = "CountedByteReadChannel.kt", m6771l = {NalUnitUtil.H265_NAL_UNIT_TYPE_UNSPECIFIED}, m6772m = "awaitContent")
    public static final class C20941 extends z80 {
        int label;
        /* synthetic */ Object result;

        public C20941(Continuation<? super C20941> continuation) {
            super(continuation);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CountedByteReadChannel.this.awaitContent(0, this);
        }
    }

    public CountedByteReadChannel(ByteReadChannel byteReadChannel) {
        byteReadChannel.getClass();
        this.delegate = byteReadChannel;
        this.buffer = new C2757rs();
    }

    private final void transferFromDelegate() {
        updateConsumed();
        this.initial += this.buffer.mo7530r(this.delegate.getReadBuffer());
    }

    private final void updateConsumed() {
        long j = this.consumed;
        long j2 = this.initial;
        long j3 = this.buffer.f14975c;
        this.consumed = (j2 - j3) + j;
        this.initial = j3;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // io.ktor.utils.p007io.ByteReadChannel
    public Object awaitContent(int i, Continuation<? super Boolean> continuation) {
        C20941 c20941;
        if (continuation instanceof C20941) {
            c20941 = (C20941) continuation;
            int i2 = c20941.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c20941.label = i2 - Integer.MIN_VALUE;
            } else {
                c20941 = new C20941(continuation);
            }
        } else {
            c20941 = new C20941(continuation);
        }
        Object objAwaitContent = c20941.result;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i3 = c20941.label;
        if (i3 == 0) {
            AbstractC2425a.m6890b(objAwaitContent);
            if (getReadBuffer().f14975c >= i) {
                return Boolean.TRUE;
            }
            ByteReadChannel byteReadChannel = this.delegate;
            c20941.label = 1;
            objAwaitContent = byteReadChannel.awaitContent(i, c20941);
            if (objAwaitContent == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            AbstractC2425a.m6890b(objAwaitContent);
        }
        if (!((Boolean) objAwaitContent).booleanValue()) {
            return Boolean.FALSE;
        }
        transferFromDelegate();
        return Boolean.TRUE;
    }

    @Override // io.ktor.utils.p007io.ByteReadChannel, io.ktor.utils.p007io.ByteWriteChannel
    public void cancel(Throwable th) {
        this.delegate.cancel(th);
        this.buffer.getClass();
    }

    @Override // io.ktor.utils.p007io.ByteReadChannel, io.ktor.utils.p007io.ByteWriteChannel
    public Throwable getClosedCause() {
        return this.delegate.getClosedCause();
    }

    public final ByteReadChannel getDelegate() {
        return this.delegate;
    }

    @Override // io.ktor.utils.p007io.ByteReadChannel
    public C2757rs getReadBuffer() {
        transferFromDelegate();
        return this.buffer;
    }

    public final long getTotalBytesRead() {
        updateConsumed();
        return this.consumed;
    }

    @Override // io.ktor.utils.p007io.ByteReadChannel
    public boolean isClosedForRead() {
        return this.buffer.mo4810e() && this.delegate.isClosedForRead();
    }

    @InternalAPI
    public static /* synthetic */ void getReadBuffer$annotations() {
    }
}
