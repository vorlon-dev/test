package p000;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: ge */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C1478ge extends w24 implements Map {

    /* JADX INFO: renamed from: d */
    public C0474be f5813d;

    /* JADX INFO: renamed from: e */
    public C1312de f5814e;

    /* JADX INFO: renamed from: f */
    public C1436fe f5815f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1478ge(w24 w24Var) {
        super(0);
        int i = w24Var.f18035c;
        m10828b(this.f18035c + i);
        if (this.f18035c != 0) {
            for (int i2 = 0; i2 < i; i2++) {
                put(w24Var.m10832f(i2), w24Var.m10835i(i2));
            }
        } else if (i > 0) {
            AbstractC2606oe.m8086h(0, 0, i, w24Var.f18033a, this.f18033a);
            AbstractC2606oe.m8088i(0, 0, i << 1, w24Var.f18034b, this.f18034b);
            this.f18035c = i;
        }
    }

    @Override // java.util.Map
    public final Set entrySet() {
        C0474be c0474be = this.f5813d;
        if (c0474be != null) {
            return c0474be;
        }
        C0474be c0474be2 = new C0474be(this, 0);
        this.f5813d = c0474be2;
        return c0474be2;
    }

    /* JADX INFO: renamed from: j */
    public final boolean m4143j(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!super.containsKey(it.next())) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: k */
    public final boolean m4144k(Collection collection) {
        int i = this.f18035c;
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            super.remove(it.next());
        }
        return i != this.f18035c;
    }

    @Override // java.util.Map
    public final Set keySet() {
        C1312de c1312de = this.f5814e;
        if (c1312de != null) {
            return c1312de;
        }
        C1312de c1312de2 = new C1312de(this);
        this.f5814e = c1312de2;
        return c1312de2;
    }

    /* JADX INFO: renamed from: l */
    public final boolean m4145l(Collection collection) {
        int i = this.f18035c;
        for (int i2 = i - 1; i2 >= 0; i2--) {
            if (!collection.contains(m10832f(i2))) {
                m10833g(i2);
            }
        }
        return i != this.f18035c;
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        m10828b(map.size() + this.f18035c);
        for (Map.Entry entry : map.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    @Override // java.util.Map
    public final Collection values() {
        C1436fe c1436fe = this.f5815f;
        if (c1436fe != null) {
            return c1436fe;
        }
        C1436fe c1436fe2 = new C1436fe(this);
        this.f5815f = c1436fe2;
        return c1436fe2;
    }

    public C1478ge() {
        super(0);
    }
}
