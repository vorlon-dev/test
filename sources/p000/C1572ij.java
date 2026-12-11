package p000;

import java.util.ArrayList;

/* JADX INFO: renamed from: ij */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C1572ij extends AbstractC2422ko {

    /* JADX INFO: renamed from: a */
    public final ArrayList f7240a;

    public C1572ij(ArrayList arrayList) {
        this.f7240a = arrayList;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AbstractC2422ko)) {
            return false;
        }
        return this.f7240a.equals(((C1572ij) ((AbstractC2422ko) obj)).f7240a);
    }

    public final int hashCode() {
        return this.f7240a.hashCode() ^ 1000003;
    }

    public final String toString() {
        return "BatchedLogRequest{logRequests=" + this.f7240a + "}";
    }
}
