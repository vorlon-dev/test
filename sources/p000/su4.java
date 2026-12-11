package p000;

import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class su4 extends pa4 implements n91 {

    /* JADX INFO: renamed from: a */
    public int f15705a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f15706b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ ju4 f15707c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public su4(String str, ju4 ju4Var, Continuation<? super su4> continuation) {
        super(1, continuation);
        this.f15706b = str;
        this.f15707c = ju4Var;
    }

    @Override // p000.AbstractC2620on
    public final Continuation create(Continuation continuation) {
        return new su4(this.f15706b, this.f15707c, continuation);
    }

    @Override // p000.n91
    public final Object invoke(Object obj) {
        return ((su4) create((Continuation) obj)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x002e, code lost:
    
        if (r1.m6598j(null, r6) == r0) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0052, code lost:
    
        if (r7.m6598j(r1, r6) == r0) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x005b, code lost:
    
        if (p000.ju4.m6590b(r1, r6) == r0) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x005d, code lost:
    
        return r0;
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
            int r1 = r6.f15705a
            r2 = 0
            r3 = 3
            r4 = 2
            r5 = 1
            if (r1 == 0) goto L1d
            if (r1 == r5) goto L19
            if (r1 == r4) goto L19
            if (r1 != r3) goto L13
            goto L19
        L13:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            p000.C0522cg.m1953m(r6)
            return r2
        L19:
            kotlin.AbstractC2425a.m6890b(r7)
            goto L5e
        L1d:
            kotlin.AbstractC2425a.m6890b(r7)
            java.lang.String r7 = r6.f15706b
            ju4 r1 = r6.f15707c
            if (r7 != 0) goto L31
            r6.f15705a = r5
            ju4$a r7 = p000.ju4.Companion
            java.lang.Object r6 = r1.m6598j(r2, r6)
            if (r6 != r0) goto L5e
            goto L5d
        L31:
            java.lang.String r1 = r1.f8725j
            boolean r7 = r7.equals(r1)
            ju4 r1 = r6.f15707c
            if (r7 != 0) goto L55
            boolean r7 = r1.f8731p
            if (r7 != 0) goto L5e
            ju4 r7 = r6.f15707c
            ut1 r7 = r7.f8724i
            if (r7 == 0) goto L48
            r7.m10436i()
        L48:
            ju4 r7 = r6.f15707c
            java.lang.Integer r1 = r7.f8726k
            r6.f15705a = r4
            java.lang.Object r6 = r7.m6598j(r1, r6)
            if (r6 != r0) goto L5e
            goto L5d
        L55:
            r6.f15705a = r3
            java.lang.Object r6 = p000.ju4.m6590b(r1, r6)
            if (r6 != r0) goto L5e
        L5d:
            return r0
        L5e:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.su4.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
