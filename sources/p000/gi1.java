package p000;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final enum gi1 extends ji1 {
    public gi1() {
        super("InBody", 6);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:360:0x05b9  */
    /* JADX WARN: Code duplicated, block: B:725:0x0b14  */
    /* JADX WARN: Code duplicated, block: B:757:0x0b9b  */
    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r12v6 gq0, still in use, count: 2, list:
          (r12v6 gq0) from 0x0226: INVOKE (r12v6 gq0) STATIC call: kh1.B(gq0):boolean A[MD:(gq0):boolean (m), WRAPPED] (LINE:50)
          (r12v6 gq0) from 0x022e: PHI (r12 I:??) = (r12v2 gq0), (r12v6 gq0) binds: [B:149:0x022d, B:849:0x022e] A[DONT_GENERATE, DONT_INLINE]
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
        	at jadx.core.dex.visitors.regions.TernaryMod.makeTernaryInsn(TernaryMod.java:132)
        	at jadx.core.dex.visitors.regions.TernaryMod.processRegion(TernaryMod.java:67)
        	at jadx.core.dex.visitors.regions.TernaryMod.enterRegion(TernaryMod.java:50)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:96)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.TernaryMod.process(TernaryMod.java:36)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.process(IfRegionVisitor.java:44)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.visit(IfRegionVisitor.java:30)
        */
    @Override // p000.ji1
    /* JADX INFO: renamed from: d */
    public final boolean mo383d(p000.ag4 r29, p000.kh1 r30) {
        /*
            Method dump skipped, instruction units count: 3768
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.gi1.mo383d(ag4, kh1):boolean");
    }

    /* JADX INFO: renamed from: e */
    public final boolean m4184e(ag4 ag4Var, kh1 kh1Var) {
        ag4Var.getClass();
        String str = ((wf4) ag4Var).f19645e;
        ArrayList arrayList = kh1Var.f9219e;
        if (kh1Var.m6806o(str) == null) {
            kh1Var.m6802k(this);
            return false;
        }
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            gq0 gq0Var = (gq0) arrayList.get(size);
            if (gq0Var.m11747o(str)) {
                kh1Var.m6804m(str);
                if (!kh1Var.m6800i(str)) {
                    kh1Var.m6802k(this);
                }
                kh1Var.m6780G(str);
                return true;
            }
            if (kh1.m6774B(gq0Var)) {
                kh1Var.m6802k(this);
                return false;
            }
        }
        return true;
    }
}
