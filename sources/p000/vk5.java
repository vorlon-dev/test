package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class vk5 extends mo4 {

    /* JADX INFO: renamed from: b */
    public boolean f17738b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f17739c;

    public vk5(Object obj) {
        super(3);
        this.f17739c = obj;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return !this.f17738b;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.f17738b) {
            qg1.m9207o();
            return null;
        }
        this.f17738b = true;
        return this.f17739c;
    }
}
