package p000;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class wm3 extends xr1 {

    /* JADX INFO: renamed from: d */
    public final transient nr1 f18465d;

    /* JADX INFO: renamed from: e */
    public final transient Object[] f18466e;

    /* JADX INFO: renamed from: f */
    public final transient int f18467f;

    public wm3(nr1 nr1Var, Object[] objArr, int i) {
        this.f18465d = nr1Var;
        this.f18466e = objArr;
        this.f18467f = i;
    }

    @Override // p000.br1
    /* JADX INFO: renamed from: b */
    public final int mo1579b(int i, Object[] objArr) {
        return mo1612a().mo1579b(i, objArr);
    }

    @Override // p000.br1, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            Object value = entry.getValue();
            if (value != null && value.equals(this.f18465d.get(key))) {
                return true;
            }
        }
        return false;
    }

    @Override // p000.br1
    /* JADX INFO: renamed from: f */
    public final boolean mo425f() {
        return true;
    }

    @Override // p000.br1
    /* JADX INFO: renamed from: g */
    public final mo4 iterator() {
        return mo1612a().listIterator(0);
    }

    @Override // p000.xr1
    /* JADX INFO: renamed from: k */
    public final ir1 mo1584k() {
        return new vm3(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f18467f;
    }
}
