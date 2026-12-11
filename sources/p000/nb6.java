package p000;

import java.util.function.Consumer;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class nb6 implements Consumer {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f11093a;

    public /* synthetic */ nb6(int i) {
        this.f11093a = i;
    }

    @Override // java.util.function.Consumer
    public final /* synthetic */ void accept(Object obj) {
        switch (this.f11093a) {
            case 0:
                if (obj != null) {
                    throw new ClassCastException();
                }
                ow3 ow3Var = ob6.f11715v;
                throw null;
            default:
                obj.getClass();
                throw new ClassCastException();
        }
    }
}
