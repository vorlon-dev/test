package p000;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class n85 implements Iterator {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f11034a = 0;

    /* JADX INFO: renamed from: b */
    public final Iterator f11035b;

    /* JADX INFO: renamed from: c */
    public final Iterator f11036c;

    public n85(ga5 ga5Var, Iterator it, Iterator it2) {
        this.f11035b = it;
        this.f11036c = it2;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f11034a) {
            case 0:
                if (this.f11035b.hasNext()) {
                    return true;
                }
                return this.f11036c.hasNext();
            default:
                return this.f11035b.hasNext() || this.f11036c.hasNext();
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i = this.f11034a;
        Iterator it = this.f11036c;
        Iterator it2 = this.f11035b;
        switch (i) {
            case 0:
                if (it2.hasNext()) {
                    return new ej5(((Integer) it2.next()).toString());
                }
                if (it.hasNext()) {
                    return new ej5((String) it.next());
                }
                qg1.m9207o();
                return null;
            default:
                return it2.hasNext() ? it2.next() : it.next();
        }
    }

    public n85(Iterator it, Iterator it2) {
        this.f11035b = it;
        this.f11036c = it2;
    }
}
