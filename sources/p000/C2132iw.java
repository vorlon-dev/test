package p000;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.TypeConverter;
import android.graphics.PointF;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import java.util.HashMap;
import java.util.WeakHashMap;

/* JADX INFO: renamed from: iw */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C2132iw extends nk4 {

    /* JADX INFO: renamed from: K */
    public static final String[] f7559K = {"android:changeBounds:bounds", "android:changeBounds:clip", "android:changeBounds:parent", "android:changeBounds:windowX", "android:changeBounds:windowY"};

    /* JADX INFO: renamed from: L */
    public static final C1404ew f7560L;

    /* JADX INFO: renamed from: M */
    public static final C1404ew f7561M;

    /* JADX INFO: renamed from: N */
    public static final C1404ew f7562N;

    /* JADX INFO: renamed from: O */
    public static final C1404ew f7563O;

    /* JADX INFO: renamed from: P */
    public static final C1404ew f7564P;

    static {
        new C1333dw(PointF.class, "boundsOrigin").f3930a = new Rect();
        f7560L = new C1404ew(0, PointF.class, "topLeft");
        f7561M = new C1404ew(1, PointF.class, "bottomRight");
        f7562N = new C1404ew(2, PointF.class, "bottomRight");
        f7563O = new C1404ew(3, PointF.class, "topLeft");
        f7564P = new C1404ew(4, PointF.class, "position");
    }

    /* JADX INFO: renamed from: H */
    public static void m5781H(uk4 uk4Var) {
        View view = uk4Var.f17061b;
        HashMap map = uk4Var.f17060a;
        WeakHashMap weakHashMap = cs4.f3237a;
        if (!view.isLaidOut() && view.getWidth() == 0 && view.getHeight() == 0) {
            return;
        }
        map.put("android:changeBounds:bounds", new Rect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom()));
        map.put("android:changeBounds:parent", view.getParent());
    }

    @Override // p000.nk4
    /* JADX INFO: renamed from: e */
    public final void mo5782e(uk4 uk4Var) {
        m5781H(uk4Var);
    }

    @Override // p000.nk4
    /* JADX INFO: renamed from: h */
    public final void mo5783h(uk4 uk4Var) {
        m5781H(uk4Var);
    }

    @Override // p000.nk4
    /* JADX INFO: renamed from: l */
    public final Animator mo5784l(ViewGroup viewGroup, uk4 uk4Var, uk4 uk4Var2) {
        int i;
        C2132iw c2132iw;
        Animator animatorOfObject;
        if (uk4Var == null) {
            return null;
        }
        HashMap map = uk4Var.f17060a;
        if (uk4Var2 == null) {
            return null;
        }
        HashMap map2 = uk4Var2.f17060a;
        ViewGroup viewGroup2 = (ViewGroup) map.get("android:changeBounds:parent");
        ViewGroup viewGroup3 = (ViewGroup) map2.get("android:changeBounds:parent");
        if (viewGroup2 == null || viewGroup3 == null) {
            return null;
        }
        View view = uk4Var2.f17061b;
        Rect rect = (Rect) map.get("android:changeBounds:bounds");
        Rect rect2 = (Rect) map2.get("android:changeBounds:bounds");
        int i2 = rect.left;
        int i3 = rect2.left;
        int i4 = rect.top;
        int i5 = rect2.top;
        int i6 = rect.right;
        int i7 = rect2.right;
        int i8 = rect.bottom;
        int i9 = rect2.bottom;
        int i10 = i6 - i2;
        int i11 = i8 - i4;
        int i12 = i7 - i3;
        int i13 = i9 - i5;
        Rect rect3 = (Rect) map.get("android:changeBounds:clip");
        Rect rect4 = (Rect) map2.get("android:changeBounds:clip");
        if ((i10 == 0 || i11 == 0) && (i12 == 0 || i13 == 0)) {
            i = 0;
        } else {
            i = (i2 == i3 && i4 == i5) ? 0 : 1;
            if (i6 != i7 || i8 != i9) {
                i++;
            }
        }
        if ((rect3 != null && !rect3.equals(rect4)) || (rect3 == null && rect4 != null)) {
            i++;
        }
        int i14 = i;
        if (i14 <= 0) {
            return null;
        }
        bt4.m1639a(view, i2, i4, i6, i8);
        if (i14 != 2) {
            c2132iw = this;
            if (i2 == i3 && i4 == i5) {
                c2132iw.f11222G.getClass();
                animatorOfObject = ObjectAnimator.ofObject(view, f7562N, (TypeConverter) null, jk4.m6538a(i6, i8, i7, i9));
            } else {
                c2132iw.f11222G.getClass();
                animatorOfObject = ObjectAnimator.ofObject(view, f7563O, (TypeConverter) null, jk4.m6538a(i2, i4, i3, i5));
            }
        } else if (i10 == i12 && i11 == i13) {
            c2132iw = this;
            c2132iw.f11222G.getClass();
            animatorOfObject = ObjectAnimator.ofObject(view, f7564P, (TypeConverter) null, jk4.m6538a(i2, i4, i3, i5));
        } else {
            c2132iw = this;
            C1547hw c1547hw = new C1547hw();
            c1547hw.f6822e = view;
            c2132iw.f11222G.getClass();
            ObjectAnimator objectAnimatorOfObject = ObjectAnimator.ofObject(c1547hw, f7560L, (TypeConverter) null, jk4.m6538a(i2, i4, i3, i5));
            c2132iw.f11222G.getClass();
            ObjectAnimator objectAnimatorOfObject2 = ObjectAnimator.ofObject(c1547hw, f7561M, (TypeConverter) null, jk4.m6538a(i6, i8, i7, i9));
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(objectAnimatorOfObject, objectAnimatorOfObject2);
            animatorSet.addListener(new C1456fw(c1547hw));
            animatorOfObject = animatorSet;
        }
        if (view.getParent() instanceof ViewGroup) {
            ViewGroup viewGroup4 = (ViewGroup) view.getParent();
            AbstractC3041yc.m11581j(viewGroup4, true);
            c2132iw.m7773a(new C1498gw(viewGroup4));
        }
        return animatorOfObject;
    }

    @Override // p000.nk4
    /* JADX INFO: renamed from: q */
    public final String[] mo5785q() {
        return f7559K;
    }
}
