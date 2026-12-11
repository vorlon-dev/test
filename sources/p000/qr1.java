package p000;

import java.util.Collection;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class qr1 extends br1 {

    /* JADX INFO: renamed from: b */
    public final kr1 f14346b;

    public qr1(kr1 kr1Var) {
        this.f14346b = kr1Var;
    }

    @Override // p000.br1, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            Object value = entry.getValue();
            Collection collection = (Collection) this.f14346b.mo6904a().get(key);
            if (collection != null && collection.contains(value)) {
                return true;
            }
        }
        return false;
    }

    @Override // p000.br1
    /* JADX INFO: renamed from: g */
    public final mo4 iterator() {
        kr1 kr1Var = this.f14346b;
        kr1Var.getClass();
        return new or1(kr1Var);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        return this.f14346b.f9415f;
    }
}
