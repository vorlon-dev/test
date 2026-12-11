package p000;

import java.lang.ref.WeakReference;
import kotlin.Unit;

/* JADX INFO: renamed from: hd */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1518hd extends o52 implements n91 {

    /* JADX INFO: renamed from: a */
    public static final C1518hd f6508a = new C1518hd();

    public C1518hd() {
        super(1);
    }

    @Override // p000.n91
    public final Object invoke(Object obj) throws Exception {
        C2560nd c2560nd = (C2560nd) obj;
        c2560nd.getClass();
        km0 km0Var = km0.f9341a;
        WeakReference weakReference = new WeakReference(c2560nd.f11102a.f3047f);
        km0Var.getClass();
        if (!km0.m6881c(weakReference)) {
            c2560nd.f11103b.m7827a();
        }
        return Unit.INSTANCE;
    }
}
