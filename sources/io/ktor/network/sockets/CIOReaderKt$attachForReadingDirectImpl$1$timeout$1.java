package io.ktor.network.sockets;

import io.ktor.utils.p007io.ByteChannel;
import io.ktor.utils.p007io.ByteWriteChannelOperationsKt;
import java.net.SocketTimeoutException;
import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p000.C0522cg;
import p000.kh0;
import p000.n91;
import p000.pa4;
import p000.vz1;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@kh0(m6769c = "io.ktor.network.sockets.CIOReaderKt$attachForReadingDirectImpl$1$timeout$1", m6770f = "CIOReader.kt", m6771l = {}, m6772m = "invokeSuspend")
public final class CIOReaderKt$attachForReadingDirectImpl$1$timeout$1 extends pa4 implements n91 {
    final /* synthetic */ ByteChannel $channel;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CIOReaderKt$attachForReadingDirectImpl$1$timeout$1(ByteChannel byteChannel, Continuation<? super CIOReaderKt$attachForReadingDirectImpl$1$timeout$1> continuation) {
        super(1, continuation);
        this.$channel = byteChannel;
    }

    @Override // p000.AbstractC2620on
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new CIOReaderKt$attachForReadingDirectImpl$1$timeout$1(this.$channel, continuation);
    }

    @Override // p000.n91
    public final Object invoke(Continuation<? super Unit> continuation) {
        return ((CIOReaderKt$attachForReadingDirectImpl$1$timeout$1) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        vz1.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        AbstractC2425a.m6890b(obj);
        ByteWriteChannelOperationsKt.close(this.$channel, new SocketTimeoutException());
        return Unit.INSTANCE;
    }
}
