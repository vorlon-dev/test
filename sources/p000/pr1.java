package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class pr1 extends mo4 {

    /* JADX INFO: renamed from: b */
    public final mo4 f13593b;

    /* JADX INFO: renamed from: c */
    public mo4 f13594c;

    public pr1(kr1 kr1Var) {
        super(0);
        this.f13593b = ((ir1) kr1Var.f9414e.values()).listIterator(0);
        this.f13594c = p02.f13045e;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f13594c.hasNext() || this.f13593b.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!this.f13594c.hasNext()) {
            this.f13594c = ((br1) this.f13593b.next()).iterator();
        }
        return this.f13594c.next();
    }
}
