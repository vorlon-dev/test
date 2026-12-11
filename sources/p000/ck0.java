package p000;

import android.animation.AnimatorSet;
import android.content.Context;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.ListIterator;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class ck0 extends v44 {
    /* JADX INFO: renamed from: m */
    public static void m1986m(C1478ge c1478ge, View view) {
        WeakHashMap weakHashMap = cs4.f3237a;
        String transitionName = view.getTransitionName();
        if (transitionName != null) {
            c1478ge.put(transitionName, view);
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = viewGroup.getChildAt(i);
                if (childAt.getVisibility() == 0) {
                    m1986m(c1478ge, childAt);
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:134:0x0406 A[LOOP:7: B:132:0x0400->B:134:0x0406, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:138:0x0425  */
    /* JADX WARN: Code duplicated, block: B:151:0x0475  */
    /* JADX WARN: Code duplicated, block: B:152:0x0479  */
    /* JADX WARN: Code duplicated, block: B:157:0x0491  */
    /* JADX WARN: Code duplicated, block: B:201:0x043f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:202:0x0449 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:203:0x0470 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:204:0x0459 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:205:0x0445 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:206:0x0453 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:208:0x041f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:210:0x041f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:213:0x04a7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:215:0x04bc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:216:0x04d9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:217:0x04c4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:218:0x04a1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:219:0x04be A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:222:0x048b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:224:0x048b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:33:0x00da  */
    @Override // p000.v44
    /* JADX INFO: renamed from: b */
    public final void mo1987b(ArrayList arrayList, boolean z) {
        int i;
        Object next;
        Object objPrevious;
        ArrayList<sj0> arrayList2;
        int i2;
        c93 c93Var;
        ArrayList<sj0> arrayList3;
        ArrayList arrayList4;
        Iterator it;
        boolean zIsEmpty;
        boolean z2;
        t44 t44Var;
        t61 t61Var;
        t44 t44Var2;
        kx4 kx4VarM9850P;
        t61 t61Var2;
        jg1 jg1Var = ba0.f1401b;
        Iterator it2 = arrayList.iterator();
        while (true) {
            i = 2;
            if (!it2.hasNext()) {
                next = null;
                break;
            }
            next = it2.next();
            t44 t44Var3 = (t44) next;
            View view = t44Var3.f15853c.mView;
            view.getClass();
            jg1Var.getClass();
            if (jg1.m6495h(view) == 2 && t44Var3.f15851a != 2) {
                break;
            }
        }
        t44 t44Var4 = (t44) next;
        ListIterator listIterator = arrayList.listIterator(arrayList.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                objPrevious = null;
                break;
            }
            objPrevious = listIterator.previous();
            t44 t44Var5 = (t44) objPrevious;
            View view2 = t44Var5.f15853c.mView;
            view2.getClass();
            jg1Var.getClass();
            if (jg1.m6495h(view2) != 2 && t44Var5.f15851a == 2) {
                break;
            }
        }
        t44 t44Var6 = (t44) objPrevious;
        if (q71.m9101J(2)) {
            Log.v("FragmentManager", "Executing operations from " + t44Var4 + " to " + t44Var6);
        }
        ArrayList arrayList5 = new ArrayList();
        ArrayList arrayList6 = new ArrayList();
        t61 t61Var3 = ((t44) h10.m4368J0(arrayList)).f15853c;
        Iterator it3 = arrayList.iterator();
        while (it3.hasNext()) {
            q61 q61Var = ((t44) it3.next()).f15853c.mAnimationInfo;
            q61 q61Var2 = t61Var3.mAnimationInfo;
            q61Var.f13879b = q61Var2.f13879b;
            q61Var.f13880c = q61Var2.f13880c;
            q61Var.f13881d = q61Var2.f13881d;
            q61Var.f13882e = q61Var2.f13882e;
        }
        Iterator it4 = arrayList.iterator();
        while (true) {
            boolean z3 = false;
            if (!it4.hasNext()) {
                break;
            }
            t44 t44Var7 = (t44) it4.next();
            arrayList5.add(new sj0(t44Var7, z));
            if (z) {
                if (t44Var7 == t44Var4) {
                    z3 = true;
                }
            } else if (t44Var7 == t44Var6) {
                z3 = true;
            }
            arrayList6.add(new ak0(t44Var7, z, z3));
            t44Var7.f15854d.add(new RunnableC2780s6(22, this, t44Var7));
        }
        ArrayList arrayList7 = new ArrayList();
        for (Object obj : arrayList6) {
            if (!((ak0) obj).m11321i()) {
                arrayList7.add(obj);
            }
        }
        ArrayList<ak0> arrayList8 = new ArrayList();
        for (Object obj2 : arrayList7) {
            if (((ak0) obj2).m394P() != null) {
                arrayList8.add(obj2);
            }
        }
        k81 k81Var = null;
        for (ak0 ak0Var : arrayList8) {
            k81 k81VarM394P = ak0Var.m394P();
            if (k81Var != null && k81VarM394P != k81Var) {
                StringBuilder sb = new StringBuilder("Mixing framework transitions and AndroidX transitions is not allowed. Fragment ");
                sb.append(((t44) ak0Var.f19021a).f15853c);
                Object obj3 = ak0Var.f408b;
                sb.append(" returned Transition ");
                sb.append(obj3);
                sb.append(" which uses a different Transition type than other Fragments.");
                throw new IllegalArgumentException(sb.toString().toString());
            }
            k81Var = k81VarM394P;
        }
        if (k81Var != null) {
            ArrayList arrayList9 = new ArrayList();
            ArrayList arrayList10 = arrayList8;
            ArrayList arrayList11 = new ArrayList();
            C1478ge c1478ge = new C1478ge(0);
            ArrayList<String> arrayList12 = new ArrayList<>();
            ArrayList<String> arrayList13 = new ArrayList<>();
            ArrayList<String> arrayList14 = arrayList12;
            C1478ge c1478ge2 = new C1478ge(0);
            ArrayList<String> arrayList15 = arrayList13;
            C1478ge c1478ge3 = new C1478ge(0);
            Iterator it5 = arrayList10.iterator();
            loop10: while (true) {
                Object obj4 = null;
                while (true) {
                    if (!it5.hasNext()) {
                        arrayList2 = arrayList5;
                        k81 k81Var2 = k81Var;
                        ArrayList arrayList16 = arrayList9;
                        ArrayList arrayList17 = arrayList11;
                        ArrayList arrayList18 = arrayList10;
                        i2 = i;
                        if (obj4 == null) {
                            if (!arrayList18.isEmpty()) {
                                Iterator it6 = arrayList18.iterator();
                                while (true) {
                                    if (it6.hasNext()) {
                                        if (((ak0) it6.next()).f408b == null) {
                                        }
                                    }
                                }
                            }
                        }
                        zj0 zj0Var = new zj0(arrayList18, t44Var4, t44Var6, k81Var2, obj4, arrayList16, arrayList17, c1478ge, arrayList14, arrayList15, c1478ge2, c1478ge3, z);
                        Iterator it7 = arrayList18.iterator();
                        while (it7.hasNext()) {
                            ((t44) ((ak0) it7.next()).f19021a).f15860j.add(zj0Var);
                        }
                        break loop10;
                    }
                    int i3 = i;
                    Object obj5 = ((ak0) it5.next()).f410d;
                    if (obj5 != null && t44Var4 != null) {
                        t61 t61Var4 = t44Var4.f15853c;
                        if (t44Var6 != null) {
                            t61 t61Var5 = t44Var6.f15853c;
                            Object objMo4854s = k81Var.mo4854s(k81Var.mo4843f(obj5));
                            arrayList5 = arrayList5;
                            ArrayList<String> sharedElementSourceNames = t61Var5.getSharedElementSourceNames();
                            sharedElementSourceNames.getClass();
                            k81Var = k81Var;
                            ArrayList<String> sharedElementSourceNames2 = t61Var4.getSharedElementSourceNames();
                            sharedElementSourceNames2.getClass();
                            arrayList9 = arrayList9;
                            ArrayList<String> sharedElementTargetNames = t61Var4.getSharedElementTargetNames();
                            sharedElementTargetNames.getClass();
                            arrayList11 = arrayList11;
                            int size = sharedElementTargetNames.size();
                            arrayList10 = arrayList10;
                            int i4 = 0;
                            while (i4 < size) {
                                int i5 = size;
                                int iIndexOf = sharedElementSourceNames.indexOf(sharedElementTargetNames.get(i4));
                                if (iIndexOf != -1) {
                                    sharedElementSourceNames.set(iIndexOf, sharedElementSourceNames2.get(i4));
                                }
                                i4++;
                                size = i5;
                            }
                            ArrayList<String> sharedElementTargetNames2 = t61Var5.getSharedElementTargetNames();
                            sharedElementTargetNames2.getClass();
                            if (z) {
                                t61Var4.getEnterTransitionCallback();
                                t61Var5.getExitTransitionCallback();
                                c93Var = new c93(null, null);
                            } else {
                                t61Var4.getExitTransitionCallback();
                                t61Var5.getEnterTransitionCallback();
                                c93Var = new c93(null, null);
                            }
                            if (c93Var.f2126a != null) {
                                xh2.m11303i();
                                return;
                            }
                            if (c93Var.f2127b != null) {
                                xh2.m11303i();
                                return;
                            }
                            int size2 = sharedElementSourceNames.size();
                            for (int i6 = 0; i6 < size2; i6++) {
                                String str = sharedElementSourceNames.get(i6);
                                str.getClass();
                                String str2 = str;
                                String str3 = sharedElementTargetNames2.get(i6);
                                str3.getClass();
                                c1478ge.put(str2, str3);
                            }
                            if (q71.m9101J(i3)) {
                                Log.v("FragmentManager", ">>> entering view names <<<");
                                Iterator<String> it8 = sharedElementTargetNames2.iterator();
                                while (it8.hasNext()) {
                                    Log.v("FragmentManager", "Name: " + it8.next());
                                }
                                Log.v("FragmentManager", ">>> exiting view names <<<");
                                Iterator<String> it9 = sharedElementSourceNames.iterator();
                                while (it9.hasNext()) {
                                    Log.v("FragmentManager", "Name: " + it9.next());
                                }
                            }
                            View view3 = t61Var4.mView;
                            view3.getClass();
                            m1986m(c1478ge2, view3);
                            c1478ge2.m4145l(sharedElementSourceNames);
                            c1478ge.m4145l(c1478ge2.keySet());
                            View view4 = t61Var5.mView;
                            view4.getClass();
                            m1986m(c1478ge3, view4);
                            c1478ge3.m4145l(sharedElementTargetNames2);
                            c1478ge3.m4145l(c1478ge.values());
                            i81 i81Var = d81.f3503a;
                            for (int i7 = c1478ge.f18035c - 1; -1 < i7; i7--) {
                                if (!c1478ge3.containsKey((String) c1478ge.m10835i(i7))) {
                                    c1478ge.m10833g(i7);
                                }
                            }
                            h10.m4359A0(c1478ge2.entrySet(), new bk0(c1478ge.keySet(), 0), false);
                            h10.m4359A0(c1478ge3.entrySet(), new bk0(c1478ge.values(), 0), false);
                            if (c1478ge.isEmpty()) {
                                Log.i("FragmentManager", "Ignoring shared elements transition " + objMo4854s + " between " + t44Var4 + " and " + t44Var6 + " as there are no matching elements in both the entering and exiting fragment. In order to run a SharedElementTransition, both fragments involved must have the element.");
                                arrayList9.clear();
                                arrayList11.clear();
                                arrayList15 = sharedElementSourceNames;
                                arrayList14 = sharedElementTargetNames2;
                                i = i3;
                                arrayList5 = arrayList5;
                                k81Var = k81Var;
                                arrayList9 = arrayList9;
                                arrayList11 = arrayList11;
                                arrayList10 = arrayList10;
                            } else {
                                arrayList15 = sharedElementSourceNames;
                                arrayList14 = sharedElementTargetNames2;
                                obj4 = objMo4854s;
                            }
                        }
                        i = i3;
                        arrayList5 = arrayList5;
                        k81Var = k81Var;
                        arrayList9 = arrayList9;
                        arrayList11 = arrayList11;
                        arrayList10 = arrayList10;
                    }
                    i = i3;
                    arrayList5 = arrayList5;
                    k81Var = k81Var;
                    arrayList9 = arrayList9;
                    arrayList11 = arrayList11;
                    arrayList10 = arrayList10;
                }
            }
            arrayList3 = new ArrayList();
            arrayList4 = new ArrayList();
            it = arrayList2.iterator();
            while (it.hasNext()) {
                h10.m4392v0(((t44) ((sj0) it.next()).f19021a).f15861k, arrayList4);
            }
            zIsEmpty = arrayList4.isEmpty();
            z2 = false;
            for (sj0 sj0Var : arrayList2) {
                Context context = this.f17459a.getContext();
                t44Var2 = (t44) sj0Var.f19021a;
                context.getClass();
                kx4VarM9850P = sj0Var.m9850P(context);
                if (kx4VarM9850P != null) {
                    if (((AnimatorSet) kx4VarM9850P.f9528b) == null) {
                        arrayList3.add(sj0Var);
                    } else {
                        t61Var2 = t44Var2.f15853c;
                        if (!t44Var2.f15861k.isEmpty()) {
                            if (t44Var2.f15851a == 3) {
                                t44Var2.f15859i = false;
                            }
                            t44Var2.f15860j.add(new uj0(sj0Var));
                            z2 = true;
                        } else if (q71.m9101J(i2)) {
                            Log.v("FragmentManager", "Ignoring Animator set on " + t61Var2 + " as this Fragment was involved in a Transition.");
                        }
                    }
                }
            }
            for (sj0 sj0Var2 : arrayList3) {
                t44Var = (t44) sj0Var2.f19021a;
                t61Var = t44Var.f15853c;
                if (zIsEmpty) {
                    if (z2) {
                        t44Var.f15860j.add(new rj0(sj0Var2));
                    } else if (q71.m9101J(i2)) {
                        Log.v(r2, "Ignoring Animation set on " + t61Var + " as Animations cannot run alongside Animators.");
                    }
                } else if (q71.m9101J(i2)) {
                    Log.v(r2, "Ignoring Animation set on " + t61Var + " as Animations cannot run alongside Transitions.");
                }
            }
        }
        arrayList2 = arrayList5;
        i2 = 2;
        arrayList3 = new ArrayList();
        arrayList4 = new ArrayList();
        it = arrayList2.iterator();
        while (it.hasNext()) {
            h10.m4392v0(((t44) ((sj0) it.next()).f19021a).f15861k, arrayList4);
        }
        zIsEmpty = arrayList4.isEmpty();
        z2 = false;
        while (r3.hasNext()) {
            Context context2 = this.f17459a.getContext();
            t44Var2 = (t44) sj0Var.f19021a;
            context2.getClass();
            kx4VarM9850P = sj0Var.m9850P(context2);
            if (kx4VarM9850P != null) {
                if (((AnimatorSet) kx4VarM9850P.f9528b) == null) {
                    arrayList3.add(sj0Var);
                } else {
                    t61Var2 = t44Var2.f15853c;
                    if (!t44Var2.f15861k.isEmpty()) {
                        if (t44Var2.f15851a == 3) {
                            t44Var2.f15859i = false;
                        }
                        t44Var2.f15860j.add(new uj0(sj0Var));
                        z2 = true;
                    } else if (q71.m9101J(i2)) {
                        Log.v("FragmentManager", "Ignoring Animator set on " + t61Var2 + " as this Fragment was involved in a Transition.");
                    }
                }
            }
        }
        while (r0.hasNext()) {
            t44Var = (t44) sj0Var2.f19021a;
            t61Var = t44Var.f15853c;
            if (zIsEmpty) {
                if (q71.m9101J(i2)) {
                    Log.v(r2, "Ignoring Animation set on " + t61Var + " as Animations cannot run alongside Transitions.");
                }
            } else if (z2) {
                t44Var.f15860j.add(new rj0(sj0Var2));
            } else if (q71.m9101J(i2)) {
                Log.v(r2, "Ignoring Animation set on " + t61Var + " as Animations cannot run alongside Animators.");
            }
        }
    }
}
