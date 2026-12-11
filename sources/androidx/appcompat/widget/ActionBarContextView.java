package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.zen.music.zenmusic.C1261R;
import p000.AbstractC2861u5;
import p000.C0522cg;
import p000.C1338e;
import p000.C2509m5;
import p000.C2643p5;
import p000.ViewOnClickListenerC2987x4;
import p000.cs4;
import p000.dt4;
import p000.hk2;
import p000.hk3;
import p000.kj2;
import p000.vx5;
import p000.ws4;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public class ActionBarContextView extends ViewGroup {

    /* JADX INFO: renamed from: A */
    public View f494A;

    /* JADX INFO: renamed from: B */
    public View f495B;

    /* JADX INFO: renamed from: C */
    public LinearLayout f496C;

    /* JADX INFO: renamed from: D */
    public TextView f497D;

    /* JADX INFO: renamed from: E */
    public TextView f498E;

    /* JADX INFO: renamed from: F */
    public final int f499F;

    /* JADX INFO: renamed from: G */
    public final int f500G;

    /* JADX INFO: renamed from: H */
    public boolean f501H;

    /* JADX INFO: renamed from: I */
    public final int f502I;

    /* JADX INFO: renamed from: a */
    public final C1338e f503a;

    /* JADX INFO: renamed from: b */
    public final Context f504b;

    /* JADX INFO: renamed from: c */
    public ActionMenuView f505c;

    /* JADX INFO: renamed from: d */
    public C2643p5 f506d;

    /* JADX INFO: renamed from: e */
    public int f507e;

    /* JADX INFO: renamed from: f */
    public ws4 f508f;

    /* JADX INFO: renamed from: v */
    public boolean f509v;

    /* JADX INFO: renamed from: w */
    public boolean f510w;

    /* JADX INFO: renamed from: x */
    public CharSequence f511x;

    /* JADX INFO: renamed from: y */
    public CharSequence f512y;

    /* JADX INFO: renamed from: z */
    public View f513z;

    public ActionBarContextView(Context context, AttributeSet attributeSet, int i) {
        int resourceId;
        super(context, attributeSet, i);
        this.f503a = new C1338e(this);
        TypedValue typedValue = new TypedValue();
        if (!context.getTheme().resolveAttribute(C1261R.attr.actionBarPopupTheme, typedValue, true) || typedValue.resourceId == 0) {
            this.f504b = context;
        } else {
            this.f504b = new ContextThemeWrapper(context, typedValue.resourceId);
        }
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, hk3.f6661d, i, 0);
        setBackground((!typedArrayObtainStyledAttributes.hasValue(0) || (resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0)) == 0) ? typedArrayObtainStyledAttributes.getDrawable(0) : vx5.m10766e(context, resourceId));
        this.f499F = typedArrayObtainStyledAttributes.getResourceId(5, 0);
        this.f500G = typedArrayObtainStyledAttributes.getResourceId(4, 0);
        this.f507e = typedArrayObtainStyledAttributes.getLayoutDimension(3, 0);
        this.f502I = typedArrayObtainStyledAttributes.getResourceId(2, C1261R.layout.abc_action_mode_close_item_material);
        typedArrayObtainStyledAttributes.recycle();
    }

    /* JADX INFO: renamed from: f */
    public static int m442f(View view, int i, int i2) {
        view.measure(View.MeasureSpec.makeMeasureSpec(i, Integer.MIN_VALUE), i2);
        return Math.max(0, i - view.getMeasuredWidth());
    }

    /* JADX INFO: renamed from: g */
    public static int m443g(View view, int i, int i2, int i3, boolean z) {
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        int i4 = ((i3 - measuredHeight) / 2) + i2;
        if (z) {
            view.layout(i - measuredWidth, i4, i, measuredHeight + i4);
        } else {
            view.layout(i, i4, i + measuredWidth, measuredHeight + i4);
        }
        return z ? -measuredWidth : measuredWidth;
    }

    /* JADX INFO: renamed from: c */
    public final void m444c(AbstractC2861u5 abstractC2861u5) {
        View view = this.f513z;
        int i = 0;
        if (view == null) {
            View viewInflate = LayoutInflater.from(getContext()).inflate(this.f502I, (ViewGroup) this, false);
            this.f513z = viewInflate;
            addView(viewInflate);
        } else if (view.getParent() == null) {
            addView(this.f513z);
        }
        View viewFindViewById = this.f513z.findViewById(C1261R.id.action_mode_close_button);
        this.f494A = viewFindViewById;
        viewFindViewById.setOnClickListener(new ViewOnClickListenerC2987x4(abstractC2861u5, i));
        kj2 kj2VarMo3953c = abstractC2861u5.mo3953c();
        C2643p5 c2643p5 = this.f506d;
        if (c2643p5 != null) {
            c2643p5.m8737j();
            C2509m5 c2509m5 = c2643p5.f13148I;
            if (c2509m5 != null && c2509m5.m11633b()) {
                c2509m5.f19796i.dismiss();
            }
        }
        C2643p5 c2643p6 = new C2643p5(getContext());
        this.f506d = c2643p6;
        c2643p6.f13140A = true;
        c2643p6.f13141B = true;
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-2, -1);
        kj2VarMo3953c.m6830b(this.f506d, this.f504b);
        C2643p5 c2643p7 = this.f506d;
        hk2 hk2Var = c2643p7.f13159w;
        if (hk2Var == null) {
            hk2 hk2Var2 = (hk2) c2643p7.f13155d.inflate(c2643p7.f13157f, (ViewGroup) this, false);
            c2643p7.f13159w = hk2Var2;
            hk2Var2.mo438a(c2643p7.f13154c);
            c2643p7.mo1269f();
        }
        hk2 hk2Var3 = c2643p7.f13159w;
        if (hk2Var != hk2Var3) {
            ((ActionMenuView) hk2Var3).setPresenter(c2643p7);
        }
        ActionMenuView actionMenuView = (ActionMenuView) hk2Var3;
        this.f505c = actionMenuView;
        actionMenuView.setBackground(null);
        addView(this.f505c, layoutParams);
    }

    /* JADX INFO: renamed from: d */
    public final void m445d() {
        if (this.f496C == null) {
            LayoutInflater.from(getContext()).inflate(C1261R.layout.abc_action_bar_title_item, this);
            LinearLayout linearLayout = (LinearLayout) getChildAt(getChildCount() - 1);
            this.f496C = linearLayout;
            this.f497D = (TextView) linearLayout.findViewById(C1261R.id.action_bar_title);
            this.f498E = (TextView) this.f496C.findViewById(C1261R.id.action_bar_subtitle);
            int i = this.f499F;
            if (i != 0) {
                this.f497D.setTextAppearance(getContext(), i);
            }
            int i2 = this.f500G;
            if (i2 != 0) {
                this.f498E.setTextAppearance(getContext(), i2);
            }
        }
        this.f497D.setText(this.f511x);
        this.f498E.setText(this.f512y);
        boolean zIsEmpty = TextUtils.isEmpty(this.f511x);
        boolean zIsEmpty2 = TextUtils.isEmpty(this.f512y);
        this.f498E.setVisibility(!zIsEmpty2 ? 0 : 8);
        this.f496C.setVisibility((zIsEmpty && zIsEmpty2) ? 8 : 0);
        if (this.f496C.getParent() == null) {
            addView(this.f496C);
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m446e() {
        removeAllViews();
        this.f495B = null;
        this.f505c = null;
        this.f506d = null;
        View view = this.f494A;
        if (view != null) {
            view.setOnClickListener(null);
        }
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new ViewGroup.MarginLayoutParams(-1, -2);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new ViewGroup.MarginLayoutParams(getContext(), attributeSet);
    }

    public int getAnimatedVisibility() {
        return this.f508f != null ? this.f503a.f3988b : getVisibility();
    }

    public int getContentHeight() {
        return this.f507e;
    }

    public CharSequence getSubtitle() {
        return this.f512y;
    }

    public CharSequence getTitle() {
        return this.f511x;
    }

    @Override // android.view.View
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public final void setVisibility(int i) {
        if (i != getVisibility()) {
            ws4 ws4Var = this.f508f;
            if (ws4Var != null) {
                ws4Var.m11086b();
            }
            super.setVisibility(i);
        }
    }

    /* JADX INFO: renamed from: i */
    public final ws4 m448i(int i, long j) {
        ws4 ws4Var = this.f508f;
        if (ws4Var != null) {
            ws4Var.m11086b();
        }
        C1338e c1338e = this.f503a;
        if (i != 0) {
            ws4 ws4VarM2768a = cs4.m2768a(this);
            ws4VarM2768a.m11085a(0.0f);
            ws4VarM2768a.m11087c(j);
            ((ActionBarContextView) c1338e.f3990d).f508f = ws4VarM2768a;
            c1338e.f3988b = i;
            ws4VarM2768a.m11088d(c1338e);
            return ws4VarM2768a;
        }
        if (getVisibility() != 0) {
            setAlpha(0.0f);
        }
        ws4 ws4VarM2768a2 = cs4.m2768a(this);
        ws4VarM2768a2.m11085a(1.0f);
        ws4VarM2768a2.m11087c(j);
        ((ActionBarContextView) c1338e.f3990d).f508f = ws4VarM2768a2;
        c1338e.f3988b = i;
        ws4VarM2768a2.m11088d(c1338e);
        return ws4VarM2768a2;
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        int i;
        super.onConfigurationChanged(configuration);
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(null, hk3.f6658a, C1261R.attr.actionBarStyle, 0);
        setContentHeight(typedArrayObtainStyledAttributes.getLayoutDimension(13, 0));
        typedArrayObtainStyledAttributes.recycle();
        C2643p5 c2643p5 = this.f506d;
        if (c2643p5 != null) {
            Configuration configuration2 = c2643p5.f13153b.getResources().getConfiguration();
            int i2 = configuration2.screenWidthDp;
            int i3 = configuration2.screenHeightDp;
            if (configuration2.smallestScreenWidthDp > 600 || i2 > 600 || ((i2 > 960 && i3 > 720) || (i2 > 720 && i3 > 960))) {
                i = 5;
            } else if (i2 >= 500 || ((i2 > 640 && i3 > 480) || (i2 > 480 && i3 > 640))) {
                i = 4;
            } else {
                i = i2 >= 360 ? 3 : 2;
            }
            c2643p5.f13144E = i;
            kj2 kj2Var = c2643p5.f13154c;
            if (kj2Var != null) {
                kj2Var.m6836p(true);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        C2643p5 c2643p5 = this.f506d;
        if (c2643p5 != null) {
            c2643p5.m8737j();
            C2509m5 c2509m5 = this.f506d.f13148I;
            if (c2509m5 == null || !c2509m5.m11633b()) {
                return;
            }
            c2509m5.f19796i.dismiss();
        }
    }

    @Override // android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 9) {
            this.f510w = false;
        }
        if (!this.f510w) {
            boolean zOnHoverEvent = super.onHoverEvent(motionEvent);
            if (actionMasked == 9 && !zOnHoverEvent) {
                this.f510w = true;
            }
        }
        if (actionMasked != 10 && actionMasked != 3) {
            return true;
        }
        this.f510w = false;
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        boolean z2 = dt4.f3901a;
        boolean z3 = getLayoutDirection() == 1;
        int paddingRight = z3 ? (i3 - i) - getPaddingRight() : getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingTop2 = ((i4 - i2) - getPaddingTop()) - getPaddingBottom();
        View view = this.f513z;
        if (view != null && view.getVisibility() != 8) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f513z.getLayoutParams();
            int i5 = z3 ? marginLayoutParams.rightMargin : marginLayoutParams.leftMargin;
            int i6 = z3 ? marginLayoutParams.leftMargin : marginLayoutParams.rightMargin;
            int i7 = z3 ? paddingRight - i5 : paddingRight + i5;
            int iM443g = m443g(this.f513z, i7, paddingTop, paddingTop2, z3) + i7;
            paddingRight = z3 ? iM443g - i6 : iM443g + i6;
        }
        LinearLayout linearLayout = this.f496C;
        if (linearLayout != null && this.f495B == null && linearLayout.getVisibility() != 8) {
            paddingRight += m443g(this.f496C, paddingRight, paddingTop, paddingTop2, z3);
        }
        View view2 = this.f495B;
        if (view2 != null) {
            m443g(view2, paddingRight, paddingTop, paddingTop2, z3);
        }
        int paddingLeft = z3 ? getPaddingLeft() : (i3 - i) - getPaddingRight();
        ActionMenuView actionMenuView = this.f505c;
        if (actionMenuView != null) {
            m443g(actionMenuView, paddingLeft, paddingTop, paddingTop2, !z3);
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        if (View.MeasureSpec.getMode(i) != 1073741824) {
            C0522cg.m1953m(getClass().getSimpleName().concat(" can only be used with android:layout_width=\"match_parent\" (or fill_parent)"));
            return;
        }
        if (View.MeasureSpec.getMode(i2) == 0) {
            C0522cg.m1953m(getClass().getSimpleName().concat(" can only be used with android:layout_height=\"wrap_content\""));
            return;
        }
        int size = View.MeasureSpec.getSize(i);
        int size2 = this.f507e;
        if (size2 <= 0) {
            size2 = View.MeasureSpec.getSize(i2);
        }
        int paddingBottom = getPaddingBottom() + getPaddingTop();
        int paddingLeft = (size - getPaddingLeft()) - getPaddingRight();
        int iMin = size2 - paddingBottom;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iMin, Integer.MIN_VALUE);
        View view = this.f513z;
        if (view != null) {
            int iM442f = m442f(view, paddingLeft, iMakeMeasureSpec);
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f513z.getLayoutParams();
            paddingLeft = iM442f - (marginLayoutParams.leftMargin + marginLayoutParams.rightMargin);
        }
        ActionMenuView actionMenuView = this.f505c;
        if (actionMenuView != null && actionMenuView.getParent() == this) {
            paddingLeft = m442f(this.f505c, paddingLeft, iMakeMeasureSpec);
        }
        LinearLayout linearLayout = this.f496C;
        if (linearLayout != null && this.f495B == null) {
            if (this.f501H) {
                this.f496C.measure(View.MeasureSpec.makeMeasureSpec(0, 0), iMakeMeasureSpec);
                int measuredWidth = this.f496C.getMeasuredWidth();
                boolean z = measuredWidth <= paddingLeft;
                if (z) {
                    paddingLeft -= measuredWidth;
                }
                this.f496C.setVisibility(z ? 0 : 8);
            } else {
                paddingLeft = m442f(linearLayout, paddingLeft, iMakeMeasureSpec);
            }
        }
        View view2 = this.f495B;
        if (view2 != null) {
            ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
            int i3 = layoutParams.width;
            int i4 = i3 != -2 ? 1073741824 : Integer.MIN_VALUE;
            if (i3 >= 0) {
                paddingLeft = Math.min(i3, paddingLeft);
            }
            int i5 = layoutParams.height;
            int i6 = i5 == -2 ? Integer.MIN_VALUE : 1073741824;
            if (i5 >= 0) {
                iMin = Math.min(i5, iMin);
            }
            this.f495B.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft, i4), View.MeasureSpec.makeMeasureSpec(iMin, i6));
        }
        if (this.f507e > 0) {
            setMeasuredDimension(size, size2);
            return;
        }
        int childCount = getChildCount();
        int i7 = 0;
        for (int i8 = 0; i8 < childCount; i8++) {
            int measuredHeight = getChildAt(i8).getMeasuredHeight() + paddingBottom;
            if (measuredHeight > i7) {
                i7 = measuredHeight;
            }
        }
        setMeasuredDimension(size, i7);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f509v = false;
        }
        if (!this.f509v) {
            boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
            if (actionMasked == 0 && !zOnTouchEvent) {
                this.f509v = true;
            }
        }
        if (actionMasked != 1 && actionMasked != 3) {
            return true;
        }
        this.f509v = false;
        return true;
    }

    public void setContentHeight(int i) {
        this.f507e = i;
    }

    public void setCustomView(View view) {
        LinearLayout linearLayout;
        View view2 = this.f495B;
        if (view2 != null) {
            removeView(view2);
        }
        this.f495B = view;
        if (view != null && (linearLayout = this.f496C) != null) {
            removeView(linearLayout);
            this.f496C = null;
        }
        if (view != null) {
            addView(view);
        }
        requestLayout();
    }

    public void setSubtitle(CharSequence charSequence) {
        this.f512y = charSequence;
        m445d();
    }

    public void setTitle(CharSequence charSequence) {
        this.f511x = charSequence;
        m445d();
        cs4.m2777j(this, charSequence);
    }

    public void setTitleOptional(boolean z) {
        if (z != this.f501H) {
            requestLayout();
        }
        this.f501H = z;
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    public ActionBarContextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C1261R.attr.actionModeStyle);
    }

    public ActionBarContextView(Context context) {
        this(context, null);
    }
}
