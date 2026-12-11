package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class qz3 {
    public static final oz3 Companion = new oz3();

    /* JADX INFO: renamed from: a */
    public final i04 f14476a;

    /* JADX INFO: renamed from: b */
    public final i04 f14477b;

    public qz3(i04 i04Var, i04 i04Var2) {
        i04Var.getClass();
        i04Var2.getClass();
        this.f14476a = i04Var;
        this.f14477b = i04Var2;
    }

    /* JADX INFO: renamed from: a */
    public final double m9431a() {
        Double dMo4759c = this.f14476a.mo4759c();
        if (dMo4759c != null) {
            double dDoubleValue = dMo4759c.doubleValue();
            if (0.0d <= dDoubleValue && dDoubleValue <= 1.0d) {
                return dDoubleValue;
            }
        }
        Double dMo4759c2 = this.f14477b.mo4759c();
        if (dMo4759c2 != null) {
            double dDoubleValue2 = dMo4759c2.doubleValue();
            if (0.0d <= dDoubleValue2 && dDoubleValue2 <= 1.0d) {
                return dDoubleValue2;
            }
        }
        return 1.0d;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x004d, code lost:
    
        if (r5.f14477b.mo4760d(r0) == r1) goto L21;
     */
    /* JADX INFO: renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m9432b(p000.z80 r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof p000.pz3
            if (r0 == 0) goto L13
            r0 = r6
            pz3 r0 = (p000.pz3) r0
            int r1 = r0.f13783c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f13783c = r1
            goto L18
        L13:
            pz3 r0 = new pz3
            r0.<init>(r5, r6)
        L18:
            java.lang.Object r6 = r0.f13781a
            java.lang.Object r1 = p000.vz1.getCOROUTINE_SUSPENDED()
            int r2 = r0.f13783c
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L37
            if (r2 == r4) goto L33
            if (r2 != r3) goto L2c
            kotlin.AbstractC2425a.m6890b(r6)
            goto L50
        L2c:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            p000.C0522cg.m1953m(r5)
            r5 = 0
            return r5
        L33:
            kotlin.AbstractC2425a.m6890b(r6)
            goto L45
        L37:
            kotlin.AbstractC2425a.m6890b(r6)
            r0.f13783c = r4
            i04 r6 = r5.f14476a
            java.lang.Object r6 = r6.mo4760d(r0)
            if (r6 != r1) goto L45
            goto L4f
        L45:
            r0.f13783c = r3
            i04 r5 = r5.f14477b
            java.lang.Object r5 = r5.mo4760d(r0)
            if (r5 != r1) goto L50
        L4f:
            return r1
        L50:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.qz3.m9432b(z80):java.lang.Object");
    }
}
