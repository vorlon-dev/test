package p000;

import android.graphics.Rect;
import android.transition.Transition;
import android.transition.TransitionManager;
import android.transition.TransitionSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class i81 extends k81 {
    /* JADX INFO: renamed from: t */
    public static boolean m4838t(Transition transition) {
        return (k81.m6697h(transition.getTargetIds()) && k81.m6697h(transition.getTargetNames()) && k81.m6697h(transition.getTargetTypes())) ? false : true;
    }

    @Override // p000.k81
    /* JADX INFO: renamed from: a */
    public final void mo4839a(View view, Object obj) {
        ((Transition) obj).addTarget(view);
    }

    @Override // p000.k81
    /* JADX INFO: renamed from: b */
    public final void mo4840b(Object obj, ArrayList arrayList) {
        Transition transition = (Transition) obj;
        if (transition == null) {
            return;
        }
        int i = 0;
        if (transition instanceof TransitionSet) {
            TransitionSet transitionSet = (TransitionSet) transition;
            int transitionCount = transitionSet.getTransitionCount();
            while (i < transitionCount) {
                mo4840b(transitionSet.getTransitionAt(i), arrayList);
                i++;
            }
            return;
        }
        if (m4838t(transition) || !k81.m6697h(transition.getTargets())) {
            return;
        }
        int size = arrayList.size();
        while (i < size) {
            transition.addTarget((View) arrayList.get(i));
            i++;
        }
    }

    @Override // p000.k81
    /* JADX INFO: renamed from: c */
    public final void mo4841c(ViewGroup viewGroup, Object obj) {
        TransitionManager.beginDelayedTransition(viewGroup, (Transition) obj);
    }

    @Override // p000.k81
    /* JADX INFO: renamed from: e */
    public final boolean mo4842e(Object obj) {
        return obj instanceof Transition;
    }

    @Override // p000.k81
    /* JADX INFO: renamed from: f */
    public final Object mo4843f(Object obj) {
        if (obj != null) {
            return ((Transition) obj).clone();
        }
        return null;
    }

    @Override // p000.k81
    /* JADX INFO: renamed from: i */
    public final void mo4844i() {
        if (q71.m9101J(4)) {
            Log.i("FragmentManager", "Predictive back not available using Framework Transitions. Please switch to AndroidX Transition 1.5.0 or higher to enable seeking.");
        }
    }

    @Override // p000.k81
    /* JADX INFO: renamed from: j */
    public final Object mo4845j(Object obj, Object obj2, Object obj3) {
        Transition ordering = (Transition) obj;
        Transition transition = (Transition) obj2;
        Transition transition2 = (Transition) obj3;
        if (ordering != null && transition != null) {
            ordering = new TransitionSet().addTransition(ordering).addTransition(transition).setOrdering(1);
        } else if (ordering == null) {
            ordering = transition != null ? transition : null;
        }
        if (transition2 == null) {
            return ordering;
        }
        TransitionSet transitionSet = new TransitionSet();
        if (ordering != null) {
            transitionSet.addTransition(ordering);
        }
        transitionSet.addTransition(transition2);
        return transitionSet;
    }

    @Override // p000.k81
    /* JADX INFO: renamed from: k */
    public final Object mo4846k(Object obj, Object obj2) {
        TransitionSet transitionSet = new TransitionSet();
        if (obj != null) {
            transitionSet.addTransition((Transition) obj);
        }
        transitionSet.addTransition((Transition) obj2);
        return transitionSet;
    }

    @Override // p000.k81
    /* JADX INFO: renamed from: l */
    public final void mo4847l(Object obj, View view, ArrayList arrayList) {
        ((Transition) obj).addListener(new f81(view, arrayList));
    }

    @Override // p000.k81
    /* JADX INFO: renamed from: m */
    public final void mo4848m(Object obj, Object obj2, ArrayList arrayList, Object obj3, ArrayList arrayList2) {
        ((Transition) obj).addListener(new g81(this, obj2, arrayList, obj3, arrayList2));
    }

    @Override // p000.k81
    /* JADX INFO: renamed from: n */
    public final void mo4849n(View view, Object obj) {
        if (view != null) {
            Rect rect = new Rect();
            k81.m6696g(view, rect);
            ((Transition) obj).setEpicenterCallback(new e81(0, rect));
        }
    }

    @Override // p000.k81
    /* JADX INFO: renamed from: o */
    public final void mo4850o(Object obj, Rect rect) {
        ((Transition) obj).setEpicenterCallback(new e81(1, rect));
    }

    @Override // p000.k81
    /* JADX INFO: renamed from: p */
    public final void mo4851p(Object obj, C2933vv c2933vv, RunnableC2780s6 runnableC2780s6) {
        ((Transition) obj).addListener(new h81(runnableC2780s6));
    }

    @Override // p000.k81
    /* JADX INFO: renamed from: q */
    public final void mo4852q(Object obj, View view, ArrayList arrayList) {
        TransitionSet transitionSet = (TransitionSet) obj;
        List<View> targets = transitionSet.getTargets();
        targets.clear();
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            k81.m6695d(targets, (View) arrayList.get(i));
        }
        targets.add(view);
        arrayList.add(view);
        mo4840b(transitionSet, arrayList);
    }

    @Override // p000.k81
    /* JADX INFO: renamed from: r */
    public final void mo4853r(Object obj, ArrayList arrayList, ArrayList arrayList2) {
        TransitionSet transitionSet = (TransitionSet) obj;
        if (transitionSet != null) {
            transitionSet.getTargets().clear();
            transitionSet.getTargets().addAll(arrayList2);
            m4855u(transitionSet, arrayList, arrayList2);
        }
    }

    @Override // p000.k81
    /* JADX INFO: renamed from: s */
    public final Object mo4854s(Object obj) {
        if (obj == null) {
            return null;
        }
        TransitionSet transitionSet = new TransitionSet();
        transitionSet.addTransition((Transition) obj);
        return transitionSet;
    }

    /* JADX INFO: renamed from: u */
    public final void m4855u(Object obj, ArrayList arrayList, ArrayList arrayList2) {
        List<View> targets;
        Transition transition = (Transition) obj;
        int i = 0;
        if (transition instanceof TransitionSet) {
            TransitionSet transitionSet = (TransitionSet) transition;
            int transitionCount = transitionSet.getTransitionCount();
            while (i < transitionCount) {
                m4855u(transitionSet.getTransitionAt(i), arrayList, arrayList2);
                i++;
            }
            return;
        }
        if (m4838t(transition) || (targets = transition.getTargets()) == null || targets.size() != arrayList.size() || !targets.containsAll(arrayList)) {
            return;
        }
        int size = arrayList2 == null ? 0 : arrayList2.size();
        while (i < size) {
            transition.addTarget((View) arrayList2.get(i));
            i++;
        }
        for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
            transition.removeTarget((View) arrayList.get(size2));
        }
    }
}
