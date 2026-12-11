package p000;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class t86 implements InterfaceC2915ve {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f15948a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f15949b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f15950c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f15951d;

    public /* synthetic */ t86(Object obj, Object obj2, Object obj3, int i) {
        this.f15948a = i;
        this.f15949b = obj;
        this.f15950c = obj2;
        this.f15951d = obj3;
    }

    @Override // p000.InterfaceC2915ve
    public final ListenableFuture apply(Object obj) {
        switch (this.f15948a) {
            case 0:
                C0483bl c0483bl = (C0483bl) this.f15949b;
                C2505m2 c2505m2 = (C2505m2) this.f15950c;
                C2505m2 c2505m3 = (C2505m2) this.f15951d;
                if (va1.m10624b(c2505m2).equals(va1.m10624b(c2505m3))) {
                    return va1.m10626d(obj);
                }
                u46 u46Var = new u46(2, c0483bl, c2505m3);
                int i = ad6.f221a;
                C2505m2 c2505m2M10629g = va1.m10629g(c2505m3, new u46(4, fb6.m3591a(), u46Var), (vw3) c0483bl.f1610d);
                synchronized (c0483bl.f1614h) {
                    break;
                }
                return c2505m2M10629g;
            default:
                d86 d86Var = (d86) this.f15949b;
                return d86Var.f3517c.m1513c((u46) this.f15950c, (Executor) this.f15951d);
        }
    }
}
