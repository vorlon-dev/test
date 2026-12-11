package p000;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public class sk4 extends nk4 {

    /* JADX INFO: renamed from: M */
    public int f15509M;

    /* JADX INFO: renamed from: K */
    public ArrayList f15507K = new ArrayList();

    /* JADX INFO: renamed from: L */
    public boolean f15508L = true;

    /* JADX INFO: renamed from: N */
    public boolean f15510N = false;

    /* JADX INFO: renamed from: O */
    public int f15511O = 0;

    @Override // p000.nk4
    /* JADX INFO: renamed from: A */
    public final void mo7766A(rl5 rl5Var) {
        this.f11221F = rl5Var;
        this.f15511O |= 8;
        int size = this.f15507K.size();
        for (int i = 0; i < size; i++) {
            ((nk4) this.f15507K.get(i)).mo7766A(rl5Var);
        }
    }

    @Override // p000.nk4
    /* JADX INFO: renamed from: B */
    public final void mo7767B() {
        this.f15511O |= 1;
        ArrayList arrayList = this.f15507K;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                ((nk4) this.f15507K.get(i)).mo7767B();
            }
        }
    }

    @Override // p000.nk4
    /* JADX INFO: renamed from: C */
    public final void mo7768C(jk4 jk4Var) {
        super.mo7768C(jk4Var);
        this.f15511O |= 4;
        if (this.f15507K != null) {
            for (int i = 0; i < this.f15507K.size(); i++) {
                ((nk4) this.f15507K.get(i)).mo7768C(jk4Var);
            }
        }
    }

    @Override // p000.nk4
    /* JADX INFO: renamed from: D */
    public final void mo7769D() {
        this.f15511O |= 2;
        int size = this.f15507K.size();
        for (int i = 0; i < size; i++) {
            ((nk4) this.f15507K.get(i)).mo7769D();
        }
    }

    @Override // p000.nk4
    /* JADX INFO: renamed from: E */
    public final void mo7770E(long j) {
        this.f11224b = j;
    }

    @Override // p000.nk4
    /* JADX INFO: renamed from: G */
    public final String mo7772G(String str) {
        String strMo7772G = super.mo7772G(str);
        for (int i = 0; i < this.f15507K.size(); i++) {
            StringBuilder sbM7641q = n32.m7641q(strMo7772G, "\n");
            sbM7641q.append(((nk4) this.f15507K.get(i)).mo7772G(str.concat("  ")));
            strMo7772G = sbM7641q.toString();
        }
        return strMo7772G;
    }

    /* JADX INFO: renamed from: H */
    public final void m9853H(nk4 nk4Var) {
        this.f15507K.add(nk4Var);
        nk4Var.f11229v = this;
        if ((this.f15511O & 1) != 0) {
            nk4Var.mo7767B();
        }
        if ((this.f15511O & 2) != 0) {
            nk4Var.mo7769D();
        }
        if ((this.f15511O & 4) != 0) {
            nk4Var.mo7768C(this.f11222G);
        }
        if ((this.f15511O & 8) != 0) {
            nk4Var.mo7766A(this.f11221F);
        }
    }

    @Override // p000.nk4
    /* JADX INFO: renamed from: c */
    public final void mo7774c(View view) {
        for (int i = 0; i < this.f15507K.size(); i++) {
            ((nk4) this.f15507K.get(i)).mo7774c(view);
        }
        this.f11226d.add(view);
    }

    @Override // p000.nk4
    public final void cancel() {
        super.cancel();
        int size = this.f15507K.size();
        for (int i = 0; i < size; i++) {
            ((nk4) this.f15507K.get(i)).cancel();
        }
    }

    @Override // p000.nk4
    /* JADX INFO: renamed from: e */
    public final void mo5782e(uk4 uk4Var) {
        View view = uk4Var.f17061b;
        if (m7784t(view)) {
            for (nk4 nk4Var : this.f15507K) {
                if (nk4Var.m7784t(view)) {
                    nk4Var.mo5782e(uk4Var);
                    uk4Var.f17062c.add(nk4Var);
                }
            }
        }
    }

    @Override // p000.nk4
    /* JADX INFO: renamed from: g */
    public final void mo7776g(uk4 uk4Var) {
        int size = this.f15507K.size();
        for (int i = 0; i < size; i++) {
            ((nk4) this.f15507K.get(i)).mo7776g(uk4Var);
        }
    }

    @Override // p000.nk4
    /* JADX INFO: renamed from: h */
    public final void mo5783h(uk4 uk4Var) {
        View view = uk4Var.f17061b;
        if (m7784t(view)) {
            for (nk4 nk4Var : this.f15507K) {
                if (nk4Var.m7784t(view)) {
                    nk4Var.mo5783h(uk4Var);
                    uk4Var.f17062c.add(nk4Var);
                }
            }
        }
    }

    @Override // p000.nk4
    /* JADX INFO: renamed from: k */
    public final nk4 clone() {
        sk4 sk4Var = (sk4) super.clone();
        sk4Var.f15507K = new ArrayList();
        int size = this.f15507K.size();
        for (int i = 0; i < size; i++) {
            nk4 nk4VarClone = ((nk4) this.f15507K.get(i)).clone();
            sk4Var.f15507K.add(nk4VarClone);
            nk4VarClone.f11229v = sk4Var;
        }
        return sk4Var;
    }

    @Override // p000.nk4
    /* JADX INFO: renamed from: m */
    public final void mo7780m(ViewGroup viewGroup, lb4 lb4Var, lb4 lb4Var2, ArrayList arrayList, ArrayList arrayList2) {
        long j = this.f11224b;
        int size = this.f15507K.size();
        for (int i = 0; i < size; i++) {
            nk4 nk4Var = (nk4) this.f15507K.get(i);
            if (j > 0 && (this.f15508L || i == 0)) {
                long j2 = nk4Var.f11224b;
                if (j2 > 0) {
                    nk4Var.mo7770E(j2 + j);
                } else {
                    nk4Var.mo7770E(j);
                }
            }
            nk4Var.mo7780m(viewGroup, lb4Var, lb4Var2, arrayList, arrayList2);
        }
    }

    @Override // p000.nk4
    /* JADX INFO: renamed from: v */
    public final void mo7785v(View view) {
        super.mo7785v(view);
        int size = this.f15507K.size();
        for (int i = 0; i < size; i++) {
            ((nk4) this.f15507K.get(i)).mo7785v(view);
        }
    }

    @Override // p000.nk4
    /* JADX INFO: renamed from: x */
    public final void mo7787x(View view) {
        for (int i = 0; i < this.f15507K.size(); i++) {
            ((nk4) this.f15507K.get(i)).mo7787x(view);
        }
        this.f11226d.remove(view);
    }

    @Override // p000.nk4
    /* JADX INFO: renamed from: y */
    public final void mo7788y(View view) {
        super.mo7788y(view);
        int size = this.f15507K.size();
        for (int i = 0; i < size; i++) {
            ((nk4) this.f15507K.get(i)).mo7788y(view);
        }
    }

    @Override // p000.nk4
    /* JADX INFO: renamed from: z */
    public final void mo7789z() {
        ArrayList arrayList;
        if (this.f15507K.isEmpty()) {
            m7771F();
            m7781n();
            return;
        }
        gw0 gw0Var = new gw0();
        gw0Var.f6211b = this;
        Iterator it = this.f15507K.iterator();
        while (it.hasNext()) {
            ((nk4) it.next()).m7773a(gw0Var);
        }
        this.f15509M = this.f15507K.size();
        if (this.f15508L) {
            Iterator it2 = this.f15507K.iterator();
            while (it2.hasNext()) {
                ((nk4) it2.next()).mo7789z();
            }
            return;
        }
        int i = 1;
        int i2 = 1;
        while (true) {
            int size = this.f15507K.size();
            arrayList = this.f15507K;
            if (i2 >= size) {
                break;
            }
            ((nk4) arrayList.get(i2 - 1)).m7773a(new gw0((nk4) this.f15507K.get(i2), i));
            i2++;
        }
        nk4 nk4Var = (nk4) arrayList.get(0);
        if (nk4Var != null) {
            nk4Var.mo7789z();
        }
    }
}
