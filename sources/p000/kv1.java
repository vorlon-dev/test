package p000;

import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class kv1 extends pa4 implements n91 {

    /* JADX INFO: renamed from: a */
    public fr2 f9479a;

    /* JADX INFO: renamed from: b */
    public uu1 f9480b;

    /* JADX INFO: renamed from: c */
    public int f9481c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ uu1 f9482d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kv1(uu1 uu1Var, Continuation<? super kv1> continuation) {
        super(1, continuation);
        this.f9482d = uu1Var;
    }

    @Override // p000.AbstractC2620on
    public final Continuation create(Continuation continuation) {
        return new kv1(this.f9482d, continuation);
    }

    @Override // p000.n91
    public final Object invoke(Object obj) {
        return ((kv1) create((Continuation) obj)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x005e, code lost:
    
        if (r5.m10447B(r8) == r0) goto L22;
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
            int r1 = r8.f9481c
            r2 = 3
            r3 = 2
            r4 = 1
            uu1 r5 = r8.f9482d
            r6 = 0
            if (r1 == 0) goto L2a
            if (r1 == r4) goto L22
            if (r1 == r3) goto L1e
            if (r1 != r2) goto L18
            kotlin.AbstractC2425a.m6890b(r9)
            goto L61
        L18:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            p000.C0522cg.m1953m(r8)
            return r6
        L1e:
            kotlin.AbstractC2425a.m6890b(r9)
            goto L58
        L22:
            uu1 r1 = r8.f9480b
            fr2 r4 = r8.f9479a
            kotlin.AbstractC2425a.m6890b(r9)
            goto L3e
        L2a:
            kotlin.AbstractC2425a.m6890b(r9)
            fr2 r9 = r5.f17228S
            r8.f9479a = r9
            r8.f9480b = r5
            r8.f9481c = r4
            java.lang.Object r1 = r9.m3855d(r8)
            if (r1 != r0) goto L3c
            goto L60
        L3c:
            r4 = r9
            r1 = r5
        L3e:
            java.util.ArrayList r9 = r1.f17227R     // Catch: java.lang.Throwable -> L64
            jv1 r7 = new jv1     // Catch: java.lang.Throwable -> L64
            r7.<init>(r1)     // Catch: java.lang.Throwable -> L64
            p000.h10.m4375Q0(r9, r7)     // Catch: java.lang.Throwable -> L64
            r4.m3857f(r6)
            r8.f9479a = r6
            r8.f9480b = r6
            r8.f9481c = r3
            java.lang.Object r9 = r5.m10448C(r8)
            if (r9 != r0) goto L58
            goto L60
        L58:
            r8.f9481c = r2
            java.lang.Object r8 = r5.m10447B(r8)
            if (r8 != r0) goto L61
        L60:
            return r0
        L61:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        L64:
            r8 = move-exception
            r4.m3857f(r6)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.kv1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
