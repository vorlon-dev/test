package io.ktor.http.content;

import io.ktor.utils.p007io.WriterScope;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p000.ba1;
import p000.kh0;
import p000.pa4;
import p000.ue2;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@kh0(m6769c = "io.ktor.http.content.OutgoingContent$ReadChannelContent$readFrom$1", m6770f = "OutgoingContent.kt", m6771l = {119, 121}, m6772m = "invokeSuspend")
public final class OutgoingContent$ReadChannelContent$readFrom$1 extends pa4 implements ba1 {
    final /* synthetic */ ue2 $range;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ OutgoingContent.ReadChannelContent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OutgoingContent$ReadChannelContent$readFrom$1(OutgoingContent.ReadChannelContent readChannelContent, ue2 ue2Var, Continuation<? super OutgoingContent$ReadChannelContent$readFrom$1> continuation) {
        super(2, continuation);
        this.this$0 = readChannelContent;
        this.$range = ue2Var;
    }

    @Override // p000.AbstractC2620on
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        OutgoingContent$ReadChannelContent$readFrom$1 outgoingContent$ReadChannelContent$readFrom$1 = new OutgoingContent$ReadChannelContent$readFrom$1(this.this$0, this.$range, continuation);
        outgoingContent$ReadChannelContent$readFrom$1.L$0 = obj;
        return outgoingContent$ReadChannelContent$readFrom$1;
    }

    @Override // p000.ba1
    public final Object invoke(WriterScope writerScope, Continuation<? super Unit> continuation) {
        return ((OutgoingContent$ReadChannelContent$readFrom$1) create(writerScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x005d, code lost:
    
        if (io.ktor.utils.p007io.ByteReadChannelOperationsKt.copyTo(r1, r9, r4, r8) == r0) goto L16;
     */
    @Override // p000.AbstractC2620on
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            java.lang.Object r0 = p000.vz1.getCOROUTINE_SUSPENDED()
            int r1 = r8.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L25
            if (r1 == r3) goto L19
            if (r1 != r2) goto L12
            kotlin.AbstractC2425a.m6890b(r9)
            goto L60
        L12:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            p000.C0522cg.m1953m(r8)
            r8 = 0
            return r8
        L19:
            java.lang.Object r1 = r8.L$1
            io.ktor.utils.io.ByteReadChannel r1 = (io.ktor.utils.p007io.ByteReadChannel) r1
            java.lang.Object r3 = r8.L$0
            io.ktor.utils.io.WriterScope r3 = (io.ktor.utils.p007io.WriterScope) r3
            kotlin.AbstractC2425a.m6890b(r9)
            goto L44
        L25:
            kotlin.AbstractC2425a.m6890b(r9)
            java.lang.Object r9 = r8.L$0
            io.ktor.utils.io.WriterScope r9 = (io.ktor.utils.p007io.WriterScope) r9
            io.ktor.http.content.OutgoingContent$ReadChannelContent r1 = r8.this$0
            io.ktor.utils.io.ByteReadChannel r1 = r1.readFrom()
            ue2 r4 = r8.$range
            long r4 = r4.f14716a
            r8.L$0 = r9
            r8.L$1 = r1
            r8.label = r3
            java.lang.Object r3 = io.ktor.utils.p007io.ByteReadChannelOperationsKt.discard(r1, r4, r8)
            if (r3 != r0) goto L43
            goto L5f
        L43:
            r3 = r9
        L44:
            ue2 r9 = r8.$range
            long r4 = r9.f14717b
            long r6 = r9.f14716a
            long r4 = r4 - r6
            r6 = 1
            long r4 = r4 + r6
            io.ktor.utils.io.ByteWriteChannel r9 = r3.getChannel()
            r3 = 0
            r8.L$0 = r3
            r8.L$1 = r3
            r8.label = r2
            java.lang.Object r8 = io.ktor.utils.p007io.ByteReadChannelOperationsKt.copyTo(r1, r9, r4, r8)
            if (r8 != r0) goto L60
        L5f:
            return r0
        L60:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.http.content.OutgoingContent$ReadChannelContent$readFrom$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
