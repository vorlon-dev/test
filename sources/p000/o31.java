package p000;

import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class o31 extends pa4 implements da1 {

    /* JADX INFO: renamed from: a */
    public y21 f11563a;

    /* JADX INFO: renamed from: b */
    public int f11564b;

    /* JADX INFO: renamed from: c */
    public /* synthetic */ y21 f11565c;

    /* JADX INFO: renamed from: d */
    public /* synthetic */ Object f11566d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ ma3 f11567e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o31(ma3 ma3Var, Continuation continuation) {
        super(3, continuation);
        this.f11567e = ma3Var;
    }

    @Override // p000.da1
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        o31 o31Var = new o31(this.f11567e, (Continuation) obj3);
        o31Var.f11565c = (y21) obj;
        o31Var.f11566d = obj2;
        return o31Var.invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0043, code lost:
    
        if (r0.emit(r8, r7) == r2) goto L15;
     */
    @Override // p000.AbstractC2620on
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            y21 r0 = r7.f11565c
            java.lang.Object r1 = r7.f11566d
            java.lang.Object r2 = p000.vz1.getCOROUTINE_SUSPENDED()
            int r3 = r7.f11564b
            r4 = 2
            r5 = 1
            r6 = 0
            if (r3 == 0) goto L23
            if (r3 == r5) goto L1d
            if (r3 != r4) goto L17
            kotlin.AbstractC2425a.m6890b(r8)
            goto L46
        L17:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            p000.C0522cg.m1953m(r7)
            return r6
        L1d:
            y21 r0 = r7.f11563a
            kotlin.AbstractC2425a.m6890b(r8)
            goto L37
        L23:
            kotlin.AbstractC2425a.m6890b(r8)
            r7.f11565c = r6
            r7.f11566d = r6
            r7.f11563a = r0
            r7.f11564b = r5
            ma3 r8 = r7.f11567e
            java.lang.Object r8 = r8.invoke(r1, r7)
            if (r8 != r2) goto L37
            goto L45
        L37:
            r7.f11565c = r6
            r7.f11566d = r6
            r7.f11563a = r6
            r7.f11564b = r4
            java.lang.Object r7 = r0.emit(r8, r7)
            if (r7 != r2) goto L46
        L45:
            return r2
        L46:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.o31.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
