package p000;

import android.content.Context;
import android.os.Handler;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class we1 implements tt3, zw4, ut0 {

    /* JADX INFO: renamed from: y */
    public static final String f18261y = xc2.m11247j("GreedyScheduler");

    /* JADX INFO: renamed from: a */
    public final Context f18262a;

    /* JADX INFO: renamed from: b */
    public final ix4 f18263b;

    /* JADX INFO: renamed from: c */
    public final jf4 f18264c;

    /* JADX INFO: renamed from: e */
    public final hl0 f18266e;

    /* JADX INFO: renamed from: f */
    public boolean f18267f;

    /* JADX INFO: renamed from: x */
    public Boolean f18270x;

    /* JADX INFO: renamed from: d */
    public final HashSet f18265d = new HashSet();

    /* JADX INFO: renamed from: w */
    public final q54 f18269w = new q54();

    /* JADX INFO: renamed from: v */
    public final Object f18268v = new Object();

    public we1(Context context, k04 k04Var, by3 by3Var, ix4 ix4Var) {
        this.f18262a = context;
        this.f18263b = ix4Var;
        this.f18264c = new jf4(by3Var, this);
        this.f18266e = new hl0(this, (gr3) k04Var.f8837h);
    }

    @Override // p000.tt3
    /* JADX INFO: renamed from: a */
    public final void mo7712a(String str) {
        Runnable runnable;
        Boolean bool = this.f18270x;
        ix4 ix4Var = this.f18263b;
        if (bool == null) {
            this.f18270x = Boolean.valueOf(kg3.m6762a(this.f18262a, ix4Var.f7590b));
        }
        boolean zBooleanValue = this.f18270x.booleanValue();
        String str2 = f18261y;
        if (!zBooleanValue) {
            xc2.m11246h().m11252i(str2, "Ignoring schedule request in non-main process");
            return;
        }
        if (!this.f18267f) {
            ix4Var.f7594f.m7194a(this);
            this.f18267f = true;
        }
        xc2.m11246h().m11249c(str2, "Cancelling work ID " + str);
        hl0 hl0Var = this.f18266e;
        if (hl0Var != null && (runnable = (Runnable) hl0Var.f6693c.remove(str)) != null) {
            ((Handler) hl0Var.f6692b.f6099b).removeCallbacks(runnable);
        }
        Iterator it = this.f18269w.m9047c(str).iterator();
        while (it.hasNext()) {
            ix4Var.f7592d.m6477d(new n64(ix4Var, (p54) it.next(), false));
        }
    }

    @Override // p000.zw4
    /* JADX INFO: renamed from: b */
    public final void mo1187b(ArrayList arrayList) {
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            gx4 gx4VarM8047B = AbstractC2606oe.m8047B((tx4) it.next());
            xc2.m11246h().m11249c(f18261y, "Constraints not met: Cancelling work ID " + gx4VarM8047B);
            p54 p54VarM9046b = this.f18269w.m9046b(gx4VarM8047B);
            if (p54VarM9046b != null) {
                ix4 ix4Var = this.f18263b;
                ix4Var.f7592d.m6477d(new n64(ix4Var, p54VarM9046b, false));
            }
        }
    }

    @Override // p000.tt3
    /* JADX INFO: renamed from: c */
    public final void mo7713c(tx4... tx4VarArr) {
        if (this.f18270x == null) {
            this.f18270x = Boolean.valueOf(kg3.m6762a(this.f18262a, this.f18263b.f7590b));
        }
        if (!this.f18270x.booleanValue()) {
            xc2.m11246h().m11252i(f18261y, "Ignoring schedule request in a secondary process");
            return;
        }
        if (!this.f18267f) {
            this.f18263b.f7594f.m7194a(this);
            this.f18267f = true;
        }
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        for (tx4 tx4Var : tx4VarArr) {
            if (!this.f18269w.m9045a(AbstractC2606oe.m8047B(tx4Var))) {
                long jM10197a = tx4Var.m10197a();
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (tx4Var.f16560b == 1) {
                    if (jCurrentTimeMillis < jM10197a) {
                        hl0 hl0Var = this.f18266e;
                        if (hl0Var != null) {
                            gr3 gr3Var = hl0Var.f6692b;
                            HashMap map = hl0Var.f6693c;
                            Runnable runnable = (Runnable) map.remove(tx4Var.f16559a);
                            if (runnable != null) {
                                ((Handler) gr3Var.f6099b).removeCallbacks(runnable);
                            }
                            t45 t45Var = new t45(20, hl0Var, tx4Var);
                            map.put(tx4Var.f16559a, t45Var);
                            ((Handler) gr3Var.f6099b).postDelayed(t45Var, tx4Var.m10197a() - System.currentTimeMillis());
                        }
                    } else if (tx4Var.m10198b()) {
                        l70 l70Var = tx4Var.f16568j;
                        if (l70Var.f9707c) {
                            xc2.m11246h().m11249c(f18261y, "Ignoring " + tx4Var + ". Requires device idle.");
                        } else if (l70Var.f9712h.isEmpty()) {
                            hashSet.add(tx4Var);
                            hashSet2.add(tx4Var.f16559a);
                        } else {
                            xc2.m11246h().m11249c(f18261y, "Ignoring " + tx4Var + ". Requires ContentUri triggers.");
                        }
                    } else if (!this.f18269w.m9045a(AbstractC2606oe.m8047B(tx4Var))) {
                        xc2.m11246h().m11249c(f18261y, "Starting work for " + tx4Var.f16559a);
                        ix4 ix4Var = this.f18263b;
                        q54 q54Var = this.f18269w;
                        q54Var.getClass();
                        ix4Var.m5797f(q54Var.m9048d(AbstractC2606oe.m8047B(tx4Var)), null);
                    }
                }
            }
        }
        synchronized (this.f18268v) {
            try {
                if (!hashSet.isEmpty()) {
                    xc2.m11246h().m11249c(f18261y, "Starting tracking for " + TextUtils.join(",", hashSet2));
                    this.f18265d.addAll(hashSet);
                    this.f18264c.m6484l(this.f18265d);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p000.tt3
    /* JADX INFO: renamed from: d */
    public final boolean mo7714d() {
        return false;
    }

    @Override // p000.zw4
    /* JADX INFO: renamed from: e */
    public final void mo1188e(List list) {
        Iterator it = ((ArrayList) list).iterator();
        while (it.hasNext()) {
            gx4 gx4VarM8047B = AbstractC2606oe.m8047B((tx4) it.next());
            q54 q54Var = this.f18269w;
            if (!q54Var.m9045a(gx4VarM8047B)) {
                xc2.m11246h().m11249c(f18261y, "Constraints met: Scheduling work ID " + gx4VarM8047B);
                this.f18263b.m5797f(q54Var.m9048d(gx4VarM8047B), null);
            }
        }
    }

    @Override // p000.ut0
    public final void onExecuted(gx4 gx4Var, boolean z) {
        this.f18269w.m9046b(gx4Var);
        synchronized (this.f18268v) {
            try {
                for (tx4 tx4Var : this.f18265d) {
                    if (AbstractC2606oe.m8047B(tx4Var).equals(gx4Var)) {
                        xc2.m11246h().m11249c(f18261y, "Stopping tracking for " + gx4Var);
                        this.f18265d.remove(tx4Var);
                        this.f18264c.m6484l(this.f18265d);
                        break;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
