package p000;

import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class sg0 extends pa4 implements ba1 {

    /* JADX INFO: renamed from: a */
    public zl3 f15424a;

    /* JADX INFO: renamed from: b */
    public int f15425b;

    /* JADX INFO: renamed from: c */
    public /* synthetic */ Object f15426c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ zl3 f15427d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ tg0 f15428e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ Object f15429f;

    /* JADX INFO: renamed from: v */
    public final /* synthetic */ boolean f15430v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sg0(zl3 zl3Var, tg0 tg0Var, Object obj, boolean z, Continuation continuation) {
        super(2, continuation);
        this.f15427d = zl3Var;
        this.f15428e = tg0Var;
        this.f15429f = obj;
        this.f15430v = z;
    }

    @Override // p000.AbstractC2620on
    public final Continuation create(Object obj, Continuation continuation) {
        sg0 sg0Var = new sg0(this.f15427d, this.f15428e, this.f15429f, this.f15430v, continuation);
        sg0Var.f15426c = obj;
        return sg0Var;
    }

    @Override // p000.ba1
    public final Object invoke(Object obj, Object obj2) {
        return ((sg0) create((rz0) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x006e, code lost:
    
        if (r9 == r0) goto L21;
     */
    @Override // p000.AbstractC2620on
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) throws java.io.IOException {
        /*
            r8 = this;
            java.lang.Object r0 = p000.vz1.getCOROUTINE_SUSPENDED()
            int r1 = r8.f15425b
            java.lang.Object r2 = r8.f15429f
            tg0 r3 = r8.f15428e
            zl3 r4 = r8.f15427d
            r5 = 2
            r6 = 1
            r7 = 0
            if (r1 == 0) goto L29
            if (r1 == r6) goto L1f
            if (r1 != r5) goto L19
            kotlin.AbstractC2425a.m6890b(r9)
            goto L71
        L19:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            p000.C0522cg.m1953m(r8)
            return r7
        L1f:
            zl3 r1 = r8.f15424a
            java.lang.Object r6 = r8.f15426c
            rz0 r6 = (p000.rz0) r6
            kotlin.AbstractC2425a.m6890b(r9)
            goto L44
        L29:
            kotlin.AbstractC2425a.m6890b(r9)
            java.lang.Object r9 = r8.f15426c
            rz0 r9 = (p000.rz0) r9
            jy1 r1 = r3.m10021h()
            r8.f15426c = r9
            r8.f15424a = r4
            r8.f15425b = r6
            java.lang.Object r1 = r1.mo6640a(r8)
            if (r1 != r0) goto L41
            goto L70
        L41:
            r6 = r9
            r9 = r1
            r1 = r4
        L44:
            java.lang.Number r9 = (java.lang.Number) r9
            int r9 = r9.intValue()
            r1.f20617a = r9
            r8.f15426c = r7
            r8.f15424a = r7
            r8.f15425b = r5
            java.util.concurrent.atomic.AtomicBoolean r9 = r6.f3330c
            boolean r9 = r9.get()
            if (r9 != 0) goto L8c
            java.io.File r9 = r6.f3328a
            qg0 r1 = new qg0
            r1.<init>(r6, r2, r7)
            java.lang.Object r9 = p000.tx3.m10178c(r9, r1, r8)
            java.lang.Object r1 = p000.vz1.getCOROUTINE_SUSPENDED()
            if (r9 != r1) goto L6c
            goto L6e
        L6c:
            kotlin.Unit r9 = kotlin.Unit.INSTANCE
        L6e:
            if (r9 != r0) goto L71
        L70:
            return r0
        L71:
            boolean r8 = r8.f15430v
            if (r8 == 0) goto L89
            r55 r8 = r3.f16085h
            if0 r9 = new if0
            if (r2 == 0) goto L80
            int r0 = r2.hashCode()
            goto L81
        L80:
            r0 = 0
        L81:
            int r1 = r4.f20617a
            r9.<init>(r2, r0, r1)
            r8.m9462o(r9)
        L89:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        L8c:
            java.lang.String r8 = "This scope has already been closed."
            p000.C0522cg.m1953m(r8)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.sg0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
