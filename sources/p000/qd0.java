package p000;

import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class qd0 {
    public static final od0 Companion = new od0();

    /* JADX INFO: renamed from: a */
    public final LinkedHashMap f14082a = new LinkedHashMap();

    public final boolean equals(Object obj) {
        if (obj instanceof qd0) {
            return nz1.m7903b(this.f14082a, ((qd0) obj).f14082a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f14082a.hashCode();
    }

    public final String toString() {
        return "CreationExtras(extras=" + this.f14082a + ')';
    }
}
