package io.ktor.client.plugins.sse;

import androidx.media3.container.NalUnitUtil;
import com.google.firebase.firestore.index.FirestoreIndexValueWriter;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p000.ba1;
import p000.kh0;
import p000.pa4;
import p000.y21;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@kh0(m6769c = "io.ktor.client.plugins.sse.DefaultClientSSESession$_incoming$1", m6770f = "DefaultClientSSESession.kt", m6771l = {NalUnitUtil.H265_NAL_UNIT_TYPE_UNSPECIFIED, FirestoreIndexValueWriter.INDEX_TYPE_VECTOR, 57}, m6772m = "invokeSuspend")
public final class DefaultClientSSESession$_incoming$1 extends pa4 implements ba1 {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ DefaultClientSSESession this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DefaultClientSSESession$_incoming$1(DefaultClientSSESession defaultClientSSESession, Continuation<? super DefaultClientSSESession$_incoming$1> continuation) {
        super(2, continuation);
        this.this$0 = defaultClientSSESession;
    }

    @Override // p000.AbstractC2620on
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        DefaultClientSSESession$_incoming$1 defaultClientSSESession$_incoming$1 = new DefaultClientSSESession$_incoming$1(this.this$0, continuation);
        defaultClientSSESession$_incoming$1.L$0 = obj;
        return defaultClientSSESession$_incoming$1;
    }

    @Override // p000.ba1
    public final Object invoke(y21 y21Var, Continuation<? super Unit> continuation) {
        return ((DefaultClientSSESession$_incoming$1) create(y21Var, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0050  */
    /* JADX WARN: Code duplicated, block: B:20:0x0061  */
    /* JADX WARN: Code duplicated, block: B:23:0x0068  */
    /* JADX WARN: Code duplicated, block: B:24:0x006a  */
    /* JADX WARN: Code duplicated, block: B:26:0x0072  */
    /* JADX WARN: Code duplicated, block: B:28:0x007a  */
    /* JADX WARN: Code duplicated, block: B:37:0x0098 A[PHI: r8
  0x0098: PHI (r8v3 y21) = (r8v8 y21), (r8v9 y21) binds: [B:23:0x0068, B:16:0x004e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:39:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:42:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:43:0x00b1  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x008b -> B:15:0x0044). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:40:0x00aa -> B:13:0x0038). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:42:0x00ad -> B:13:0x0038). Please report as a decompilation issue!!! */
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
            r2 = 3
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L31
            if (r1 == r4) goto L29
            if (r1 == r3) goto L21
            if (r1 != r2) goto L1a
            java.lang.Object r1 = r7.L$0
            y21 r1 = (p000.y21) r1
            kotlin.AbstractC2425a.m6890b(r8)
            r8 = r1
            goto L38
        L1a:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            p000.C0522cg.m1953m(r7)
            r7 = 0
            return r7
        L21:
            java.lang.Object r1 = r7.L$0
            y21 r1 = (p000.y21) r1
            kotlin.AbstractC2425a.m6890b(r8)
            goto L8b
        L29:
            java.lang.Object r1 = r7.L$0
            y21 r1 = (p000.y21) r1
            kotlin.AbstractC2425a.m6890b(r8)
            goto L64
        L31:
            kotlin.AbstractC2425a.m6890b(r8)
            java.lang.Object r8 = r7.L$0
            y21 r8 = (p000.y21) r8
        L38:
            io.ktor.client.plugins.sse.DefaultClientSSESession r1 = r7.this$0
            fa0 r1 = r1.getCoroutineContext()
            boolean r1 = p000.g36.m4027m(r1)
            if (r1 == 0) goto Lb1
        L44:
            io.ktor.client.plugins.sse.DefaultClientSSESession r1 = r7.this$0
            fa0 r1 = r1.getCoroutineContext()
            boolean r1 = p000.g36.m4027m(r1)
            if (r1 == 0) goto L98
            io.ktor.client.plugins.sse.DefaultClientSSESession r1 = r7.this$0
            io.ktor.utils.io.ByteReadChannel r5 = io.ktor.client.plugins.sse.DefaultClientSSESession.access$getInput$p(r1)
            r7.L$0 = r8
            r7.label = r4
            java.lang.Object r1 = io.ktor.client.plugins.sse.DefaultClientSSESession.access$tryParseEvent(r1, r5, r7)
            if (r1 != r0) goto L61
            goto Lac
        L61:
            r6 = r1
            r1 = r8
            r8 = r6
        L64:
            io.ktor.sse.ServerSentEvent r8 = (io.ktor.sse.ServerSentEvent) r8
            if (r8 != 0) goto L6a
            r8 = r1
            goto L98
        L6a:
            io.ktor.client.plugins.sse.DefaultClientSSESession r5 = r7.this$0
            boolean r5 = io.ktor.client.plugins.sse.DefaultClientSSESession.access$isCommentsEvent(r5, r8)
            if (r5 == 0) goto L7a
            io.ktor.client.plugins.sse.DefaultClientSSESession r5 = r7.this$0
            boolean r5 = io.ktor.client.plugins.sse.DefaultClientSSESession.access$getShowCommentEvents$p(r5)
            if (r5 == 0) goto L8b
        L7a:
            io.ktor.client.plugins.sse.DefaultClientSSESession r5 = r7.this$0
            boolean r5 = io.ktor.client.plugins.sse.DefaultClientSSESession.access$isRetryEvent(r5, r8)
            if (r5 == 0) goto L8d
            io.ktor.client.plugins.sse.DefaultClientSSESession r5 = r7.this$0
            boolean r5 = io.ktor.client.plugins.sse.DefaultClientSSESession.access$getShowRetryEvents$p(r5)
            if (r5 == 0) goto L8b
            goto L8d
        L8b:
            r8 = r1
            goto L44
        L8d:
            r7.L$0 = r1
            r7.label = r3
            java.lang.Object r8 = r1.emit(r8, r7)
            if (r8 != r0) goto L8b
            goto Lac
        L98:
            io.ktor.client.plugins.sse.DefaultClientSSESession r1 = r7.this$0
            boolean r1 = io.ktor.client.plugins.sse.DefaultClientSSESession.access$getNeedToReconnect$p(r1)
            io.ktor.client.plugins.sse.DefaultClientSSESession r5 = r7.this$0
            if (r1 == 0) goto Lad
            r7.L$0 = r8
            r7.label = r2
            java.lang.Object r1 = io.ktor.client.plugins.sse.DefaultClientSSESession.access$doReconnection(r5, r7)
            if (r1 != r0) goto L38
        Lac:
            return r0
        Lad:
            io.ktor.client.plugins.sse.DefaultClientSSESession.access$close(r5)
            goto L38
        Lb1:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.client.plugins.sse.DefaultClientSSESession$_incoming$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
