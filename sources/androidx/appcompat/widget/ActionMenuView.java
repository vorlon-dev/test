package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.widget.LinearLayout;
import androidx.appcompat.view.menu.ActionMenuItemView;
import p000.C2509m5;
import p000.C2591o5;
import p000.C2643p5;
import p000.C2730r5;
import p000.InterfaceC2690q5;
import p000.InterfaceC2779s5;
import p000.dk2;
import p000.dt4;
import p000.hk2;
import p000.ij2;
import p000.jj2;
import p000.kd1;
import p000.kj2;
import p000.l50;
import p000.rj2;
import p000.t72;
import p000.u72;
import p000.xp0;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public class ActionMenuView extends u72 implements jj2, hk2 {

    /* JADX INFO: renamed from: E */
    public kj2 f545E;

    /* JADX INFO: renamed from: F */
    public Context f546F;

    /* JADX INFO: renamed from: G */
    public int f547G;

    /* JADX INFO: renamed from: H */
    public boolean f548H;

    /* JADX INFO: renamed from: I */
    public C2643p5 f549I;

    /* JADX INFO: renamed from: J */
    public l50 f550J;

    /* JADX INFO: renamed from: K */
    public ij2 f551K;

    /* JADX INFO: renamed from: L */
    public boolean f552L;

    /* JADX INFO: renamed from: M */
    public int f553M;

    /* JADX INFO: renamed from: N */
    public final int f554N;

    /* JADX INFO: renamed from: O */
    public final int f555O;

    /* JADX INFO: renamed from: P */
    public InterfaceC2779s5 f556P;

    public ActionMenuView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setBaselineAligned(false);
        float f = context.getResources().getDisplayMetrics().density;
        this.f554N = (int) (56.0f * f);
        this.f555O = (int) (f * 4.0f);
        this.f546F = context;
        this.f547G = 0;
    }

    /* JADX INFO: renamed from: i */
    public static C2730r5 m455i() {
        C2730r5 c2730r5 = new C2730r5(-2, -2);
        c2730r5.f14579a = false;
        ((LinearLayout.LayoutParams) c2730r5).gravity = 16;
        return c2730r5;
    }

    /* JADX INFO: renamed from: j */
    public static C2730r5 m456j(ViewGroup.LayoutParams layoutParams) {
        C2730r5 c2730r5;
        if (layoutParams == null) {
            return m455i();
        }
        if (layoutParams instanceof C2730r5) {
            C2730r5 c2730r6 = (C2730r5) layoutParams;
            c2730r5 = new C2730r5(c2730r6);
            c2730r5.f14579a = c2730r6.f14579a;
        } else {
            c2730r5 = new C2730r5(layoutParams);
        }
        if (((LinearLayout.LayoutParams) c2730r5).gravity <= 0) {
            ((LinearLayout.LayoutParams) c2730r5).gravity = 16;
        }
        return c2730r5;
    }

    @Override // p000.hk2
    /* JADX INFO: renamed from: a */
    public final void mo438a(kj2 kj2Var) {
        this.f545E = kj2Var;
    }

    @Override // p000.jj2
    /* JADX INFO: renamed from: b */
    public final boolean mo439b(rj2 rj2Var) {
        return this.f545E.m6837q(rj2Var, null, 0);
    }

    @Override // p000.u72, android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof C2730r5;
    }

    @Override // android.view.View
    public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        return false;
    }

    @Override // p000.u72
    /* JADX INFO: renamed from: e */
    public final /* bridge */ /* synthetic */ t72 generateDefaultLayoutParams() {
        return m455i();
    }

    @Override // p000.u72
    /* JADX INFO: renamed from: f */
    public final t72 generateLayoutParams(AttributeSet attributeSet) {
        return new C2730r5(getContext(), attributeSet);
    }

    @Override // p000.u72
    /* JADX INFO: renamed from: g */
    public final /* bridge */ /* synthetic */ t72 generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return m456j(layoutParams);
    }

    @Override // p000.u72, android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return m455i();
    }

    @Override // p000.u72, android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new C2730r5(getContext(), attributeSet);
    }

    public Menu getMenu() {
        if (this.f545E == null) {
            Context context = getContext();
            kj2 kj2Var = new kj2(context);
            this.f545E = kj2Var;
            kj2Var.f9273e = new kd1(this, 3);
            C2643p5 c2643p5 = new C2643p5(context);
            this.f549I = c2643p5;
            c2643p5.f13140A = true;
            c2643p5.f13141B = true;
            dk2 xp0Var = this.f550J;
            if (xp0Var == null) {
                xp0Var = new xp0(8);
            }
            c2643p5.f13156e = xp0Var;
            this.f545E.m6830b(c2643p5, this.f546F);
            C2643p5 c2643p6 = this.f549I;
            c2643p6.f13159w = this;
            this.f545E = c2643p6.f13154c;
        }
        return this.f545E;
    }

    public Drawable getOverflowIcon() {
        getMenu();
        C2643p5 c2643p5 = this.f549I;
        C2591o5 c2591o5 = c2643p5.f13160x;
        if (c2591o5 != null) {
            return c2591o5.getDrawable();
        }
        if (c2643p5.f13162z) {
            return c2643p5.f13161y;
        }
        return null;
    }

    public int getPopupTheme() {
        return this.f547G;
    }

    public int getWindowAnimations() {
        return 0;
    }

    /* JADX INFO: renamed from: k */
    public final boolean m460k(int i) {
        boolean zMo434b = false;
        if (i == 0) {
            return false;
        }
        KeyEvent.Callback childAt = getChildAt(i - 1);
        KeyEvent.Callback childAt2 = getChildAt(i);
        if (i < getChildCount() && (childAt instanceof InterfaceC2690q5)) {
            zMo434b = ((InterfaceC2690q5) childAt).mo434b();
        }
        return (i <= 0 || !(childAt2 instanceof InterfaceC2690q5)) ? zMo434b : ((InterfaceC2690q5) childAt2).mo435c() | zMo434b;
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        C2643p5 c2643p5 = this.f549I;
        if (c2643p5 != null) {
            c2643p5.mo1269f();
            if (this.f549I.m8738k()) {
                this.f549I.m8737j();
                this.f549I.m8739l();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        C2643p5 c2643p5 = this.f549I;
        if (c2643p5 != null) {
            c2643p5.m8737j();
            C2509m5 c2509m5 = c2643p5.f13148I;
            if (c2509m5 == null || !c2509m5.m11633b()) {
                return;
            }
            c2509m5.f19796i.dismiss();
        }
    }

    @Override // p000.u72, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int width;
        int paddingLeft;
        if (!this.f552L) {
            super.onLayout(z, i, i2, i3, i4);
            return;
        }
        int childCount = getChildCount();
        int i5 = (i4 - i2) / 2;
        int dividerWidth = getDividerWidth();
        int i6 = i3 - i;
        int paddingRight = (i6 - getPaddingRight()) - getPaddingLeft();
        boolean z2 = dt4.f3901a;
        boolean z3 = getLayoutDirection() == 1;
        int i7 = 0;
        int i8 = 0;
        for (int i9 = 0; i9 < childCount; i9++) {
            View childAt = getChildAt(i9);
            if (childAt.getVisibility() != 8) {
                C2730r5 c2730r5 = (C2730r5) childAt.getLayoutParams();
                if (c2730r5.f14579a) {
                    int measuredWidth = childAt.getMeasuredWidth();
                    if (m460k(i9)) {
                        measuredWidth += dividerWidth;
                    }
                    int measuredHeight = childAt.getMeasuredHeight();
                    if (z3) {
                        paddingLeft = getPaddingLeft() + ((LinearLayout.LayoutParams) c2730r5).leftMargin;
                        width = paddingLeft + measuredWidth;
                    } else {
                        width = (getWidth() - getPaddingRight()) - ((LinearLayout.LayoutParams) c2730r5).rightMargin;
                        paddingLeft = width - measuredWidth;
                    }
                    int i10 = i5 - (measuredHeight / 2);
                    childAt.layout(paddingLeft, i10, width, measuredHeight + i10);
                    paddingRight -= measuredWidth;
                    i7 = 1;
                } else {
                    paddingRight -= (childAt.getMeasuredWidth() + ((LinearLayout.LayoutParams) c2730r5).leftMargin) + ((LinearLayout.LayoutParams) c2730r5).rightMargin;
                    m460k(i9);
                    i8++;
                }
            }
        }
        if (childCount == 1 && i7 == 0) {
            View childAt2 = getChildAt(0);
            int measuredWidth2 = childAt2.getMeasuredWidth();
            int measuredHeight2 = childAt2.getMeasuredHeight();
            int i11 = (i6 / 2) - (measuredWidth2 / 2);
            int i12 = i5 - (measuredHeight2 / 2);
            childAt2.layout(i11, i12, measuredWidth2 + i11, measuredHeight2 + i12);
            return;
        }
        int i13 = i8 - (i7 ^ 1);
        int iMax = Math.max(0, i13 > 0 ? paddingRight / i13 : 0);
        if (z3) {
            int width2 = getWidth() - getPaddingRight();
            for (int i14 = 0; i14 < childCount; i14++) {
                View childAt3 = getChildAt(i14);
                C2730r5 c2730r6 = (C2730r5) childAt3.getLayoutParams();
                if (childAt3.getVisibility() != 8 && !c2730r6.f14579a) {
                    int i15 = width2 - ((LinearLayout.LayoutParams) c2730r6).rightMargin;
                    int measuredWidth3 = childAt3.getMeasuredWidth();
                    int measuredHeight3 = childAt3.getMeasuredHeight();
                    int i16 = i5 - (measuredHeight3 / 2);
                    childAt3.layout(i15 - measuredWidth3, i16, i15, measuredHeight3 + i16);
                    width2 = i15 - ((measuredWidth3 + ((LinearLayout.LayoutParams) c2730r6).leftMargin) + iMax);
                }
            }
            return;
        }
        int paddingLeft2 = getPaddingLeft();
        for (int i17 = 0; i17 < childCount; i17++) {
            View childAt4 = getChildAt(i17);
            C2730r5 c2730r7 = (C2730r5) childAt4.getLayoutParams();
            if (childAt4.getVisibility() != 8 && !c2730r7.f14579a) {
                int i18 = paddingLeft2 + ((LinearLayout.LayoutParams) c2730r7).leftMargin;
                int measuredWidth4 = childAt4.getMeasuredWidth();
                int measuredHeight4 = childAt4.getMeasuredHeight();
                int i19 = i5 - (measuredHeight4 / 2);
                childAt4.layout(i18, i19, i18 + measuredWidth4, measuredHeight4 + i19);
                paddingLeft2 = measuredWidth4 + ((LinearLayout.LayoutParams) c2730r7).rightMargin + iMax + i18;
            }
        }
    }

    /* JADX WARN: Type inference failed for: r11v15 */
    /* JADX WARN: Type inference failed for: r11v16, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r11v18 */
    /* JADX WARN: Type inference failed for: r11v41 */
    @Override // p000.u72, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        int i4;
        ?? r11;
        int i5;
        int i6;
        kj2 kj2Var;
        boolean z = this.f552L;
        boolean z2 = View.MeasureSpec.getMode(i) == 1073741824;
        this.f552L = z2;
        if (z != z2) {
            this.f553M = 0;
        }
        int size = View.MeasureSpec.getSize(i);
        if (this.f552L && (kj2Var = this.f545E) != null && size != this.f553M) {
            this.f553M = size;
            kj2Var.m6836p(true);
        }
        int childCount = getChildCount();
        if (!this.f552L || childCount <= 0) {
            for (int i7 = 0; i7 < childCount; i7++) {
                C2730r5 c2730r5 = (C2730r5) getChildAt(i7).getLayoutParams();
                ((LinearLayout.LayoutParams) c2730r5).rightMargin = 0;
                ((LinearLayout.LayoutParams) c2730r5).leftMargin = 0;
            }
            super.onMeasure(i, i2);
            return;
        }
        int mode = View.MeasureSpec.getMode(i2);
        int size2 = View.MeasureSpec.getSize(i);
        int size3 = View.MeasureSpec.getSize(i2);
        int paddingRight = getPaddingRight() + getPaddingLeft();
        int paddingBottom = getPaddingBottom() + getPaddingTop();
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i2, paddingBottom, -2);
        int i8 = size2 - paddingRight;
        int i9 = this.f554N;
        int i10 = i8 / i9;
        int i11 = i8 % i9;
        if (i10 == 0) {
            setMeasuredDimension(i8, 0);
            return;
        }
        int i12 = (i11 / i10) + i9;
        int childCount2 = getChildCount();
        int iMax = 0;
        int i13 = 0;
        int iMax2 = 0;
        int i14 = 0;
        boolean z3 = false;
        int i15 = 0;
        long j = 0;
        while (true) {
            i3 = this.f555O;
            if (i14 >= childCount2) {
                break;
            }
            View childAt = getChildAt(i14);
            int i16 = size3;
            int i17 = paddingBottom;
            if (childAt.getVisibility() == 8) {
                i5 = i12;
            } else {
                boolean z4 = childAt instanceof ActionMenuItemView;
                i13++;
                if (z4) {
                    childAt.setPadding(i3, 0, i3, 0);
                }
                C2730r5 c2730r6 = (C2730r5) childAt.getLayoutParams();
                c2730r6.f14584f = false;
                c2730r6.f14581c = 0;
                c2730r6.f14580b = 0;
                c2730r6.f14582d = false;
                ((LinearLayout.LayoutParams) c2730r6).leftMargin = 0;
                ((LinearLayout.LayoutParams) c2730r6).rightMargin = 0;
                c2730r6.f14583e = z4 && !TextUtils.isEmpty(((ActionMenuItemView) childAt).getText());
                int i18 = c2730r6.f14579a ? 1 : i10;
                C2730r5 c2730r7 = (C2730r5) childAt.getLayoutParams();
                int i19 = i10;
                i5 = i12;
                int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(childMeasureSpec) - i17, View.MeasureSpec.getMode(childMeasureSpec));
                ActionMenuItemView actionMenuItemView = z4 ? (ActionMenuItemView) childAt : null;
                boolean z5 = (actionMenuItemView == null || TextUtils.isEmpty(actionMenuItemView.getText())) ? false : true;
                boolean z6 = z5;
                if (i18 <= 0 || (z5 && i18 < 2)) {
                    i6 = 0;
                } else {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(i5 * i18, Integer.MIN_VALUE), iMakeMeasureSpec);
                    int measuredWidth = childAt.getMeasuredWidth();
                    i6 = measuredWidth / i5;
                    if (measuredWidth % i5 != 0) {
                        i6++;
                    }
                    if (z6 && i6 < 2) {
                        i6 = 2;
                    }
                }
                c2730r7.f14582d = !c2730r7.f14579a && z6;
                c2730r7.f14580b = i6;
                childAt.measure(View.MeasureSpec.makeMeasureSpec(i6 * i5, 1073741824), iMakeMeasureSpec);
                iMax2 = Math.max(iMax2, i6);
                if (c2730r6.f14582d) {
                    i15++;
                }
                if (c2730r6.f14579a) {
                    z3 = true;
                }
                i10 = i19 - i6;
                iMax = Math.max(iMax, childAt.getMeasuredHeight());
                if (i6 == 1) {
                    j |= (long) (1 << i14);
                }
            }
            i14++;
            size3 = i16;
            paddingBottom = i17;
            i12 = i5;
        }
        int i20 = size3;
        int i21 = i10;
        int i22 = i12;
        boolean z7 = z3 && i13 == 2;
        int i23 = i21;
        boolean z8 = false;
        while (true) {
            if (i15 <= 0 || i23 <= 0) {
                i4 = iMax;
                break;
            }
            int i24 = Integer.MAX_VALUE;
            long j2 = 0;
            int i25 = 0;
            int i26 = 0;
            while (i26 < childCount2) {
                int i27 = iMax;
                C2730r5 c2730r8 = (C2730r5) getChildAt(i26).getLayoutParams();
                boolean z9 = z7;
                if (c2730r8.f14582d) {
                    int i28 = c2730r8.f14580b;
                    if (i28 < i24) {
                        j2 = 1 << i26;
                        i24 = i28;
                        i25 = 1;
                    } else if (i28 == i24) {
                        j2 |= 1 << i26;
                        i25++;
                    }
                }
                i26++;
                z7 = z9;
                iMax = i27;
            }
            i4 = iMax;
            boolean z10 = z7;
            j |= j2;
            if (i25 > i23) {
                break;
            }
            int i29 = i24 + 1;
            int i30 = 0;
            while (i30 < childCount2) {
                View childAt2 = getChildAt(i30);
                C2730r5 c2730r9 = (C2730r5) childAt2.getLayoutParams();
                boolean z11 = z3;
                long j3 = 1 << i30;
                if ((j2 & j3) != 0) {
                    if (z10 && c2730r9.f14583e) {
                        r11 = 1;
                        r11 = 1;
                        if (i23 == 1) {
                            childAt2.setPadding(i3 + i22, 0, i3, 0);
                        }
                    } else {
                        r11 = 1;
                    }
                    c2730r9.f14580b += r11;
                    c2730r9.f14584f = r11;
                    i23--;
                } else if (c2730r9.f14580b == i29) {
                    j |= j3;
                }
                i30++;
                z3 = z11;
            }
            z7 = z10;
            iMax = i4;
            z8 = true;
        }
        boolean z12 = !z3 && i13 == 1;
        if (i23 > 0 && j != 0 && (i23 < i13 - 1 || z12 || iMax2 > 1)) {
            float fBitCount = Long.bitCount(j);
            if (!z12) {
                if ((j & 1) != 0 && !((C2730r5) getChildAt(0).getLayoutParams()).f14583e) {
                    fBitCount -= 0.5f;
                }
                int i31 = childCount2 - 1;
                if ((j & ((long) (1 << i31))) != 0 && !((C2730r5) getChildAt(i31).getLayoutParams()).f14583e) {
                    fBitCount -= 0.5f;
                }
            }
            int i32 = fBitCount > 0.0f ? (int) ((i23 * i22) / fBitCount) : 0;
            boolean z13 = z8;
            for (int i33 = 0; i33 < childCount2; i33++) {
                if ((j & ((long) (1 << i33))) != 0) {
                    View childAt3 = getChildAt(i33);
                    C2730r5 c2730r10 = (C2730r5) childAt3.getLayoutParams();
                    if (childAt3 instanceof ActionMenuItemView) {
                        c2730r10.f14581c = i32;
                        c2730r10.f14584f = true;
                        if (i33 == 0 && !c2730r10.f14583e) {
                            ((LinearLayout.LayoutParams) c2730r10).leftMargin = (-i32) / 2;
                        }
                        z13 = true;
                    } else if (c2730r10.f14579a) {
                        c2730r10.f14581c = i32;
                        c2730r10.f14584f = true;
                        ((LinearLayout.LayoutParams) c2730r10).rightMargin = (-i32) / 2;
                        z13 = true;
                    } else {
                        if (i33 != 0) {
                            ((LinearLayout.LayoutParams) c2730r10).leftMargin = i32 / 2;
                        }
                        if (i33 != childCount2 - 1) {
                            ((LinearLayout.LayoutParams) c2730r10).rightMargin = i32 / 2;
                        }
                    }
                }
            }
            z8 = z13;
        }
        if (z8) {
            for (int i34 = 0; i34 < childCount2; i34++) {
                View childAt4 = getChildAt(i34);
                C2730r5 c2730r11 = (C2730r5) childAt4.getLayoutParams();
                if (c2730r11.f14584f) {
                    childAt4.measure(View.MeasureSpec.makeMeasureSpec((c2730r11.f14580b * i22) + c2730r11.f14581c, 1073741824), childMeasureSpec);
                }
            }
        }
        setMeasuredDimension(i8, mode != 1073741824 ? i4 : i20);
    }

    public void setExpandedActionViewsExclusive(boolean z) {
        this.f549I.f13145F = z;
    }

    public void setOnMenuItemClickListener(InterfaceC2779s5 interfaceC2779s5) {
        this.f556P = interfaceC2779s5;
    }

    public void setOverflowIcon(Drawable drawable) {
        getMenu();
        C2643p5 c2643p5 = this.f549I;
        C2591o5 c2591o5 = c2643p5.f13160x;
        if (c2591o5 != null) {
            c2591o5.setImageDrawable(drawable);
        } else {
            c2643p5.f13162z = true;
            c2643p5.f13161y = drawable;
        }
    }

    public void setOverflowReserved(boolean z) {
        this.f548H = z;
    }

    public void setPopupTheme(int i) {
        if (this.f547G != i) {
            this.f547G = i;
            if (i == 0) {
                this.f546F = getContext();
            } else {
                this.f546F = new ContextThemeWrapper(getContext(), i);
            }
        }
    }

    public void setPresenter(C2643p5 c2643p5) {
        this.f549I = c2643p5;
        c2643p5.f13159w = this;
        this.f545E = c2643p5.f13154c;
    }

    @Override // p000.u72, android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return m456j(layoutParams);
    }

    public ActionMenuView(Context context) {
        this(context, null);
    }
}
