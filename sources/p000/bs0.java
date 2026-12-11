package p000;

import java.util.WeakHashMap;
import java.util.function.Supplier;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class bs0 extends ThreadLocal {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f1707a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Supplier f1708b;

    public /* synthetic */ bs0(Supplier supplier, int i) {
        this.f1707a = i;
        this.f1708b = supplier;
    }

    @Override // java.lang.ThreadLocal
    public final Object initialValue() {
        int i = this.f1707a;
        C2134iy c2134iy = (C2134iy) this.f1708b;
        switch (i) {
            case 0:
                c2134iy.getClass();
                return new char[2];
            case 1:
                return c2134iy.get();
            default:
                c2134iy.getClass();
                return new WeakHashMap();
        }
    }
}
