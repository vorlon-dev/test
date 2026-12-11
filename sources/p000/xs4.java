package p000;

import android.view.View;
import android.view.animation.Interpolator;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class xs4 {

    /* JADX INFO: renamed from: c */
    public Interpolator f19160c;

    /* JADX INFO: renamed from: d */
    public ys4 f19161d;

    /* JADX INFO: renamed from: e */
    public boolean f19162e;

    /* JADX INFO: renamed from: b */
    public long f19159b = -1;

    /* JADX INFO: renamed from: f */
    public final hj4 f19163f = new hj4(this);

    /* JADX INFO: renamed from: a */
    public final ArrayList f19158a = new ArrayList();

    /* JADX INFO: renamed from: a */
    public final void m11390a() {
        if (this.f19162e) {
            Iterator it = this.f19158a.iterator();
            while (it.hasNext()) {
                ((ws4) it.next()).m11086b();
            }
            this.f19162e = false;
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m11391b() {
        View view;
        if (this.f19162e) {
            return;
        }
        for (ws4 ws4Var : this.f19158a) {
            long j = this.f19159b;
            if (j >= 0) {
                ws4Var.m11087c(j);
            }
            Interpolator interpolator = this.f19160c;
            if (interpolator != null && (view = (View) ws4Var.f18536a.get()) != null) {
                view.animate().setInterpolator(interpolator);
            }
            if (this.f19161d != null) {
                ws4Var.m11088d(this.f19163f);
            }
            View view2 = (View) ws4Var.f18536a.get();
            if (view2 != null) {
                view2.animate().start();
            }
        }
        this.f19162e = true;
    }
}
