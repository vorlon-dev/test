package p000;

import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class e70 implements qw3 {

    /* JADX INFO: renamed from: a */
    public final AtomicReference f4129a;

    public e70(qw3 qw3Var) {
        this.f4129a = new AtomicReference(qw3Var);
    }

    @Override // p000.qw3
    public final Iterator iterator() {
        qw3 qw3Var = (qw3) this.f4129a.getAndSet(null);
        if (qw3Var != null) {
            return qw3Var.iterator();
        }
        C0522cg.m1953m("This sequence can be consumed only once.");
        return null;
    }
}
