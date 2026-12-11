package p000;

import android.graphics.Rect;
import android.graphics.RectF;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.List;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class k81 {
    /* JADX INFO: renamed from: d */
    public static void m6695d(List list, View view) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            if (list.get(i) == view) {
                return;
            }
        }
        WeakHashMap weakHashMap = cs4.f3237a;
        if (view.getTransitionName() != null) {
            list.add(view);
        }
        for (int i2 = size; i2 < list.size(); i2++) {
            View view2 = (View) list.get(i2);
            if (view2 instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view2;
                int childCount = viewGroup.getChildCount();
                for (int i3 = 0; i3 < childCount; i3++) {
                    View childAt = viewGroup.getChildAt(i3);
                    int i4 = 0;
                    while (true) {
                        if (i4 >= size) {
                            if (childAt.getTransitionName() == null) {
                                break;
                            }
                            list.add(childAt);
                            break;
                        } else if (list.get(i4) == childAt) {
                            break;
                        } else {
                            i4++;
                        }
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public static void m6696g(View view, Rect rect) {
        if (view.isAttachedToWindow()) {
            RectF rectF = new RectF();
            rectF.set(0.0f, 0.0f, view.getWidth(), view.getHeight());
            view.getMatrix().mapRect(rectF);
            rectF.offset(view.getLeft(), view.getTop());
            Object parent = view.getParent();
            while (parent instanceof View) {
                View view2 = (View) parent;
                rectF.offset(-view2.getScrollX(), -view2.getScrollY());
                view2.getMatrix().mapRect(rectF);
                rectF.offset(view2.getLeft(), view2.getTop());
                parent = view2.getParent();
            }
            int[] iArr = new int[2];
            view.getRootView().getLocationOnScreen(iArr);
            rectF.offset(iArr[0], iArr[1]);
            rect.set(Math.round(rectF.left), Math.round(rectF.top), Math.round(rectF.right), Math.round(rectF.bottom));
        }
    }

    /* JADX INFO: renamed from: h */
    public static boolean m6697h(List list) {
        return list == null || list.isEmpty();
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo4839a(View view, Object obj);

    /* JADX INFO: renamed from: b */
    public abstract void mo4840b(Object obj, ArrayList arrayList);

    /* JADX INFO: renamed from: c */
    public abstract void mo4841c(ViewGroup viewGroup, Object obj);

    /* JADX INFO: renamed from: e */
    public abstract boolean mo4842e(Object obj);

    /* JADX INFO: renamed from: f */
    public abstract Object mo4843f(Object obj);

    /* JADX INFO: renamed from: i */
    public void mo4844i() {
        if (q71.m9101J(4)) {
            Log.i("FragmentManager", "Older versions of AndroidX Transition do not support seeking. Add dependency on AndroidX Transition 1.5.0 or higher to enable seeking.");
        }
    }

    /* JADX INFO: renamed from: j */
    public abstract Object mo4845j(Object obj, Object obj2, Object obj3);

    /* JADX INFO: renamed from: k */
    public abstract Object mo4846k(Object obj, Object obj2);

    /* JADX INFO: renamed from: l */
    public abstract void mo4847l(Object obj, View view, ArrayList arrayList);

    /* JADX INFO: renamed from: m */
    public abstract void mo4848m(Object obj, Object obj2, ArrayList arrayList, Object obj3, ArrayList arrayList2);

    /* JADX INFO: renamed from: n */
    public abstract void mo4849n(View view, Object obj);

    /* JADX INFO: renamed from: o */
    public abstract void mo4850o(Object obj, Rect rect);

    /* JADX INFO: renamed from: p */
    public abstract void mo4851p(Object obj, C2933vv c2933vv, RunnableC2780s6 runnableC2780s6);

    /* JADX INFO: renamed from: q */
    public abstract void mo4852q(Object obj, View view, ArrayList arrayList);

    /* JADX INFO: renamed from: r */
    public abstract void mo4853r(Object obj, ArrayList arrayList, ArrayList arrayList2);

    /* JADX INFO: renamed from: s */
    public abstract Object mo4854s(Object obj);
}
