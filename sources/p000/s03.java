package p000;

import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class s03 extends pa4 implements n91 {

    /* JADX INFO: renamed from: a */
    public int f15107a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ o03 f15108b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f15109c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s03(o03 o03Var, int i, Continuation<? super s03> continuation) {
        super(1, continuation);
        this.f15108b = o03Var;
        this.f15109c = i;
    }

    @Override // p000.AbstractC2620on
    public final Continuation create(Continuation continuation) {
        return new s03(this.f15108b, this.f15109c, continuation);
    }

    @Override // p000.n91
    public final Object invoke(Object obj) {
        return ((s03) create((Continuation) obj)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0043, code lost:
    
        if (((p000.l03) r7).m7017d(r2, r6) == r0) goto L17;
     */
    @Override // p000.AbstractC2620on
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            r6 = this;
            java.lang.Object r0 = p000.vz1.getCOROUTINE_SUSPENDED()
            int r1 = r6.f15107a
            int r2 = r6.f15109c
            o03 r3 = r6.f15108b
            r4 = 2
            r5 = 1
            if (r1 == 0) goto L21
            if (r1 == r5) goto L1d
            if (r1 != r4) goto L16
            kotlin.AbstractC2425a.m6890b(r7)
            goto L46
        L16:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            p000.C0522cg.m1953m(r6)
            r6 = 0
            return r6
        L1d:
            kotlin.AbstractC2425a.m6890b(r7)
            goto L31
        L21:
            kotlin.AbstractC2425a.m6890b(r7)
            pn1 r7 = r3.f11508d
            r6.f15107a = r5
            yy2 r7 = (p000.yy2) r7
            java.lang.Object r7 = r7.m11814h(r2, r5, r6)
            if (r7 != r0) goto L31
            goto L45
        L31:
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r7 = r7.booleanValue()
            if (r7 == 0) goto L46
            vn1 r7 = r3.f11509e
            r6.f15107a = r4
            l03 r7 = (p000.l03) r7
            java.lang.Object r6 = r7.m7017d(r2, r6)
            if (r6 != r0) goto L46
        L45:
            return r0
        L46:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.s03.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
