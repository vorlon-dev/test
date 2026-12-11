package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class r02 extends mo4 {

    /* JADX INFO: renamed from: b */
    public final Object f14496b;

    /* JADX INFO: renamed from: c */
    public boolean f14497c;

    public r02(Object obj) {
        super(0);
        this.f14496b = obj;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return !this.f14497c;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.f14497c) {
            qg1.m9207o();
            return null;
        }
        this.f14497c = true;
        return this.f14496b;
    }
}
