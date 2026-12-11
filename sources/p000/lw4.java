package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class lw4 {

    /* JADX INFO: renamed from: a */
    public final List f10235a;

    public lw4(List list) {
        this.f10235a = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !lw4.class.equals(obj.getClass())) {
            return false;
        }
        return this.f10235a.equals(((lw4) obj).f10235a);
    }

    public final int hashCode() {
        return this.f10235a.hashCode();
    }

    public final String toString() {
        return h10.m4367I0(this.f10235a, ", ", "WindowLayoutInfo{ DisplayFeatures[", "] }", null, 56);
    }
}
