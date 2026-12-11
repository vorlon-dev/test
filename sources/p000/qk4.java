package p000;

import android.animation.Animator;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.WindowId;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class qk4 implements ViewTreeObserver.OnPreDrawListener, View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: a */
    public nk4 f14228a;

    /* JADX INFO: renamed from: b */
    public ViewGroup f14229b;

    /* JADX WARN: Code duplicated, block: B:100:0x0209  */
    /* JADX WARN: Code duplicated, block: B:102:0x0217  */
    /* JADX WARN: Code duplicated, block: B:103:0x0223  */
    /* JADX WARN: Code duplicated, block: B:107:0x0237  */
    /* JADX WARN: Code duplicated, block: B:134:0x01e1 A[EDGE_INSN: B:134:0x01e1->B:90:0x01e1 BREAK  A[LOOP:1: B:19:0x0085->B:89:0x01da], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:14:0x004c  */
    /* JADX WARN: Code duplicated, block: B:164:0x0201 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:17:0x0056 A[LOOP:0: B:15:0x0050->B:17:0x0056, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:21:0x008a  */
    /* JADX WARN: Code duplicated, block: B:23:0x008e  */
    /* JADX WARN: Code duplicated, block: B:25:0x0091  */
    /* JADX WARN: Code duplicated, block: B:27:0x0094  */
    /* JADX WARN: Code duplicated, block: B:30:0x009b  */
    /* JADX WARN: Code duplicated, block: B:32:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:44:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:45:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:47:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:49:0x010c  */
    /* JADX WARN: Code duplicated, block: B:62:0x014f  */
    /* JADX WARN: Code duplicated, block: B:64:0x015e  */
    /* JADX WARN: Code duplicated, block: B:77:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:79:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:93:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:95:0x01f6  */
    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        ArrayList arrayList;
        int i;
        lb4 lb4Var;
        lb4 lb4Var2;
        C1478ge c1478ge;
        C1478ge c1478ge2;
        int i2;
        int[] iArr;
        boolean z;
        int i3;
        int i4;
        C1478ge c1478geM7764p;
        int i5;
        Animator animator;
        lk4 lk4Var;
        View view;
        uk4 uk4Var;
        uk4 uk4Var2;
        int i6;
        boolean z2;
        int i7;
        View view2;
        uk4 uk4Var3;
        C1478ge c1478ge3;
        int i8;
        int i9;
        View view3;
        View view4;
        SparseArray sparseArray;
        int size;
        int i10;
        View view5;
        View view6;
        we2 we2Var;
        int iM11004f;
        int i11;
        View view7;
        boolean z3;
        Iterator it;
        nk4 nk4Var = this.f14228a;
        ViewGroup viewGroup = this.f14229b;
        viewGroup.getViewTreeObserver().removeOnPreDrawListener(this);
        viewGroup.removeOnAttachStateChangeListener(this);
        boolean z4 = true;
        if (!rk4.f14852c.remove(viewGroup)) {
            return true;
        }
        C1478ge c1478geM9563a = rk4.m9563a();
        ArrayList arrayList2 = (ArrayList) c1478geM9563a.get(viewGroup);
        if (arrayList2 != null) {
            arrayList = arrayList2.size() > 0 ? new ArrayList(arrayList2) : null;
            arrayList2.add(nk4Var);
            nk4Var.m7773a(new pk4(this, c1478geM9563a));
            i = 0;
            nk4Var.m7777i(viewGroup, false);
            if (arrayList != null) {
                it = arrayList.iterator();
                while (it.hasNext()) {
                    ((nk4) it.next()).mo7788y(viewGroup);
                }
            }
            nk4Var.f11231x = new ArrayList();
            nk4Var.f11232y = new ArrayList();
            lb4Var = nk4Var.f11227e;
            lb4Var2 = nk4Var.f11228f;
            c1478ge = new C1478ge((C1478ge) lb4Var.f9770b);
            c1478ge2 = new C1478ge((C1478ge) lb4Var2.f9770b);
            i2 = 0;
            while (true) {
                iArr = nk4Var.f11230w;
                if (i2 < iArr.length) {
                    break;
                }
                i6 = iArr[i2];
                if (i6 != z4) {
                    z2 = z4;
                    for (i7 = c1478ge.f18035c - 1; i7 >= 0; i7--) {
                        view2 = (View) c1478ge.m10832f(i7);
                        if (view2 == null && nk4Var.m7784t(view2) && (uk4Var3 = (uk4) c1478ge2.remove(view2)) != null && nk4Var.m7784t(uk4Var3.f17061b)) {
                            nk4Var.f11231x.add((uk4) c1478ge.m10833g(i7));
                            nk4Var.f11232y.add(uk4Var3);
                        }
                    }
                } else if (i6 != 2) {
                    z2 = z4;
                    c1478ge3 = (C1478ge) lb4Var.f9773e;
                    C1478ge c1478ge4 = (C1478ge) lb4Var2.f9773e;
                    i8 = c1478ge3.f18035c;
                    for (i9 = 0; i9 < i8; i9++) {
                        view3 = (View) c1478ge3.m10835i(i9);
                        if (view3 == null && nk4Var.m7784t(view3) && (view4 = (View) c1478ge4.get(c1478ge3.m10832f(i9))) != null && nk4Var.m7784t(view4)) {
                            uk4 uk4Var4 = (uk4) c1478ge.get(view3);
                            uk4 uk4Var5 = (uk4) c1478ge2.get(view4);
                            if (uk4Var4 != null && uk4Var5 != null) {
                                nk4Var.f11231x.add(uk4Var4);
                                nk4Var.f11232y.add(uk4Var5);
                                c1478ge.remove(view3);
                                c1478ge2.remove(view4);
                            }
                        }
                    }
                } else if (i6 != 3) {
                    if (i6 == 4) {
                        we2Var = (we2) lb4Var.f9772d;
                        we2 we2Var2 = (we2) lb4Var2.f9772d;
                        iM11004f = we2Var.m11004f();
                        i11 = i;
                        while (i11 < iM11004f) {
                            view7 = (View) we2Var.m11005g(i11);
                            if (view7 == null && nk4Var.m7784t(view7)) {
                                boolean z5 = z4;
                                View view8 = (View) we2Var2.m11001c(we2Var.m11002d(i11));
                                if (view8 == null || !nk4Var.m7784t(view8)) {
                                    z3 = z5;
                                } else {
                                    uk4 uk4Var6 = (uk4) c1478ge.get(view7);
                                    uk4 uk4Var7 = (uk4) c1478ge2.get(view8);
                                    if (uk4Var6 == null || uk4Var7 == null) {
                                        z3 = z5;
                                    } else {
                                        z3 = z5;
                                        nk4Var.f11231x.add(uk4Var6);
                                        nk4Var.f11232y.add(uk4Var7);
                                        c1478ge.remove(view7);
                                        c1478ge2.remove(view8);
                                    }
                                }
                            } else {
                                z3 = z4;
                            }
                            i11++;
                            z4 = z3;
                        }
                    }
                    z2 = z4;
                } else {
                    z2 = z4;
                    sparseArray = (SparseArray) lb4Var.f9771c;
                    SparseArray sparseArray2 = (SparseArray) lb4Var2.f9771c;
                    size = sparseArray.size();
                    for (i10 = 0; i10 < size; i10++) {
                        view5 = (View) sparseArray.valueAt(i10);
                        if (view5 == null && nk4Var.m7784t(view5) && (view6 = (View) sparseArray2.get(sparseArray.keyAt(i10))) != null && nk4Var.m7784t(view6)) {
                            uk4 uk4Var8 = (uk4) c1478ge.get(view5);
                            uk4 uk4Var9 = (uk4) c1478ge2.get(view6);
                            if (uk4Var8 != null && uk4Var9 != null) {
                                nk4Var.f11231x.add(uk4Var8);
                                nk4Var.f11232y.add(uk4Var9);
                                c1478ge.remove(view5);
                                c1478ge2.remove(view6);
                            }
                        }
                    }
                }
                i2++;
                z4 = z2;
                i = 0;
            }
            z = z4;
            for (i3 = 0; i3 < c1478ge.f18035c; i3++) {
                uk4Var2 = (uk4) c1478ge.m10835i(i3);
                if (nk4Var.m7784t(uk4Var2.f17061b)) {
                    nk4Var.f11231x.add(uk4Var2);
                    nk4Var.f11232y.add(null);
                }
            }
            for (i4 = 0; i4 < c1478ge2.f18035c; i4++) {
                uk4Var = (uk4) c1478ge2.m10835i(i4);
                if (nk4Var.m7784t(uk4Var.f17061b)) {
                    nk4Var.f11232y.add(uk4Var);
                    nk4Var.f11231x.add(null);
                }
            }
            c1478geM7764p = nk4.m7764p();
            int i12 = c1478geM7764p.f18035c;
            ft4 ft4Var = bt4.f1727a;
            WindowId windowId = viewGroup.getWindowId();
            i5 = i12 - 1;
            while (i5 >= 0) {
                animator = (Animator) c1478geM7764p.m10832f(i5);
                if (animator == null && (lk4Var = (lk4) c1478geM7764p.get(animator)) != null && (view = lk4Var.f10026a) != null && lk4Var.f10029d.f6817a.equals(windowId)) {
                    uk4 uk4Var10 = lk4Var.f10028c;
                    boolean z6 = z;
                    uk4 uk4VarM7783r = nk4Var.m7783r(view, z6);
                    uk4 uk4VarM7782o = nk4Var.m7782o(view, z6);
                    if (uk4VarM7783r == null && uk4VarM7782o == null) {
                        uk4VarM7782o = (uk4) ((C1478ge) nk4Var.f11228f.f9770b).get(view);
                    }
                    if ((uk4VarM7783r != null || uk4VarM7782o != null) && lk4Var.f10030e.mo5789s(uk4Var10, uk4VarM7782o)) {
                        if (animator.isRunning() || animator.isStarted()) {
                            animator.cancel();
                        } else {
                            c1478geM7764p.remove(animator);
                        }
                    }
                }
                i5--;
                z = true;
            }
            nk4Var.mo7780m(viewGroup, nk4Var.f11227e, nk4Var.f11228f, nk4Var.f11231x, nk4Var.f11232y);
            nk4Var.mo7789z();
            return true;
        }
        arrayList2 = new ArrayList();
        c1478geM9563a.put(viewGroup, arrayList2);
        arrayList2.add(nk4Var);
        nk4Var.m7773a(new pk4(this, c1478geM9563a));
        i = 0;
        nk4Var.m7777i(viewGroup, false);
        if (arrayList != null) {
            it = arrayList.iterator();
            while (it.hasNext()) {
                ((nk4) it.next()).mo7788y(viewGroup);
            }
        }
        nk4Var.f11231x = new ArrayList();
        nk4Var.f11232y = new ArrayList();
        lb4Var = nk4Var.f11227e;
        lb4Var2 = nk4Var.f11228f;
        c1478ge = new C1478ge((C1478ge) lb4Var.f9770b);
        c1478ge2 = new C1478ge((C1478ge) lb4Var2.f9770b);
        i2 = 0;
        while (true) {
            iArr = nk4Var.f11230w;
            if (i2 < iArr.length) {
                break;
                break;
            }
            i6 = iArr[i2];
            if (i6 != z4) {
                z2 = z4;
                while (i7 >= 0) {
                    view2 = (View) c1478ge.m10832f(i7);
                    if (view2 == null) {
                    }
                }
            } else if (i6 != 2) {
                z2 = z4;
                c1478ge3 = (C1478ge) lb4Var.f9773e;
                C1478ge c1478ge5 = (C1478ge) lb4Var2.f9773e;
                i8 = c1478ge3.f18035c;
                while (i9 < i8) {
                    view3 = (View) c1478ge3.m10835i(i9);
                    if (view3 == null) {
                    }
                }
            } else if (i6 != 3) {
                if (i6 == 4) {
                    we2Var = (we2) lb4Var.f9772d;
                    we2 we2Var3 = (we2) lb4Var2.f9772d;
                    iM11004f = we2Var.m11004f();
                    i11 = i;
                    while (i11 < iM11004f) {
                        view7 = (View) we2Var.m11005g(i11);
                        if (view7 == null) {
                            z3 = z4;
                        } else {
                            z3 = z4;
                        }
                        i11++;
                        z4 = z3;
                    }
                }
                z2 = z4;
            } else {
                z2 = z4;
                sparseArray = (SparseArray) lb4Var.f9771c;
                SparseArray sparseArray3 = (SparseArray) lb4Var2.f9771c;
                size = sparseArray.size();
                while (i10 < size) {
                    view5 = (View) sparseArray.valueAt(i10);
                    if (view5 == null) {
                    }
                }
            }
            i2++;
            z4 = z2;
            i = 0;
        }
        z = z4;
        while (i3 < c1478ge.f18035c) {
            uk4Var2 = (uk4) c1478ge.m10835i(i3);
            if (nk4Var.m7784t(uk4Var2.f17061b)) {
                nk4Var.f11231x.add(uk4Var2);
                nk4Var.f11232y.add(null);
            }
        }
        while (i4 < c1478ge2.f18035c) {
            uk4Var = (uk4) c1478ge2.m10835i(i4);
            if (nk4Var.m7784t(uk4Var.f17061b)) {
                nk4Var.f11232y.add(uk4Var);
                nk4Var.f11231x.add(null);
            }
        }
        c1478geM7764p = nk4.m7764p();
        int i13 = c1478geM7764p.f18035c;
        ft4 ft4Var2 = bt4.f1727a;
        WindowId windowId2 = viewGroup.getWindowId();
        i5 = i13 - 1;
        while (i5 >= 0) {
            animator = (Animator) c1478geM7764p.m10832f(i5);
            if (animator == null) {
            }
            i5--;
            z = true;
        }
        nk4Var.mo7780m(viewGroup, nk4Var.f11227e, nk4Var.f11228f, nk4Var.f11231x, nk4Var.f11232y);
        nk4Var.mo7789z();
        return true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        ViewGroup viewGroup = this.f14229b;
        viewGroup.getViewTreeObserver().removeOnPreDrawListener(this);
        viewGroup.removeOnAttachStateChangeListener(this);
        rk4.f14852c.remove(viewGroup);
        ArrayList arrayList = (ArrayList) rk4.m9563a().get(viewGroup);
        if (arrayList != null && arrayList.size() > 0) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((nk4) it.next()).mo7788y(viewGroup);
            }
        }
        this.f14228a.m7778j(true);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
    }
}
