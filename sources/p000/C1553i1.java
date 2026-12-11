package p000;

import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;

/* JADX INFO: renamed from: i1 */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public class C1553i1 implements Iterator {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f6902a = 0;

    /* JADX INFO: renamed from: b */
    public final Iterator f6903b;

    /* JADX INFO: renamed from: c */
    public Object f6904c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f6905d;

    public C1553i1(C2726r1 c2726r1) {
        this.f6905d = c2726r1;
        Collection collection = c2726r1.f14510b;
        this.f6904c = collection;
        this.f6903b = collection instanceof List ? ((List) collection).listIterator() : collection.iterator();
    }

    /* JADX INFO: renamed from: a */
    public void m4761a() {
        C2726r1 c2726r1 = (C2726r1) this.f6905d;
        c2726r1.m9436b();
        if (c2726r1.f14510b != ((Collection) this.f6904c)) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f6902a) {
            case 0:
                break;
            case 1:
                break;
            default:
                m4761a();
                break;
        }
        return this.f6903b.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i = this.f6902a;
        Iterator it = this.f6903b;
        switch (i) {
            case 0:
                Map.Entry entry = (Map.Entry) it.next();
                this.f6904c = (Collection) entry.getValue();
                return ((C2349j1) this.f6905d).m6214a(entry);
            case 1:
                Map.Entry entry2 = (Map.Entry) it.next();
                this.f6904c = entry2;
                return entry2.getKey();
            default:
                m4761a();
                return it.next();
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        int i = this.f6902a;
        Object obj = this.f6905d;
        Iterator it = this.f6903b;
        switch (i) {
            case 0:
                jd1.m6401A(((Collection) this.f6904c) != null, "no calls to next() since the last call to remove()");
                it.remove();
                ((C2349j1) obj).f8102d.f4725f -= ((Collection) this.f6904c).size();
                ((Collection) this.f6904c).clear();
                this.f6904c = null;
                break;
            case 1:
                jd1.m6401A(((Map.Entry) this.f6904c) != null, "no calls to next() since the last call to remove()");
                Collection collection = (Collection) ((Map.Entry) this.f6904c).getValue();
                it.remove();
                ((C2397k1) obj).f8840b.f4725f -= collection.size();
                collection.clear();
                this.f6904c = null;
                break;
            default:
                it.remove();
                C2726r1 c2726r1 = (C2726r1) obj;
                c2726r1.f14513e.f4725f--;
                c2726r1.m9437c();
                break;
        }
    }

    public C1553i1(C2726r1 c2726r1, ListIterator listIterator) {
        this.f6905d = c2726r1;
        this.f6904c = c2726r1.f14510b;
        this.f6903b = listIterator;
    }

    public C1553i1(C2397k1 c2397k1, Iterator it) {
        this.f6903b = it;
        this.f6905d = c2397k1;
    }

    public C1553i1(C2349j1 c2349j1) {
        this.f6905d = c2349j1;
        this.f6903b = c2349j1.f8101c.entrySet().iterator();
    }
}
