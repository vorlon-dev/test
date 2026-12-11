package p000;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class z74 extends c84 {

    /* JADX INFO: renamed from: d */
    public final ArrayList f20377d;

    /* JADX INFO: renamed from: e */
    public int f20378e;

    public z74(at0 at0Var) {
        super(at0Var);
        ArrayList arrayList = new ArrayList();
        this.f20377d = arrayList;
        this.f20378e = 2;
        arrayList.add(at0Var);
        this.f20378e = at0Var.mo222a() + this.f20378e;
    }

    @Override // p000.at0
    /* JADX INFO: renamed from: a */
    public final int mo222a() {
        return this.f20378e;
    }

    @Override // p000.c84, p000.at0
    /* JADX INFO: renamed from: e */
    public final void mo1231e() {
        Iterator it = this.f20377d.iterator();
        while (it.hasNext()) {
            ((at0) it.next()).mo1231e();
        }
        super.mo1231e();
    }

    @Override // p000.c84
    /* JADX INFO: renamed from: g */
    public final boolean mo223g(gq0 gq0Var, yt2 yt2Var) {
        if (yt2Var == gq0Var) {
            return false;
        }
        ArrayList arrayList = this.f20377d;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (yt2Var == null || !((at0) arrayList.get(size)).m1230d(gq0Var, yt2Var)) {
                return false;
            }
            yt2Var = yt2Var.mo4263x();
        }
        return true;
    }

    public final String toString() {
        return j74.m6351j(" > ", this.f20377d);
    }
}
