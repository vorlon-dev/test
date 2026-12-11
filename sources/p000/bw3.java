package p000;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class bw3 {

    /* JADX INFO: renamed from: a */
    public static final yv3 f1808a = new yv3(new byte[0], 0, 0, false, false);

    /* JADX INFO: renamed from: b */
    public static final int f1809b;

    /* JADX INFO: renamed from: c */
    public static final AtomicReference[] f1810c;

    static {
        int iHighestOneBit = Integer.highestOneBit((Runtime.getRuntime().availableProcessors() * 2) - 1);
        f1809b = iHighestOneBit;
        AtomicReference[] atomicReferenceArr = new AtomicReference[iHighestOneBit];
        for (int i = 0; i < iHighestOneBit; i++) {
            atomicReferenceArr[i] = new AtomicReference();
        }
        f1810c = atomicReferenceArr;
    }

    /* JADX INFO: renamed from: a */
    public static final void m1665a(yv3 yv3Var) {
        yv3Var.getClass();
        if (yv3Var.f20046f != null || yv3Var.f20047g != null) {
            C0522cg.m1952l("Failed requirement.");
            return;
        }
        if (yv3Var.f20044d) {
            return;
        }
        AtomicReference atomicReference = f1810c[(int) (Thread.currentThread().getId() & (((long) f1809b) - 1))];
        yv3 yv3Var2 = f1808a;
        yv3 yv3Var3 = (yv3) atomicReference.getAndSet(yv3Var2);
        if (yv3Var3 == yv3Var2) {
            return;
        }
        int i = yv3Var3 != null ? yv3Var3.f20043c : 0;
        if (i >= 65536) {
            atomicReference.set(yv3Var3);
            return;
        }
        yv3Var.f20046f = yv3Var3;
        yv3Var.f20042b = 0;
        yv3Var.f20043c = i + 8192;
        atomicReference.set(yv3Var);
    }

    /* JADX INFO: renamed from: b */
    public static final yv3 m1666b() {
        AtomicReference atomicReference = f1810c[(int) (Thread.currentThread().getId() & (((long) f1809b) - 1))];
        yv3 yv3Var = f1808a;
        yv3 yv3Var2 = (yv3) atomicReference.getAndSet(yv3Var);
        if (yv3Var2 == yv3Var) {
            return new yv3();
        }
        if (yv3Var2 == null) {
            atomicReference.set(null);
            return new yv3();
        }
        atomicReference.set(yv3Var2.f20046f);
        yv3Var2.f20046f = null;
        yv3Var2.f20043c = 0;
        return yv3Var2;
    }
}
