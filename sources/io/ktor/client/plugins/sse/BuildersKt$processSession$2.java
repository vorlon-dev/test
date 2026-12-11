package io.ktor.client.plugins.sse;

import io.ktor.client.statement.HttpStatement;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p000.ba1;
import p000.d40;
import p000.kh0;
import p000.pa4;
import p000.qa0;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@kh0(m6769c = "io.ktor.client.plugins.sse.BuildersKt$processSession$2", m6770f = "builders.kt", m6771l = {1121, 1124, 1145, 1145}, m6772m = "invokeSuspend")
public final class BuildersKt$processSession$2 extends pa4 implements ba1 {
    final /* synthetic */ d40 $sessionDeferred;
    final /* synthetic */ HttpStatement $statement;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BuildersKt$processSession$2(HttpStatement httpStatement, d40 d40Var, Continuation<? super BuildersKt$processSession$2> continuation) {
        super(2, continuation);
        this.$statement = httpStatement;
        this.$sessionDeferred = d40Var;
    }

    @Override // p000.AbstractC2620on
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BuildersKt$processSession$2(this.$statement, this.$sessionDeferred, continuation);
    }

    @Override // p000.ba1
    public final Object invoke(qa0 qa0Var, Continuation<? super Unit> continuation) {
        return ((BuildersKt$processSession$2) create(qa0Var, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /*  JADX ERROR: JadxRuntimeException in pass: ConstInlineVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected instance arg in invoke
        	at jadx.core.dex.visitors.ConstInlineVisitor.addExplicitCast(ConstInlineVisitor.java:285)
        	at jadx.core.dex.visitors.ConstInlineVisitor.replaceArg(ConstInlineVisitor.java:267)
        	at jadx.core.dex.visitors.ConstInlineVisitor.replaceConst(ConstInlineVisitor.java:177)
        	at jadx.core.dex.visitors.ConstInlineVisitor.checkInsn(ConstInlineVisitor.java:110)
        	at jadx.core.dex.visitors.ConstInlineVisitor.process(ConstInlineVisitor.java:55)
        	at jadx.core.dex.visitors.ConstInlineVisitor.visit(ConstInlineVisitor.java:47)
        */
    @Override // p000.AbstractC2620on
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
        /*
            r5 = this;
            java.lang.Object r0 = p000.vz1.getCOROUTINE_SUSPENDED()
            int r1 = r5.label
            r2 = 4
            r3 = 1
            r4 = 0
            if (r1 == 0) goto L52
            if (r1 == r3) goto L45
            r3 = 2
            if (r1 == r3) goto L30
            r0 = 3
            if (r1 == r0) goto L27
            if (r1 == r2) goto L1b
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            p000.C0522cg.m1953m(r5)
            return r4
        L1b:
            java.lang.Object r0 = r5.L$0
            java.lang.Throwable r0 = (java.lang.Throwable) r0
            kotlin.AbstractC2425a.m6890b(r6)     // Catch: java.lang.Throwable -> L23 java.util.concurrent.CancellationException -> L25
            goto L82
        L23:
            r6 = move-exception
            goto L8a
        L25:
            r6 = move-exception
            goto L83
        L27:
            java.lang.Object r0 = r5.L$0
            kotlin.Unit r0 = (kotlin.Unit) r0
            kotlin.AbstractC2425a.m6890b(r6)     // Catch: java.lang.Throwable -> L23 java.util.concurrent.CancellationException -> L25
            goto L9d
        L30:
            java.lang.Object r1 = r5.L$2
            io.ktor.client.statement.HttpResponse r1 = (io.ktor.client.statement.HttpResponse) r1
            java.lang.Object r3 = r5.L$1
            d40 r3 = (p000.d40) r3
            java.lang.Object r3 = r5.L$0
            io.ktor.client.statement.HttpStatement r3 = (io.ktor.client.statement.HttpStatement) r3
            kotlin.AbstractC2425a.m6890b(r6)     // Catch: java.lang.Throwable -> L43
            p000.nz1.m7895K()     // Catch: java.lang.Throwable -> L43
            throw r4     // Catch: java.lang.Throwable -> L43
        L43:
            r6 = move-exception
            goto L72
        L45:
            java.lang.Object r1 = r5.L$1
            d40 r1 = (p000.d40) r1
            java.lang.Object r1 = r5.L$0
            io.ktor.client.statement.HttpStatement r1 = (io.ktor.client.statement.HttpStatement) r1
            kotlin.AbstractC2425a.m6890b(r6)     // Catch: java.lang.Throwable -> L23 java.util.concurrent.CancellationException -> L25
            r3 = r1
            goto L68
        L52:
            kotlin.AbstractC2425a.m6890b(r6)
            io.ktor.client.statement.HttpStatement r6 = r5.$statement     // Catch: java.lang.Throwable -> L23 java.util.concurrent.CancellationException -> L88
            d40 r1 = r5.$sessionDeferred     // Catch: java.lang.Throwable -> L23 java.util.concurrent.CancellationException -> L88
            r5.L$0 = r6     // Catch: java.lang.Throwable -> L23 java.util.concurrent.CancellationException -> L25
            r5.L$1 = r1     // Catch: java.lang.Throwable -> L23 java.util.concurrent.CancellationException -> L25
            r5.label = r3     // Catch: java.lang.Throwable -> L23 java.util.concurrent.CancellationException -> L25
            java.lang.Object r1 = r6.fetchStreamingResponse(r5)     // Catch: java.lang.Throwable -> L23 java.util.concurrent.CancellationException -> L25
            if (r1 != r0) goto L66
            goto L80
        L66:
            r3 = r6
            r6 = r1
        L68:
            r1 = r6
            io.ktor.client.statement.HttpResponse r1 = (io.ktor.client.statement.HttpResponse) r1     // Catch: java.lang.Throwable -> L23 java.util.concurrent.CancellationException -> L25
            r1.getCall()     // Catch: java.lang.Throwable -> L43
            p000.nz1.m7895K()     // Catch: java.lang.Throwable -> L43
            throw r4     // Catch: java.lang.Throwable -> L43
        L72:
            r5.L$0 = r6     // Catch: java.lang.Throwable -> L23 java.util.concurrent.CancellationException -> L25
            r5.L$1 = r4     // Catch: java.lang.Throwable -> L23 java.util.concurrent.CancellationException -> L25
            r5.L$2 = r4     // Catch: java.lang.Throwable -> L23 java.util.concurrent.CancellationException -> L25
            r5.label = r2     // Catch: java.lang.Throwable -> L23 java.util.concurrent.CancellationException -> L25
            java.lang.Object r1 = r3.cleanup(r1, r5)     // Catch: java.lang.Throwable -> L23 java.util.concurrent.CancellationException -> L25
            if (r1 != r0) goto L81
        L80:
            return r0
        L81:
            r0 = r6
        L82:
            throw r0     // Catch: java.lang.Throwable -> L23 java.util.concurrent.CancellationException -> L25
        L83:
            java.lang.Throwable r6 = io.ktor.client.utils.ExceptionUtilsJvmKt.unwrapCancellationException(r6)     // Catch: java.lang.Throwable -> L23 java.util.concurrent.CancellationException -> L88
            throw r6     // Catch: java.lang.Throwable -> L23 java.util.concurrent.CancellationException -> L88
        L88:
            r6 = move-exception
            goto L96
        L8a:
            d40 r5 = r5.$sessionDeferred
            java.lang.Throwable r6 = io.ktor.client.plugins.sse.BuildersKt.access$mapToSSEException(r4, r6)
            e40 r5 = (p000.e40) r5
            r5.m3297O(r6)
            goto L9d
        L96:
            d40 r5 = r5.$sessionDeferred
            c22 r5 = (p000.c22) r5
            r5.mo1785i(r6)
        L9d:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.client.plugins.sse.BuildersKt$processSession$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
