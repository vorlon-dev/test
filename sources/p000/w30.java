package p000;

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class w30 extends AbstractSet {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f18043a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ y30 f18044b;

    public /* synthetic */ w30(y30 y30Var, int i) {
        this.f18043a = i;
        this.f18044b = y30Var;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        int i = this.f18043a;
        y30 y30Var = this.f18044b;
        switch (i) {
            case 0:
                y30Var.clear();
                break;
            default:
                y30Var.clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        int i = this.f18043a;
        y30 y30Var = this.f18044b;
        switch (i) {
            case 0:
                Map mapM11469c = y30Var.m11469c();
                if (mapM11469c != null) {
                    return mapM11469c.entrySet().contains(obj);
                }
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    int iM11471e = y30Var.m11471e(entry.getKey());
                    if (iM11471e != -1 && tx3.m10184l(y30Var.m11477k()[iM11471e], entry.getValue())) {
                        return true;
                    }
                }
                return false;
            default:
                return y30Var.containsKey(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        int i = this.f18043a;
        y30 y30Var = this.f18044b;
        switch (i) {
            case 0:
                Map mapM11469c = y30Var.m11469c();
                return mapM11469c != null ? mapM11469c.entrySet().iterator() : new v30(y30Var, 1);
            default:
                Map mapM11469c2 = y30Var.m11469c();
                return mapM11469c2 != null ? mapM11469c2.keySet().iterator() : new v30(y30Var, 0);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        int i = this.f18043a;
        y30 y30Var = this.f18044b;
        switch (i) {
            case 0:
                Map mapM11469c = y30Var.m11469c();
                if (mapM11469c != null) {
                    return mapM11469c.entrySet().remove(obj);
                }
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                if (y30Var.m11473g()) {
                    return false;
                }
                int iM11470d = y30Var.m11470d();
                Object key = entry.getKey();
                Object value = entry.getValue();
                Object obj2 = y30Var.f19349a;
                Objects.requireNonNull(obj2);
                int iM9989x = t93.m9989x(key, value, iM11470d, obj2, y30Var.m11475i(), y30Var.m11476j(), y30Var.m11477k());
                if (iM9989x == -1) {
                    return false;
                }
                y30Var.m11472f(iM9989x, iM11470d);
                y30Var.f19354f--;
                y30Var.f19353e += 32;
                return true;
            default:
                Map mapM11469c2 = y30Var.m11469c();
                if (mapM11469c2 != null) {
                    return mapM11469c2.keySet().remove(obj);
                }
                return y30Var.m11474h(obj) != y30.f19348y;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        int i = this.f18043a;
        y30 y30Var = this.f18044b;
        switch (i) {
            case 0:
                break;
        }
        return y30Var.size();
    }
}
