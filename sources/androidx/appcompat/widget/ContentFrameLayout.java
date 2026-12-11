package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.View;
import android.widget.FrameLayout;
import p000.C2509m5;
import p000.C2643p5;
import p000.LayoutInflaterFactory2C3039ya;
import p000.gr3;
import p000.ij4;
import p000.kj2;
import p000.t70;
import p000.ws4;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public class ContentFrameLayout extends FrameLayout {

    /* JADX INFO: renamed from: a */
    public TypedValue f560a;

    /* JADX INFO: renamed from: b */
    public TypedValue f561b;

    /* JADX INFO: renamed from: c */
    public TypedValue f562c;

    /* JADX INFO: renamed from: d */
    public TypedValue f563d;

    /* JADX INFO: renamed from: e */
    public TypedValue f564e;

    /* JADX INFO: renamed from: f */
    public TypedValue f565f;

    /* JADX INFO: renamed from: v */
    public final Rect f566v;

    /* JADX INFO: renamed from: w */
    public t70 f567w;

    public ContentFrameLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f566v = new Rect();
    }

    public TypedValue getFixedHeightMajor() {
        if (this.f564e == null) {
            this.f564e = new TypedValue();
        }
        return this.f564e;
    }

    public TypedValue getFixedHeightMinor() {
        if (this.f565f == null) {
            this.f565f = new TypedValue();
        }
        return this.f565f;
    }

    public TypedValue getFixedWidthMajor() {
        if (this.f562c == null) {
            this.f562c = new TypedValue();
        }
        return this.f562c;
    }

    public TypedValue getFixedWidthMinor() {
        if (this.f563d == null) {
            this.f563d = new TypedValue();
        }
        return this.f563d;
    }

    public TypedValue getMinWidthMajor() {
        if (this.f560a == null) {
            this.f560a = new TypedValue();
        }
        return this.f560a;
    }

    public TypedValue getMinWidthMinor() {
        if (this.f561b == null) {
            this.f561b = new TypedValue();
        }
        return this.f561b;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        t70 t70Var = this.f567w;
        if (t70Var != null) {
            t70Var.getClass();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        C2643p5 c2643p5;
        super.onDetachedFromWindow();
        t70 t70Var = this.f567w;
        if (t70Var != null) {
            LayoutInflaterFactory2C3039ya layoutInflaterFactory2C3039ya = (LayoutInflaterFactory2C3039ya) ((gr3) t70Var).f6099b;
            ActionBarOverlayLayout actionBarOverlayLayout = layoutInflaterFactory2C3039ya.f19503G;
            if (actionBarOverlayLayout != null) {
                actionBarOverlayLayout.m453e();
                ActionMenuView actionMenuView = ((ij4) actionBarOverlayLayout.f538e).f7248a.f594a;
                if (actionMenuView != null && (c2643p5 = actionMenuView.f549I) != null) {
                    c2643p5.m8737j();
                    C2509m5 c2509m5 = c2643p5.f13148I;
                    if (c2509m5 != null && c2509m5.m11633b()) {
                        c2509m5.f19796i.dismiss();
                    }
                }
            }
            if (layoutInflaterFactory2C3039ya.f19508L != null) {
                layoutInflaterFactory2C3039ya.f19497A.getDecorView().removeCallbacks(layoutInflaterFactory2C3039ya.f19509M);
                if (layoutInflaterFactory2C3039ya.f19508L.isShowing()) {
                    try {
                        layoutInflaterFactory2C3039ya.f19508L.dismiss();
                    } catch (IllegalArgumentException unused) {
                    }
                }
                layoutInflaterFactory2C3039ya.f19508L = null;
            }
            ws4 ws4Var = layoutInflaterFactory2C3039ya.f19510N;
            if (ws4Var != null) {
                ws4Var.m11086b();
            }
            kj2 kj2Var = layoutInflaterFactory2C3039ya.m11549A(0).f18820h;
            if (kj2Var != null) {
                kj2Var.m6831c(true);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x004e  */
    /* JADX WARN: Code duplicated, block: B:22:0x0062  */
    /* JADX WARN: Code duplicated, block: B:37:0x008a  */
    /* JADX WARN: Code duplicated, block: B:38:0x009d  */
    /* JADX WARN: Code duplicated, block: B:55:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:57:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:58:0x00de  */
    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int iMakeMeasureSpec;
        boolean z;
        int iMakeMeasureSpec2;
        int i3;
        int i4;
        float fraction;
        int i5;
        int i6;
        float fraction2;
        int i7;
        int i8;
        float fraction3;
        DisplayMetrics displayMetrics = getContext().getResources().getDisplayMetrics();
        boolean z2 = true;
        boolean z3 = displayMetrics.widthPixels < displayMetrics.heightPixels;
        int mode = View.MeasureSpec.getMode(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        Rect rect = this.f566v;
        if (mode != Integer.MIN_VALUE) {
            iMakeMeasureSpec = i;
            z = false;
        } else {
            TypedValue typedValue = z3 ? this.f563d : this.f562c;
            if (typedValue == null || (i7 = typedValue.type) == 0) {
                iMakeMeasureSpec = i;
                z = false;
            } else {
                if (i7 == 5) {
                    fraction3 = typedValue.getDimension(displayMetrics);
                } else {
                    if (i7 == 6) {
                        int i9 = displayMetrics.widthPixels;
                        fraction3 = typedValue.getFraction(i9, i9);
                    } else {
                        i8 = 0;
                    }
                    if (i8 > 0) {
                        iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(Math.min(i8 - (rect.left + rect.right), View.MeasureSpec.getSize(i)), 1073741824);
                        z = true;
                    } else {
                        iMakeMeasureSpec = i;
                        z = false;
                    }
                }
                i8 = (int) fraction3;
                if (i8 > 0) {
                    iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(Math.min(i8 - (rect.left + rect.right), View.MeasureSpec.getSize(i)), 1073741824);
                    z = true;
                } else {
                    iMakeMeasureSpec = i;
                    z = false;
                }
            }
        }
        if (mode2 != Integer.MIN_VALUE) {
            iMakeMeasureSpec2 = i2;
        } else {
            TypedValue typedValue2 = z3 ? this.f564e : this.f565f;
            if (typedValue2 == null || (i5 = typedValue2.type) == 0) {
                iMakeMeasureSpec2 = i2;
            } else {
                if (i5 == 5) {
                    fraction2 = typedValue2.getDimension(displayMetrics);
                } else {
                    if (i5 == 6) {
                        int i10 = displayMetrics.heightPixels;
                        fraction2 = typedValue2.getFraction(i10, i10);
                    } else {
                        i6 = 0;
                    }
                    if (i6 > 0) {
                        iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(Math.min(i6 - (rect.top + rect.bottom), View.MeasureSpec.getSize(i2)), 1073741824);
                    } else {
                        iMakeMeasureSpec2 = i2;
                    }
                }
                i6 = (int) fraction2;
                if (i6 > 0) {
                    iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(Math.min(i6 - (rect.top + rect.bottom), View.MeasureSpec.getSize(i2)), 1073741824);
                } else {
                    iMakeMeasureSpec2 = i2;
                }
            }
        }
        super.onMeasure(iMakeMeasureSpec, iMakeMeasureSpec2);
        int measuredWidth = getMeasuredWidth();
        int iMakeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824);
        if (z || mode != Integer.MIN_VALUE) {
            z2 = false;
        } else {
            TypedValue typedValue3 = z3 ? this.f561b : this.f560a;
            if (typedValue3 == null || (i3 = typedValue3.type) == 0) {
                z2 = false;
            } else {
                if (i3 == 5) {
                    fraction = typedValue3.getDimension(displayMetrics);
                } else {
                    if (i3 == 6) {
                        int i11 = displayMetrics.widthPixels;
                        fraction = typedValue3.getFraction(i11, i11);
                    } else {
                        i4 = 0;
                    }
                    if (i4 > 0) {
                        i4 -= rect.left + rect.right;
                    }
                    if (measuredWidth < i4) {
                        iMakeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(i4, 1073741824);
                    } else {
                        z2 = false;
                    }
                }
                i4 = (int) fraction;
                if (i4 > 0) {
                    i4 -= rect.left + rect.right;
                }
                if (measuredWidth < i4) {
                    iMakeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(i4, 1073741824);
                } else {
                    z2 = false;
                }
            }
        }
        if (z2) {
            super.onMeasure(iMakeMeasureSpec3, iMakeMeasureSpec2);
        }
    }

    public void setAttachListener(t70 t70Var) {
        this.f567w = t70Var;
    }

    public ContentFrameLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ContentFrameLayout(Context context) {
        this(context, null);
    }
}
