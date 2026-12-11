package io.ktor.websocket;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p000.InterfaceC2437kw;
import p000.ba1;
import p000.kh0;
import p000.nw3;
import p000.pa4;
import p000.qa0;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@kh0(m6769c = "io.ktor.websocket.PingPongKt$pinger$1$rc$1", m6770f = "PingPong.kt", m6771l = {77, 81}, m6772m = "invokeSuspend")
public final class PingPongKt$pinger$1$rc$1 extends pa4 implements ba1 {
    final /* synthetic */ InterfaceC2437kw $channel;
    final /* synthetic */ nw3 $outgoing;
    final /* synthetic */ String $pingMessage;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PingPongKt$pinger$1$rc$1(nw3 nw3Var, String str, InterfaceC2437kw interfaceC2437kw, Continuation<? super PingPongKt$pinger$1$rc$1> continuation) {
        super(2, continuation);
        this.$outgoing = nw3Var;
        this.$pingMessage = str;
        this.$channel = interfaceC2437kw;
    }

    @Override // p000.AbstractC2620on
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PingPongKt$pinger$1$rc$1(this.$outgoing, this.$pingMessage, this.$channel, continuation);
    }

    @Override // p000.ba1
    public final Object invoke(qa0 qa0Var, Continuation<? super Unit> continuation) {
        return ((PingPongKt$pinger$1$rc$1) create(qa0Var, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0049, code lost:
    
        if (r7 == r0) goto L15;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:14:0x0049 -> B:16:0x004c). Please report as a decompilation issue!!! */
    @Override // p000.AbstractC2620on
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            r6 = this;
            java.lang.Object r0 = p000.vz1.getCOROUTINE_SUSPENDED()
            int r1 = r6.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L1d
            if (r1 == r3) goto L19
            if (r1 != r2) goto L12
            kotlin.AbstractC2425a.m6890b(r7)
            goto L4c
        L12:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            p000.C0522cg.m1953m(r6)
            r6 = 0
            return r6
        L19:
            kotlin.AbstractC2425a.m6890b(r7)
            goto L41
        L1d:
            kotlin.AbstractC2425a.m6890b(r7)
            yc2 r7 = io.ktor.websocket.DefaultWebSocketSessionKt.getLOGGER()
            java.lang.String r1 = "WebSocket Pinger: sending ping frame"
            r7.mo4279h(r1)
            nw3 r7 = r6.$outgoing
            io.ktor.websocket.Frame$Ping r1 = new io.ktor.websocket.Frame$Ping
            java.lang.String r4 = r6.$pingMessage
            java.nio.charset.Charset r5 = p000.C2542my.f10868e
            byte[] r4 = io.ktor.utils.p007io.core.StringsKt.toByteArray(r4, r5)
            r1.<init>(r4)
            r6.label = r3
            java.lang.Object r7 = r7.send(r1, r6)
            if (r7 != r0) goto L41
            goto L4b
        L41:
            kw r7 = r6.$channel
            r6.label = r2
            java.lang.Object r7 = r7.receive(r6)
            if (r7 != r0) goto L4c
        L4b:
            return r0
        L4c:
            io.ktor.websocket.Frame$Pong r7 = (io.ktor.websocket.Frame.Pong) r7
            byte[] r1 = r7.getData()
            byte[] r3 = r7.getData()
            int r3 = r3.length
            r4 = 0
            java.lang.String r1 = p000.v74.m10596J0(r1, r4, r3)
            java.lang.String r3 = r6.$pingMessage
            boolean r1 = r1.equals(r3)
            if (r1 == 0) goto L7c
            yc2 r6 = io.ktor.websocket.DefaultWebSocketSessionKt.getLOGGER()
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "WebSocket Pinger: received valid pong frame "
            r0.<init>(r1)
            r0.append(r7)
            java.lang.String r7 = r0.toString()
            r6.mo4279h(r7)
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        L7c:
            yc2 r1 = io.ktor.websocket.DefaultWebSocketSessionKt.getLOGGER()
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "WebSocket Pinger: received invalid pong frame "
            r3.<init>(r4)
            r3.append(r7)
            java.lang.String r7 = ", continue waiting"
            r3.append(r7)
            java.lang.String r7 = r3.toString()
            r1.mo4279h(r7)
            goto L41
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.websocket.PingPongKt$pinger$1$rc$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
