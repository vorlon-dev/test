package p000;

import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class au1 extends pa4 implements ba1 {

    /* JADX INFO: renamed from: a */
    public int f1097a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ut1 f1098b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public au1(ut1 ut1Var, Continuation<? super au1> continuation) {
        super(2, continuation);
        this.f1098b = ut1Var;
    }

    @Override // p000.AbstractC2620on
    public final Continuation create(Object obj, Continuation continuation) {
        return new au1(this.f1098b, continuation);
    }

    @Override // p000.ba1
    public final Object invoke(Object obj, Object obj2) {
        return ((au1) create((qa0) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0060, code lost:
    
        if (r5 == r0) goto L26;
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
            int r1 = r5.f1097a
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L1d
            if (r1 == r3) goto L19
            if (r1 != r2) goto L12
            kotlin.AbstractC2425a.m6890b(r6)
            goto L66
        L12:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            p000.C0522cg.m1953m(r5)
            r5 = 0
            return r5
        L19:
            kotlin.AbstractC2425a.m6890b(r6)
            goto L2b
        L1d:
            kotlin.AbstractC2425a.m6890b(r6)
            r5.f1097a = r3
            r3 = 600(0x258, double:2.964E-321)
            java.lang.Object r6 = p000.t93.m9976k(r3, r5)
            if (r6 != r0) goto L2b
            goto L62
        L2b:
            ut1 r6 = r5.f1098b
            boolean r1 = r6.f17180n
            if (r1 == 0) goto L63
            android.widget.RelativeLayout r1 = r6.f17183q
            if (r1 == 0) goto L63
            r5.f1097a = r2
            nt4 r2 = new nt4
            r2.<init>()
            wt1 r3 = new wt1
            r3.<init>(r6, r2)
            boolean r6 = r6.f17170d
            r4 = 0
            if (r6 == 0) goto L48
            r6 = r4
            goto L4a
        L48:
            int r6 = p000.ut1.f17165w
        L4a:
            android.animation.ValueAnimator r6 = p000.ut1.m10429b(r1, r6, r4, r3)
            r6.start()
            ws r6 = r2.f11356a
            java.lang.Object r5 = r6.receive(r5)
            java.lang.Object r6 = p000.vz1.getCOROUTINE_SUSPENDED()
            if (r5 != r6) goto L5e
            goto L60
        L5e:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
        L60:
            if (r5 != r0) goto L66
        L62:
            return r0
        L63:
            r6.m10430c()
        L66:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.au1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
