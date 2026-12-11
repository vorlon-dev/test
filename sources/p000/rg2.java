package p000;

import java.util.ConcurrentModificationException;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class rg2 implements Map.Entry, j42 {

    /* JADX INFO: renamed from: a */
    public final tg2 f14742a;

    /* JADX INFO: renamed from: b */
    public final int f14743b;

    /* JADX INFO: renamed from: c */
    public final int f14744c;

    public rg2(tg2 tg2Var, int i) {
        tg2Var.getClass();
        this.f14742a = tg2Var;
        this.f14743b = i;
        this.f14744c = tg2Var.f16100w;
    }

    /* JADX INFO: renamed from: a */
    public final void m9509a() {
        if (this.f14742a.f16100w != this.f14744c) {
            throw new ConcurrentModificationException("The backing map has been modified after this entry was obtained.");
        }
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        return nz1.m7903b(entry.getKey(), getKey()) && nz1.m7903b(entry.getValue(), getValue());
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        m9509a();
        return this.f14742a.f16093a[this.f14743b];
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        m9509a();
        Object[] objArr = this.f14742a.f16094b;
        objArr.getClass();
        return objArr[this.f14743b];
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        Object key = getKey();
        int iHashCode = key != null ? key.hashCode() : 0;
        Object value = getValue();
        return iHashCode ^ (value != null ? value.hashCode() : 0);
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        m9509a();
        tg2 tg2Var = this.f14742a;
        tg2Var.m10026c();
        Object[] objArr = tg2Var.f16094b;
        if (objArr == null) {
            int length = tg2Var.f16093a.length;
            if (length < 0) {
                C0522cg.m1952l("capacity must be non-negative.");
                return null;
            }
            objArr = new Object[length];
            tg2Var.f16094b = objArr;
        }
        int i = this.f14743b;
        Object obj2 = objArr[i];
        objArr[i] = obj;
        return obj2;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getKey());
        sb.append('=');
        sb.append(getValue());
        return sb.toString();
    }
}
