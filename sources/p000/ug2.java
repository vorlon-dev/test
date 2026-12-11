package p000;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class ug2 extends AbstractC2984x1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f17007a;

    /* JADX INFO: renamed from: b */
    public final tg2 f17008b;

    public /* synthetic */ ug2(tg2 tg2Var, int i) {
        this.f17007a = i;
        this.f17008b = tg2Var;
    }

    @Override // p000.AbstractC2984x1
    /* JADX INFO: renamed from: a */
    public final int mo10214a() {
        switch (this.f17007a) {
            case 0:
                break;
        }
        return this.f17008b.f16101x;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean add(Object obj) {
        switch (this.f17007a) {
            case 0:
                ((Map.Entry) obj).getClass();
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean addAll(Collection collection) {
        int i = this.f17007a;
        collection.getClass();
        switch (i) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        switch (this.f17007a) {
            case 0:
                this.f17008b.clear();
                break;
            default:
                this.f17008b.clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        int i = this.f17007a;
        tg2 tg2Var = this.f17008b;
        switch (i) {
            case 0:
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                tg2Var.getClass();
                int iM10030g = tg2Var.m10030g(entry.getKey());
                if (iM10030g < 0) {
                    return false;
                }
                Object[] objArr = tg2Var.f16094b;
                objArr.getClass();
                return nz1.m7903b(objArr[iM10030g], entry.getValue());
            default:
                return tg2Var.containsKey(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean containsAll(Collection collection) {
        switch (this.f17007a) {
            case 0:
                collection.getClass();
                return this.f17008b.m10028e(collection);
            default:
                return super.containsAll(collection);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        switch (this.f17007a) {
            case 0:
                break;
        }
        return this.f17008b.isEmpty();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        int i = this.f17007a;
        tg2 tg2Var = this.f17008b;
        switch (i) {
            case 0:
                tg2Var.getClass();
                return new qg2(tg2Var, 0);
            default:
                tg2Var.getClass();
                return new qg2(tg2Var, 1);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        int i = this.f17007a;
        tg2 tg2Var = this.f17008b;
        switch (i) {
            case 0:
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    tg2Var.getClass();
                    tg2Var.m10026c();
                    int iM10030g = tg2Var.m10030g(entry.getKey());
                    if (iM10030g >= 0) {
                        Object[] objArr = tg2Var.f16094b;
                        objArr.getClass();
                        if (nz1.m7903b(objArr[iM10030g], entry.getValue())) {
                            tg2Var.m10034k(iM10030g);
                            return true;
                        }
                    }
                }
                return false;
            default:
                tg2Var.m10026c();
                int iM10030g2 = tg2Var.m10030g(obj);
                if (iM10030g2 < 0) {
                    return false;
                }
                tg2Var.m10034k(iM10030g2);
                return true;
        }
    }

    @Override // java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean removeAll(Collection collection) {
        int i = this.f17007a;
        tg2 tg2Var = this.f17008b;
        collection.getClass();
        switch (i) {
            case 0:
                tg2Var.m10026c();
                break;
            default:
                tg2Var.m10026c();
                break;
        }
        return super.removeAll(collection);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean retainAll(Collection collection) {
        int i = this.f17007a;
        tg2 tg2Var = this.f17008b;
        collection.getClass();
        switch (i) {
            case 0:
                tg2Var.m10026c();
                break;
            default:
                tg2Var.m10026c();
                break;
        }
        return super.retainAll(collection);
    }
}
