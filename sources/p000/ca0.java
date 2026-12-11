package p000;

import java.util.concurrent.CancellationException;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class ca0 extends o52 implements n91 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C2387jv f2137a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ nk0 f2138b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ca0(C2387jv c2387jv, nk0 nk0Var) {
        super(1);
        this.f2137a = c2387jv;
        this.f2138b = nk0Var;
    }

    @Override // p000.n91
    public final Object invoke(Object obj) throws Throwable {
        Throwable th = (Throwable) obj;
        C2387jv c2387jv = this.f2137a;
        if (th == null) {
            Object objM1792p = this.f2138b.m1792p();
            c2387jv.f8740d = true;
            C2488lv c2488lv = c2387jv.f8738b;
            if (c2488lv != null && c2488lv.f10199b.m4406j(objM1792p)) {
                c2387jv.f8737a = null;
                c2387jv.f8738b = null;
                c2387jv.f8739c = null;
            }
        } else if (th instanceof CancellationException) {
            c2387jv.f8740d = true;
            C2488lv c2488lv2 = c2387jv.f8738b;
            if (c2488lv2 != null && c2488lv2.f10199b.cancel(true)) {
                c2387jv.f8737a = null;
                c2387jv.f8738b = null;
                c2387jv.f8739c = null;
            }
        } else {
            c2387jv.f8740d = true;
            C2488lv c2488lv3 = c2387jv.f8738b;
            if (c2488lv3 != null && c2488lv3.f10199b.mo4407k(th)) {
                c2387jv.f8737a = null;
                c2387jv.f8738b = null;
                c2387jv.f8739c = null;
            }
        }
        return Unit.INSTANCE;
    }
}
