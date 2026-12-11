package p000;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class u10 extends at0 {

    /* JADX INFO: renamed from: e */
    public boolean f16664e;

    /* JADX INFO: renamed from: c */
    public int f16662c = 0;

    /* JADX INFO: renamed from: d */
    public int f16663d = 0;

    /* JADX INFO: renamed from: a */
    public final ArrayList f16660a = new ArrayList();

    /* JADX INFO: renamed from: b */
    public final ArrayList f16661b = new ArrayList();

    @Override // p000.at0
    /* JADX INFO: renamed from: a */
    public final int mo222a() {
        return this.f16663d;
    }

    @Override // p000.at0
    /* JADX INFO: renamed from: e */
    public final void mo1231e() {
        Iterator it = this.f16660a.iterator();
        while (it.hasNext()) {
            ((at0) it.next()).mo1231e();
        }
    }

    @Override // p000.at0
    /* JADX INFO: renamed from: f */
    public final boolean mo1232f() {
        return this.f16664e;
    }

    /* JADX INFO: renamed from: g */
    public final void m10228g() {
        ArrayList<at0> arrayList = this.f16660a;
        this.f16662c = arrayList.size();
        this.f16663d = 0;
        for (at0 at0Var : arrayList) {
            this.f16663d = at0Var.mo222a() + this.f16663d;
        }
        ArrayList arrayList2 = this.f16661b;
        arrayList2.clear();
        arrayList2.addAll(arrayList);
        arrayList2.sort(Comparator.comparingInt(new r10()));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            if (((at0) it.next()).mo1232f()) {
                this.f16664e = true;
                return;
            }
        }
    }
}
