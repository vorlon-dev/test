package p000;

import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class mb2 extends pa4 implements ba1 {

    /* JADX INFO: renamed from: a */
    public int f10462a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ lb2 f10463b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ ic2 f10464c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mb2(lb2 lb2Var, ic2 ic2Var, Continuation<? super mb2> continuation) {
        super(2, continuation);
        this.f10463b = lb2Var;
        this.f10464c = ic2Var;
    }

    @Override // p000.AbstractC2620on
    public final Continuation create(Object obj, Continuation continuation) {
        return new mb2(this.f10463b, this.f10464c, continuation);
    }

    @Override // p000.ba1
    public final Object invoke(Object obj, Object obj2) {
        return ((mb2) create((qa0) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0037, code lost:
    
        if (kotlin.Unit.INSTANCE == r0) goto L15;
     */
    @Override // p000.AbstractC2620on
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
        /*
            r5 = this;
            java.lang.Object r0 = p000.vz1.getCOROUTINE_SUSPENDED()
            int r1 = r5.f10462a
            lb2 r2 = r5.f10463b
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L1f
            if (r1 == r4) goto L1b
            if (r1 != r3) goto L14
            kotlin.AbstractC2425a.m6890b(r6)
            goto L3a
        L14:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            p000.C0522cg.m1953m(r5)
            r5 = 0
            return r5
        L1b:
            kotlin.AbstractC2425a.m6890b(r6)
            goto L31
        L1f:
            kotlin.AbstractC2425a.m6890b(r6)
            jm1 r6 = r2.f9765a
            r5.f10462a = r4
            nc2 r6 = (p000.nc2) r6
            ic2 r1 = r5.f10464c
            java.lang.Object r6 = r6.mo4970a(r1, r5)
            if (r6 != r0) goto L31
            goto L39
        L31:
            jm1 r6 = r2.f9765a
            r5.f10462a = r3
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            if (r5 != r0) goto L3a
        L39:
            return r0
        L3a:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.mb2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
