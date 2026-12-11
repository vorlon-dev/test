package p000;

import android.util.Log;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class t44 {

    /* JADX INFO: renamed from: a */
    public int f15851a;

    /* JADX INFO: renamed from: b */
    public int f15852b;

    /* JADX INFO: renamed from: c */
    public final t61 f15853c;

    /* JADX INFO: renamed from: d */
    public final ArrayList f15854d;

    /* JADX INFO: renamed from: e */
    public boolean f15855e;

    /* JADX INFO: renamed from: f */
    public boolean f15856f;

    /* JADX INFO: renamed from: g */
    public boolean f15857g;

    /* JADX INFO: renamed from: h */
    public boolean f15858h;

    /* JADX INFO: renamed from: i */
    public boolean f15859i;

    /* JADX INFO: renamed from: j */
    public final ArrayList f15860j;

    /* JADX INFO: renamed from: k */
    public final ArrayList f15861k;

    /* JADX INFO: renamed from: l */
    public final y71 f15862l;

    public t44(int i, int i2, y71 y71Var) {
        if (i == 0 || i2 == 0) {
            throw null;
        }
        t61 t61Var = y71Var.f19461c;
        t61Var.getClass();
        if (i == 0 || i2 == 0) {
            throw null;
        }
        t61Var.getClass();
        this.f15851a = i;
        this.f15852b = i2;
        this.f15853c = t61Var;
        this.f15854d = new ArrayList();
        this.f15859i = true;
        ArrayList arrayList = new ArrayList();
        this.f15860j = arrayList;
        this.f15861k = arrayList;
        this.f15862l = y71Var;
    }

    /* JADX INFO: renamed from: a */
    public final void m9940a(ViewGroup viewGroup) {
        viewGroup.getClass();
        this.f15858h = false;
        if (this.f15855e) {
            return;
        }
        this.f15855e = true;
        if (this.f15860j.isEmpty()) {
            m9941b();
            return;
        }
        for (s44 s44Var : h10.m4386b1(this.f15861k)) {
            s44Var.getClass();
            if (!s44Var.f15191b) {
                s44Var.mo9522b(viewGroup);
            }
            s44Var.f15191b = true;
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m9941b() {
        this.f15858h = false;
        if (!this.f15856f) {
            if (q71.m9101J(2)) {
                Log.v("FragmentManager", "SpecialEffectsController: " + this + " has called complete.");
            }
            this.f15856f = true;
            Iterator it = this.f15854d.iterator();
            while (it.hasNext()) {
                ((Runnable) it.next()).run();
            }
        }
        this.f15853c.mTransitioning = false;
        this.f15862l.m11518k();
    }

    /* JADX INFO: renamed from: c */
    public final void m9942c(s44 s44Var) {
        s44Var.getClass();
        ArrayList arrayList = this.f15860j;
        if (arrayList.remove(s44Var) && arrayList.isEmpty()) {
            m9941b();
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m9943d(int i, int i2) {
        if (i == 0 || i2 == 0) {
            throw null;
        }
        int iM1357C = ba0.m1357C(i2);
        t61 t61Var = this.f15853c;
        if (iM1357C == 0) {
            if (this.f15851a != 1) {
                if (q71.m9101J(2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: For fragment " + t61Var + " mFinalState = " + ba0.m1358D(this.f15851a) + " -> " + ba0.m1358D(i) + '.');
                }
                this.f15851a = i;
                return;
            }
            return;
        }
        if (iM1357C == 1) {
            if (this.f15851a == 1) {
                if (q71.m9101J(2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: For fragment " + t61Var + " mFinalState = REMOVED -> VISIBLE. mLifecycleImpact = " + n32.m7644t(this.f15852b) + " to ADDING.");
                }
                this.f15851a = 2;
                this.f15852b = 2;
                this.f15859i = true;
                return;
            }
            return;
        }
        if (iM1357C != 2) {
            return;
        }
        if (q71.m9101J(2)) {
            Log.v("FragmentManager", "SpecialEffectsController: For fragment " + t61Var + " mFinalState = " + ba0.m1358D(this.f15851a) + " -> REMOVED. mLifecycleImpact  = " + n32.m7644t(this.f15852b) + " to REMOVING.");
        }
        this.f15851a = 1;
        this.f15852b = 3;
        this.f15859i = true;
    }

    public final String toString() {
        StringBuilder sbM7642r = n32.m7642r("Operation {", Integer.toHexString(System.identityHashCode(this)), "} {finalState = ");
        sbM7642r.append(ba0.m1358D(this.f15851a));
        sbM7642r.append(" lifecycleImpact = ");
        sbM7642r.append(n32.m7644t(this.f15852b));
        sbM7642r.append(" fragment = ");
        sbM7642r.append(this.f15853c);
        sbM7642r.append('}');
        return sbM7642r.toString();
    }
}
