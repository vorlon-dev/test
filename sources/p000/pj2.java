package p000;

import android.view.MenuItem;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class pj2 {

    /* JADX INFO: renamed from: a */
    public final Runnable f13491a;

    /* JADX INFO: renamed from: b */
    public final CopyOnWriteArrayList f13492b = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: c */
    public final HashMap f13493c = new HashMap();

    public pj2(Runnable runnable) {
        this.f13491a = runnable;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m8908a(MenuItem menuItem) {
        Iterator it = this.f13492b.iterator();
        while (it.hasNext()) {
            if (((j71) ((fk2) it.next())).f8242a.m9144p(menuItem)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    public final void m8909b(fk2 fk2Var) {
        this.f13492b.remove(fk2Var);
        oj2 oj2Var = (oj2) this.f13493c.remove(fk2Var);
        if (oj2Var != null) {
            oj2Var.f11870a.mo4829b(oj2Var.f11871b);
            oj2Var.f11871b = null;
        }
        this.f13491a.run();
    }
}
