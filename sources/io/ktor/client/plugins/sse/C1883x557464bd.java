package io.ktor.client.plugins.sse;

import io.ktor.client.statement.HttpStatement;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p000.ba1;
import p000.d40;
import p000.kh0;
import p000.pa4;
import p000.qa0;

/* JADX INFO: renamed from: io.ktor.client.plugins.sse.BuildersKt$serverSentEventsSession-mY9Nd3A$$inlined$processSession-rp2poPw$1 */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@kh0(m6769c = "io.ktor.client.plugins.sse.BuildersKt$processSession$2", m6770f = "builders.kt", m6771l = {1121, 1124, 1145, 1145}, m6772m = "invokeSuspend")
public final class C1883x557464bd extends pa4 implements ba1 {
    final /* synthetic */ d40 $sessionDeferred;
    final /* synthetic */ HttpStatement $statement;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1883x557464bd(HttpStatement httpStatement, d40 d40Var, Continuation continuation) {
        super(2, continuation);
        this.$statement = httpStatement;
        this.$sessionDeferred = d40Var;
    }

    @Override // p000.AbstractC2620on
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C1883x557464bd(this.$statement, this.$sessionDeferred, continuation);
    }

    @Override // p000.ba1
    public final Object invoke(qa0 qa0Var, Continuation<? super Unit> continuation) {
        return ((C1883x557464bd) create(qa0Var, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:44:0x0098 A[Catch: all -> 0x0045, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x0045, blocks: (B:21:0x0041, B:44:0x0098, B:48:0x00b0, B:49:0x00b7), top: B:65:0x0041 }] */
    /* JADX WARN: Code duplicated, block: B:48:0x00b0 A[Catch: all -> 0x0045, TRY_ENTER, TryCatch #1 {all -> 0x0045, blocks: (B:21:0x0041, B:44:0x0098, B:48:0x00b0, B:49:0x00b7), top: B:65:0x0041 }] */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00ad, code lost:
    
        if (r5.cleanup(r0, r12) == r1) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00c6, code lost:
    
        if (r5.cleanup(r13, r12) == r1) goto L54;
     */
    @Override // p000.AbstractC2620on
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            Method dump skipped, instruction units count: 231
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.client.plugins.sse.C1883x557464bd.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
