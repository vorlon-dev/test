package p000;

import android.net.Uri;
import com.google.common.util.concurrent.ListenableFuture;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class u46 implements InterfaceC2915ve {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f16766a;

    /* JADX INFO: renamed from: b */
    public final Object f16767b;

    /* JADX INFO: renamed from: c */
    public final Object f16768c;

    public /* synthetic */ u46(int i, Object obj, Object obj2) {
        this.f16766a = i;
        this.f16767b = obj;
        this.f16768c = obj2;
    }

    @Override // p000.InterfaceC2915ve
    public final ListenableFuture apply(Object obj) throws IOException {
        switch (this.f16766a) {
            case 0:
                y46 y46Var = (y46) this.f16767b;
                return ((uz5) y46Var.f19393d.get()).m10543a(new kx4(y46Var, (f56) this.f16768c));
            case 1:
                List list = (List) this.f16767b;
                l96 l96Var = (l96) obj;
                int size = list.size();
                ArrayList arrayList = new ArrayList(size);
                Iterator it = list.iterator();
                if (it.hasNext()) {
                    it.next().getClass();
                    xh2.m11303i();
                    return null;
                }
                w76 w76Var = new w76(this, arrayList, size);
                int i = ad6.f221a;
                int i2 = 4;
                u46 u46Var = new u46(i2, fb6.m3591a(), w76Var);
                vm0 vm0Var = vm0.f17763a;
                return va1.m10629g(va1.m10628f(va1.m10629g(va1.m10627e(l96Var.f9751a.f3519e.m292g()), new u46(i2, fb6.m3591a(), new u46(3, l96Var, u46Var)), vm0Var), new pa1(), vm0Var), new u46(i2, fb6.m3591a(), new w76(this, size, arrayList)), vm0Var);
            case 2:
                C0483bl c0483bl = (C0483bl) this.f16767b;
                C2505m2 c2505m2 = (C2505m2) this.f16768c;
                c0483bl.m1515e((Uri) va1.m10624b((ListenableFuture) c0483bl.f1608b), obj);
                synchronized (c0483bl.f1614h) {
                    c0483bl.f1616j = c2505m2;
                    break;
                }
                return va1.m10626d(obj);
            case 3:
                return ((l96) this.f16767b).f9751a.f3517c.m1513c((u46) this.f16768c, vm0.f17763a);
            default:
                nc6 nc6Var = (nc6) this.f16767b;
                lc6 lc6VarM3593c = fb6.m3593c();
                nc6 nc6VarM3592b = fb6.m3592b(lc6VarM3593c, nc6Var);
                try {
                    ListenableFuture listenableFutureApply = ((InterfaceC2915ve) this.f16768c).apply(obj);
                    if (listenableFutureApply == null) {
                        throw new IllegalStateException("AsyncFunction should return a ListenableFuture instead of null.");
                    }
                    fb6.m3592b(lc6VarM3593c, nc6VarM3592b);
                    return listenableFutureApply;
                } catch (Throwable th) {
                    try {
                        za6.m11909a(th);
                        throw th;
                    } catch (Throwable th2) {
                        fb6.m3592b(lc6VarM3593c, nc6VarM3592b);
                        throw th2;
                    }
                }
        }
    }

    public String toString() {
        switch (this.f16766a) {
            case 4:
                InterfaceC2915ve interfaceC2915ve = (InterfaceC2915ve) this.f16768c;
                StringBuilder sb = new StringBuilder(interfaceC2915ve.toString().length() + 14);
                sb.append("propagating=[");
                sb.append(interfaceC2915ve);
                sb.append("]");
                return sb.toString();
            default:
                return super.toString();
        }
    }
}
