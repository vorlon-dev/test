package p000;

import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public class kr1 extends AbstractC3098zn implements h82, Serializable {

    /* JADX INFO: renamed from: e */
    public final transient zm3 f9414e;

    /* JADX INFO: renamed from: f */
    public final transient int f9415f;

    public kr1(zm3 zm3Var, int i) {
        this.f9414e = zm3Var;
        this.f9415f = i;
    }

    @Override // p000.AbstractC2899v1
    /* JADX INFO: renamed from: b */
    public final boolean mo6906b(Object obj) {
        return obj != null && super.mo6906b(obj);
    }

    @Override // p000.AbstractC2899v1
    /* JADX INFO: renamed from: c */
    public final Map mo3504c() {
        throw new AssertionError("should never be called");
    }

    @Override // p000.tn2
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // p000.AbstractC2899v1
    /* JADX INFO: renamed from: d */
    public final Collection mo3505d() {
        return new qr1(this);
    }

    @Override // p000.AbstractC2899v1
    /* JADX INFO: renamed from: e */
    public final Set mo3506e() {
        throw new AssertionError("unreachable");
    }

    @Override // p000.AbstractC2899v1, p000.tn2
    public final Collection entries() {
        return (br1) super.entries();
    }

    @Override // p000.AbstractC2899v1
    /* JADX INFO: renamed from: f */
    public final Collection mo3507f() {
        return new rr1(this);
    }

    @Override // p000.AbstractC2899v1
    /* JADX INFO: renamed from: g */
    public final Iterator mo3508g() {
        return new or1(this);
    }

    @Override // p000.AbstractC2899v1, p000.tn2
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public nr1 mo6904a() {
        return this.f9414e;
    }

    @Override // p000.tn2
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public final ir1 get(Object obj) {
        ir1 ir1Var = (ir1) this.f9414e.get(obj);
        if (ir1Var != null) {
            return ir1Var;
        }
        fr1 fr1Var = ir1.f7484b;
        return um3.f17079e;
    }

    @Override // p000.AbstractC2899v1, p000.tn2
    public final Set keySet() {
        return this.f9414e.keySet();
    }

    @Override // p000.tn2
    public final boolean put(Object obj, Object obj2) {
        throw new UnsupportedOperationException();
    }

    @Override // p000.AbstractC2899v1, p000.tn2
    public final boolean remove(Object obj, Object obj2) {
        throw new UnsupportedOperationException();
    }

    @Override // p000.tn2
    public final int size() {
        return this.f9415f;
    }

    @Override // p000.AbstractC2899v1, p000.tn2
    public final Collection values() {
        return (br1) super.values();
    }
}
