package p000;

import java.lang.ref.SoftReference;
import java.util.ArrayDeque;
import java.util.WeakHashMap;
import java.util.function.Supplier;

/* JADX INFO: renamed from: iy */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C2134iy implements Supplier {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f7608a;

    public /* synthetic */ C2134iy(int i) {
        this.f7608a = i;
    }

    @Override // java.util.function.Supplier
    public final Object get() {
        switch (this.f7608a) {
            case 0:
                return new String[512];
            case 1:
                return new char[2048];
            case 2:
                return new jq0();
            case 3:
                return new char[2];
            case 4:
                return new SoftReference(new ArrayDeque());
            case 5:
                return new StringBuilder(1024);
            case 6:
                return new WeakHashMap();
            default:
                return new du2(new wc4(""), yt2.class);
        }
    }
}
