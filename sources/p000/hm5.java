package p000;

import android.app.Application;
import android.content.Context;
import com.google.firebase.C0618a;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class hm5 {

    /* JADX INFO: renamed from: a */
    public volatile int f6714a;

    /* JADX INFO: renamed from: b */
    public final fj5 f6715b;

    /* JADX INFO: renamed from: c */
    public volatile boolean f6716c;

    public hm5(C0618a c0618a) {
        c0618a.m2200a();
        Context context = c0618a.f2641a;
        fj5 fj5Var = new fj5(c0618a);
        this.f6716c = false;
        this.f6714a = 0;
        this.f6715b = fj5Var;
        ComponentCallbacks2C3052ym.m11665b((Application) context.getApplicationContext());
        ComponentCallbacks2C3052ym.f19833e.m11666a(new j35(this, 1));
    }

    /* JADX INFO: renamed from: a */
    public final void m4528a(int i) {
        if (i > 0 && this.f6714a == 0) {
            this.f6714a = i;
            if (this.f6714a > 0 && !this.f6716c) {
                this.f6715b.m3658a();
            }
        } else if (i == 0 && this.f6714a != 0) {
            fj5 fj5Var = this.f6715b;
            fj5Var.f5101d.removeCallbacks(fj5Var.f5102e);
        }
        this.f6714a = i;
    }
}
