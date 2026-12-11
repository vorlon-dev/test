package p000;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class sl5 {

    /* JADX INFO: renamed from: a */
    public final by3 f15552a;

    /* JADX INFO: renamed from: b */
    public lb4 f15553b;

    /* JADX INFO: renamed from: c */
    public final jf4 f15554c;

    /* JADX INFO: renamed from: d */
    public final o76 f15555d;

    public sl5() {
        by3 by3Var = new by3(18);
        this.f15552a = by3Var;
        this.f15553b = ((lb4) by3Var.f1864b).m7135u();
        this.f15554c = new jf4(7);
        this.f15555d = new o76();
        final int i = 1;
        Callable callable = new Callable(this) { // from class: x55

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ sl5 f18728b;

            {
                this.f18728b = this;
            }

            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                int i2 = i;
                sl5 sl5Var = this.f18728b;
                switch (i2) {
                    case 0:
                        return new mw5(sl5Var.f15554c);
                    default:
                        return new mw5(sl5Var.f15555d);
                }
            }
        };
        gf0 gf0Var = (gf0) by3Var.f1866d;
        gf0Var.f5838a.put("internal.registerCallback", callable);
        final int i2 = 0;
        gf0Var.f5838a.put("internal.eventLogger", new Callable(this) { // from class: x55

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ sl5 f18728b;

            {
                this.f18728b = this;
            }

            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                int i3 = i2;
                sl5 sl5Var = this.f18728b;
                switch (i3) {
                    case 0:
                        return new mw5(sl5Var.f15554c);
                    default:
                        return new mw5(sl5Var.f15555d);
                }
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public final boolean m9867a(i65 i65Var) throws nn5 {
        jf4 jf4Var = this.f15554c;
        try {
            jf4Var.f8403b = i65Var;
            jf4Var.f8404c = i65Var.clone();
            ((ArrayList) jf4Var.f8405d).clear();
            ((lb4) this.f15552a.f1865c).m7139y("runtime.counter", new jd5(Double.valueOf(0.0d)));
            this.f15555d.m8006a(this.f15553b.m7135u(), jf4Var);
            return (((i65) jf4Var.f8404c).equals((i65) jf4Var.f8403b) && ((ArrayList) jf4Var.f8405d).isEmpty()) ? false : true;
        } catch (Throwable th) {
            throw new nn5(th);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m9868b(hv5 hv5Var) {
        se5 se5Var;
        try {
            by3 by3Var = this.f15552a;
            this.f15553b = ((lb4) by3Var.f1864b).m7135u();
            if (by3Var.m1705v(this.f15553b, (kv5[]) hv5Var.m4729t().toArray(new kv5[0])) instanceof gc5) {
                throw new IllegalStateException("Program loading failed");
            }
            for (av5 av5Var : hv5Var.m4730u().m12084t()) {
                List listM1264u = av5Var.m1264u();
                String strM1263t = av5Var.m1263t();
                Iterator it = listM1264u.iterator();
                while (it.hasNext()) {
                    mi5 mi5VarM1705v = by3Var.m1705v(this.f15553b, (kv5) it.next());
                    if (!(mi5VarM1705v instanceof eh5)) {
                        throw new IllegalArgumentException("Invalid rule definition");
                    }
                    lb4 lb4Var = this.f15553b;
                    if (lb4Var.m7138x(strM1263t)) {
                        mi5 mi5VarM7120A = lb4Var.m7120A(strM1263t);
                        if (!(mi5VarM7120A instanceof se5)) {
                            throw new IllegalStateException("Invalid function name: ".concat(String.valueOf(strM1263t)));
                        }
                        se5Var = (se5) mi5VarM7120A;
                    } else {
                        se5Var = null;
                    }
                    if (se5Var == null) {
                        throw new IllegalStateException("Rule function is undefined: ".concat(String.valueOf(strM1263t)));
                    }
                    se5Var.mo386g(this.f15553b, Collections.singletonList(mi5VarM1705v));
                }
            }
        } catch (Throwable th) {
            throw new nn5(th);
        }
    }
}
