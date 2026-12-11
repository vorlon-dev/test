package p000;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class rr2 extends y63 implements Serializable {

    /* JADX INFO: renamed from: b */
    public static final rr2 f14961b = new rr2(0);

    /* JADX INFO: renamed from: c */
    public static final rr2 f14962c = new rr2(1);

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f14963a;

    public /* synthetic */ rr2(int i) {
        this.f14963a = i;
    }

    @Override // p000.y63
    /* JADX INFO: renamed from: a */
    public final y63 mo9632a() {
        switch (this.f14963a) {
            case 0:
                return f14962c;
            default:
                return f14961b;
        }
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f14963a) {
            case 0:
                Comparable comparable = (Comparable) obj;
                Comparable comparable2 = (Comparable) obj2;
                comparable.getClass();
                comparable2.getClass();
                return comparable.compareTo(comparable2);
            default:
                Comparable comparable3 = (Comparable) obj;
                Comparable comparable4 = (Comparable) obj2;
                comparable3.getClass();
                if (comparable3 == comparable4) {
                    return 0;
                }
                return comparable4.compareTo(comparable3);
        }
    }

    public final String toString() {
        switch (this.f14963a) {
            case 0:
                return "Ordering.natural()";
            default:
                return "Ordering.natural().reverse()";
        }
    }
}
