package p000;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public class qt0 implements al1 {

    /* JADX INFO: renamed from: a */
    public final List f14378a;

    public qt0() {
        List listSynchronizedList = Collections.synchronizedList(new ArrayList());
        listSynchronizedList.getClass();
        this.f14378a = listSynchronizedList;
    }

    /* JADX INFO: renamed from: a */
    public final void m9398a(n91 n91Var) {
        List listM4386b1;
        n91Var.getClass();
        synchronized (this.f14378a) {
            listM4386b1 = h10.m4386b1(this.f14378a);
        }
        Iterator it = listM4386b1.iterator();
        while (it.hasNext()) {
            n91Var.invoke(it.next());
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m9399b(n91 n91Var) {
        xd4.m11265g(new ot0(this, n91Var, null));
    }

    @Override // p000.al1
    /* JADX INFO: renamed from: d */
    public final void mo237d(Object obj) {
        synchronized (this.f14378a) {
            this.f14378a.add(obj);
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m9400e(Object obj) {
        synchronized (this.f14378a) {
            this.f14378a.remove(obj);
        }
    }
}
