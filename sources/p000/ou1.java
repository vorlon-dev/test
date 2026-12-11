package p000;

import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class ou1 extends pa4 implements n91 {

    /* JADX INFO: renamed from: a */
    public int f12915a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ uu1 f12916b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ou1(uu1 uu1Var, Continuation<? super ou1> continuation) {
        super(1, continuation);
        this.f12916b = uu1Var;
    }

    @Override // p000.AbstractC2620on
    public final Continuation create(Continuation continuation) {
        return new ou1(this.f12916b, continuation);
    }

    @Override // p000.n91
    public final Object invoke(Object obj) {
        return ((ou1) create((Continuation) obj)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0074  */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x007a, code lost:
    
        if (p000.uu1.m10442u(r5, r8, r7) == r0) goto L26;
     */
    @Override // p000.AbstractC2620on
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) throws java.lang.Throwable {
        /*
            r7 = this;
            java.lang.Object r0 = p000.vz1.getCOROUTINE_SUSPENDED()
            int r1 = r7.f12915a
            r2 = 3
            r3 = 2
            r4 = 1
            uu1 r5 = r7.f12916b
            if (r1 == 0) goto L26
            if (r1 == r4) goto L22
            if (r1 == r3) goto L1e
            if (r1 != r2) goto L17
            kotlin.AbstractC2425a.m6890b(r8)
            goto L7d
        L17:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            p000.C0522cg.m1953m(r7)
            r7 = 0
            return r7
        L1e:
            kotlin.AbstractC2425a.m6890b(r8)
            goto L70
        L22:
            kotlin.AbstractC2425a.m6890b(r8)
            goto L63
        L26:
            kotlin.AbstractC2425a.m6890b(r8)
            yp1 r8 = r5.f17241e
            tp4 r8 = (p000.tp4) r8
            tk1 r1 = p000.tk1.f16166a
            mq1 r8 = r8.f16326b
            fm2 r6 = r8.m10556a()
            lq1 r6 = (p000.lq1) r6
            java.lang.String r6 = r6.getOnesignalId()
            r1.getClass()
            boolean r1 = p000.tk1.m10067b(r6)
            if (r1 == 0) goto L47
            java.lang.String r8 = ""
            goto L51
        L47:
            fm2 r8 = r8.m10556a()
            lq1 r8 = (p000.lq1) r8
            java.lang.String r8 = r8.getOnesignalId()
        L51:
            lk1 r1 = r5.f17217H
            aq1 r6 = new aq1
            r6.<init>(r8)
            r7.f12915a = r4
            d70 r1 = (p000.d70) r1
            java.lang.Object r8 = r1.m2913b(r6, r7)
            if (r8 != r0) goto L63
            goto L7c
        L63:
            d40 r8 = (p000.d40) r8
            r7.f12915a = r3
            e40 r8 = (p000.e40) r8
            java.lang.Object r8 = r8.await(r7)
            if (r8 != r0) goto L70
            goto L7c
        L70:
            yr3 r8 = (p000.yr3) r8
            if (r8 == 0) goto L7d
            r7.f12915a = r2
            java.lang.Object r7 = p000.uu1.m10442u(r5, r8, r7)
            if (r7 != r0) goto L7d
        L7c:
            return r0
        L7d:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.ou1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
