package p000;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class r70 implements Serializable {

    /* JADX INFO: renamed from: a */
    public final String f14631a;

    public r70(String str) {
        this.f14631a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof r70) {
            return this.f14631a.equals(((r70) obj).f14631a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f14631a.hashCode();
    }

    public final String toString() {
        return this.f14631a;
    }
}
