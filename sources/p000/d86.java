package p000;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class d86 {

    /* JADX INFO: renamed from: a */
    public final String f3515a;

    /* JADX INFO: renamed from: b */
    public final C2505m2 f3516b;

    /* JADX INFO: renamed from: c */
    public final C0483bl f3517c;

    /* JADX INFO: renamed from: d */
    public final bm0 f3518d;

    /* JADX INFO: renamed from: e */
    public final C0017ab f3519e;

    /* JADX INFO: renamed from: f */
    public final C0017ab f3520f = new C0017ab(new kx4(this));

    /* JADX INFO: renamed from: g */
    public final Object f3521g;

    /* JADX INFO: renamed from: h */
    public final p06 f3522h;

    /* JADX INFO: renamed from: i */
    public List f3523i;

    public d86(C0483bl c0483bl, C2505m2 c2505m2) {
        Object obj = new Object();
        this.f3521g = obj;
        this.f3523i = new ArrayList();
        this.f3517c = c0483bl;
        this.f3516b = c2505m2;
        this.f3515a = c0483bl.f1607a;
        this.f3519e = new C0017ab(new l95(c0483bl, 8));
        this.f3518d = new bm0(8);
        this.f3522h = new p06(6);
        j36 j36Var = new j36(this, 4);
        synchronized (obj) {
            this.f3523i.add(j36Var);
        }
    }

    /* JADX INFO: renamed from: a */
    public final C2547n2 m2928a(eh2 eh2Var, um2 um2Var) {
        j36 j36Var = new j36(eh2Var, 3);
        int i = ad6.f221a;
        u46 u46Var = new u46(4, fb6.m3591a(), j36Var);
        le4 le4Var = jd6.f8365a;
        jd1.m6448t(le4Var, "ticker");
        le4Var.mo3601a();
        String strConcat = "Update ".concat(String.valueOf(this.f3515a));
        this.f3522h.getClass();
        xb6 xb6VarM8716a = p06.m8716a(strConcat);
        try {
            AbstractC2856u0 abstractC2856u0M292g = this.f3520f.m292g();
            bm0 bm0Var = this.f3518d;
            v45 v45Var = new v45(abstractC2856u0M292g, 15);
            vm0 vm0Var = vm0.f17763a;
            bm0Var.m1566v(v45Var, vm0Var);
            ListenableFuture listenableFutureM1566v = bm0Var.m1566v(ad6.m333a(new lb4(this, abstractC2856u0M292g, u46Var, um2Var, 22)), vm0Var);
            va1.propagateCancellation(listenableFutureM1566v, abstractC2856u0M292g);
            va1.m10627e(this.f3516b);
            C2547n2 c2547n2M10628f = va1.m10628f(listenableFutureM1566v, new pa1(), vm0Var);
            xb6VarM8716a.m11244b(c2547n2M10628f);
            xb6VarM8716a.close();
            return c2547n2M10628f;
        } catch (Throwable th) {
            try {
                xb6VarM8716a.close();
                throw th;
            } catch (Throwable th2) {
                th.addSuppressed(th2);
                throw th;
            }
        }
    }
}
