package p000;

import android.graphics.Rect;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class tv4 {

    /* JADX INFO: renamed from: a */
    public final Rect[][] f16527a;

    /* JADX INFO: renamed from: b */
    public final Rect[][] f16528b;

    public tv4(fw4 fw4Var) {
        this.f16527a = new Rect[10][];
        this.f16528b = new Rect[10][];
        mo9671c(fw4Var);
    }

    /* JADX INFO: renamed from: b */
    public abstract fw4 mo7583b();

    /* JADX INFO: renamed from: c */
    public void mo9671c(fw4 fw4Var) {
        for (int i = 1; i <= 512; i <<= 1) {
            List<Rect> listMo1667e = fw4Var.f5432a.mo1667e(i);
            int iM4024j = g36.m4024j(i);
            this.f16527a[iM4024j] = (Rect[]) listMo1667e.toArray(new Rect[listMo1667e.size()]);
            if (i != 8) {
                List<Rect> listMo1668f = fw4Var.f5432a.mo1668f(i);
                this.f16528b[iM4024j] = (Rect[]) listMo1668f.toArray(new Rect[listMo1668f.size()]);
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public abstract void mo7584d(jx1 jx1Var);

    /* JADX INFO: renamed from: e */
    public abstract void mo7585e(jx1 jx1Var);

    public tv4() {
        this(new fw4());
    }

    /* JADX INFO: renamed from: a */
    public final void m10158a() {
    }
}
