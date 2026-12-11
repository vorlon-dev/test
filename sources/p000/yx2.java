package p000;

import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class yx2 extends pa4 implements n91 {

    /* JADX INFO: renamed from: a */
    public int f20106a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ zx2 f20107b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yx2(zx2 zx2Var, Continuation<? super yx2> continuation) {
        super(1, continuation);
        this.f20107b = zx2Var;
    }

    @Override // p000.AbstractC2620on
    public final Continuation create(Continuation continuation) {
        return new yx2(this.f20107b, continuation);
    }

    @Override // p000.n91
    public final Object invoke(Object obj) {
        return ((yx2) create((Continuation) obj)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0067, code lost:
    
        if (((p000.fy2) r6).m3978c(r4, r1, r5) == r0) goto L25;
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
            int r1 = r5.f20106a
            r2 = 2
            r3 = 1
            zx2 r4 = r5.f20107b
            if (r1 == 0) goto L21
            if (r1 == r3) goto L1d
            if (r1 != r2) goto L16
            kotlin.AbstractC2425a.m6890b(r6)     // Catch: java.lang.Throwable -> L14
            goto L6a
        L14:
            r5 = move-exception
            goto L75
        L16:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            p000.C0522cg.m1953m(r5)
            r5 = 0
            return r5
        L1d:
            kotlin.AbstractC2425a.m6890b(r6)     // Catch: java.lang.Throwable -> L14
            goto L34
        L21:
            kotlin.AbstractC2425a.m6890b(r6)
            android.content.Context r6 = r4.getApplicationContext()     // Catch: java.lang.Throwable -> L14
            r6.getClass()     // Catch: java.lang.Throwable -> L14
            r5.f20106a = r3     // Catch: java.lang.Throwable -> L14
            java.lang.Object r6 = p000.m33.m7376h(r6, r5)     // Catch: java.lang.Throwable -> L14
            if (r6 != r0) goto L34
            goto L69
        L34:
            java.lang.Boolean r6 = (java.lang.Boolean) r6     // Catch: java.lang.Throwable -> L14
            boolean r6 = r6.booleanValue()     // Catch: java.lang.Throwable -> L14
            if (r6 != 0) goto L47
            kotlin.Unit r5 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L14
            vl2 r6 = new vl2
            r6.<init>(r4, r3)
            r4.runOnUiThread(r6)
            return r5
        L47:
            m33 r6 = p000.m33.f10330a     // Catch: java.lang.Throwable -> L14
            r6.getClass()     // Catch: java.lang.Throwable -> L14
            zo1 r6 = p000.m33.m7373e()     // Catch: java.lang.Throwable -> L14
            java.lang.Class<in1> r1 = p000.in1.class
            java.lang.Object r6 = r6.mo3527a(r1)     // Catch: java.lang.Throwable -> L14
            in1 r6 = (p000.in1) r6     // Catch: java.lang.Throwable -> L14
            android.content.Intent r1 = r4.getIntent()     // Catch: java.lang.Throwable -> L14
            r1.getClass()     // Catch: java.lang.Throwable -> L14
            r5.f20106a = r2     // Catch: java.lang.Throwable -> L14
            fy2 r6 = (p000.fy2) r6     // Catch: java.lang.Throwable -> L14
            java.lang.Object r5 = r6.m3978c(r4, r1, r5)     // Catch: java.lang.Throwable -> L14
            if (r5 != r0) goto L6a
        L69:
            return r0
        L6a:
            vl2 r5 = new vl2
            r5.<init>(r4, r3)
            r4.runOnUiThread(r5)
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        L75:
            vl2 r6 = new vl2
            r6.<init>(r4, r3)
            r4.runOnUiThread(r6)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.yx2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
