package p000;

import java.util.AbstractMap;
import java.util.ArrayDeque;
import java.util.Comparator;
import java.util.EmptyStackException;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class as1 implements Iterator {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f1073a;

    /* JADX INFO: renamed from: b */
    public final Object f1074b;

    public as1(l52 l52Var, Object obj, Comparator comparator) {
        this.f1073a = 2;
        this.f1074b = new ArrayDeque();
        while (!l52Var.isEmpty()) {
            int iCompare = obj != null ? comparator.compare(l52Var.getKey(), obj) : 1;
            if (iCompare < 0) {
                l52Var = l52Var.mo6393q();
            } else {
                ArrayDeque arrayDeque = (ArrayDeque) this.f1074b;
                if (iCompare == 0) {
                    arrayDeque.push((n52) l52Var);
                    return;
                } else {
                    arrayDeque.push((n52) l52Var);
                    l52Var = l52Var.mo6381b();
                }
            }
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f1073a) {
            case 0:
                return ((Iterator) this.f1074b).hasNext();
            case 1:
                return ((Iterator) this.f1074b).hasNext();
            default:
                return ((ArrayDeque) this.f1074b).size() > 0;
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i = this.f1073a;
        Object obj = this.f1074b;
        switch (i) {
            case 0:
                return ((Map.Entry) ((Iterator) obj).next()).getKey();
            case 1:
                return (String) ((Iterator) obj).next();
            default:
                ArrayDeque arrayDeque = (ArrayDeque) obj;
                try {
                    n52 n52Var = (n52) arrayDeque.pop();
                    AbstractMap.SimpleEntry simpleEntry = new AbstractMap.SimpleEntry(n52Var.f10977a, n52Var.f10978b);
                    for (l52 l52VarMo6381b = n52Var.f10980d; !l52VarMo6381b.isEmpty(); l52VarMo6381b = l52VarMo6381b.mo6381b()) {
                        arrayDeque.push((n52) l52VarMo6381b);
                    }
                    return simpleEntry;
                } catch (EmptyStackException unused) {
                    qg1.m9207o();
                    return null;
                }
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f1073a) {
            case 0:
                ((Iterator) this.f1074b).remove();
                return;
            case 1:
                throw new UnsupportedOperationException("Remove not supported");
            default:
                throw new UnsupportedOperationException("remove called on immutable collection");
        }
    }

    public as1(pk5 pk5Var) {
        this.f1073a = 1;
        this.f1074b = pk5Var.f13517a.keySet().iterator();
    }

    public as1(Iterator it) {
        this.f1073a = 0;
        this.f1074b = it;
    }
}
