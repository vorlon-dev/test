package p000;

import android.graphics.Rect;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class zj0 extends s44 {

    /* JADX INFO: renamed from: c */
    public final ArrayList f20570c;

    /* JADX INFO: renamed from: d */
    public final t44 f20571d;

    /* JADX INFO: renamed from: e */
    public final t44 f20572e;

    /* JADX INFO: renamed from: f */
    public final k81 f20573f;

    /* JADX INFO: renamed from: g */
    public final Object f20574g;

    /* JADX INFO: renamed from: h */
    public final ArrayList f20575h;

    /* JADX INFO: renamed from: i */
    public final ArrayList f20576i;

    /* JADX INFO: renamed from: j */
    public final C1478ge f20577j;

    /* JADX INFO: renamed from: k */
    public final ArrayList f20578k;

    /* JADX INFO: renamed from: l */
    public final ArrayList f20579l;

    /* JADX INFO: renamed from: m */
    public final C1478ge f20580m;

    /* JADX INFO: renamed from: n */
    public final C1478ge f20581n;

    /* JADX INFO: renamed from: o */
    public final boolean f20582o;

    /* JADX INFO: renamed from: p */
    public final C2933vv f20583p = new C2933vv();

    public zj0(ArrayList arrayList, t44 t44Var, t44 t44Var2, k81 k81Var, Object obj, ArrayList arrayList2, ArrayList arrayList3, C1478ge c1478ge, ArrayList arrayList4, ArrayList arrayList5, C1478ge c1478ge2, C1478ge c1478ge3, boolean z) {
        this.f20570c = arrayList;
        this.f20571d = t44Var;
        this.f20572e = t44Var2;
        this.f20573f = k81Var;
        this.f20574g = obj;
        this.f20575h = arrayList2;
        this.f20576i = arrayList3;
        this.f20577j = c1478ge;
        this.f20578k = arrayList4;
        this.f20579l = arrayList5;
        this.f20580m = c1478ge2;
        this.f20581n = c1478ge3;
        this.f20582o = z;
    }

    /* JADX INFO: renamed from: f */
    public static void m11996f(View view, ArrayList arrayList) {
        if (!(view instanceof ViewGroup)) {
            if (arrayList.contains(view)) {
                return;
            }
            arrayList.add(view);
            return;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int i = gs4.f6116a;
        if (viewGroup.isTransitionGroup()) {
            if (arrayList.contains(view)) {
                return;
            }
            arrayList.add(view);
            return;
        }
        int childCount = viewGroup.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = viewGroup.getChildAt(i2);
            if (childAt.getVisibility() == 0) {
                m11996f(childAt, arrayList);
            }
        }
    }

    @Override // p000.s44
    /* JADX INFO: renamed from: a */
    public final boolean mo9746a() {
        this.f20573f.mo4844i();
        return false;
    }

    @Override // p000.s44
    /* JADX INFO: renamed from: b */
    public final void mo9522b(ViewGroup viewGroup) {
        viewGroup.getClass();
        C2933vv c2933vv = this.f20583p;
        synchronized (c2933vv) {
            try {
                if (c2933vv.f17877a) {
                    return;
                }
                c2933vv.f17877a = true;
                c2933vv.f17879c = true;
                kl5 kl5Var = c2933vv.f17878b;
                if (kl5Var != null) {
                    try {
                        ((nk4) kl5Var.f9339b).cancel();
                    } catch (Throwable th) {
                        synchronized (c2933vv) {
                            c2933vv.f17879c = false;
                            c2933vv.notifyAll();
                            throw th;
                        }
                    }
                }
                synchronized (c2933vv) {
                    c2933vv.f17879c = false;
                    c2933vv.notifyAll();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0103  */
    @Override // p000.s44
    /* JADX INFO: renamed from: c */
    public final void mo9523c(ViewGroup viewGroup) {
        C1478ge c1478ge;
        Object obj;
        t44 t44Var;
        t44 t44Var2;
        ArrayList arrayList;
        ArrayList arrayList2;
        k81 k81Var;
        k81 k81Var2;
        Object obj2;
        w24 w24Var;
        ArrayList arrayList3;
        int i;
        ArrayList arrayList4;
        View view;
        viewGroup.getClass();
        boolean zIsLaidOut = viewGroup.isLaidOut();
        ArrayList<ak0> arrayList5 = this.f20570c;
        if (!zIsLaidOut) {
            for (ak0 ak0Var : arrayList5) {
                t44 t44Var3 = (t44) ak0Var.f19021a;
                if (q71.m9101J(2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: Container " + viewGroup + " has not been laid out. Completing operation " + t44Var3);
                }
                ((t44) ak0Var.f19021a).m9942c(this);
            }
            return;
        }
        View view2 = new View(viewGroup.getContext());
        Rect rect = new Rect();
        Iterator it = arrayList5.iterator();
        View view3 = null;
        boolean z = false;
        while (true) {
            boolean zHasNext = it.hasNext();
            c1478ge = this.f20577j;
            obj = this.f20574g;
            t44Var = this.f20572e;
            t44Var2 = this.f20571d;
            arrayList = this.f20576i;
            arrayList2 = this.f20575h;
            it = it;
            k81Var = this.f20573f;
            if (!zHasNext) {
                break;
            }
            if (((ak0) it.next()).f410d == null || t44Var2 == null || t44Var == null || c1478ge.isEmpty() || obj == null) {
                z = z;
            } else {
                t61 t61Var = t44Var.f15853c;
                t61 t61Var2 = t44Var2.f15853c;
                i81 i81Var = d81.f3503a;
                t61Var.getClass();
                t61Var2.getClass();
                boolean z2 = z;
                if (this.f20582o) {
                    t61Var2.getEnterTransitionCallback();
                } else {
                    t61Var.getEnterTransitionCallback();
                }
                l33.m7072a(viewGroup, new RunnableC0473bd(t44Var, t44Var2, this, 9));
                C1478ge c1478ge2 = this.f20580m;
                arrayList2.addAll(c1478ge2.values());
                ArrayList arrayList6 = this.f20579l;
                if (!arrayList6.isEmpty()) {
                    Object obj3 = arrayList6.get(0);
                    obj3.getClass();
                    View view4 = (View) c1478ge2.get((String) obj3);
                    k81Var.mo4849n(view4, obj);
                    view3 = view4;
                }
                C1478ge c1478ge3 = this.f20581n;
                arrayList.addAll(c1478ge3.values());
                ArrayList arrayList7 = this.f20578k;
                if (arrayList7.isEmpty()) {
                    z = z2;
                } else {
                    Object obj4 = arrayList7.get(0);
                    obj4.getClass();
                    View view5 = (View) c1478ge3.get((String) obj4);
                    if (view5 != null) {
                        l33.m7072a(viewGroup, new RunnableC2780s6(k81Var, view5, rect));
                        z = true;
                    } else {
                        z = z2;
                    }
                }
                k81Var.mo4852q(obj, view2, arrayList2);
                Object obj5 = this.f20574g;
                k81Var.mo4848m(obj5, null, null, obj5, arrayList);
            }
        }
        boolean z3 = z;
        ArrayList arrayList8 = new ArrayList();
        Iterator it2 = arrayList5.iterator();
        Object objMo4846k = null;
        Object objMo4846k2 = null;
        while (true) {
            it2 = it2;
            if (!it2.hasNext()) {
                break;
            }
            c1478ge = c1478ge;
            ak0 ak0Var2 = (ak0) it2.next();
            t44 t44Var4 = (t44) ak0Var2.f19021a;
            arrayList5 = arrayList5;
            Object objMo4843f = k81Var.mo4843f(ak0Var2.f408b);
            if (objMo4843f != null) {
                Object obj6 = obj;
                ArrayList arrayList9 = new ArrayList();
                Object obj7 = objMo4846k2;
                t61 t61Var3 = t44Var4.f15853c;
                Object obj8 = objMo4846k;
                View view6 = t61Var3.mView;
                view6.getClass();
                m11996f(view6, arrayList9);
                if (obj6 != null && (t44Var4 == t44Var2 || t44Var4 == t44Var)) {
                    if (t44Var4 == t44Var2) {
                        arrayList9.removeAll(h10.m4391g1(arrayList2));
                    } else {
                        arrayList9.removeAll(h10.m4391g1(arrayList));
                    }
                }
                if (arrayList9.isEmpty()) {
                    k81Var.mo4839a(view2, objMo4843f);
                    view = view2;
                    arrayList4 = arrayList9;
                } else {
                    k81Var.mo4840b(objMo4843f, arrayList9);
                    k81Var.mo4848m(objMo4843f, objMo4843f, arrayList9, null, null);
                    arrayList4 = arrayList9;
                    view = view2;
                    if (t44Var4.f15851a == 3) {
                        t44Var4.f15859i = false;
                        ArrayList arrayList10 = new ArrayList(arrayList4);
                        arrayList10.remove(t61Var3.mView);
                        k81Var.mo4847l(objMo4843f, t61Var3.mView, arrayList10);
                        l33.m7072a(viewGroup, new k61(arrayList4, 22));
                    }
                }
                if (t44Var4.f15851a == 2) {
                    arrayList8.addAll(arrayList4);
                    if (z3) {
                        k81Var.mo4850o(objMo4843f, rect);
                    }
                    if (q71.m9101J(2)) {
                        Log.v("FragmentManager", "Entering Transition: " + objMo4843f);
                        Log.v("FragmentManager", ">>>>> EnteringViews <<<<<");
                        for (Object obj9 : arrayList4) {
                            obj9.getClass();
                            Log.v("FragmentManager", "View: " + ((View) obj9));
                        }
                    }
                } else {
                    k81Var.mo4849n(view3, objMo4843f);
                    if (q71.m9101J(2)) {
                        Log.v("FragmentManager", "Exiting Transition: " + objMo4843f);
                        Log.v("FragmentManager", ">>>>> ExitingViews <<<<<");
                        for (Object obj10 : arrayList4) {
                            obj10.getClass();
                            Log.v("FragmentManager", "View: " + ((View) obj10));
                        }
                    }
                }
                if (ak0Var2.f409c) {
                    objMo4846k = k81Var.mo4846k(obj8, objMo4843f);
                    view2 = view;
                    it2 = it2;
                    c1478ge = c1478ge;
                    arrayList5 = arrayList5;
                    obj = obj6;
                    objMo4846k2 = obj7;
                } else {
                    objMo4846k2 = k81Var.mo4846k(obj7, objMo4843f);
                    objMo4846k = obj8;
                    view2 = view;
                    obj = obj6;
                }
            } else {
                view2 = view2;
            }
        }
        ArrayList arrayList11 = arrayList5;
        w24 w24Var2 = c1478ge;
        Object obj11 = obj;
        Object objMo4845j = k81Var.mo4845j(objMo4846k, objMo4846k2, obj11);
        if (q71.m9101J(2)) {
            Log.v("FragmentManager", "Final merged transition: " + objMo4845j);
        }
        c93 c93Var = new c93(arrayList8, objMo4845j);
        ArrayList arrayList12 = (ArrayList) c93Var.f2126a;
        ArrayList arrayList13 = new ArrayList(j10.m6215t0(arrayList11, 10));
        Iterator it3 = arrayList11.iterator();
        while (it3.hasNext()) {
            arrayList13.add((t44) ((ak0) it3.next()).f19021a);
        }
        Iterator it4 = arrayList13.iterator();
        while (true) {
            boolean zHasNext2 = it4.hasNext();
            k81Var2 = this.f20573f;
            obj2 = c93Var.f2127b;
            if (!zHasNext2) {
                break;
            }
            t44 t44Var5 = (t44) it4.next();
            t61 t61Var4 = t44Var5.f15853c;
            k81Var2.mo4851p(obj2, this.f20583p, new RunnableC2780s6(23, t44Var5, this));
        }
        yj0 yj0Var = new yj0(this, viewGroup, obj2);
        d81.m2927a(4, arrayList12);
        ArrayList arrayList14 = new ArrayList();
        ArrayList arrayList15 = this.f20576i;
        int size = arrayList15.size();
        for (int i2 = 0; i2 < size; i2++) {
            View view7 = (View) arrayList15.get(i2);
            WeakHashMap weakHashMap = cs4.f3237a;
            arrayList14.add(view7.getTransitionName());
            view7.setTransitionName(null);
        }
        boolean zM9101J = q71.m9101J(2);
        ArrayList arrayList16 = this.f20575h;
        if (zM9101J) {
            Log.v("FragmentManager", ">>>>> Beginning transition <<<<<");
            Log.v("FragmentManager", ">>>>> SharedElementFirstOutViews <<<<<");
            for (Object obj12 : arrayList16) {
                obj12.getClass();
                View view8 = (View) obj12;
                StringBuilder sb = new StringBuilder("View: ");
                sb.append(view8);
                sb.append(" Name: ");
                WeakHashMap weakHashMap2 = cs4.f3237a;
                sb.append(view8.getTransitionName());
                Log.v("FragmentManager", sb.toString());
            }
            Log.v("FragmentManager", ">>>>> SharedElementLastInViews <<<<<");
            for (Object obj13 : arrayList15) {
                obj13.getClass();
                View view9 = (View) obj13;
                StringBuilder sb2 = new StringBuilder("View: ");
                sb2.append(view9);
                sb2.append(" Name: ");
                WeakHashMap weakHashMap3 = cs4.f3237a;
                sb2.append(view9.getTransitionName());
                Log.v("FragmentManager", sb2.toString());
            }
        }
        yj0Var.invoke();
        int size2 = arrayList15.size();
        ArrayList arrayList17 = new ArrayList();
        int i3 = 0;
        while (i3 < size2) {
            View view10 = (View) arrayList16.get(i3);
            WeakHashMap weakHashMap4 = cs4.f3237a;
            String transitionName = view10.getTransitionName();
            arrayList17.add(transitionName);
            if (transitionName == null) {
                i = size2;
                arrayList3 = arrayList16;
                w24Var = w24Var2;
            } else {
                view10.setTransitionName(null);
                w24Var = w24Var2;
                String str = (String) w24Var.get(transitionName);
                arrayList3 = arrayList16;
                int i4 = 0;
                while (true) {
                    i = size2;
                    if (i4 >= size2) {
                        break;
                    }
                    if (str.equals(arrayList14.get(i4))) {
                        ((View) arrayList15.get(i4)).setTransitionName(transitionName);
                        break;
                    } else {
                        i4++;
                        size2 = i;
                    }
                }
            }
            i3++;
            w24Var2 = w24Var;
            size2 = i;
            arrayList16 = arrayList3;
        }
        ArrayList arrayList18 = arrayList16;
        l33.m7072a(viewGroup, new j81(size2, arrayList15, arrayList14, arrayList18, arrayList17));
        d81.m2927a(0, arrayList12);
        k81Var2.mo4853r(obj11, arrayList18, arrayList15);
        if (q71.m9101J(2)) {
            Log.v("FragmentManager", "Completed executing operations from " + t44Var2 + " to " + t44Var);
        }
    }

    @Override // p000.s44
    /* JADX INFO: renamed from: d */
    public final void mo9747d(C2751rm c2751rm, ViewGroup viewGroup) {
        viewGroup.getClass();
    }

    @Override // p000.s44
    /* JADX INFO: renamed from: e */
    public final void mo9748e(ViewGroup viewGroup) {
        boolean z;
        Object obj;
        viewGroup.getClass();
        boolean zIsLaidOut = viewGroup.isLaidOut();
        ArrayList arrayList = this.f20570c;
        if (!zIsLaidOut) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                t44 t44Var = (t44) ((ak0) it.next()).f19021a;
                if (q71.m9101J(2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: Container " + viewGroup + " has not been laid out. Skipping onStart for operation " + t44Var);
                }
            }
            return;
        }
        if (!arrayList.isEmpty()) {
            Iterator it2 = arrayList.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    z = true;
                    break;
                } else if (!((t44) ((ak0) it2.next()).f19021a).f15853c.mTransitioning) {
                    z = false;
                    break;
                }
            }
        } else {
            z = true;
            break;
        }
        if (z && (obj = this.f20574g) != null) {
            mo9746a();
            Log.i("FragmentManager", "Ignoring shared elements transition " + obj + " between " + this.f20571d + " and " + this.f20572e + " as neither fragment has set a Transition. In order to run a SharedElementTransition, you must also set either an enter or exit transition on a fragment involved in the transaction. The sharedElementTransition will run after the back gesture has been committed.");
        }
        mo9746a();
    }
}
