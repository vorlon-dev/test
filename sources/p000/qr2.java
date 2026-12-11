package p000;

import java.util.Comparator;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class qr2 implements Comparator {

    /* JADX INFO: renamed from: b */
    public static final qr2 f14347b = new qr2(0);

    /* JADX INFO: renamed from: c */
    public static final qr2 f14348c = new qr2(1);

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f14349a;

    public /* synthetic */ qr2(int i) {
        this.f14349a = i;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f14349a) {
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
                comparable4.getClass();
                return comparable4.compareTo(comparable3);
        }
    }

    @Override // java.util.Comparator
    public final Comparator reversed() {
        switch (this.f14349a) {
            case 0:
                return f14348c;
            default:
                return f14347b;
        }
    }
}
