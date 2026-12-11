package io.ktor.network.sockets;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p000.ba1;
import p000.kh0;
import p000.pa4;
import p000.pg3;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@kh0(m6769c = "io.ktor.network.sockets.DatagramSocketImpl$receiver$1", m6770f = "DatagramSocketImpl.kt", m6771l = {52, 52}, m6772m = "invokeSuspend")
public final class DatagramSocketImpl$receiver$1 extends pa4 implements ba1 {
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ DatagramSocketImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DatagramSocketImpl$receiver$1(DatagramSocketImpl datagramSocketImpl, Continuation<? super DatagramSocketImpl$receiver$1> continuation) {
        super(2, continuation);
        this.this$0 = datagramSocketImpl;
    }

    @Override // p000.AbstractC2620on
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        DatagramSocketImpl$receiver$1 datagramSocketImpl$receiver$1 = new DatagramSocketImpl$receiver$1(this.this$0, continuation);
        datagramSocketImpl$receiver$1.L$0 = obj;
        return datagramSocketImpl$receiver$1;
    }

    @Override // p000.ba1
    public final Object invoke(pg3 pg3Var, Continuation<? super Unit> continuation) {
        return ((DatagramSocketImpl$receiver$1) create(pg3Var, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0045  */
    /* JADX WARN: Code duplicated, block: B:18:0x0046  */
    /* JADX WARN: Code duplicated, block: B:22:0x0056  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0056 -> B:15:0x0031). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // p000.AbstractC2620on
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            java.lang.Object r0 = p000.vz1.getCOROUTINE_SUSPENDED()
            int r1 = r7.label
            r2 = 0
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L2a
            if (r1 == r4) goto L1e
            if (r1 != r3) goto L18
            java.lang.Object r1 = r7.L$0
            pg3 r1 = (p000.pg3) r1
            kotlin.AbstractC2425a.m6890b(r8)     // Catch: java.lang.Throwable -> L58
            r8 = r1
            goto L31
        L18:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            p000.C0522cg.m1953m(r7)
            return r2
        L1e:
            java.lang.Object r1 = r7.L$1
            nw3 r1 = (p000.nw3) r1
            java.lang.Object r5 = r7.L$0
            pg3 r5 = (p000.pg3) r5
            kotlin.AbstractC2425a.m6890b(r8)     // Catch: java.lang.Throwable -> L58 java.lang.Throwable -> L58
            goto L49
        L2a:
            kotlin.AbstractC2425a.m6890b(r8)
            java.lang.Object r8 = r7.L$0
            pg3 r8 = (p000.pg3) r8
        L31:
            r1 = r8
            og3 r1 = (p000.og3) r1     // Catch: java.lang.Throwable -> L58 java.lang.Throwable -> L58
            r1.getClass()     // Catch: java.lang.Throwable -> L58 java.lang.Throwable -> L58
            io.ktor.network.sockets.DatagramSocketImpl r5 = r7.this$0     // Catch: java.lang.Throwable -> L58 java.lang.Throwable -> L58
            r7.L$0 = r8     // Catch: java.lang.Throwable -> L58 java.lang.Throwable -> L58
            r7.L$1 = r1     // Catch: java.lang.Throwable -> L58 java.lang.Throwable -> L58
            r7.label = r4     // Catch: java.lang.Throwable -> L58 java.lang.Throwable -> L58
            java.lang.Object r5 = io.ktor.network.sockets.DatagramSocketImpl.access$receiveImpl(r5, r7)     // Catch: java.lang.Throwable -> L58 java.lang.Throwable -> L58
            if (r5 != r0) goto L46
            goto L55
        L46:
            r6 = r5
            r5 = r8
            r8 = r6
        L49:
            r7.L$0 = r5     // Catch: java.lang.Throwable -> L58 java.lang.Throwable -> L58
            r7.L$1 = r2     // Catch: java.lang.Throwable -> L58 java.lang.Throwable -> L58
            r7.label = r3     // Catch: java.lang.Throwable -> L58 java.lang.Throwable -> L58
            java.lang.Object r8 = r1.send(r8, r7)     // Catch: java.lang.Throwable -> L58 java.lang.Throwable -> L58
            if (r8 != r0) goto L56
        L55:
            return r0
        L56:
            r8 = r5
            goto L31
        L58:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.network.sockets.DatagramSocketImpl$receiver$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
