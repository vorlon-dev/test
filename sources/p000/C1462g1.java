package p000;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: renamed from: g1 */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C1462g1 implements Iterator {

    /* JADX INFO: renamed from: a */
    public final Iterator f5490a;

    /* JADX INFO: renamed from: b */
    public Object f5491b = null;

    /* JADX INFO: renamed from: c */
    public Collection f5492c = null;

    /* JADX INFO: renamed from: d */
    public Iterator f5493d = q02.f13790a;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ AbstractC1411f1 f5494e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ int f5495f;

    public C1462g1(AbstractC1411f1 abstractC1411f1, int i) {
        this.f5495f = i;
        this.f5494e = abstractC1411f1;
        this.f5490a = abstractC1411f1.f4724e.entrySet().iterator();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f5490a.hasNext() || this.f5493d.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!this.f5493d.hasNext()) {
            Map.Entry entry = (Map.Entry) this.f5490a.next();
            this.f5491b = entry.getKey();
            Collection collection = (Collection) entry.getValue();
            this.f5492c = collection;
            this.f5493d = collection.iterator();
        }
        Object obj = this.f5491b;
        Object next = this.f5493d.next();
        switch (this.f5495f) {
            case 0:
                return next;
            default:
                return new cr1(obj, next);
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        this.f5493d.remove();
        Collection collection = this.f5492c;
        Objects.requireNonNull(collection);
        if (collection.isEmpty()) {
            this.f5490a.remove();
        }
        this.f5494e.f4725f--;
    }
}
