package p000;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class z30 extends y63 implements Serializable {

    /* JADX INFO: renamed from: a */
    public final C2955we f20264a;

    public z30(C2955we c2955we) {
        this.f20264a = c2955we;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return this.f20264a.compare(obj, obj2);
    }

    @Override // java.util.Comparator
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return (obj instanceof z30) && this.f20264a == ((z30) obj).f20264a;
    }

    public final int hashCode() {
        return this.f20264a.hashCode();
    }

    public final String toString() {
        return this.f20264a.toString();
    }
}
