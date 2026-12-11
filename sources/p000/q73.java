package p000;

import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class q73 extends pa4 implements n91 {

    /* JADX INFO: renamed from: a */
    public int f13955a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ r73 f13956b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q73(r73 r73Var, Continuation<? super q73> continuation) {
        super(1, continuation);
        this.f13956b = r73Var;
    }

    @Override // p000.AbstractC2620on
    public final Continuation create(Continuation continuation) {
        return new q73(this.f13956b, continuation);
    }

    @Override // p000.n91
    public final Object invoke(Object obj) {
        return ((q73) create((Continuation) obj)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x004b, code lost:
    
        if (r6 == r0) goto L18;
     */
    @Override // p000.AbstractC2620on
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) throws java.lang.Throwable {
        /*
            r6 = this;
            java.lang.Object r0 = p000.vz1.getCOROUTINE_SUSPENDED()
            int r1 = r6.f13955a
            r2 = 0
            r73 r3 = r6.f13956b
            r4 = 2
            r5 = 1
            if (r1 == 0) goto L1f
            if (r1 == r5) goto L1b
            if (r1 != r4) goto L15
            kotlin.AbstractC2425a.m6890b(r7)
            goto L4e
        L15:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            p000.C0522cg.m1953m(r6)
            return r2
        L1b:
            kotlin.AbstractC2425a.m6890b(r7)
            goto L2b
        L1f:
            kotlin.AbstractC2425a.m6890b(r7)
            r6.f13955a = r5
            java.lang.Object r7 = p000.r73.m9471a(r3, r6)
            if (r7 != r0) goto L2b
            goto L4d
        L2b:
            go1 r7 = r3.f14636b
            r6.f13955a = r4
            e83 r7 = (p000.e83) r7
            kj0 r1 = p000.in0.f7320a
            cj0 r1 = p000.cj0.f2297b
            u73 r3 = new u73
            java.lang.String r4 = "notification"
            java.lang.String r5 = "notification_id"
            r3.<init>(r4, r5, r7, r2)
            java.lang.Object r6 = p000.ym4.m11678K(r1, r3, r6)
            java.lang.Object r7 = p000.vz1.getCOROUTINE_SUSPENDED()
            if (r6 != r7) goto L49
            goto L4b
        L49:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
        L4b:
            if (r6 != r0) goto L4e
        L4d:
            return r0
        L4e:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.q73.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
