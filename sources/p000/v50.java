package p000;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Comparator;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class v50 extends y63 implements Serializable {

    /* JADX INFO: renamed from: a */
    public final Comparator[] f17470a;

    public v50(C2715qt c2715qt, C2715qt c2715qt2) {
        this.f17470a = new Comparator[]{c2715qt, c2715qt2};
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int i = 0;
        while (true) {
            Comparator[] comparatorArr = this.f17470a;
            if (i >= comparatorArr.length) {
                return 0;
            }
            int iCompare = comparatorArr[i].compare(obj, obj2);
            if (iCompare != 0) {
                return iCompare;
            }
            i++;
        }
    }

    @Override // java.util.Comparator
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof v50) {
            return Arrays.equals(this.f17470a, ((v50) obj).f17470a);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f17470a);
    }

    public final String toString() {
        return vc4.m10665r(new StringBuilder("Ordering.compound("), Arrays.toString(this.f17470a), ")");
    }
}
