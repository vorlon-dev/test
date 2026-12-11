package p000;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class os3 implements Map.Entry {

    /* JADX INFO: renamed from: a */
    public final Object f12890a;

    /* JADX INFO: renamed from: b */
    public final Object f12891b;

    /* JADX INFO: renamed from: c */
    public os3 f12892c;

    /* JADX INFO: renamed from: d */
    public os3 f12893d;

    public os3(Object obj, Object obj2) {
        this.f12890a = obj;
        this.f12891b = obj2;
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof os3)) {
            return false;
        }
        os3 os3Var = (os3) obj;
        return this.f12890a.equals(os3Var.f12890a) && this.f12891b.equals(os3Var.f12891b);
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f12890a;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.f12891b;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        return this.f12891b.hashCode() ^ this.f12890a.hashCode();
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        throw new UnsupportedOperationException("An entry modification is not supported");
    }

    public final String toString() {
        return this.f12890a + "=" + this.f12891b;
    }
}
