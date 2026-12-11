package io.ktor.websocket;

import androidx.media3.container.MdtaMetadataEntry;
import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p000.C0522cg;
import p000.C2771s;
import p000.C2972ws;
import p000.InterfaceC2437kw;
import p000.ba1;
import p000.c22;
import p000.da0;
import p000.f12;
import p000.f40;
import p000.g36;
import p000.h12;
import p000.kh0;
import p000.la0;
import p000.nw3;
import p000.pa4;
import p000.pd6;
import p000.qa0;
import p000.rl5;
import p000.vz1;
import p000.xp0;
import p000.ym4;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class PingPongKt {
    private static final la0 PongerCoroutineName = new la0("ws-ponger");
    private static final la0 PingerCoroutineName = new la0("ws-pinger");

    /* JADX INFO: renamed from: io.ktor.websocket.PingPongKt$pinger$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.ktor.websocket.PingPongKt$pinger$1", m6770f = "PingPong.kt", m6771l = {66, MdtaMetadataEntry.TYPE_INDICATOR_8_BIT_UNSIGNED_INT, 97}, m6772m = "invokeSuspend")
    public static final class C21101 extends pa4 implements ba1 {
        final /* synthetic */ InterfaceC2437kw $channel;
        final /* synthetic */ ba1 $onTimeout;
        final /* synthetic */ nw3 $outgoing;
        final /* synthetic */ long $periodMillis;
        final /* synthetic */ long $timeoutMillis;
        Object L$0;
        Object L$1;
        int label;

        /* JADX INFO: renamed from: io.ktor.websocket.PingPongKt$pinger$1$1, reason: invalid class name */
        /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
        @kh0(m6769c = "io.ktor.websocket.PingPongKt$pinger$1$1", m6770f = "PingPong.kt", m6771l = {68}, m6772m = "invokeSuspend")
        public static final class AnonymousClass1 extends pa4 implements ba1 {
            final /* synthetic */ InterfaceC2437kw $channel;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(InterfaceC2437kw interfaceC2437kw, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.$channel = interfaceC2437kw;
            }

            @Override // p000.AbstractC2620on
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(this.$channel, continuation);
            }

            @Override // p000.ba1
            public final Object invoke(qa0 qa0Var, Continuation<? super Unit> continuation) {
                return ((AnonymousClass1) create(qa0Var, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // p000.AbstractC2620on
            public final Object invokeSuspend(Object obj) {
                InterfaceC2437kw interfaceC2437kw;
                Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i != 0 && i != 1) {
                    C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                AbstractC2425a.m6890b(obj);
                do {
                    interfaceC2437kw = this.$channel;
                    this.label = 1;
                } while (interfaceC2437kw.receive(this) != coroutine_suspended);
                return coroutine_suspended;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C21101(long j, long j2, ba1 ba1Var, InterfaceC2437kw interfaceC2437kw, nw3 nw3Var, Continuation<? super C21101> continuation) {
            super(2, continuation);
            this.$periodMillis = j;
            this.$timeoutMillis = j2;
            this.$onTimeout = ba1Var;
            this.$channel = interfaceC2437kw;
            this.$outgoing = nw3Var;
        }

        @Override // p000.AbstractC2620on
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C21101(this.$periodMillis, this.$timeoutMillis, this.$onTimeout, this.$channel, this.$outgoing, continuation);
        }

        @Override // p000.ba1
        public final Object invoke(qa0 qa0Var, Continuation<? super Unit> continuation) {
            return ((C21101) create(qa0Var, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:25:0x00a5  */
        /* JADX WARN: Code duplicated, block: B:26:0x00a6  */
        /* JADX WARN: Code duplicated, block: B:29:0x00db  */
        /* JADX WARN: Code duplicated, block: B:30:0x00dc A[Catch: ClosedByteChannelException | CancellationException | s00 | t00 -> 0x0103, ClosedByteChannelException | CancellationException | s00 | t00 -> 0x0103, ClosedByteChannelException | CancellationException | s00 | t00 -> 0x0103, ClosedByteChannelException | CancellationException | s00 | t00 -> 0x0103, PHI: r1 r6 r13
  0x00dc: PHI (r1v10 byte[]) = (r1v8 byte[]), (r1v16 byte[]) binds: [B:28:0x00d9, B:12:0x0025] A[DONT_GENERATE, DONT_INLINE]
  0x00dc: PHI (r6v12 nk3) = (r6v17 nk3), (r6v18 nk3) binds: [B:28:0x00d9, B:12:0x0025] A[DONT_GENERATE, DONT_INLINE]
  0x00dc: PHI (r13v7 java.lang.Object) = (r13v5 java.lang.Object), (r13v0 java.lang.Object) binds: [B:28:0x00d9, B:12:0x0025] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {ClosedByteChannelException | CancellationException | s00 | t00 -> 0x0103, blocks: (B:7:0x0012, B:12:0x0025, B:12:0x0025, B:12:0x0025, B:12:0x0025, B:30:0x00dc, B:30:0x00dc, B:30:0x00dc, B:30:0x00dc, B:32:0x00e0, B:32:0x00e0, B:32:0x00e0, B:32:0x00e0, B:23:0x0090, B:23:0x0090, B:23:0x0090, B:23:0x0090, B:27:0x00a7, B:27:0x00a7, B:27:0x00a7, B:27:0x00a7, B:15:0x0032, B:15:0x0032, B:15:0x0032, B:15:0x0032), top: B:41:0x000a }] */
        /* JADX WARN: Code duplicated, block: B:32:0x00e0 A[Catch: ClosedByteChannelException | CancellationException | s00 | t00 -> 0x0103, ClosedByteChannelException | CancellationException | s00 | t00 -> 0x0103, ClosedByteChannelException | CancellationException | s00 | t00 -> 0x0103, ClosedByteChannelException | CancellationException | s00 | t00 -> 0x0103, TRY_LEAVE, TryCatch #0 {ClosedByteChannelException | CancellationException | s00 | t00 -> 0x0103, blocks: (B:7:0x0012, B:12:0x0025, B:12:0x0025, B:12:0x0025, B:12:0x0025, B:30:0x00dc, B:30:0x00dc, B:30:0x00dc, B:30:0x00dc, B:32:0x00e0, B:32:0x00e0, B:32:0x00e0, B:32:0x00e0, B:23:0x0090, B:23:0x0090, B:23:0x0090, B:23:0x0090, B:27:0x00a7, B:27:0x00a7, B:27:0x00a7, B:27:0x00a7, B:15:0x0032, B:15:0x0032, B:15:0x0032, B:15:0x0032), top: B:41:0x000a }] */
        /* JADX WARN: Code duplicated, block: B:35:0x0101  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x00d9 -> B:30:0x00dc). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // p000.AbstractC2620on
        public final java.lang.Object invokeSuspend(java.lang.Object r13) {
            /*
                Method dump skipped, instruction units count: 268
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: io.ktor.websocket.PingPongKt.C21101.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: io.ktor.websocket.PingPongKt$ponger$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.ktor.websocket.PingPongKt$ponger$1", m6770f = "PingPong.kt", m6771l = {119, 33}, m6772m = "invokeSuspend")
    public static final class C21111 extends pa4 implements ba1 {
        final /* synthetic */ InterfaceC2437kw $channel;
        final /* synthetic */ nw3 $outgoing;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C21111(InterfaceC2437kw interfaceC2437kw, nw3 nw3Var, Continuation<? super C21111> continuation) {
            super(2, continuation);
            this.$channel = interfaceC2437kw;
            this.$outgoing = nw3Var;
        }

        @Override // p000.AbstractC2620on
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C21111(this.$channel, this.$outgoing, continuation);
        }

        @Override // p000.ba1
        public final Object invoke(qa0 qa0Var, Continuation<? super Unit> continuation) {
            return ((C21111) create(qa0Var, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:21:0x0051  */
        /* JADX WARN: Code duplicated, block: B:22:0x0052  */
        /* JADX WARN: Code duplicated, block: B:25:0x005d A[Catch: all -> 0x0020, TryCatch #0 {all -> 0x0020, blocks: (B:7:0x001b, B:19:0x0043, B:23:0x0055, B:25:0x005d, B:28:0x0084, B:14:0x0034, B:18:0x003f), top: B:38:0x0009, outer: #2 }] */
        /* JADX WARN: Code duplicated, block: B:28:0x0084 A[Catch: all -> 0x0020, TRY_LEAVE, TryCatch #0 {all -> 0x0020, blocks: (B:7:0x001b, B:19:0x0043, B:23:0x0055, B:25:0x005d, B:28:0x0084, B:14:0x0034, B:18:0x003f), top: B:38:0x0009, outer: #2 }] */
        /* JADX WARN: Code restructure failed: missing block: B:26:0x0081, code lost:
        
            if (r6.send(r7, r10) == r0) goto L27;
         */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x0081 -> B:8:0x001e). Please report as a decompilation issue!!! */
        @Override // p000.AbstractC2620on
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r11) {
            /*
                r10 = this;
                java.lang.Object r0 = p000.vz1.getCOROUTINE_SUSPENDED()
                int r1 = r10.label
                r2 = 1
                r3 = 0
                r4 = 2
                if (r1 == 0) goto L38
                if (r1 == r2) goto L28
                if (r1 != r4) goto L22
                java.lang.Object r1 = r10.L$2
                vs r1 = (p000.C2930vs) r1
                java.lang.Object r5 = r10.L$1
                pl3 r5 = (p000.pl3) r5
                java.lang.Object r6 = r10.L$0
                nw3 r6 = (p000.nw3) r6
                kotlin.AbstractC2425a.m6890b(r11)     // Catch: java.lang.Throwable -> L20
            L1e:
                r11 = r6
                goto L43
            L20:
                r10 = move-exception
                goto L8a
            L22:
                java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
                p000.C0522cg.m1953m(r10)
                return r3
            L28:
                java.lang.Object r1 = r10.L$2
                vs r1 = (p000.C2930vs) r1
                java.lang.Object r5 = r10.L$1
                pl3 r5 = (p000.pl3) r5
                java.lang.Object r6 = r10.L$0
                nw3 r6 = (p000.nw3) r6
                kotlin.AbstractC2425a.m6890b(r11)     // Catch: java.lang.Throwable -> L20
                goto L55
            L38:
                kotlin.AbstractC2425a.m6890b(r11)
                kw r5 = r10.$channel     // Catch: p000.t00 -> L90
                nw3 r11 = r10.$outgoing     // Catch: p000.t00 -> L90
                vs r1 = r5.iterator()     // Catch: java.lang.Throwable -> L20
            L43:
                r10.L$0 = r11     // Catch: java.lang.Throwable -> L20
                r10.L$1 = r5     // Catch: java.lang.Throwable -> L20
                r10.L$2 = r1     // Catch: java.lang.Throwable -> L20
                r10.label = r2     // Catch: java.lang.Throwable -> L20
                java.lang.Object r6 = r1.m10717a(r10)     // Catch: java.lang.Throwable -> L20
                if (r6 != r0) goto L52
                goto L83
            L52:
                r9 = r6
                r6 = r11
                r11 = r9
            L55:
                java.lang.Boolean r11 = (java.lang.Boolean) r11     // Catch: java.lang.Throwable -> L20
                boolean r11 = r11.booleanValue()     // Catch: java.lang.Throwable -> L20
                if (r11 == 0) goto L84
                java.lang.Object r11 = r1.m10718c()     // Catch: java.lang.Throwable -> L20
                io.ktor.websocket.Frame$Ping r11 = (io.ktor.websocket.Frame.Ping) r11     // Catch: java.lang.Throwable -> L20
                yc2 r7 = io.ktor.websocket.DefaultWebSocketSessionKt.getLOGGER()     // Catch: java.lang.Throwable -> L20
                java.lang.String r8 = "Received ping message, sending pong message"
                r7.mo4279h(r8)     // Catch: java.lang.Throwable -> L20
                io.ktor.websocket.Frame$Pong r7 = new io.ktor.websocket.Frame$Pong     // Catch: java.lang.Throwable -> L20
                byte[] r11 = r11.getData()     // Catch: java.lang.Throwable -> L20
                r7.<init>(r11, r3, r4, r3)     // Catch: java.lang.Throwable -> L20
                r10.L$0 = r6     // Catch: java.lang.Throwable -> L20
                r10.L$1 = r5     // Catch: java.lang.Throwable -> L20
                r10.L$2 = r1     // Catch: java.lang.Throwable -> L20
                r10.label = r4     // Catch: java.lang.Throwable -> L20
                java.lang.Object r11 = r6.send(r7, r10)     // Catch: java.lang.Throwable -> L20
                if (r11 != r0) goto L1e
            L83:
                return r0
            L84:
                kotlin.Unit r10 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L20
                r5.cancel(r3)     // Catch: p000.t00 -> L90
                goto L90
            L8a:
                throw r10     // Catch: java.lang.Throwable -> L8b
            L8b:
                r11 = move-exception
                p000.u30.m10286k(r5, r10)     // Catch: p000.t00 -> L90
                throw r11     // Catch: p000.t00 -> L90
            L90:
                kotlin.Unit r10 = kotlin.Unit.INSTANCE
                return r10
            */
            throw new UnsupportedOperationException("Method not decompiled: io.ktor.websocket.PingPongKt.C21111.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public static final nw3 pinger(qa0 qa0Var, nw3 nw3Var, long j, long j2, ba1 ba1Var) {
        qa0Var.getClass();
        nw3Var.getClass();
        ba1Var.getClass();
        h12 h12VarM4015a = g36.m4015a();
        C2972ws c2972wsM8854a = pd6.m8854a(Integer.MAX_VALUE, null, 6);
        ym4.m11704s(qa0Var, rl5.m9600t(h12VarM4015a, PingerCoroutineName), new C21101(j, j2, ba1Var, c2972wsM8854a, nw3Var, null), 2);
        da0 da0Var = qa0Var.getCoroutineContext().get(xp0.f19105d);
        da0Var.getClass();
        ((f12) da0Var).invokeOnCompletion(new C2771s(h12VarM4015a, 25));
        return c2972wsM8854a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit pinger$lambda$0(f40 f40Var, Throwable th) {
        ((c22) f40Var).cancel(null);
        return Unit.INSTANCE;
    }

    public static final nw3 ponger(qa0 qa0Var, nw3 nw3Var) {
        qa0Var.getClass();
        nw3Var.getClass();
        C2972ws c2972wsM8854a = pd6.m8854a(5, null, 6);
        ym4.m11704s(qa0Var, PongerCoroutineName, new C21111(c2972wsM8854a, nw3Var, null), 2);
        return c2972wsM8854a;
    }
}
