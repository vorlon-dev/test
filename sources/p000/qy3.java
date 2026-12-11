package p000;

import com.google.firebase.C0618a;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class qy3 implements my3 {
    public static final ny3 Companion = new ny3();

    /* JADX INFO: renamed from: f */
    public static final double f14454f = Math.random();

    /* JADX INFO: renamed from: a */
    public final C0618a f14455a;

    /* JADX INFO: renamed from: b */
    public final m11 f14456b;

    /* JADX INFO: renamed from: c */
    public final qz3 f14457c;

    /* JADX INFO: renamed from: d */
    public final et0 f14458d;

    /* JADX INFO: renamed from: e */
    public final fa0 f14459e;

    public qy3(C0618a c0618a, m11 m11Var, qz3 qz3Var, et0 et0Var, fa0 fa0Var) {
        c0618a.getClass();
        m11Var.getClass();
        qz3Var.getClass();
        et0Var.getClass();
        fa0Var.getClass();
        this.f14455a = c0618a;
        this.f14456b = m11Var;
        this.f14457c = qz3Var;
        this.f14458d = et0Var;
        this.f14459e = fa0Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0076, code lost:
    
        if (r0.m9432b(r1) == r7) goto L31;
     */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object m9419a(p000.qy3 r6, p000.z80 r7) {
        /*
            qz3 r0 = r6.f14457c
            boolean r1 = r7 instanceof p000.py3
            if (r1 == 0) goto L15
            r1 = r7
            py3 r1 = (p000.py3) r1
            int r2 = r1.f13763c
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L15
            int r2 = r2 - r3
            r1.f13763c = r2
            goto L1a
        L15:
            py3 r1 = new py3
            r1.<init>(r6, r7)
        L1a:
            java.lang.Object r6 = r1.f13761a
            java.lang.Object r7 = p000.vz1.getCOROUTINE_SUSPENDED()
            int r2 = r1.f13763c
            r3 = 2
            r4 = 1
            java.lang.String r5 = "FirebaseSessions"
            if (r2 == 0) goto L3b
            if (r2 == r4) goto L37
            if (r2 != r3) goto L30
            kotlin.AbstractC2425a.m6890b(r6)
            goto L79
        L30:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            p000.C0522cg.m1953m(r6)
            r6 = 0
            return r6
        L37:
            kotlin.AbstractC2425a.m6890b(r6)
            goto L49
        L3b:
            kotlin.AbstractC2425a.m6890b(r6)
            j21 r6 = p000.j21.f8122a
            r1.f13763c = r4
            java.lang.Object r6 = r6.m6229b(r1)
            if (r6 != r7) goto L49
            goto L78
        L49:
            java.util.Map r6 = (java.util.Map) r6
            java.util.Collection r6 = r6.values()
            if (r6 == 0) goto L58
            boolean r2 = r6.isEmpty()
            if (r2 == 0) goto L58
            goto Lae
        L58:
            java.util.Iterator r6 = r6.iterator()
        L5c:
            boolean r2 = r6.hasNext()
            if (r2 == 0) goto Lae
            java.lang.Object r2 = r6.next()
            gb0 r2 = (p000.gb0) r2
            g5 r2 = r2.f5733a
            boolean r2 = r2.m4045a()
            if (r2 == 0) goto L5c
            r1.f13763c = r3
            java.lang.Object r6 = r0.m9432b(r1)
            if (r6 != r7) goto L79
        L78:
            return r7
        L79:
            i04 r6 = r0.f14476a
            java.lang.Boolean r6 = r6.mo4757a()
            if (r6 == 0) goto L86
        L81:
            boolean r4 = r6.booleanValue()
            goto L8f
        L86:
            i04 r6 = r0.f14477b
            java.lang.Boolean r6 = r6.mo4757a()
            if (r6 == 0) goto L8f
            goto L81
        L8f:
            if (r4 != 0) goto L99
            java.lang.String r6 = "Sessions SDK disabled through settings API. Events will not be sent."
            android.util.Log.d(r5, r6)
            java.lang.Boolean r6 = java.lang.Boolean.FALSE
            return r6
        L99:
            double r6 = p000.qy3.f14454f
            double r0 = r0.m9431a()
            int r6 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
            if (r6 > 0) goto La6
            java.lang.Boolean r6 = java.lang.Boolean.TRUE
            return r6
        La6:
            java.lang.String r6 = "Sessions SDK has dropped this session due to sampling."
            android.util.Log.d(r5, r6)
            java.lang.Boolean r6 = java.lang.Boolean.FALSE
            return r6
        Lae:
            java.lang.String r6 = "Sessions SDK disabled through data collection. Events will not be sent."
            android.util.Log.d(r5, r6)
            java.lang.Boolean r6 = java.lang.Boolean.FALSE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.qy3.m9419a(qy3, z80):java.lang.Object");
    }
}
