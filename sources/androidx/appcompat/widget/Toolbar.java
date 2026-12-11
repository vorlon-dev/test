package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.Gravity;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import com.zen.music.zenmusic.C1261R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;
import p000.C1433fb;
import p000.C1516hb;
import p000.C2408kc;
import p000.C2643p5;
import p000.RunnableC0022af;
import p000.ViewOnClickListenerC2987x4;
import p000.aj4;
import p000.bj4;
import p000.cj4;
import p000.cs4;
import p000.dj4;
import p000.dt4;
import p000.ej4;
import p000.fa4;
import p000.fk2;
import p000.gr3;
import p000.hk3;
import p000.ij4;
import p000.j71;
import p000.jf4;
import p000.kd1;
import p000.kj2;
import p000.l50;
import p000.mj2;
import p000.pj2;
import p000.qh0;
import p000.r55;
import p000.rj2;
import p000.rr3;
import p000.vx5;
import p000.w95;
import p000.zi4;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public class Toolbar extends ViewGroup implements mj2 {

    /* JADX INFO: renamed from: A */
    public int f571A;

    /* JADX INFO: renamed from: B */
    public int f572B;

    /* JADX INFO: renamed from: C */
    public final int f573C;

    /* JADX INFO: renamed from: D */
    public final int f574D;

    /* JADX INFO: renamed from: E */
    public int f575E;

    /* JADX INFO: renamed from: F */
    public int f576F;

    /* JADX INFO: renamed from: G */
    public int f577G;

    /* JADX INFO: renamed from: H */
    public int f578H;

    /* JADX INFO: renamed from: I */
    public rr3 f579I;

    /* JADX INFO: renamed from: J */
    public int f580J;

    /* JADX INFO: renamed from: K */
    public int f581K;

    /* JADX INFO: renamed from: L */
    public final int f582L;

    /* JADX INFO: renamed from: M */
    public CharSequence f583M;

    /* JADX INFO: renamed from: N */
    public CharSequence f584N;

    /* JADX INFO: renamed from: O */
    public ColorStateList f585O;

    /* JADX INFO: renamed from: P */
    public ColorStateList f586P;

    /* JADX INFO: renamed from: Q */
    public boolean f587Q;

    /* JADX INFO: renamed from: R */
    public boolean f588R;

    /* JADX INFO: renamed from: S */
    public final ArrayList f589S;

    /* JADX INFO: renamed from: T */
    public final ArrayList f590T;

    /* JADX INFO: renamed from: U */
    public final int[] f591U;

    /* JADX INFO: renamed from: V */
    public final pj2 f592V;

    /* JADX INFO: renamed from: W */
    public ArrayList f593W;

    /* JADX INFO: renamed from: a */
    public ActionMenuView f594a;

    /* JADX INFO: renamed from: a0 */
    public dj4 f595a0;

    /* JADX INFO: renamed from: b */
    public C2408kc f596b;

    /* JADX INFO: renamed from: b0 */
    public final kd1 f597b0;

    /* JADX INFO: renamed from: c */
    public C2408kc f598c;

    /* JADX INFO: renamed from: c0 */
    public ij4 f599c0;

    /* JADX INFO: renamed from: d */
    public C1433fb f600d;

    /* JADX INFO: renamed from: d0 */
    public C2643p5 f601d0;

    /* JADX INFO: renamed from: e */
    public C1516hb f602e;

    /* JADX INFO: renamed from: e0 */
    public bj4 f603e0;

    /* JADX INFO: renamed from: f */
    public final Drawable f604f;

    /* JADX INFO: renamed from: f0 */
    public l50 f605f0;

    /* JADX INFO: renamed from: g0 */
    public gr3 f606g0;

    /* JADX INFO: renamed from: h0 */
    public boolean f607h0;

    /* JADX INFO: renamed from: i0 */
    public OnBackInvokedCallback f608i0;

    /* JADX INFO: renamed from: j0 */
    public OnBackInvokedDispatcher f609j0;

    /* JADX INFO: renamed from: k0 */
    public boolean f610k0;

    /* JADX INFO: renamed from: l0 */
    public final RunnableC0022af f611l0;

    /* JADX INFO: renamed from: v */
    public final CharSequence f612v;

    /* JADX INFO: renamed from: w */
    public C1433fb f613w;

    /* JADX INFO: renamed from: x */
    public View f614x;

    /* JADX INFO: renamed from: y */
    public Context f615y;

    /* JADX INFO: renamed from: z */
    public int f616z;

    public Toolbar(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f582L = 8388627;
        this.f589S = new ArrayList();
        this.f590T = new ArrayList();
        this.f591U = new int[2];
        this.f592V = new pj2(new zi4(this, 1));
        this.f593W = new ArrayList();
        this.f597b0 = new kd1(this, 22);
        this.f611l0 = new RunnableC0022af(this, 23);
        Context context2 = getContext();
        int[] iArr = hk3.f6680w;
        jf4 jf4VarM6474i = jf4.m6474i(context2, attributeSet, iArr, i);
        cs4.m2775h(this, context, iArr, attributeSet, (TypedArray) jf4VarM6474i.f8404c, i);
        TypedArray typedArray = (TypedArray) jf4VarM6474i.f8404c;
        this.f571A = typedArray.getResourceId(28, 0);
        this.f572B = typedArray.getResourceId(19, 0);
        this.f582L = typedArray.getInteger(0, 8388627);
        this.f573C = typedArray.getInteger(2, 48);
        int dimensionPixelOffset = typedArray.getDimensionPixelOffset(22, 0);
        dimensionPixelOffset = typedArray.hasValue(27) ? typedArray.getDimensionPixelOffset(27, dimensionPixelOffset) : dimensionPixelOffset;
        this.f578H = dimensionPixelOffset;
        this.f577G = dimensionPixelOffset;
        this.f576F = dimensionPixelOffset;
        this.f575E = dimensionPixelOffset;
        int dimensionPixelOffset2 = typedArray.getDimensionPixelOffset(25, -1);
        if (dimensionPixelOffset2 >= 0) {
            this.f575E = dimensionPixelOffset2;
        }
        int dimensionPixelOffset3 = typedArray.getDimensionPixelOffset(24, -1);
        if (dimensionPixelOffset3 >= 0) {
            this.f576F = dimensionPixelOffset3;
        }
        int dimensionPixelOffset4 = typedArray.getDimensionPixelOffset(26, -1);
        if (dimensionPixelOffset4 >= 0) {
            this.f577G = dimensionPixelOffset4;
        }
        int dimensionPixelOffset5 = typedArray.getDimensionPixelOffset(23, -1);
        if (dimensionPixelOffset5 >= 0) {
            this.f578H = dimensionPixelOffset5;
        }
        this.f574D = typedArray.getDimensionPixelSize(13, -1);
        int dimensionPixelOffset6 = typedArray.getDimensionPixelOffset(9, Integer.MIN_VALUE);
        int dimensionPixelOffset7 = typedArray.getDimensionPixelOffset(5, Integer.MIN_VALUE);
        int dimensionPixelSize = typedArray.getDimensionPixelSize(7, 0);
        int dimensionPixelSize2 = typedArray.getDimensionPixelSize(8, 0);
        m469d();
        rr3 rr3Var = this.f579I;
        rr3Var.f14971h = false;
        if (dimensionPixelSize != Integer.MIN_VALUE) {
            rr3Var.f14968e = dimensionPixelSize;
            rr3Var.f14964a = dimensionPixelSize;
        }
        if (dimensionPixelSize2 != Integer.MIN_VALUE) {
            rr3Var.f14969f = dimensionPixelSize2;
            rr3Var.f14965b = dimensionPixelSize2;
        }
        if (dimensionPixelOffset6 != Integer.MIN_VALUE || dimensionPixelOffset7 != Integer.MIN_VALUE) {
            rr3Var.m9633a(dimensionPixelOffset6, dimensionPixelOffset7);
        }
        this.f580J = typedArray.getDimensionPixelOffset(10, Integer.MIN_VALUE);
        this.f581K = typedArray.getDimensionPixelOffset(6, Integer.MIN_VALUE);
        this.f604f = jf4VarM6474i.m6479f(4);
        this.f612v = typedArray.getText(3);
        CharSequence text = typedArray.getText(21);
        if (!TextUtils.isEmpty(text)) {
            setTitle(text);
        }
        CharSequence text2 = typedArray.getText(18);
        if (!TextUtils.isEmpty(text2)) {
            setSubtitle(text2);
        }
        this.f615y = getContext();
        setPopupTheme(typedArray.getResourceId(17, 0));
        Drawable drawableM6479f = jf4VarM6474i.m6479f(16);
        if (drawableM6479f != null) {
            setNavigationIcon(drawableM6479f);
        }
        CharSequence text3 = typedArray.getText(15);
        if (!TextUtils.isEmpty(text3)) {
            setNavigationContentDescription(text3);
        }
        Drawable drawableM6479f2 = jf4VarM6474i.m6479f(11);
        if (drawableM6479f2 != null) {
            setLogo(drawableM6479f2);
        }
        CharSequence text4 = typedArray.getText(12);
        if (!TextUtils.isEmpty(text4)) {
            setLogoDescription(text4);
        }
        if (typedArray.hasValue(29)) {
            setTitleTextColor(jf4VarM6474i.m6478e(29));
        }
        if (typedArray.hasValue(20)) {
            setSubtitleTextColor(jf4VarM6474i.m6478e(20));
        }
        if (typedArray.hasValue(14)) {
            getMenuInflater().inflate(typedArray.getResourceId(14, 0), getMenu());
        }
        jf4VarM6474i.m6483k();
    }

    private ArrayList<MenuItem> getCurrentMenuItems() {
        ArrayList<MenuItem> arrayList = new ArrayList<>();
        Menu menu = getMenu();
        for (int i = 0; i < menu.size(); i++) {
            arrayList.add(menu.getItem(i));
        }
        return arrayList;
    }

    private MenuInflater getMenuInflater() {
        return new fa4(getContext());
    }

    /* JADX INFO: renamed from: h */
    public static cj4 m462h() {
        cj4 cj4Var = new cj4(-2, -2);
        cj4Var.f2304b = 0;
        cj4Var.f2303a = 8388627;
        return cj4Var;
    }

    /* JADX INFO: renamed from: i */
    public static cj4 m463i(ViewGroup.LayoutParams layoutParams) {
        boolean z = layoutParams instanceof cj4;
        if (z) {
            cj4 cj4Var = (cj4) layoutParams;
            cj4 cj4Var2 = new cj4(cj4Var);
            cj4Var2.f2304b = 0;
            cj4Var2.f2304b = cj4Var.f2304b;
            return cj4Var2;
        }
        if (z) {
            cj4 cj4Var3 = new cj4((cj4) layoutParams);
            cj4Var3.f2304b = 0;
            return cj4Var3;
        }
        if (!(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
            cj4 cj4Var4 = new cj4(layoutParams);
            cj4Var4.f2304b = 0;
            return cj4Var4;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        cj4 cj4Var5 = new cj4(marginLayoutParams);
        cj4Var5.f2304b = 0;
        ((ViewGroup.MarginLayoutParams) cj4Var5).leftMargin = marginLayoutParams.leftMargin;
        ((ViewGroup.MarginLayoutParams) cj4Var5).topMargin = marginLayoutParams.topMargin;
        ((ViewGroup.MarginLayoutParams) cj4Var5).rightMargin = marginLayoutParams.rightMargin;
        ((ViewGroup.MarginLayoutParams) cj4Var5).bottomMargin = marginLayoutParams.bottomMargin;
        return cj4Var5;
    }

    /* JADX INFO: renamed from: k */
    public static int m464k(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return marginLayoutParams.getMarginEnd() + marginLayoutParams.getMarginStart();
    }

    /* JADX INFO: renamed from: l */
    public static int m465l(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
    }

    /* JADX INFO: renamed from: a */
    public final void m466a(int i, ArrayList arrayList) {
        boolean z = getLayoutDirection() == 1;
        int childCount = getChildCount();
        int absoluteGravity = Gravity.getAbsoluteGravity(i, getLayoutDirection());
        arrayList.clear();
        if (!z) {
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = getChildAt(i2);
                cj4 cj4Var = (cj4) childAt.getLayoutParams();
                if (cj4Var.f2304b == 0 && m481t(childAt)) {
                    int i3 = cj4Var.f2303a;
                    int layoutDirection = getLayoutDirection();
                    int absoluteGravity2 = Gravity.getAbsoluteGravity(i3, layoutDirection) & 7;
                    if (absoluteGravity2 != 1 && absoluteGravity2 != 3 && absoluteGravity2 != 5) {
                        absoluteGravity2 = layoutDirection == 1 ? 5 : 3;
                    }
                    if (absoluteGravity2 == absoluteGravity) {
                        arrayList.add(childAt);
                    }
                }
            }
            return;
        }
        for (int i4 = childCount - 1; i4 >= 0; i4--) {
            View childAt2 = getChildAt(i4);
            cj4 cj4Var2 = (cj4) childAt2.getLayoutParams();
            if (cj4Var2.f2304b == 0 && m481t(childAt2)) {
                int i5 = cj4Var2.f2303a;
                int layoutDirection2 = getLayoutDirection();
                int absoluteGravity3 = Gravity.getAbsoluteGravity(i5, layoutDirection2) & 7;
                if (absoluteGravity3 != 1 && absoluteGravity3 != 3 && absoluteGravity3 != 5) {
                    absoluteGravity3 = layoutDirection2 == 1 ? 5 : 3;
                }
                if (absoluteGravity3 == absoluteGravity) {
                    arrayList.add(childAt2);
                }
            }
        }
    }

    @Override // p000.mj2
    public final void addMenuProvider(fk2 fk2Var) {
        pj2 pj2Var = this.f592V;
        pj2Var.f13492b.add(fk2Var);
        pj2Var.f13491a.run();
    }

    /* JADX INFO: renamed from: b */
    public final void m467b(View view, boolean z) {
        cj4 cj4VarM463i;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            cj4VarM463i = m462h();
        } else {
            cj4VarM463i = !checkLayoutParams(layoutParams) ? m463i(layoutParams) : (cj4) layoutParams;
        }
        cj4VarM463i.f2304b = 1;
        if (!z || this.f614x == null) {
            addView(view, cj4VarM463i);
        } else {
            view.setLayoutParams(cj4VarM463i);
            this.f590T.add(view);
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m468c() {
        if (this.f613w == null) {
            C1433fb c1433fb = new C1433fb(getContext(), null, C1261R.attr.toolbarNavigationButtonStyle);
            this.f613w = c1433fb;
            c1433fb.setImageDrawable(this.f604f);
            this.f613w.setContentDescription(this.f612v);
            cj4 cj4VarM462h = m462h();
            cj4VarM462h.f2303a = (this.f573C & 112) | 8388611;
            cj4VarM462h.f2304b = 2;
            this.f613w.setLayoutParams(cj4VarM462h);
            this.f613w.setOnClickListener(new ViewOnClickListenerC2987x4(this, 2));
        }
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return super.checkLayoutParams(layoutParams) && (layoutParams instanceof cj4);
    }

    /* JADX INFO: renamed from: d */
    public final void m469d() {
        if (this.f579I == null) {
            rr3 rr3Var = new rr3();
            rr3Var.f14964a = 0;
            rr3Var.f14965b = 0;
            rr3Var.f14966c = Integer.MIN_VALUE;
            rr3Var.f14967d = Integer.MIN_VALUE;
            rr3Var.f14968e = 0;
            rr3Var.f14969f = 0;
            rr3Var.f14970g = false;
            rr3Var.f14971h = false;
            this.f579I = rr3Var;
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m470e() {
        m471f();
        ActionMenuView actionMenuView = this.f594a;
        if (actionMenuView.f545E == null) {
            kj2 kj2Var = (kj2) actionMenuView.getMenu();
            if (this.f603e0 == null) {
                this.f603e0 = new bj4(this);
            }
            this.f594a.setExpandedActionViewsExclusive(true);
            kj2Var.m6830b(this.f603e0, this.f615y);
            m483v();
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m471f() {
        if (this.f594a == null) {
            ActionMenuView actionMenuView = new ActionMenuView(getContext());
            this.f594a = actionMenuView;
            actionMenuView.setPopupTheme(this.f616z);
            this.f594a.setOnMenuItemClickListener(this.f597b0);
            ActionMenuView actionMenuView2 = this.f594a;
            l50 l50Var = this.f605f0;
            r55 r55Var = new r55(this, 26);
            actionMenuView2.f550J = l50Var;
            actionMenuView2.f551K = r55Var;
            cj4 cj4VarM462h = m462h();
            cj4VarM462h.f2303a = (this.f573C & 112) | 8388613;
            this.f594a.setLayoutParams(cj4VarM462h);
            m467b(this.f594a, false);
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m472g() {
        if (this.f600d == null) {
            this.f600d = new C1433fb(getContext(), null, C1261R.attr.toolbarNavigationButtonStyle);
            cj4 cj4VarM462h = m462h();
            cj4VarM462h.f2303a = (this.f573C & 112) | 8388611;
            this.f600d.setLayoutParams(cj4VarM462h);
        }
    }

    @Override // android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return m462h();
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        Context context = getContext();
        cj4 cj4Var = new cj4(context, attributeSet);
        cj4Var.f2303a = 0;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, hk3.f6659b);
        cj4Var.f2303a = typedArrayObtainStyledAttributes.getInt(0, 0);
        typedArrayObtainStyledAttributes.recycle();
        cj4Var.f2304b = 0;
        return cj4Var;
    }

    public CharSequence getCollapseContentDescription() {
        C1433fb c1433fb = this.f613w;
        if (c1433fb != null) {
            return c1433fb.getContentDescription();
        }
        return null;
    }

    public Drawable getCollapseIcon() {
        C1433fb c1433fb = this.f613w;
        if (c1433fb != null) {
            return c1433fb.getDrawable();
        }
        return null;
    }

    public int getContentInsetEnd() {
        rr3 rr3Var = this.f579I;
        if (rr3Var != null) {
            return rr3Var.f14970g ? rr3Var.f14964a : rr3Var.f14965b;
        }
        return 0;
    }

    public int getContentInsetEndWithActions() {
        int i = this.f581K;
        return i != Integer.MIN_VALUE ? i : getContentInsetEnd();
    }

    public int getContentInsetLeft() {
        rr3 rr3Var = this.f579I;
        if (rr3Var != null) {
            return rr3Var.f14964a;
        }
        return 0;
    }

    public int getContentInsetRight() {
        rr3 rr3Var = this.f579I;
        if (rr3Var != null) {
            return rr3Var.f14965b;
        }
        return 0;
    }

    public int getContentInsetStart() {
        rr3 rr3Var = this.f579I;
        if (rr3Var != null) {
            return rr3Var.f14970g ? rr3Var.f14965b : rr3Var.f14964a;
        }
        return 0;
    }

    public int getContentInsetStartWithNavigation() {
        int i = this.f580J;
        return i != Integer.MIN_VALUE ? i : getContentInsetStart();
    }

    public int getCurrentContentInsetEnd() {
        kj2 kj2Var;
        ActionMenuView actionMenuView = this.f594a;
        return (actionMenuView == null || (kj2Var = actionMenuView.f545E) == null || !kj2Var.hasVisibleItems()) ? getContentInsetEnd() : Math.max(getContentInsetEnd(), Math.max(this.f581K, 0));
    }

    public int getCurrentContentInsetLeft() {
        return getLayoutDirection() == 1 ? getCurrentContentInsetEnd() : getCurrentContentInsetStart();
    }

    public int getCurrentContentInsetRight() {
        return getLayoutDirection() == 1 ? getCurrentContentInsetStart() : getCurrentContentInsetEnd();
    }

    public int getCurrentContentInsetStart() {
        return getNavigationIcon() != null ? Math.max(getContentInsetStart(), Math.max(this.f580J, 0)) : getContentInsetStart();
    }

    public Drawable getLogo() {
        C1516hb c1516hb = this.f602e;
        if (c1516hb != null) {
            return c1516hb.getDrawable();
        }
        return null;
    }

    public CharSequence getLogoDescription() {
        C1516hb c1516hb = this.f602e;
        if (c1516hb != null) {
            return c1516hb.getContentDescription();
        }
        return null;
    }

    public Menu getMenu() {
        m470e();
        return this.f594a.getMenu();
    }

    public View getNavButtonView() {
        return this.f600d;
    }

    public CharSequence getNavigationContentDescription() {
        C1433fb c1433fb = this.f600d;
        if (c1433fb != null) {
            return c1433fb.getContentDescription();
        }
        return null;
    }

    public Drawable getNavigationIcon() {
        C1433fb c1433fb = this.f600d;
        if (c1433fb != null) {
            return c1433fb.getDrawable();
        }
        return null;
    }

    public C2643p5 getOuterActionMenuPresenter() {
        return this.f601d0;
    }

    public Drawable getOverflowIcon() {
        m470e();
        return this.f594a.getOverflowIcon();
    }

    public Context getPopupContext() {
        return this.f615y;
    }

    public int getPopupTheme() {
        return this.f616z;
    }

    public CharSequence getSubtitle() {
        return this.f584N;
    }

    public final TextView getSubtitleTextView() {
        return this.f598c;
    }

    public CharSequence getTitle() {
        return this.f583M;
    }

    public int getTitleMarginBottom() {
        return this.f578H;
    }

    public int getTitleMarginEnd() {
        return this.f576F;
    }

    public int getTitleMarginStart() {
        return this.f575E;
    }

    public int getTitleMarginTop() {
        return this.f577G;
    }

    public final TextView getTitleTextView() {
        return this.f596b;
    }

    public qh0 getWrapper() {
        if (this.f599c0 == null) {
            this.f599c0 = new ij4(this, true);
        }
        return this.f599c0;
    }

    /* JADX INFO: renamed from: j */
    public final int m473j(View view, int i) {
        cj4 cj4Var = (cj4) view.getLayoutParams();
        int measuredHeight = view.getMeasuredHeight();
        int i2 = i > 0 ? (measuredHeight - i) / 2 : 0;
        int i3 = cj4Var.f2303a & 112;
        if (i3 != 16 && i3 != 48 && i3 != 80) {
            i3 = this.f582L & 112;
        }
        if (i3 == 48) {
            return getPaddingTop() - i2;
        }
        if (i3 == 80) {
            return (((getHeight() - getPaddingBottom()) - measuredHeight) - ((ViewGroup.MarginLayoutParams) cj4Var).bottomMargin) - i2;
        }
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int height = getHeight();
        int iMax = (((height - paddingTop) - paddingBottom) - measuredHeight) / 2;
        int i4 = ((ViewGroup.MarginLayoutParams) cj4Var).topMargin;
        if (iMax < i4) {
            iMax = i4;
        } else {
            int i5 = (((height - paddingBottom) - measuredHeight) - iMax) - paddingTop;
            int i6 = ((ViewGroup.MarginLayoutParams) cj4Var).bottomMargin;
            if (i5 < i6) {
                iMax = Math.max(0, iMax - (i6 - i5));
            }
        }
        return paddingTop + iMax;
    }

    /* JADX INFO: renamed from: m */
    public final void m474m() {
        Iterator it = this.f593W.iterator();
        while (it.hasNext()) {
            getMenu().removeItem(((MenuItem) it.next()).getItemId());
        }
        Menu menu = getMenu();
        ArrayList<MenuItem> currentMenuItems = getCurrentMenuItems();
        MenuInflater menuInflater = getMenuInflater();
        Iterator it2 = this.f592V.f13492b.iterator();
        while (it2.hasNext()) {
            ((j71) ((fk2) it2.next())).f8242a.m9139k(menu, menuInflater);
        }
        ArrayList<MenuItem> currentMenuItems2 = getCurrentMenuItems();
        currentMenuItems2.removeAll(currentMenuItems);
        this.f593W = currentMenuItems2;
    }

    /* JADX INFO: renamed from: n */
    public final boolean m475n(View view) {
        return view.getParent() == this || this.f590T.contains(view);
    }

    /* JADX INFO: renamed from: o */
    public final boolean m476o() {
        C2643p5 c2643p5;
        ActionMenuView actionMenuView = this.f594a;
        return (actionMenuView == null || (c2643p5 = actionMenuView.f549I) == null || !c2643p5.m8738k()) ? false : true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        m483v();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.f611l0);
        m483v();
    }

    @Override // android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 9) {
            this.f588R = false;
        }
        if (!this.f588R) {
            boolean zOnHoverEvent = super.onHoverEvent(motionEvent);
            if (actionMasked == 9 && !zOnHoverEvent) {
                this.f588R = true;
            }
        }
        if (actionMasked != 10 && actionMasked != 3) {
            return true;
        }
        this.f588R = false;
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x024b  */
    /* JADX WARN: Code duplicated, block: B:102:0x024e  */
    /* JADX WARN: Code duplicated, block: B:103:0x0270  */
    /* JADX WARN: Code duplicated, block: B:105:0x0273  */
    /* JADX WARN: Code duplicated, block: B:108:0x0285 A[LOOP:0: B:107:0x0283->B:108:0x0285, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:111:0x029d A[LOOP:1: B:110:0x029b->B:111:0x029d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:114:0x02bd A[LOOP:2: B:113:0x02bb->B:114:0x02bd, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:118:0x0303 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:119:0x0305  */
    /* JADX WARN: Code duplicated, block: B:120:0x0309  */
    /* JADX WARN: Code duplicated, block: B:123:0x0310 A[LOOP:3: B:122:0x030e->B:123:0x0310, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:20:0x0060  */
    /* JADX WARN: Code duplicated, block: B:22:0x0064  */
    /* JADX WARN: Code duplicated, block: B:23:0x0069  */
    /* JADX WARN: Code duplicated, block: B:26:0x0075  */
    /* JADX WARN: Code duplicated, block: B:28:0x0079  */
    /* JADX WARN: Code duplicated, block: B:29:0x007e  */
    /* JADX WARN: Code duplicated, block: B:32:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:34:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:35:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:38:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:40:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:41:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:44:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:45:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:47:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:48:0x0115  */
    /* JADX WARN: Code duplicated, block: B:51:0x011b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:52:0x011d  */
    /* JADX WARN: Code duplicated, block: B:53:0x0120  */
    /* JADX WARN: Code duplicated, block: B:55:0x0124  */
    /* JADX WARN: Code duplicated, block: B:56:0x0127  */
    /* JADX WARN: Code duplicated, block: B:59:0x0139  */
    /* JADX WARN: Code duplicated, block: B:61:0x0141 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:68:0x015a  */
    /* JADX WARN: Code duplicated, block: B:70:0x015e  */
    /* JADX WARN: Code duplicated, block: B:72:0x016f  */
    /* JADX WARN: Code duplicated, block: B:73:0x0171  */
    /* JADX WARN: Code duplicated, block: B:75:0x017d  */
    /* JADX WARN: Code duplicated, block: B:77:0x0189  */
    /* JADX WARN: Code duplicated, block: B:78:0x0193  */
    /* JADX WARN: Code duplicated, block: B:80:0x01a0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:81:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:82:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:85:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:86:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:88:0x01df  */
    /* JADX WARN: Code duplicated, block: B:89:0x0203  */
    /* JADX WARN: Code duplicated, block: B:91:0x0206  */
    /* JADX WARN: Code duplicated, block: B:93:0x020e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:94:0x0210  */
    /* JADX WARN: Code duplicated, block: B:96:0x0214  */
    /* JADX WARN: Code duplicated, block: B:99:0x0228  */
    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int iM477p;
        int iM478q;
        int iMax;
        int iMin;
        boolean zM481t;
        boolean zM481t2;
        int measuredHeight;
        C2408kc c2408kc;
        C2408kc c2408kc2;
        cj4 cj4Var;
        cj4 cj4Var2;
        int i5;
        boolean z2;
        int i6;
        int i7;
        int paddingTop;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int iMax2;
        int i14;
        int i15;
        int i16;
        int i17;
        ArrayList arrayList;
        int size;
        int iM477p2;
        int i18;
        int size2;
        int i19;
        int i20;
        int size3;
        int i21;
        int i22;
        int measuredWidth;
        int i23;
        int i24;
        int i25;
        int size4;
        C1516hb c1516hb;
        View view;
        ActionMenuView actionMenuView;
        C1433fb c1433fb;
        boolean z3 = getLayoutDirection() == 1;
        int width = getWidth();
        int height = getHeight();
        int paddingLeft = getPaddingLeft();
        int paddingRight = getPaddingRight();
        int paddingTop2 = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int i26 = width - paddingRight;
        int[] iArr = this.f591U;
        iArr[1] = 0;
        iArr[0] = 0;
        WeakHashMap weakHashMap = cs4.f3237a;
        int minimumHeight = getMinimumHeight();
        int iMin2 = minimumHeight >= 0 ? Math.min(minimumHeight, i4 - i2) : 0;
        if (m481t(this.f600d)) {
            C1433fb c1433fb2 = this.f600d;
            if (z3) {
                iM478q = m478q(c1433fb2, i26, iMin2, iArr);
                iM477p = paddingLeft;
            } else {
                iM477p = m477p(c1433fb2, paddingLeft, iMin2, iArr);
            }
            if (m481t(this.f613w)) {
                c1433fb = this.f613w;
                if (z3) {
                    iM478q = m478q(c1433fb, iM478q, iMin2, iArr);
                } else {
                    iM477p = m477p(c1433fb, iM477p, iMin2, iArr);
                }
            }
            if (m481t(this.f594a)) {
                actionMenuView = this.f594a;
                if (z3) {
                    iM477p = m477p(actionMenuView, iM477p, iMin2, iArr);
                } else {
                    iM478q = m478q(actionMenuView, iM478q, iMin2, iArr);
                }
            }
            int currentContentInsetLeft = getCurrentContentInsetLeft();
            int currentContentInsetRight = getCurrentContentInsetRight();
            iArr[0] = Math.max(0, currentContentInsetLeft - iM477p);
            iArr[1] = Math.max(0, currentContentInsetRight - (i26 - iM478q));
            iMax = Math.max(iM477p, currentContentInsetLeft);
            iMin = Math.min(iM478q, i26 - currentContentInsetRight);
            if (m481t(this.f614x)) {
                view = this.f614x;
                if (z3) {
                    iMin = m478q(view, iMin, iMin2, iArr);
                } else {
                    iMax = m477p(view, iMax, iMin2, iArr);
                }
            }
            if (m481t(this.f602e)) {
                c1516hb = this.f602e;
                if (z3) {
                    iMin = m478q(c1516hb, iMin, iMin2, iArr);
                } else {
                    iMax = m477p(c1516hb, iMax, iMin2, iArr);
                }
            }
            zM481t = m481t(this.f596b);
            zM481t2 = m481t(this.f598c);
            if (zM481t) {
                cj4 cj4Var3 = (cj4) this.f596b.getLayoutParams();
                measuredHeight = this.f596b.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) cj4Var3).topMargin + ((ViewGroup.MarginLayoutParams) cj4Var3).bottomMargin;
            } else {
                measuredHeight = 0;
            }
            if (zM481t2) {
                cj4 cj4Var4 = (cj4) this.f598c.getLayoutParams();
                measuredHeight = this.f598c.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) cj4Var4).topMargin + ((ViewGroup.MarginLayoutParams) cj4Var4).bottomMargin + measuredHeight;
            }
            if (zM481t || zM481t2) {
                if (zM481t) {
                    c2408kc = this.f596b;
                } else {
                    c2408kc = this.f598c;
                }
                if (zM481t2) {
                    c2408kc2 = this.f598c;
                } else {
                    c2408kc2 = this.f596b;
                }
                cj4Var = (cj4) c2408kc.getLayoutParams();
                cj4Var2 = (cj4) c2408kc2.getLayoutParams();
                i5 = measuredHeight;
                z2 = (!zM481t && this.f596b.getMeasuredWidth() > 0) || (zM481t2 && this.f598c.getMeasuredWidth() > 0);
                i6 = this.f582L & 112;
                i7 = iMax;
                if (i6 == 48) {
                    paddingTop = getPaddingTop() + ((ViewGroup.MarginLayoutParams) cj4Var).topMargin + this.f577G;
                } else if (i6 != 80) {
                    iMax2 = (((height - paddingTop2) - paddingBottom) - i5) / 2;
                    i14 = ((ViewGroup.MarginLayoutParams) cj4Var).topMargin + this.f577G;
                    if (iMax2 < i14) {
                        iMax2 = i14;
                    } else {
                        i15 = (((height - paddingBottom) - i5) - iMax2) - paddingTop2;
                        i16 = ((ViewGroup.MarginLayoutParams) cj4Var).bottomMargin;
                        i17 = this.f578H;
                        if (i15 < i16 + i17) {
                            iMax2 = Math.max(0, iMax2 - ((((ViewGroup.MarginLayoutParams) cj4Var2).bottomMargin + i17) - i15));
                        }
                    }
                    paddingTop = paddingTop2 + iMax2;
                } else {
                    paddingTop = (((height - paddingBottom) - ((ViewGroup.MarginLayoutParams) cj4Var2).bottomMargin) - this.f578H) - i5;
                }
                if (z3) {
                    if (z2) {
                        i11 = this.f575E;
                    } else {
                        i11 = 0;
                    }
                    int i27 = i11 - iArr[1];
                    iMin -= Math.max(0, i27);
                    iArr[1] = Math.max(0, -i27);
                    if (zM481t) {
                        cj4 cj4Var5 = (cj4) this.f596b.getLayoutParams();
                        int measuredWidth2 = iMin - this.f596b.getMeasuredWidth();
                        int measuredHeight2 = this.f596b.getMeasuredHeight() + paddingTop;
                        this.f596b.layout(measuredWidth2, paddingTop, iMin, measuredHeight2);
                        i12 = measuredWidth2 - this.f576F;
                        paddingTop = measuredHeight2 + ((ViewGroup.MarginLayoutParams) cj4Var5).bottomMargin;
                    } else {
                        i12 = iMin;
                    }
                    if (zM481t2) {
                        int i28 = paddingTop + ((ViewGroup.MarginLayoutParams) ((cj4) this.f598c.getLayoutParams())).topMargin;
                        this.f598c.layout(iMin - this.f598c.getMeasuredWidth(), i28, iMin, this.f598c.getMeasuredHeight() + i28);
                        i13 = iMin - this.f576F;
                    } else {
                        i13 = iMin;
                    }
                    if (z2) {
                        iMin = Math.min(i12, i13);
                    }
                    iMax = i7;
                } else {
                    if (z2) {
                        i8 = this.f575E;
                    } else {
                        i8 = 0;
                    }
                    int i29 = i8 - iArr[0];
                    iMax = Math.max(0, i29) + i7;
                    iArr[0] = Math.max(0, -i29);
                    if (zM481t) {
                        cj4 cj4Var6 = (cj4) this.f596b.getLayoutParams();
                        int measuredWidth3 = this.f596b.getMeasuredWidth() + iMax;
                        int measuredHeight3 = this.f596b.getMeasuredHeight() + paddingTop;
                        this.f596b.layout(iMax, paddingTop, measuredWidth3, measuredHeight3);
                        i9 = measuredWidth3 + this.f576F;
                        paddingTop = measuredHeight3 + ((ViewGroup.MarginLayoutParams) cj4Var6).bottomMargin;
                    } else {
                        i9 = iMax;
                    }
                    if (zM481t2) {
                        int i30 = paddingTop + ((ViewGroup.MarginLayoutParams) ((cj4) this.f598c.getLayoutParams())).topMargin;
                        int measuredWidth4 = this.f598c.getMeasuredWidth() + iMax;
                        this.f598c.layout(iMax, i30, measuredWidth4, this.f598c.getMeasuredHeight() + i30);
                        i10 = measuredWidth4 + this.f576F;
                    } else {
                        i10 = iMax;
                    }
                    if (z2) {
                        iMax = Math.max(i9, i10);
                    }
                }
            }
            arrayList = this.f589S;
            m466a(3, arrayList);
            size = arrayList.size();
            iM477p2 = iMax;
            for (i18 = 0; i18 < size; i18++) {
                iM477p2 = m477p((View) arrayList.get(i18), iM477p2, iMin2, iArr);
            }
            m466a(5, arrayList);
            size2 = arrayList.size();
            for (i19 = 0; i19 < size2; i19++) {
                iMin = m478q((View) arrayList.get(i19), iMin, iMin2, iArr);
            }
            m466a(1, arrayList);
            int i31 = iArr[0];
            i20 = iArr[1];
            size3 = arrayList.size();
            i21 = i31;
            i22 = 0;
            measuredWidth = 0;
            while (i22 < size3) {
                View view2 = (View) arrayList.get(i22);
                cj4 cj4Var7 = (cj4) view2.getLayoutParams();
                int i32 = i20;
                int i33 = ((ViewGroup.MarginLayoutParams) cj4Var7).leftMargin - i21;
                int i34 = ((ViewGroup.MarginLayoutParams) cj4Var7).rightMargin - i32;
                int iMax3 = Math.max(0, i33);
                int iMax4 = Math.max(0, i34);
                int iMax5 = Math.max(0, -i33);
                int iMax6 = Math.max(0, -i34);
                measuredWidth += view2.getMeasuredWidth() + iMax3 + iMax4;
                i22++;
                i21 = iMax5;
                i20 = iMax6;
            }
            i24 = ((((width - paddingLeft) - paddingRight) / 2) + paddingLeft) - (measuredWidth / 2);
            i25 = measuredWidth + i24;
            if (i24 >= iM477p2) {
                if (i25 > iMin) {
                    iM477p2 = i24 - (i25 - iMin);
                } else {
                    iM477p2 = i24;
                }
            }
            size4 = arrayList.size();
            for (i23 = 0; i23 < size4; i23++) {
                iM477p2 = m477p((View) arrayList.get(i23), iM477p2, iMin2, iArr);
            }
            arrayList.clear();
        }
        iM477p = paddingLeft;
        iM478q = i26;
        if (m481t(this.f613w)) {
            c1433fb = this.f613w;
            if (z3) {
                iM478q = m478q(c1433fb, iM478q, iMin2, iArr);
            } else {
                iM477p = m477p(c1433fb, iM477p, iMin2, iArr);
            }
        }
        if (m481t(this.f594a)) {
            actionMenuView = this.f594a;
            if (z3) {
                iM477p = m477p(actionMenuView, iM477p, iMin2, iArr);
            } else {
                iM478q = m478q(actionMenuView, iM478q, iMin2, iArr);
            }
        }
        int currentContentInsetLeft2 = getCurrentContentInsetLeft();
        int currentContentInsetRight2 = getCurrentContentInsetRight();
        iArr[0] = Math.max(0, currentContentInsetLeft2 - iM477p);
        iArr[1] = Math.max(0, currentContentInsetRight2 - (i26 - iM478q));
        iMax = Math.max(iM477p, currentContentInsetLeft2);
        iMin = Math.min(iM478q, i26 - currentContentInsetRight2);
        if (m481t(this.f614x)) {
            view = this.f614x;
            if (z3) {
                iMin = m478q(view, iMin, iMin2, iArr);
            } else {
                iMax = m477p(view, iMax, iMin2, iArr);
            }
        }
        if (m481t(this.f602e)) {
            c1516hb = this.f602e;
            if (z3) {
                iMin = m478q(c1516hb, iMin, iMin2, iArr);
            } else {
                iMax = m477p(c1516hb, iMax, iMin2, iArr);
            }
        }
        zM481t = m481t(this.f596b);
        zM481t2 = m481t(this.f598c);
        if (zM481t) {
            cj4 cj4Var8 = (cj4) this.f596b.getLayoutParams();
            measuredHeight = this.f596b.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) cj4Var8).topMargin + ((ViewGroup.MarginLayoutParams) cj4Var8).bottomMargin;
        } else {
            measuredHeight = 0;
        }
        if (zM481t2) {
            cj4 cj4Var9 = (cj4) this.f598c.getLayoutParams();
            measuredHeight = this.f598c.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) cj4Var9).topMargin + ((ViewGroup.MarginLayoutParams) cj4Var9).bottomMargin + measuredHeight;
        }
        if (zM481t) {
            if (zM481t) {
                c2408kc = this.f596b;
            } else {
                c2408kc = this.f598c;
            }
            if (zM481t2) {
                c2408kc2 = this.f598c;
            } else {
                c2408kc2 = this.f596b;
            }
            cj4Var = (cj4) c2408kc.getLayoutParams();
            cj4Var2 = (cj4) c2408kc2.getLayoutParams();
            i5 = measuredHeight;
            if (zM481t) {
            }
            i6 = this.f582L & 112;
            i7 = iMax;
            if (i6 == 48) {
                paddingTop = getPaddingTop() + ((ViewGroup.MarginLayoutParams) cj4Var).topMargin + this.f577G;
            } else if (i6 != 80) {
                iMax2 = (((height - paddingTop2) - paddingBottom) - i5) / 2;
                i14 = ((ViewGroup.MarginLayoutParams) cj4Var).topMargin + this.f577G;
                if (iMax2 < i14) {
                    iMax2 = i14;
                } else {
                    i15 = (((height - paddingBottom) - i5) - iMax2) - paddingTop2;
                    i16 = ((ViewGroup.MarginLayoutParams) cj4Var).bottomMargin;
                    i17 = this.f578H;
                    if (i15 < i16 + i17) {
                        iMax2 = Math.max(0, iMax2 - ((((ViewGroup.MarginLayoutParams) cj4Var2).bottomMargin + i17) - i15));
                    }
                }
                paddingTop = paddingTop2 + iMax2;
            } else {
                paddingTop = (((height - paddingBottom) - ((ViewGroup.MarginLayoutParams) cj4Var2).bottomMargin) - this.f578H) - i5;
            }
            if (z3) {
                if (z2) {
                    i11 = this.f575E;
                } else {
                    i11 = 0;
                }
                int i210 = i11 - iArr[1];
                iMin -= Math.max(0, i210);
                iArr[1] = Math.max(0, -i210);
                if (zM481t) {
                    cj4 cj4Var10 = (cj4) this.f596b.getLayoutParams();
                    int measuredWidth5 = iMin - this.f596b.getMeasuredWidth();
                    int measuredHeight4 = this.f596b.getMeasuredHeight() + paddingTop;
                    this.f596b.layout(measuredWidth5, paddingTop, iMin, measuredHeight4);
                    i12 = measuredWidth5 - this.f576F;
                    paddingTop = measuredHeight4 + ((ViewGroup.MarginLayoutParams) cj4Var10).bottomMargin;
                } else {
                    i12 = iMin;
                }
                if (zM481t2) {
                    int i211 = paddingTop + ((ViewGroup.MarginLayoutParams) ((cj4) this.f598c.getLayoutParams())).topMargin;
                    this.f598c.layout(iMin - this.f598c.getMeasuredWidth(), i211, iMin, this.f598c.getMeasuredHeight() + i211);
                    i13 = iMin - this.f576F;
                } else {
                    i13 = iMin;
                }
                if (z2) {
                    iMin = Math.min(i12, i13);
                }
                iMax = i7;
            } else {
                if (z2) {
                    i8 = this.f575E;
                } else {
                    i8 = 0;
                }
                int i212 = i8 - iArr[0];
                iMax = Math.max(0, i212) + i7;
                iArr[0] = Math.max(0, -i212);
                if (zM481t) {
                    cj4 cj4Var11 = (cj4) this.f596b.getLayoutParams();
                    int measuredWidth6 = this.f596b.getMeasuredWidth() + iMax;
                    int measuredHeight5 = this.f596b.getMeasuredHeight() + paddingTop;
                    this.f596b.layout(iMax, paddingTop, measuredWidth6, measuredHeight5);
                    i9 = measuredWidth6 + this.f576F;
                    paddingTop = measuredHeight5 + ((ViewGroup.MarginLayoutParams) cj4Var11).bottomMargin;
                } else {
                    i9 = iMax;
                }
                if (zM481t2) {
                    int i35 = paddingTop + ((ViewGroup.MarginLayoutParams) ((cj4) this.f598c.getLayoutParams())).topMargin;
                    int measuredWidth7 = this.f598c.getMeasuredWidth() + iMax;
                    this.f598c.layout(iMax, i35, measuredWidth7, this.f598c.getMeasuredHeight() + i35);
                    i10 = measuredWidth7 + this.f576F;
                } else {
                    i10 = iMax;
                }
                if (z2) {
                    iMax = Math.max(i9, i10);
                }
            }
        } else {
            if (zM481t) {
                c2408kc = this.f596b;
            } else {
                c2408kc = this.f598c;
            }
            if (zM481t2) {
                c2408kc2 = this.f598c;
            } else {
                c2408kc2 = this.f596b;
            }
            cj4Var = (cj4) c2408kc.getLayoutParams();
            cj4Var2 = (cj4) c2408kc2.getLayoutParams();
            i5 = measuredHeight;
            if (zM481t) {
            }
            i6 = this.f582L & 112;
            i7 = iMax;
            if (i6 == 48) {
                paddingTop = getPaddingTop() + ((ViewGroup.MarginLayoutParams) cj4Var).topMargin + this.f577G;
            } else if (i6 != 80) {
                iMax2 = (((height - paddingTop2) - paddingBottom) - i5) / 2;
                i14 = ((ViewGroup.MarginLayoutParams) cj4Var).topMargin + this.f577G;
                if (iMax2 < i14) {
                    iMax2 = i14;
                } else {
                    i15 = (((height - paddingBottom) - i5) - iMax2) - paddingTop2;
                    i16 = ((ViewGroup.MarginLayoutParams) cj4Var).bottomMargin;
                    i17 = this.f578H;
                    if (i15 < i16 + i17) {
                        iMax2 = Math.max(0, iMax2 - ((((ViewGroup.MarginLayoutParams) cj4Var2).bottomMargin + i17) - i15));
                    }
                }
                paddingTop = paddingTop2 + iMax2;
            } else {
                paddingTop = (((height - paddingBottom) - ((ViewGroup.MarginLayoutParams) cj4Var2).bottomMargin) - this.f578H) - i5;
            }
            if (z3) {
                if (z2) {
                    i11 = this.f575E;
                } else {
                    i11 = 0;
                }
                int i213 = i11 - iArr[1];
                iMin -= Math.max(0, i213);
                iArr[1] = Math.max(0, -i213);
                if (zM481t) {
                    cj4 cj4Var12 = (cj4) this.f596b.getLayoutParams();
                    int measuredWidth8 = iMin - this.f596b.getMeasuredWidth();
                    int measuredHeight6 = this.f596b.getMeasuredHeight() + paddingTop;
                    this.f596b.layout(measuredWidth8, paddingTop, iMin, measuredHeight6);
                    i12 = measuredWidth8 - this.f576F;
                    paddingTop = measuredHeight6 + ((ViewGroup.MarginLayoutParams) cj4Var12).bottomMargin;
                } else {
                    i12 = iMin;
                }
                if (zM481t2) {
                    int i214 = paddingTop + ((ViewGroup.MarginLayoutParams) ((cj4) this.f598c.getLayoutParams())).topMargin;
                    this.f598c.layout(iMin - this.f598c.getMeasuredWidth(), i214, iMin, this.f598c.getMeasuredHeight() + i214);
                    i13 = iMin - this.f576F;
                } else {
                    i13 = iMin;
                }
                if (z2) {
                    iMin = Math.min(i12, i13);
                }
                iMax = i7;
            } else {
                if (z2) {
                    i8 = this.f575E;
                } else {
                    i8 = 0;
                }
                int i215 = i8 - iArr[0];
                iMax = Math.max(0, i215) + i7;
                iArr[0] = Math.max(0, -i215);
                if (zM481t) {
                    cj4 cj4Var13 = (cj4) this.f596b.getLayoutParams();
                    int measuredWidth9 = this.f596b.getMeasuredWidth() + iMax;
                    int measuredHeight7 = this.f596b.getMeasuredHeight() + paddingTop;
                    this.f596b.layout(iMax, paddingTop, measuredWidth9, measuredHeight7);
                    i9 = measuredWidth9 + this.f576F;
                    paddingTop = measuredHeight7 + ((ViewGroup.MarginLayoutParams) cj4Var13).bottomMargin;
                } else {
                    i9 = iMax;
                }
                if (zM481t2) {
                    int i36 = paddingTop + ((ViewGroup.MarginLayoutParams) ((cj4) this.f598c.getLayoutParams())).topMargin;
                    int measuredWidth10 = this.f598c.getMeasuredWidth() + iMax;
                    this.f598c.layout(iMax, i36, measuredWidth10, this.f598c.getMeasuredHeight() + i36);
                    i10 = measuredWidth10 + this.f576F;
                } else {
                    i10 = iMax;
                }
                if (z2) {
                    iMax = Math.max(i9, i10);
                }
            }
        }
        arrayList = this.f589S;
        m466a(3, arrayList);
        size = arrayList.size();
        iM477p2 = iMax;
        while (i18 < size) {
            iM477p2 = m477p((View) arrayList.get(i18), iM477p2, iMin2, iArr);
        }
        m466a(5, arrayList);
        size2 = arrayList.size();
        while (i19 < size2) {
            iMin = m478q((View) arrayList.get(i19), iMin, iMin2, iArr);
        }
        m466a(1, arrayList);
        int i37 = iArr[0];
        i20 = iArr[1];
        size3 = arrayList.size();
        i21 = i37;
        i22 = 0;
        measuredWidth = 0;
        while (i22 < size3) {
            View view3 = (View) arrayList.get(i22);
            cj4 cj4Var14 = (cj4) view3.getLayoutParams();
            int i38 = i20;
            int i39 = ((ViewGroup.MarginLayoutParams) cj4Var14).leftMargin - i21;
            int i310 = ((ViewGroup.MarginLayoutParams) cj4Var14).rightMargin - i38;
            int iMax7 = Math.max(0, i39);
            int iMax8 = Math.max(0, i310);
            int iMax9 = Math.max(0, -i39);
            int iMax10 = Math.max(0, -i310);
            measuredWidth += view3.getMeasuredWidth() + iMax7 + iMax8;
            i22++;
            i21 = iMax9;
            i20 = iMax10;
        }
        i24 = ((((width - paddingLeft) - paddingRight) / 2) + paddingLeft) - (measuredWidth / 2);
        i25 = measuredWidth + i24;
        if (i24 >= iM477p2) {
            if (i25 > iMin) {
                iM477p2 = i24 - (i25 - iMin);
            } else {
                iM477p2 = i24;
            }
        }
        size4 = arrayList.size();
        while (i23 < size4) {
            iM477p2 = m477p((View) arrayList.get(i23), iM477p2, iMin2, iArr);
        }
        arrayList.clear();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        char c;
        Object[] objArr;
        int iM464k;
        int iMax;
        int iCombineMeasuredStates;
        int iM464k2;
        int iM465l;
        int iCombineMeasuredStates2;
        int iMax2;
        boolean z = dt4.f3901a;
        int i3 = 0;
        if (getLayoutDirection() == 1) {
            objArr = true;
            c = 0;
        } else {
            c = 1;
            objArr = false;
        }
        if (m481t(this.f600d)) {
            m480s(this.f600d, i, 0, i2, this.f574D);
            iM464k = m464k(this.f600d) + this.f600d.getMeasuredWidth();
            iMax = Math.max(0, m465l(this.f600d) + this.f600d.getMeasuredHeight());
            iCombineMeasuredStates = View.combineMeasuredStates(0, this.f600d.getMeasuredState());
        } else {
            iM464k = 0;
            iMax = 0;
            iCombineMeasuredStates = 0;
        }
        if (m481t(this.f613w)) {
            m480s(this.f613w, i, 0, i2, this.f574D);
            iM464k = m464k(this.f613w) + this.f613w.getMeasuredWidth();
            iMax = Math.max(iMax, m465l(this.f613w) + this.f613w.getMeasuredHeight());
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.f613w.getMeasuredState());
        }
        int currentContentInsetStart = getCurrentContentInsetStart();
        int iMax3 = Math.max(currentContentInsetStart, iM464k);
        int iMax4 = Math.max(0, currentContentInsetStart - iM464k);
        Object[] objArr2 = objArr;
        int[] iArr = this.f591U;
        iArr[objArr2 == true ? 1 : 0] = iMax4;
        if (m481t(this.f594a)) {
            m480s(this.f594a, i, iMax3, i2, this.f574D);
            iM464k2 = m464k(this.f594a) + this.f594a.getMeasuredWidth();
            iMax = Math.max(iMax, m465l(this.f594a) + this.f594a.getMeasuredHeight());
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.f594a.getMeasuredState());
        } else {
            iM464k2 = 0;
        }
        int currentContentInsetEnd = getCurrentContentInsetEnd();
        int iMax5 = iMax3 + Math.max(currentContentInsetEnd, iM464k2);
        iArr[c] = Math.max(0, currentContentInsetEnd - iM464k2);
        if (m481t(this.f614x)) {
            iMax5 += m479r(this.f614x, i, iMax5, i2, 0, iArr);
            iMax = Math.max(iMax, m465l(this.f614x) + this.f614x.getMeasuredHeight());
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.f614x.getMeasuredState());
        }
        if (m481t(this.f602e)) {
            iMax5 += m479r(this.f602e, i, iMax5, i2, 0, iArr);
            iMax = Math.max(iMax, m465l(this.f602e) + this.f602e.getMeasuredHeight());
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.f602e.getMeasuredState());
        }
        int childCount = getChildCount();
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt = getChildAt(i4);
            if (((cj4) childAt.getLayoutParams()).f2304b == 0 && m481t(childAt)) {
                iMax5 += m479r(childAt, i, iMax5, i2, 0, iArr);
                int iMax6 = Math.max(iMax, m465l(childAt) + childAt.getMeasuredHeight());
                iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, childAt.getMeasuredState());
                iMax = iMax6;
            } else {
                iMax5 = iMax5;
            }
        }
        int i5 = iMax5;
        int i6 = this.f577G + this.f578H;
        int i7 = this.f575E + this.f576F;
        if (m481t(this.f596b)) {
            m479r(this.f596b, i, i5 + i7, i2, i6, iArr);
            int iM464k3 = m464k(this.f596b) + this.f596b.getMeasuredWidth();
            iM465l = m465l(this.f596b) + this.f596b.getMeasuredHeight();
            iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates, this.f596b.getMeasuredState());
            iMax2 = iM464k3;
        } else {
            iM465l = 0;
            iCombineMeasuredStates2 = iCombineMeasuredStates;
            iMax2 = 0;
        }
        if (m481t(this.f598c)) {
            iMax2 = Math.max(iMax2, m479r(this.f598c, i, i5 + i7, i2, i6 + iM465l, iArr));
            iM465l += m465l(this.f598c) + this.f598c.getMeasuredHeight();
            iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates2, this.f598c.getMeasuredState());
        }
        int iMax7 = Math.max(iMax, iM465l);
        int paddingRight = getPaddingRight() + getPaddingLeft() + i5 + iMax2;
        int paddingBottom = getPaddingBottom() + getPaddingTop() + iMax7;
        int iResolveSizeAndState = View.resolveSizeAndState(Math.max(paddingRight, getSuggestedMinimumWidth()), i, (-16777216) & iCombineMeasuredStates2);
        int iResolveSizeAndState2 = View.resolveSizeAndState(Math.max(paddingBottom, getSuggestedMinimumHeight()), i2, iCombineMeasuredStates2 << 16);
        if (!this.f607h0) {
            i3 = iResolveSizeAndState2;
            break;
        }
        int childCount2 = getChildCount();
        for (int i8 = 0; i8 < childCount2; i8++) {
            View childAt2 = getChildAt(i8);
            if (m481t(childAt2) && childAt2.getMeasuredWidth() > 0 && childAt2.getMeasuredHeight() > 0) {
                i3 = iResolveSizeAndState2;
                break;
            }
        }
        setMeasuredDimension(iResolveSizeAndState, i3);
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        MenuItem menuItemFindItem;
        if (!(parcelable instanceof ej4)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        ej4 ej4Var = (ej4) parcelable;
        super.onRestoreInstanceState(ej4Var.f6263a);
        ActionMenuView actionMenuView = this.f594a;
        kj2 kj2Var = actionMenuView != null ? actionMenuView.f545E : null;
        int i = ej4Var.f4439c;
        if (i != 0 && this.f603e0 != null && kj2Var != null && (menuItemFindItem = kj2Var.findItem(i)) != null) {
            menuItemFindItem.expandActionView();
        }
        if (ej4Var.f4440d) {
            RunnableC0022af runnableC0022af = this.f611l0;
            removeCallbacks(runnableC0022af);
            post(runnableC0022af);
        }
    }

    @Override // android.view.View
    public final void onRtlPropertiesChanged(int i) {
        super.onRtlPropertiesChanged(i);
        m469d();
        rr3 rr3Var = this.f579I;
        boolean z = i == 1;
        if (z == rr3Var.f14970g) {
            return;
        }
        rr3Var.f14970g = z;
        if (!rr3Var.f14971h) {
            rr3Var.f14964a = rr3Var.f14968e;
            rr3Var.f14965b = rr3Var.f14969f;
            return;
        }
        if (z) {
            int i2 = rr3Var.f14967d;
            if (i2 == Integer.MIN_VALUE) {
                i2 = rr3Var.f14968e;
            }
            rr3Var.f14964a = i2;
            int i3 = rr3Var.f14966c;
            if (i3 == Integer.MIN_VALUE) {
                i3 = rr3Var.f14969f;
            }
            rr3Var.f14965b = i3;
            return;
        }
        int i4 = rr3Var.f14966c;
        if (i4 == Integer.MIN_VALUE) {
            i4 = rr3Var.f14968e;
        }
        rr3Var.f14964a = i4;
        int i5 = rr3Var.f14967d;
        if (i5 == Integer.MIN_VALUE) {
            i5 = rr3Var.f14969f;
        }
        rr3Var.f14965b = i5;
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        rj2 rj2Var;
        ej4 ej4Var = new ej4(super.onSaveInstanceState());
        bj4 bj4Var = this.f603e0;
        if (bj4Var != null && (rj2Var = bj4Var.f1575b) != null) {
            ej4Var.f4439c = rj2Var.f14799a;
        }
        ej4Var.f4440d = m476o();
        return ej4Var;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f587Q = false;
        }
        if (!this.f587Q) {
            boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
            if (actionMasked == 0 && !zOnTouchEvent) {
                this.f587Q = true;
            }
        }
        if (actionMasked != 1 && actionMasked != 3) {
            return true;
        }
        this.f587Q = false;
        return true;
    }

    /* JADX INFO: renamed from: p */
    public final int m477p(View view, int i, int i2, int[] iArr) {
        cj4 cj4Var = (cj4) view.getLayoutParams();
        int i3 = ((ViewGroup.MarginLayoutParams) cj4Var).leftMargin - iArr[0];
        int iMax = Math.max(0, i3) + i;
        iArr[0] = Math.max(0, -i3);
        int iM473j = m473j(view, i2);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(iMax, iM473j, iMax + measuredWidth, view.getMeasuredHeight() + iM473j);
        return measuredWidth + ((ViewGroup.MarginLayoutParams) cj4Var).rightMargin + iMax;
    }

    /* JADX INFO: renamed from: q */
    public final int m478q(View view, int i, int i2, int[] iArr) {
        cj4 cj4Var = (cj4) view.getLayoutParams();
        int i3 = ((ViewGroup.MarginLayoutParams) cj4Var).rightMargin - iArr[1];
        int iMax = i - Math.max(0, i3);
        iArr[1] = Math.max(0, -i3);
        int iM473j = m473j(view, i2);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(iMax - measuredWidth, iM473j, iMax, view.getMeasuredHeight() + iM473j);
        return iMax - (measuredWidth + ((ViewGroup.MarginLayoutParams) cj4Var).leftMargin);
    }

    /* JADX INFO: renamed from: r */
    public final int m479r(View view, int i, int i2, int i3, int i4, int[] iArr) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int i5 = marginLayoutParams.leftMargin - iArr[0];
        int i6 = marginLayoutParams.rightMargin - iArr[1];
        int iMax = Math.max(0, i6) + Math.max(0, i5);
        iArr[0] = Math.max(0, -i5);
        iArr[1] = Math.max(0, -i6);
        view.measure(ViewGroup.getChildMeasureSpec(i, getPaddingRight() + getPaddingLeft() + iMax + i2, marginLayoutParams.width), ViewGroup.getChildMeasureSpec(i3, getPaddingBottom() + getPaddingTop() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + i4, marginLayoutParams.height));
        return view.getMeasuredWidth() + iMax;
    }

    @Override // p000.mj2
    public final void removeMenuProvider(fk2 fk2Var) {
        this.f592V.m8909b(fk2Var);
    }

    /* JADX INFO: renamed from: s */
    public final void m480s(View view, int i, int i2, int i3, int i4) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i, getPaddingRight() + getPaddingLeft() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i2, marginLayoutParams.width);
        int childMeasureSpec2 = ViewGroup.getChildMeasureSpec(i3, getPaddingBottom() + getPaddingTop() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin, marginLayoutParams.height);
        int mode = View.MeasureSpec.getMode(childMeasureSpec2);
        if (mode != 1073741824 && i4 >= 0) {
            if (mode != 0) {
                i4 = Math.min(View.MeasureSpec.getSize(childMeasureSpec2), i4);
            }
            childMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i4, 1073741824);
        }
        view.measure(childMeasureSpec, childMeasureSpec2);
    }

    public void setBackInvokedCallbackEnabled(boolean z) {
        if (this.f610k0 != z) {
            this.f610k0 = z;
            m483v();
        }
    }

    public void setCollapseContentDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            m468c();
        }
        C1433fb c1433fb = this.f613w;
        if (c1433fb != null) {
            c1433fb.setContentDescription(charSequence);
        }
    }

    public void setCollapseIcon(Drawable drawable) {
        if (drawable != null) {
            m468c();
            this.f613w.setImageDrawable(drawable);
        } else {
            C1433fb c1433fb = this.f613w;
            if (c1433fb != null) {
                c1433fb.setImageDrawable(this.f604f);
            }
        }
    }

    public void setCollapsible(boolean z) {
        this.f607h0 = z;
        requestLayout();
    }

    public void setContentInsetEndWithActions(int i) {
        if (i < 0) {
            i = Integer.MIN_VALUE;
        }
        if (i != this.f581K) {
            this.f581K = i;
            if (getNavigationIcon() != null) {
                requestLayout();
            }
        }
    }

    public void setContentInsetStartWithNavigation(int i) {
        if (i < 0) {
            i = Integer.MIN_VALUE;
        }
        if (i != this.f580J) {
            this.f580J = i;
            if (getNavigationIcon() != null) {
                requestLayout();
            }
        }
    }

    public void setLogo(Drawable drawable) {
        C1516hb c1516hb = this.f602e;
        if (drawable != null) {
            if (c1516hb == null) {
                this.f602e = new C1516hb(getContext(), null, 0);
            }
            if (!m475n(this.f602e)) {
                m467b(this.f602e, true);
            }
        } else if (c1516hb != null && m475n(c1516hb)) {
            removeView(this.f602e);
            this.f590T.remove(this.f602e);
        }
        C1516hb c1516hb2 = this.f602e;
        if (c1516hb2 != null) {
            c1516hb2.setImageDrawable(drawable);
        }
    }

    public void setLogoDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence) && this.f602e == null) {
            this.f602e = new C1516hb(getContext(), null, 0);
        }
        C1516hb c1516hb = this.f602e;
        if (c1516hb != null) {
            c1516hb.setContentDescription(charSequence);
        }
    }

    public void setNavigationContentDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            m472g();
        }
        C1433fb c1433fb = this.f600d;
        if (c1433fb != null) {
            c1433fb.setContentDescription(charSequence);
            w95.m10960v(this.f600d, charSequence);
        }
    }

    public void setNavigationIcon(Drawable drawable) {
        if (drawable != null) {
            m472g();
            if (!m475n(this.f600d)) {
                m467b(this.f600d, true);
            }
        } else {
            C1433fb c1433fb = this.f600d;
            if (c1433fb != null && m475n(c1433fb)) {
                removeView(this.f600d);
                this.f590T.remove(this.f600d);
            }
        }
        C1433fb c1433fb2 = this.f600d;
        if (c1433fb2 != null) {
            c1433fb2.setImageDrawable(drawable);
        }
    }

    public void setNavigationOnClickListener(View.OnClickListener onClickListener) {
        m472g();
        this.f600d.setOnClickListener(onClickListener);
    }

    public void setOnMenuItemClickListener(dj4 dj4Var) {
        this.f595a0 = dj4Var;
    }

    public void setOverflowIcon(Drawable drawable) {
        m470e();
        this.f594a.setOverflowIcon(drawable);
    }

    public void setPopupTheme(int i) {
        if (this.f616z != i) {
            this.f616z = i;
            if (i == 0) {
                this.f615y = getContext();
            } else {
                this.f615y = new ContextThemeWrapper(getContext(), i);
            }
        }
    }

    public void setSubtitle(CharSequence charSequence) {
        boolean zIsEmpty = TextUtils.isEmpty(charSequence);
        C2408kc c2408kc = this.f598c;
        if (!zIsEmpty) {
            if (c2408kc == null) {
                Context context = getContext();
                C2408kc c2408kc2 = new C2408kc(context, null);
                this.f598c = c2408kc2;
                c2408kc2.setSingleLine();
                this.f598c.setEllipsize(TextUtils.TruncateAt.END);
                int i = this.f572B;
                if (i != 0) {
                    this.f598c.setTextAppearance(context, i);
                }
                ColorStateList colorStateList = this.f586P;
                if (colorStateList != null) {
                    this.f598c.setTextColor(colorStateList);
                }
            }
            if (!m475n(this.f598c)) {
                m467b(this.f598c, true);
            }
        } else if (c2408kc != null && m475n(c2408kc)) {
            removeView(this.f598c);
            this.f590T.remove(this.f598c);
        }
        C2408kc c2408kc3 = this.f598c;
        if (c2408kc3 != null) {
            c2408kc3.setText(charSequence);
        }
        this.f584N = charSequence;
    }

    public void setSubtitleTextColor(ColorStateList colorStateList) {
        this.f586P = colorStateList;
        C2408kc c2408kc = this.f598c;
        if (c2408kc != null) {
            c2408kc.setTextColor(colorStateList);
        }
    }

    public void setTitle(CharSequence charSequence) {
        boolean zIsEmpty = TextUtils.isEmpty(charSequence);
        C2408kc c2408kc = this.f596b;
        if (!zIsEmpty) {
            if (c2408kc == null) {
                Context context = getContext();
                C2408kc c2408kc2 = new C2408kc(context, null);
                this.f596b = c2408kc2;
                c2408kc2.setSingleLine();
                this.f596b.setEllipsize(TextUtils.TruncateAt.END);
                int i = this.f571A;
                if (i != 0) {
                    this.f596b.setTextAppearance(context, i);
                }
                ColorStateList colorStateList = this.f585O;
                if (colorStateList != null) {
                    this.f596b.setTextColor(colorStateList);
                }
            }
            if (!m475n(this.f596b)) {
                m467b(this.f596b, true);
            }
        } else if (c2408kc != null && m475n(c2408kc)) {
            removeView(this.f596b);
            this.f590T.remove(this.f596b);
        }
        C2408kc c2408kc3 = this.f596b;
        if (c2408kc3 != null) {
            c2408kc3.setText(charSequence);
        }
        this.f583M = charSequence;
    }

    public void setTitleMarginBottom(int i) {
        this.f578H = i;
        requestLayout();
    }

    public void setTitleMarginEnd(int i) {
        this.f576F = i;
        requestLayout();
    }

    public void setTitleMarginStart(int i) {
        this.f575E = i;
        requestLayout();
    }

    public void setTitleMarginTop(int i) {
        this.f577G = i;
        requestLayout();
    }

    public void setTitleTextColor(ColorStateList colorStateList) {
        this.f585O = colorStateList;
        C2408kc c2408kc = this.f596b;
        if (c2408kc != null) {
            c2408kc.setTextColor(colorStateList);
        }
    }

    /* JADX INFO: renamed from: t */
    public final boolean m481t(View view) {
        return (view == null || view.getParent() != this || view.getVisibility() == 8) ? false : true;
    }

    /* JADX INFO: renamed from: u */
    public final boolean m482u() {
        C2643p5 c2643p5;
        ActionMenuView actionMenuView = this.f594a;
        return (actionMenuView == null || (c2643p5 = actionMenuView.f549I) == null || !c2643p5.m8739l()) ? false : true;
    }

    /* JADX INFO: renamed from: v */
    public final void m483v() {
        OnBackInvokedDispatcher onBackInvokedDispatcher;
        if (Build.VERSION.SDK_INT >= 33) {
            OnBackInvokedDispatcher onBackInvokedDispatcherM389a = aj4.m389a(this);
            bj4 bj4Var = this.f603e0;
            int i = 0;
            boolean z = (bj4Var == null || bj4Var.f1575b == null || onBackInvokedDispatcherM389a == null || !isAttachedToWindow() || !this.f610k0) ? false : true;
            if (z && this.f609j0 == null) {
                if (this.f608i0 == null) {
                    this.f608i0 = aj4.m390b(new zi4(this, i));
                }
                aj4.m391c(onBackInvokedDispatcherM389a, this.f608i0);
                this.f609j0 = onBackInvokedDispatcherM389a;
                return;
            }
            if (z || (onBackInvokedDispatcher = this.f609j0) == null) {
                return;
            }
            aj4.m392d(onBackInvokedDispatcher, this.f608i0);
            this.f609j0 = null;
        }
    }

    public void setSubtitleTextColor(int i) {
        setSubtitleTextColor(ColorStateList.valueOf(i));
    }

    public void setTitleTextColor(int i) {
        setTitleTextColor(ColorStateList.valueOf(i));
    }

    public void setCollapseContentDescription(int i) {
        setCollapseContentDescription(i != 0 ? getContext().getText(i) : null);
    }

    public void setCollapseIcon(int i) {
        setCollapseIcon(vx5.m10766e(getContext(), i));
    }

    public void setNavigationContentDescription(int i) {
        setNavigationContentDescription(i != 0 ? getContext().getText(i) : null);
    }

    @Override // android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return m463i(layoutParams);
    }

    public void setLogoDescription(int i) {
        setLogoDescription(getContext().getText(i));
    }

    public void setNavigationIcon(int i) {
        setNavigationIcon(vx5.m10766e(getContext(), i));
    }

    public void setLogo(int i) {
        setLogo(vx5.m10766e(getContext(), i));
    }

    public void setSubtitle(int i) {
        setSubtitle(getContext().getText(i));
    }

    public void setTitle(int i) {
        setTitle(getContext().getText(i));
    }

    public Toolbar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C1261R.attr.toolbarStyle);
    }

    public Toolbar(Context context) {
        this(context, null);
    }
}
