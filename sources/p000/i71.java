package p000;

import android.util.Log;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class i71 extends u23 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ q71 f7021a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i71(q71 q71Var) {
        super(false);
        this.f7021a = q71Var;
    }

    @Override // p000.u23
    public final void handleOnBackCancelled() {
        boolean zM9101J = q71.m9101J(3);
        q71 q71Var = this.f7021a;
        if (zM9101J) {
            Log.d("FragmentManager", "handleOnBackCancelled. PREDICTIVE_BACK = true fragment manager " + q71Var);
        }
        C2799sm c2799sm = q71Var.f13935h;
        if (c2799sm != null) {
            c2799sm.f15572q = false;
            c2799sm.m9871d(false);
            q71Var.m9154z(true);
            q71Var.m9108D();
            Iterator it = q71Var.f13940m.iterator();
            if (it.hasNext()) {
                it.next().getClass();
                xh2.m11303i();
                return;
            }
        }
        q71Var.f13935h = null;
    }

    @Override // p000.u23
    public final void handleOnBackPressed() {
        boolean zM9101J = q71.m9101J(3);
        q71 q71Var = this.f7021a;
        if (zM9101J) {
            Log.d("FragmentManager", "handleOnBackPressed. PREDICTIVE_BACK = true fragment manager " + q71Var);
        }
        i71 i71Var = q71Var.f13936i;
        ArrayList arrayList = q71Var.f13940m;
        q71Var.m9154z(true);
        if (q71Var.f13935h == null) {
            if (i71Var.isEnabled()) {
                if (q71.m9101J(3)) {
                    Log.d("FragmentManager", "Calling popBackStackImmediate via onBackPressed callback");
                }
                q71Var.m9116P();
                return;
            } else {
                if (q71.m9101J(3)) {
                    Log.d("FragmentManager", "Calling onBackPressed via onBackPressed callback");
                }
                q71Var.f13934g.m1811c();
                return;
            }
        }
        if (!arrayList.isEmpty()) {
            LinkedHashSet linkedHashSet = new LinkedHashSet(q71.m9100E(q71Var.f13935h));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                if (it.next() != null) {
                    xh2.m11303i();
                    return;
                }
                Iterator it2 = linkedHashSet.iterator();
                if (it2.hasNext()) {
                    throw null;
                }
            }
        }
        Iterator it3 = q71Var.f13935h.f15556a.iterator();
        while (it3.hasNext()) {
            t61 t61Var = ((c81) it3.next()).f2104b;
            if (t61Var != null) {
                t61Var.mTransitioning = false;
            }
        }
        for (v44 v44Var : q71Var.m9134f(new ArrayList(Collections.singletonList(q71Var.f13935h)), 0, 1)) {
            ArrayList arrayList2 = v44Var.f17461c;
            if (q71.m9101J(3)) {
                Log.d("FragmentManager", "SpecialEffectsController: Completing Back ");
            }
            v44Var.m10571k(arrayList2);
            v44Var.m10564c(arrayList2);
        }
        q71Var.f13935h = null;
        q71Var.m9131c0();
        if (q71.m9101J(3)) {
            Log.d("FragmentManager", "Op is being set to null");
            Log.d("FragmentManager", "OnBackPressedCallback enabled=" + i71Var.isEnabled() + " for  FragmentManager " + q71Var);
        }
    }

    @Override // p000.u23
    public final void handleOnBackProgressed(C2751rm c2751rm) {
        boolean zM9101J = q71.m9101J(2);
        q71 q71Var = this.f7021a;
        if (zM9101J) {
            Log.v("FragmentManager", "handleOnBackProgressed. PREDICTIVE_BACK = true fragment manager " + q71Var);
        }
        if (q71Var.f13935h != null) {
            for (v44 v44Var : q71Var.m9134f(new ArrayList(Collections.singletonList(q71Var.f13935h)), 0, 1)) {
                v44Var.getClass();
                c2751rm.getClass();
                if (q71.m9101J(2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: Processing Progress " + c2751rm.f14874c);
                }
                ArrayList arrayList = v44Var.f17461c;
                ArrayList arrayList2 = new ArrayList();
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    h10.m4392v0(((t44) it.next()).f15861k, arrayList2);
                }
                List listM4386b1 = h10.m4386b1(h10.m4391g1(arrayList2));
                int size = listM4386b1.size();
                for (int i = 0; i < size; i++) {
                    ((s44) listM4386b1.get(i)).mo9747d(c2751rm, v44Var.f17459a);
                }
            }
            Iterator it2 = q71Var.f13940m.iterator();
            if (it2.hasNext()) {
                it2.next().getClass();
                xh2.m11303i();
            }
        }
    }

    @Override // p000.u23
    public final void handleOnBackStarted(C2751rm c2751rm) {
        boolean zM9101J = q71.m9101J(3);
        q71 q71Var = this.f7021a;
        if (zM9101J) {
            Log.d("FragmentManager", "handleOnBackStarted. PREDICTIVE_BACK = true fragment manager " + q71Var);
        }
        q71Var.m9151w();
        q71Var.m9152x(new p71(q71Var), false);
    }
}
