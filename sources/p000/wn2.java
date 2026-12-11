package p000;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class wn2 extends AbstractC2899v1 implements h82 {

    /* JADX INFO: renamed from: e */
    public final h82 f18472e;

    /* JADX INFO: renamed from: f */
    public final kl5 f18473f;

    public wn2(h82 h82Var, kl5 kl5Var) {
        h82Var.getClass();
        this.f18472e = h82Var;
        this.f18473f = kl5Var;
    }

    @Override // p000.AbstractC2899v1
    /* JADX INFO: renamed from: c */
    public final Map mo3504c() {
        return new ih2(this.f18472e.mo6904a(), new eh1(this, 8));
    }

    @Override // p000.tn2
    public final void clear() {
        this.f18472e.clear();
    }

    @Override // p000.AbstractC2899v1
    /* JADX INFO: renamed from: d */
    public final Collection mo3505d() {
        return new C2857u1(this, 0);
    }

    @Override // p000.AbstractC2899v1
    /* JADX INFO: renamed from: e */
    public final Set mo3506e() {
        return this.f18472e.keySet();
    }

    @Override // p000.AbstractC2899v1
    /* JADX INFO: renamed from: f */
    public final Collection mo3507f() {
        return new g10(this.f18472e.entries(), new eh2(this.f18473f, 0));
    }

    @Override // p000.AbstractC2899v1
    /* JADX INFO: renamed from: g */
    public final Iterator mo3508g() {
        return new o02(this.f18472e.entries().iterator(), new eh2(this.f18473f, 1));
    }

    @Override // p000.tn2
    public final List get(Object obj) {
        return w95.m10963y((List) this.f18472e.get(obj), new dh2(this.f18473f, obj));
    }

    @Override // p000.AbstractC2899v1, p000.tn2
    public final boolean isEmpty() {
        return this.f18472e.isEmpty();
    }

    @Override // p000.tn2
    public final boolean put(Object obj, Object obj2) {
        throw new UnsupportedOperationException();
    }

    @Override // p000.AbstractC2899v1, p000.tn2
    public final boolean remove(Object obj, Object obj2) {
        return get(obj).remove(obj2);
    }

    @Override // p000.tn2
    public final int size() {
        return this.f18472e.size();
    }
}
