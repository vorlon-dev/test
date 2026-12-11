package p000;

import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class zu1 extends pa4 implements n91 {

    /* JADX INFO: renamed from: a */
    public int f20748a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ dt1 f20749b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ at1 f20750c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ uu1 f20751d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zu1(dt1 dt1Var, at1 at1Var, uu1 uu1Var, Continuation<? super zu1> continuation) {
        super(1, continuation);
        this.f20749b = dt1Var;
        this.f20750c = at1Var;
        this.f20751d = uu1Var;
    }

    @Override // p000.AbstractC2620on
    public final Continuation create(Continuation continuation) {
        return new zu1(this.f20749b, this.f20750c, this.f20751d, continuation);
    }

    @Override // p000.n91
    public final Object invoke(Object obj) {
        return ((zu1) create((Continuation) obj)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0042, code lost:
    
        if (p000.uu1.m10441t(r6, r4, r9, r8) == r0) goto L19;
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
            int r1 = r8.f20748a
            r2 = 0
            r3 = 1
            at1 r4 = r8.f20750c
            r5 = 2
            uu1 r6 = r8.f20751d
            dt1 r7 = r8.f20749b
            if (r1 == 0) goto L23
            if (r1 == r3) goto L1f
            if (r1 != r5) goto L19
            kotlin.AbstractC2425a.m6890b(r9)
            goto L45
        L19:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            p000.C0522cg.m1953m(r8)
            return r2
        L1f:
            kotlin.AbstractC2425a.m6890b(r9)
            goto L3a
        L23:
            kotlin.AbstractC2425a.m6890b(r9)
            boolean r9 = r4.f1088i
            if (r9 == 0) goto L2c
            r9 = 0
            goto L2f
        L2c:
            r4.f1088i = r3
            r9 = r3
        L2f:
            r7.f3898h = r9
            r8.f20748a = r3
            java.lang.Object r9 = p000.uu1.m10445x(r6, r4, r7, r8)
            if (r9 != r0) goto L3a
            goto L44
        L3a:
            java.util.ArrayList r9 = r7.f3896f
            r8.f20748a = r5
            java.lang.Object r8 = p000.uu1.m10441t(r6, r4, r9, r8)
            if (r8 != r0) goto L45
        L44:
            return r0
        L45:
            p000.uu1.m10443v(r6, r7)
            st1 r8 = r7.f3897g
            java.util.ArrayList r9 = r7.f3895e
            if (r8 == 0) goto L63
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "InAppMessagesManager.logInAppMessagePreviewActions: Tags detected inside of the action click payload, ignoring because action came from IAM preview:: "
            r0.<init>(r1)
            r0.append(r8)
            java.lang.String r8 = r0.toString()
            qd2 r0 = p000.qd2.f14085a
            gc2 r0 = p000.gc2.DEBUG
            p000.qd2.m9188c(r0, r8, r2)
        L63:
            int r8 = r9.size()
            if (r8 <= 0) goto L7e
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r0 = "InAppMessagesManager.logInAppMessagePreviewActions: Outcomes detected inside of the action click payload, ignoring because action came from IAM preview: "
            r8.<init>(r0)
            r8.append(r9)
            java.lang.String r8 = r8.toString()
            qd2 r9 = p000.qd2.f14085a
            gc2 r9 = p000.gc2.DEBUG
            p000.qd2.m9188c(r9, r8, r2)
        L7e:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.zu1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
