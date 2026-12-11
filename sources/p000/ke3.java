package p000;

import java.io.Serializable;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class ke3 implements je3, Serializable {

    /* JADX INFO: renamed from: a */
    public final List f9137a;

    public ke3(List list) {
        this.f9137a = list;
    }

    @Override // p000.je3
    public final boolean apply(Object obj) {
        int i = 0;
        while (true) {
            List list = this.f9137a;
            if (i >= list.size()) {
                return true;
            }
            if (!((je3) list.get(i)).apply(obj)) {
                return false;
            }
            i++;
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ke3) {
            return this.f9137a.equals(((ke3) obj).f9137a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f9137a.hashCode() + 306654252;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Predicates.and(");
        boolean z = true;
        for (Object obj : this.f9137a) {
            if (!z) {
                sb.append(',');
            }
            sb.append(obj);
            z = false;
        }
        sb.append(')');
        return sb.toString();
    }
}
