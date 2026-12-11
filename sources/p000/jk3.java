package p000;

import com.google.firebase.firestore.model.Document;
import com.google.firebase.firestore.model.DocumentKey;
import java.util.Comparator;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class jk3 extends yr1 {

    /* JADX INFO: renamed from: a */
    public final l52 f8515a;

    /* JADX INFO: renamed from: b */
    public final Comparator f8516b;

    public jk3(l52 l52Var, Comparator comparator) {
        this.f8515a = l52Var;
        this.f8516b = comparator;
    }

    @Override // p000.yr1
    /* JADX INFO: renamed from: a */
    public final boolean mo6527a(Object obj) {
        return m6537k(obj) != null;
    }

    @Override // p000.yr1
    /* JADX INFO: renamed from: b */
    public final Object mo6528b(DocumentKey documentKey) {
        l52 l52VarM6537k = m6537k(documentKey);
        if (l52VarM6537k != null) {
            return l52VarM6537k.getValue();
        }
        return null;
    }

    @Override // p000.yr1
    /* JADX INFO: renamed from: c */
    public final Comparator mo6529c() {
        return this.f8516b;
    }

    @Override // p000.yr1
    /* JADX INFO: renamed from: d */
    public final Object mo6530d() {
        return this.f8515a.mo6398v().getKey();
    }

    @Override // p000.yr1
    /* JADX INFO: renamed from: e */
    public final Object mo6531e() {
        return this.f8515a.mo6394r().getKey();
    }

    @Override // p000.yr1
    /* JADX INFO: renamed from: f */
    public final Object mo6532f(Document document) {
        l52 l52VarMo6381b = this.f8515a;
        l52 l52Var = null;
        while (!l52VarMo6381b.isEmpty()) {
            int iCompare = this.f8516b.compare(document, l52VarMo6381b.getKey());
            if (iCompare == 0) {
                if (l52VarMo6381b.mo6381b().isEmpty()) {
                    if (l52Var != null) {
                        return l52Var.getKey();
                    }
                    return null;
                }
                l52 l52VarMo6381b2 = l52VarMo6381b.mo6381b();
                while (!l52VarMo6381b2.mo6393q().isEmpty()) {
                    l52VarMo6381b2 = l52VarMo6381b2.mo6393q();
                }
                return l52VarMo6381b2.getKey();
            }
            if (iCompare < 0) {
                l52VarMo6381b = l52VarMo6381b.mo6381b();
            } else {
                l52Var = l52VarMo6381b;
                l52VarMo6381b = l52VarMo6381b.mo6393q();
            }
        }
        a73.m208s(document, "Couldn't find predecessor key of non-present key: ");
        return null;
    }

    @Override // p000.yr1
    /* JADX INFO: renamed from: g */
    public final int mo6533g(Document document) {
        int i = 0;
        l52 l52VarMo6381b = this.f8515a;
        while (!l52VarMo6381b.isEmpty()) {
            int iCompare = this.f8516b.compare(document, l52VarMo6381b.getKey());
            if (iCompare == 0) {
                return l52VarMo6381b.mo6381b().size() + i;
            }
            if (iCompare < 0) {
                l52VarMo6381b = l52VarMo6381b.mo6381b();
            } else {
                int size = l52VarMo6381b.mo6381b().size() + 1 + i;
                l52VarMo6381b = l52VarMo6381b.mo6393q();
                i = size;
            }
        }
        return -1;
    }

    @Override // p000.yr1
    /* JADX INFO: renamed from: h */
    public final yr1 mo6534h(Object obj, Object obj2) {
        l52 l52Var = this.f8515a;
        Comparator comparator = this.f8516b;
        return new jk3(((n52) l52Var.mo6387h(obj, obj2, comparator)).mo6391m(2, null, null), comparator);
    }

    @Override // p000.yr1
    /* JADX INFO: renamed from: i */
    public final Iterator mo6535i(Object obj) {
        return new as1(this.f8515a, obj, this.f8516b);
    }

    @Override // p000.yr1
    public final boolean isEmpty() {
        return this.f8515a.isEmpty();
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new as1(this.f8515a, null, this.f8516b);
    }

    @Override // p000.yr1
    /* JADX INFO: renamed from: j */
    public final yr1 mo6536j(Object obj) {
        if (!mo6527a(obj)) {
            return this;
        }
        l52 l52Var = this.f8515a;
        Comparator comparator = this.f8516b;
        return new jk3(l52Var.mo6389j(obj, comparator).mo6391m(2, null, null), comparator);
    }

    /* JADX INFO: renamed from: k */
    public final l52 m6537k(Object obj) {
        l52 l52VarMo6381b = this.f8515a;
        while (!l52VarMo6381b.isEmpty()) {
            int iCompare = this.f8516b.compare(obj, l52VarMo6381b.getKey());
            if (iCompare < 0) {
                l52VarMo6381b = l52VarMo6381b.mo6381b();
            } else {
                if (iCompare == 0) {
                    return l52VarMo6381b;
                }
                l52VarMo6381b = l52VarMo6381b.mo6393q();
            }
        }
        return null;
    }

    @Override // p000.yr1
    public final int size() {
        return this.f8515a.size();
    }
}
