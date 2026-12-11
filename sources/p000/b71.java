package p000;

import android.animation.LayoutTransition;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import com.zen.music.zenmusic.C1261R;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class b71 extends FrameLayout {

    /* JADX INFO: renamed from: a */
    public final ArrayList f1367a;

    /* JADX INFO: renamed from: b */
    public final ArrayList f1368b;

    /* JADX INFO: renamed from: c */
    public View.OnApplyWindowInsetsListener f1369c;

    /* JADX INFO: renamed from: d */
    public boolean f1370d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b71(Context context, AttributeSet attributeSet, q71 q71Var) {
        View view;
        super(context, attributeSet);
        context.getClass();
        attributeSet.getClass();
        this.f1367a = new ArrayList();
        this.f1368b = new ArrayList();
        this.f1370d = true;
        String classAttribute = attributeSet.getClassAttribute();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, ck3.f2322b, 0, 0);
        classAttribute = classAttribute == null ? typedArrayObtainStyledAttributes.getString(0) : classAttribute;
        String string = typedArrayObtainStyledAttributes.getString(1);
        typedArrayObtainStyledAttributes.recycle();
        int id = getId();
        t61 t61VarM9106B = q71Var.m9106B(id);
        if (classAttribute != null && t61VarM9106B == null) {
            if (id == -1) {
                C0522cg.m1953m(n32.m7633i("FragmentContainerView must have an android:id to add Fragment ", classAttribute, string != null ? " with tag ".concat(string) : ""));
                throw null;
            }
            k71 k71VarM9110G = q71Var.m9110G();
            context.getClassLoader();
            t61 t61VarInstantiate = t61.instantiate(k71VarM9110G.f8990a.f13949v.f3494b, classAttribute, null);
            t61VarInstantiate.getClass();
            t61VarInstantiate.mFragmentId = id;
            t61VarInstantiate.mContainerId = id;
            t61VarInstantiate.mTag = string;
            t61VarInstantiate.mFragmentManager = q71Var;
            t61VarInstantiate.mHost = q71Var.f13949v;
            t61VarInstantiate.onInflate(context, attributeSet, (Bundle) null);
            C2799sm c2799sm = new C2799sm(q71Var);
            c2799sm.f15570o = true;
            t61VarInstantiate.mContainer = this;
            c2799sm.m9872e(getId(), t61VarInstantiate, string);
            if (c2799sm.f15562g) {
                C0522cg.m1953m("This transaction is already being added to the back stack");
                throw null;
            }
            q71 q71Var2 = c2799sm.f15571p;
            by3 by3Var = q71Var2.f13930c;
            if (q71Var2.f13949v != null && !q71Var2.f13921I) {
                q71Var2.m9153y(true);
                c2799sm.mo7677a(q71Var2.f13923K, q71Var2.f13924L);
                q71Var2.f13929b = true;
                try {
                    q71Var2.m9119S(q71Var2.f13923K, q71Var2.f13924L);
                    q71Var2.m9132d();
                    q71Var2.m9131c0();
                    if (q71Var2.f13922J) {
                        q71Var2.f13922J = false;
                        for (y71 y71Var : by3Var.m1693h()) {
                            t61 t61Var = y71Var.f19461c;
                            if (t61Var.mDeferStart) {
                                if (q71Var2.f13929b) {
                                    q71Var2.f13922J = true;
                                } else {
                                    t61Var.mDeferStart = false;
                                    y71Var.m11518k();
                                }
                            }
                        }
                    }
                    ((HashMap) by3Var.f1864b).values().removeAll(Collections.singleton(null));
                } catch (Throwable th) {
                    q71Var2.m9132d();
                    throw th;
                }
            }
        }
        for (y71 y71Var2 : q71Var.f13930c.m1693h()) {
            t61 t61Var2 = y71Var2.f19461c;
            if (t61Var2.mContainerId == getId() && (view = t61Var2.mView) != null && view.getParent() == null) {
                t61Var2.mContainer = this;
                y71Var2.m11509b();
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m1337a(View view) {
        if (this.f1368b.contains(view)) {
            this.f1367a.add(view);
        }
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        view.getClass();
        Object tag = view.getTag(C1261R.id.fragment_container_view_tag);
        if ((tag instanceof t61 ? (t61) tag : null) != null) {
            super.addView(view, i, layoutParams);
        } else {
            a73.m201l(view, " is not associated with a Fragment.", "Views added to a FragmentContainerView must be associated with a Fragment. View ");
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final WindowInsets dispatchApplyWindowInsets(WindowInsets windowInsets) {
        fw4 fw4VarM3969c;
        windowInsets.getClass();
        fw4 fw4VarM3969c2 = fw4.m3969c(windowInsets, null);
        View.OnApplyWindowInsetsListener onApplyWindowInsetsListener = this.f1369c;
        if (onApplyWindowInsetsListener != null) {
            WindowInsets windowInsetsOnApplyWindowInsets = onApplyWindowInsetsListener.onApplyWindowInsets(this, windowInsets);
            windowInsetsOnApplyWindowInsets.getClass();
            fw4VarM3969c = fw4.m3969c(windowInsetsOnApplyWindowInsets, null);
        } else {
            WeakHashMap weakHashMap = cs4.f3237a;
            WindowInsets windowInsetsM3970b = fw4VarM3969c2.m3970b();
            if (windowInsetsM3970b != null && !windowInsetsM3970b.equals(windowInsetsM3970b)) {
                fw4VarM3969c2 = fw4.m3969c(windowInsetsM3970b, this);
            }
            fw4VarM3969c = fw4VarM3969c2;
        }
        if (!fw4VarM3969c.f5432a.mo2815q()) {
            int childCount = getChildCount();
            for (int i = 0; i < childCount; i++) {
                cs4.m2769b(getChildAt(i), fw4VarM3969c);
            }
        }
        return windowInsets;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.getClass();
        if (this.f1370d) {
            Iterator it = this.f1367a.iterator();
            while (it.hasNext()) {
                super.drawChild(canvas, (View) it.next(), getDrawingTime());
            }
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        canvas.getClass();
        view.getClass();
        if (this.f1370d) {
            ArrayList arrayList = this.f1367a;
            if (!arrayList.isEmpty() && arrayList.contains(view)) {
                return false;
            }
        }
        return super.drawChild(canvas, view, j);
    }

    @Override // android.view.ViewGroup
    public final void endViewTransition(View view) {
        view.getClass();
        this.f1368b.remove(view);
        if (this.f1367a.remove(view)) {
            this.f1370d = true;
        }
        super.endViewTransition(view);
    }

    public final <F extends t61> F getFragment() {
        t61 t61Var;
        y61 y61Var;
        q71 supportFragmentManager;
        View view = this;
        while (true) {
            if (view == null) {
                t61Var = null;
                break;
            }
            Object tag = view.getTag(C1261R.id.fragment_container_view_tag);
            t61Var = tag instanceof t61 ? (t61) tag : null;
            if (t61Var != null) {
                break;
            }
            Object parent = view.getParent();
            view = parent instanceof View ? (View) parent : null;
        }
        if (t61Var == null) {
            Context context = getContext();
            while (true) {
                if (!(context instanceof ContextWrapper)) {
                    y61Var = null;
                    break;
                }
                if (context instanceof y61) {
                    y61Var = (y61) context;
                    break;
                }
                context = ((ContextWrapper) context).getBaseContext();
            }
            if (y61Var == null) {
                a73.m195f(this, " is not within a subclass of FragmentActivity.", "View ");
                return null;
            }
            supportFragmentManager = y61Var.getSupportFragmentManager();
        } else {
            if (!t61Var.isAdded()) {
                gu0.m4319j("The Fragment ", t61Var, " that owns View ", this, " has already been destroyed. Nested fragments should always use the child FragmentManager.");
                return null;
            }
            supportFragmentManager = t61Var.getChildFragmentManager();
        }
        return (F) supportFragmentManager.m9106B(getId());
    }

    @Override // android.view.View
    public final WindowInsets onApplyWindowInsets(WindowInsets windowInsets) {
        windowInsets.getClass();
        return windowInsets;
    }

    @Override // android.view.ViewGroup
    public final void removeAllViewsInLayout() {
        int childCount = getChildCount();
        while (true) {
            childCount--;
            if (-1 >= childCount) {
                super.removeAllViewsInLayout();
                return;
            } else {
                View childAt = getChildAt(childCount);
                childAt.getClass();
                m1337a(childAt);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void removeView(View view) {
        view.getClass();
        m1337a(view);
        super.removeView(view);
    }

    @Override // android.view.ViewGroup
    public final void removeViewAt(int i) {
        View childAt = getChildAt(i);
        childAt.getClass();
        m1337a(childAt);
        super.removeViewAt(i);
    }

    @Override // android.view.ViewGroup
    public final void removeViewInLayout(View view) {
        view.getClass();
        m1337a(view);
        super.removeViewInLayout(view);
    }

    @Override // android.view.ViewGroup
    public final void removeViews(int i, int i2) {
        int i3 = i + i2;
        for (int i4 = i; i4 < i3; i4++) {
            View childAt = getChildAt(i4);
            childAt.getClass();
            m1337a(childAt);
        }
        super.removeViews(i, i2);
    }

    @Override // android.view.ViewGroup
    public final void removeViewsInLayout(int i, int i2) {
        int i3 = i + i2;
        for (int i4 = i; i4 < i3; i4++) {
            View childAt = getChildAt(i4);
            childAt.getClass();
            m1337a(childAt);
        }
        super.removeViewsInLayout(i, i2);
    }

    public final void setDrawDisappearingViewsLast(boolean z) {
        this.f1370d = z;
    }

    @Override // android.view.ViewGroup
    public void setLayoutTransition(LayoutTransition layoutTransition) {
        throw new UnsupportedOperationException("FragmentContainerView does not support Layout Transitions or animateLayoutChanges=\"true\".");
    }

    @Override // android.view.View
    public void setOnApplyWindowInsetsListener(View.OnApplyWindowInsetsListener onApplyWindowInsetsListener) {
        onApplyWindowInsetsListener.getClass();
        this.f1369c = onApplyWindowInsetsListener;
    }

    @Override // android.view.ViewGroup
    public final void startViewTransition(View view) {
        view.getClass();
        if (view.getParent() == this) {
            this.f1368b.add(view);
        }
        super.startViewTransition(view);
    }
}
