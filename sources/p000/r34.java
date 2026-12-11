package p000;

import kotlin.AbstractC2425a;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class r34 implements jy1 {

    /* JADX INFO: renamed from: a */
    public final fr2 f14556a = new fr2();

    /* JADX INFO: renamed from: b */
    public final C2658pf f14557b = new C2658pf(0);

    /* JADX INFO: renamed from: c */
    public final hg0 f14558c = new hg0(new q34(2, null), 2);

    public r34(String str) {
    }

    @Override // p000.jy1
    /* JADX INFO: renamed from: a */
    public final Object mo6640a(sg0 sg0Var) {
        return new Integer(this.f14557b.f13396a.incrementAndGet());
    }

    @Override // p000.jy1
    /* JADX INFO: renamed from: b */
    public final x21 mo6641b() {
        return this.f14558c;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0056  */
    /* JADX WARN: Code duplicated, block: B:29:0x0061  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p000.jy1
    /* JADX INFO: renamed from: c */
    public final Object mo6642c(ba1 ba1Var, z80 z80Var) throws Throwable {
        p34 p34Var;
        fr2 fr2Var;
        boolean z;
        Throwable th;
        if (z80Var instanceof p34) {
            p34Var = (p34) z80Var;
            int i = p34Var.f13116e;
            if ((i & Integer.MIN_VALUE) != 0) {
                p34Var.f13116e = i - Integer.MIN_VALUE;
            } else {
                p34Var = new p34(this, z80Var);
            }
        } else {
            p34Var = new p34(this, z80Var);
        }
        Object obj = p34Var.f13114c;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = p34Var.f13116e;
        if (i2 != 0) {
            if (i2 != 1) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            z = p34Var.f13113b;
            fr2Var = p34Var.f13112a;
            try {
                AbstractC2425a.m6890b(obj);
                if (z) {
                    fr2Var.m3857f(null);
                }
                return obj;
            } catch (Throwable th2) {
                th = th2;
                if (z) {
                    fr2Var.m3857f(null);
                }
                throw th;
            }
        }
        AbstractC2425a.m6890b(obj);
        fr2 fr2Var2 = this.f14556a;
        boolean zM3856e = fr2Var2.m3856e();
        try {
            Object objValueOf = Boolean.valueOf(zM3856e);
            p34Var.f13112a = fr2Var2;
            p34Var.f13113b = zM3856e;
            p34Var.f13116e = 1;
            Object objInvoke = ba1Var.invoke(objValueOf, p34Var);
            if (objInvoke == coroutine_suspended) {
                return coroutine_suspended;
            }
            fr2Var = fr2Var2;
            z = zM3856e;
            obj = objInvoke;
            if (z) {
                fr2Var.m3857f(null);
            }
            return obj;
        } catch (Throwable th3) {
            fr2Var = fr2Var2;
            z = zM3856e;
            th = th3;
            if (z) {
                fr2Var.m3857f(null);
            }
            throw th;
        }
    }

    @Override // p000.jy1
    /* JADX INFO: renamed from: d */
    public final Object mo6643d(z80 z80Var) {
        return new Integer(this.f14557b.f13396a.get());
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x005f, code lost:
    
        if (r8 == r1) goto L25;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [r34] */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v6, types: [fr2] */
    @Override // p000.jy1
    /* JADX INFO: renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object mo6644e(p000.n91 r7, p000.z80 r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof p000.o34
            if (r0 == 0) goto L13
            r0 = r8
            o34 r0 = (p000.o34) r0
            int r1 = r0.f11578e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f11578e = r1
            goto L18
        L13:
            o34 r0 = new o34
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r8 = r0.f11576c
            java.lang.Object r1 = p000.vz1.getCOROUTINE_SUSPENDED()
            int r2 = r0.f11578e
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L43
            if (r2 == r4) goto L39
            if (r2 != r3) goto L33
            java.lang.Object r6 = r0.f11574a
            dr2 r6 = (p000.dr2) r6
            kotlin.AbstractC2425a.m6890b(r8)     // Catch: java.lang.Throwable -> L31
            goto L62
        L31:
            r7 = move-exception
            goto L68
        L33:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            p000.C0522cg.m1953m(r6)
            return r5
        L39:
            fr2 r6 = r0.f11575b
            java.lang.Object r7 = r0.f11574a
            n91 r7 = (p000.n91) r7
            kotlin.AbstractC2425a.m6890b(r8)
            goto L55
        L43:
            kotlin.AbstractC2425a.m6890b(r8)
            r0.f11574a = r7
            fr2 r6 = r6.f14556a
            r0.f11575b = r6
            r0.f11578e = r4
            java.lang.Object r8 = r6.m3855d(r0)
            if (r8 != r1) goto L55
            goto L61
        L55:
            r0.f11574a = r6     // Catch: java.lang.Throwable -> L31
            r0.f11575b = r5     // Catch: java.lang.Throwable -> L31
            r0.f11578e = r3     // Catch: java.lang.Throwable -> L31
            java.lang.Object r8 = r7.invoke(r0)     // Catch: java.lang.Throwable -> L31
            if (r8 != r1) goto L62
        L61:
            return r1
        L62:
            fr2 r6 = (p000.fr2) r6
            r6.m3857f(r5)
            return r8
        L68:
            fr2 r6 = (p000.fr2) r6
            r6.m3857f(r5)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.r34.mo6644e(n91, z80):java.lang.Object");
    }
}
