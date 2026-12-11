package p000;

import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class tu1 extends pa4 implements n91 {

    /* JADX INFO: renamed from: a */
    public int f16499a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ uu1 f16500b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ String f16501c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tu1(uu1 uu1Var, String str, Continuation<? super tu1> continuation) {
        super(1, continuation);
        this.f16500b = uu1Var;
        this.f16501c = str;
    }

    @Override // p000.AbstractC2620on
    public final Continuation create(Continuation continuation) {
        return new tu1(this.f16500b, this.f16501c, continuation);
    }

    @Override // p000.n91
    public final Object invoke(Object obj) {
        return ((tu1) create((Continuation) obj)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x004e  */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0054, code lost:
    
        if (p000.uu1.m10442u(r2, r8, r7) == r0) goto L22;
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
            int r1 = r7.f16499a
            uu1 r2 = r7.f16500b
            r3 = 3
            r4 = 2
            r5 = 1
            if (r1 == 0) goto L26
            if (r1 == r5) goto L22
            if (r1 == r4) goto L1e
            if (r1 != r3) goto L17
            kotlin.AbstractC2425a.m6890b(r8)
            goto L57
        L17:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            p000.C0522cg.m1953m(r7)
            r7 = 0
            return r7
        L1e:
            kotlin.AbstractC2425a.m6890b(r8)
            goto L4a
        L22:
            kotlin.AbstractC2425a.m6890b(r8)
            goto L3d
        L26:
            kotlin.AbstractC2425a.m6890b(r8)
            lk1 r8 = r2.f17217H
            aq1 r1 = new aq1
            java.lang.String r6 = r7.f16501c
            r1.<init>(r6)
            r7.f16499a = r5
            d70 r8 = (p000.d70) r8
            java.lang.Object r8 = r8.m2913b(r1, r7)
            if (r8 != r0) goto L3d
            goto L56
        L3d:
            d40 r8 = (p000.d40) r8
            r7.f16499a = r4
            e40 r8 = (p000.e40) r8
            java.lang.Object r8 = r8.await(r7)
            if (r8 != r0) goto L4a
            goto L56
        L4a:
            yr3 r8 = (p000.yr3) r8
            if (r8 == 0) goto L57
            r7.f16499a = r3
            java.lang.Object r7 = p000.uu1.m10442u(r2, r8, r7)
            if (r7 != r0) goto L57
        L56:
            return r0
        L57:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.tu1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
