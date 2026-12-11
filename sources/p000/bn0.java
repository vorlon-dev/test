package p000;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class bn0 extends au3 {

    /* JADX INFO: renamed from: e */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f1641e = AtomicIntegerFieldUpdater.newUpdater(bn0.class, "_decision$volatile");
    private volatile /* synthetic */ int _decision$volatile;

    @Override // p000.au3, p000.c22
    /* JADX INFO: renamed from: e */
    public final void mo1239e(Object obj) throws zm0 {
        mo1240f(obj);
    }

    @Override // p000.au3, p000.c22
    /* JADX INFO: renamed from: f */
    public final void mo1240f(Object obj) throws zm0 {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        do {
            atomicIntegerFieldUpdater = f1641e;
            int i = atomicIntegerFieldUpdater.get(this);
            if (i != 0) {
                if (i != 1) {
                    C0522cg.m1953m("Already resumed");
                    return;
                } else {
                    oq4.m8571K(im4.m5000s(obj), uz1.intercepted(this.f1101d));
                    return;
                }
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, 0, 2));
    }
}
