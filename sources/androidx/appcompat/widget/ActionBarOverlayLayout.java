package androidx.appcompat.widget;

import android.R;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.Window;
import android.view.WindowInsets;
import android.widget.OverScroller;
import com.zen.music.zenmusic.C1261R;
import java.util.WeakHashMap;
import p000.C0509c5;
import p000.C0522cg;
import p000.C1300d5;
import p000.C2643p5;
import p000.C3073z4;
import p000.InterfaceC0459b5;
import p000.RunnableC0007a5;
import p000.bj4;
import p000.cs2;
import p000.cs4;
import p000.cw4;
import p000.dk2;
import p000.ds2;
import p000.es2;
import p000.fw4;
import p000.gv4;
import p000.ij4;
import p000.jx1;
import p000.kj2;
import p000.mv4;
import p000.nv4;
import p000.ov4;
import p000.pv4;
import p000.qh0;
import p000.qv4;
import p000.rv4;
import p000.sv4;
import p000.tv4;
import p000.vr4;
import p000.vx5;
import p000.xs4;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public class ActionBarOverlayLayout extends ViewGroup implements cs2, ds2 {

    /* JADX INFO: renamed from: R */
    public static final int[] f514R = {C1261R.attr.actionBarSize, R.attr.windowContentOverlay};

    /* JADX INFO: renamed from: S */
    public static final fw4 f515S;

    /* JADX INFO: renamed from: T */
    public static final Rect f516T;

    /* JADX INFO: renamed from: A */
    public int f517A;

    /* JADX INFO: renamed from: B */
    public final Rect f518B;

    /* JADX INFO: renamed from: C */
    public final Rect f519C;

    /* JADX INFO: renamed from: D */
    public final Rect f520D;

    /* JADX INFO: renamed from: E */
    public final Rect f521E;

    /* JADX INFO: renamed from: F */
    public fw4 f522F;

    /* JADX INFO: renamed from: G */
    public fw4 f523G;

    /* JADX INFO: renamed from: H */
    public fw4 f524H;

    /* JADX INFO: renamed from: I */
    public fw4 f525I;

    /* JADX INFO: renamed from: J */
    public InterfaceC0459b5 f526J;

    /* JADX INFO: renamed from: K */
    public OverScroller f527K;

    /* JADX INFO: renamed from: L */
    public ViewPropertyAnimator f528L;

    /* JADX INFO: renamed from: M */
    public final C3073z4 f529M;

    /* JADX INFO: renamed from: N */
    public final RunnableC0007a5 f530N;

    /* JADX INFO: renamed from: O */
    public final RunnableC0007a5 f531O;

    /* JADX INFO: renamed from: P */
    public final es2 f532P;

    /* JADX INFO: renamed from: Q */
    public final C1300d5 f533Q;

    /* JADX INFO: renamed from: a */
    public int f534a;

    /* JADX INFO: renamed from: b */
    public int f535b;

    /* JADX INFO: renamed from: c */
    public ContentFrameLayout f536c;

    /* JADX INFO: renamed from: d */
    public ActionBarContainer f537d;

    /* JADX INFO: renamed from: e */
    public qh0 f538e;

    /* JADX INFO: renamed from: f */
    public Drawable f539f;

    /* JADX INFO: renamed from: v */
    public boolean f540v;

    /* JADX INFO: renamed from: w */
    public boolean f541w;

    /* JADX INFO: renamed from: x */
    public boolean f542x;

    /* JADX INFO: renamed from: y */
    public boolean f543y;

    /* JADX INFO: renamed from: z */
    public int f544z;

    static {
        tv4 nv4Var;
        int i = Build.VERSION.SDK_INT;
        if (i >= 36) {
            nv4Var = new sv4();
        } else if (i >= 35) {
            nv4Var = new rv4();
        } else if (i >= 34) {
            nv4Var = new qv4();
        } else if (i >= 31) {
            nv4Var = new pv4();
        } else if (i >= 30) {
            nv4Var = new ov4();
        } else {
            nv4Var = i >= 29 ? new nv4() : new mv4();
        }
        nv4Var.mo7585e(jx1.m6611a(0, 1, 0, 1));
        f515S = nv4Var.mo7583b();
        f516T = new Rect();
    }

    public ActionBarOverlayLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f535b = 0;
        this.f518B = new Rect();
        this.f519C = new Rect();
        this.f520D = new Rect();
        this.f521E = new Rect();
        new Rect();
        new Rect();
        new Rect();
        new Rect();
        fw4 fw4Var = fw4.f5431b;
        this.f522F = fw4Var;
        this.f523G = fw4Var;
        this.f524H = fw4Var;
        this.f525I = fw4Var;
        this.f529M = new C3073z4(this, 0);
        this.f530N = new RunnableC0007a5(this, 0);
        this.f531O = new RunnableC0007a5(this, 1);
        m451c(context);
        this.f532P = new es2();
        C1300d5 c1300d5 = new C1300d5(context);
        c1300d5.setWillNotDraw(true);
        this.f533Q = c1300d5;
        addView(c1300d5);
    }

    /* JADX INFO: renamed from: a */
    public static boolean m449a(View view, Rect rect, boolean z) {
        boolean z2;
        C0509c5 c0509c5 = (C0509c5) view.getLayoutParams();
        int i = ((ViewGroup.MarginLayoutParams) c0509c5).leftMargin;
        int i2 = rect.left;
        if (i != i2) {
            ((ViewGroup.MarginLayoutParams) c0509c5).leftMargin = i2;
            z2 = true;
        } else {
            z2 = false;
        }
        int i3 = ((ViewGroup.MarginLayoutParams) c0509c5).topMargin;
        int i4 = rect.top;
        if (i3 != i4) {
            ((ViewGroup.MarginLayoutParams) c0509c5).topMargin = i4;
            z2 = true;
        }
        int i5 = ((ViewGroup.MarginLayoutParams) c0509c5).rightMargin;
        int i6 = rect.right;
        if (i5 != i6) {
            ((ViewGroup.MarginLayoutParams) c0509c5).rightMargin = i6;
            z2 = true;
        }
        if (z) {
            int i7 = ((ViewGroup.MarginLayoutParams) c0509c5).bottomMargin;
            int i8 = rect.bottom;
            if (i7 != i8) {
                ((ViewGroup.MarginLayoutParams) c0509c5).bottomMargin = i8;
                return true;
            }
        }
        return z2;
    }

    /* JADX INFO: renamed from: b */
    public final void m450b() {
        removeCallbacks(this.f530N);
        removeCallbacks(this.f531O);
        ViewPropertyAnimator viewPropertyAnimator = this.f528L;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m451c(Context context) {
        TypedArray typedArrayObtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(f514R);
        this.f534a = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(1);
        this.f539f = drawable;
        setWillNotDraw(drawable == null);
        typedArrayObtainStyledAttributes.recycle();
        this.f527K = new OverScroller(context);
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof C0509c5;
    }

    /* JADX INFO: renamed from: d */
    public final void m452d(int i) {
        m453e();
        if (i == 2) {
            ((ij4) this.f538e).getClass();
            Log.i("ToolbarWidgetWrapper", "Progress display unsupported");
        } else if (i == 5) {
            ((ij4) this.f538e).getClass();
            Log.i("ToolbarWidgetWrapper", "Progress display unsupported");
        } else {
            if (i != 109) {
                return;
            }
            setOverlayMode(true);
        }
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        int translationY;
        super.draw(canvas);
        if (this.f539f != null) {
            if (this.f537d.getVisibility() == 0) {
                translationY = (int) (this.f537d.getTranslationY() + this.f537d.getBottom() + 0.5f);
            } else {
                translationY = 0;
            }
            this.f539f.setBounds(0, translationY, getWidth(), this.f539f.getIntrinsicHeight() + translationY);
            this.f539f.draw(canvas);
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m453e() {
        qh0 wrapper;
        if (this.f536c == null) {
            this.f536c = (ContentFrameLayout) findViewById(C1261R.id.action_bar_activity_content);
            this.f537d = (ActionBarContainer) findViewById(C1261R.id.action_bar_container);
            KeyEvent.Callback callbackFindViewById = findViewById(C1261R.id.action_bar);
            if (callbackFindViewById instanceof qh0) {
                wrapper = (qh0) callbackFindViewById;
            } else {
                if (!(callbackFindViewById instanceof Toolbar)) {
                    C0522cg.m1953m("Can't make a decor toolbar out of ".concat(callbackFindViewById.getClass().getSimpleName()));
                    return;
                }
                wrapper = ((Toolbar) callbackFindViewById).getWrapper();
            }
            this.f538e = wrapper;
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m454f(Menu menu, dk2 dk2Var) {
        m453e();
        ij4 ij4Var = (ij4) this.f538e;
        Toolbar toolbar = ij4Var.f7248a;
        if (ij4Var.f7260m == null) {
            ij4Var.f7260m = new C2643p5(toolbar.getContext());
        }
        C2643p5 c2643p5 = ij4Var.f7260m;
        c2643p5.f13156e = dk2Var;
        kj2 kj2Var = (kj2) menu;
        if (kj2Var == null && toolbar.f594a == null) {
            return;
        }
        toolbar.m471f();
        kj2 kj2Var2 = toolbar.f594a.f545E;
        if (kj2Var2 == kj2Var) {
            return;
        }
        if (kj2Var2 != null) {
            kj2Var2.m6838r(toolbar.f601d0);
            kj2Var2.m6838r(toolbar.f603e0);
        }
        if (toolbar.f603e0 == null) {
            toolbar.f603e0 = new bj4(toolbar);
        }
        c2643p5.f13145F = true;
        Context context = toolbar.f615y;
        if (kj2Var != null) {
            kj2Var.m6830b(c2643p5, context);
            kj2Var.m6830b(toolbar.f603e0, toolbar.f615y);
        } else {
            c2643p5.mo1502i(context, null);
            toolbar.f603e0.mo1502i(toolbar.f615y, null);
            c2643p5.mo1269f();
            toolbar.f603e0.mo1269f();
        }
        toolbar.f594a.setPopupTheme(toolbar.f616z);
        toolbar.f594a.setPresenter(c2643p5);
        toolbar.f601d0 = c2643p5;
        toolbar.m483v();
    }

    @Override // android.view.View
    public final boolean fitSystemWindows(Rect rect) {
        return super.fitSystemWindows(rect);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new C0509c5(-1, -1);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new C0509c5(getContext(), attributeSet);
    }

    public int getActionBarHideOffset() {
        ActionBarContainer actionBarContainer = this.f537d;
        if (actionBarContainer != null) {
            return -((int) actionBarContainer.getTranslationY());
        }
        return 0;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        es2 es2Var = this.f532P;
        return es2Var.f4562b | es2Var.f4561a;
    }

    public CharSequence getTitle() {
        m453e();
        return ((ij4) this.f538e).f7248a.getTitle();
    }

    @Override // android.view.View
    public final WindowInsets onApplyWindowInsets(WindowInsets windowInsets) {
        m453e();
        fw4 fw4VarM3969c = fw4.m3969c(windowInsets, this);
        cw4 cw4Var = fw4VarM3969c.f5432a;
        boolean zM449a = m449a(this.f537d, new Rect(cw4Var.mo2812l().f8770a, cw4Var.mo2812l().f8771b, cw4Var.mo2812l().f8772c, cw4Var.mo2812l().f8773d), false);
        WeakHashMap weakHashMap = cs4.f3237a;
        Rect rect = this.f518B;
        vr4.m10715b(this, fw4VarM3969c, rect);
        fw4 fw4VarMo2814p = cw4Var.mo2814p(rect.left, rect.top, rect.right, rect.bottom);
        this.f522F = fw4VarMo2814p;
        boolean z = true;
        if (!this.f523G.equals(fw4VarMo2814p)) {
            this.f523G = this.f522F;
            zM449a = true;
        }
        Rect rect2 = this.f519C;
        if (rect2.equals(rect)) {
            z = zM449a;
        } else {
            rect2.set(rect);
        }
        if (z) {
            requestLayout();
        }
        return cw4Var.mo2804a().f5432a.mo2806c().f5432a.mo2805b().m3970b();
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        m451c(getContext());
        WeakHashMap weakHashMap = cs4.f3237a;
        requestApplyInsets();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        m450b();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int childCount = getChildCount();
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            if (childAt.getVisibility() != 8) {
                C0509c5 c0509c5 = (C0509c5) childAt.getLayoutParams();
                int measuredWidth = childAt.getMeasuredWidth();
                int measuredHeight = childAt.getMeasuredHeight();
                int i6 = ((ViewGroup.MarginLayoutParams) c0509c5).leftMargin + paddingLeft;
                int i7 = ((ViewGroup.MarginLayoutParams) c0509c5).topMargin + paddingTop;
                childAt.layout(i6, i7, measuredWidth + i6, measuredHeight + i7);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:24:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:25:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:27:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:28:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:30:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:31:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:33:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:34:0x0104  */
    /* JADX WARN: Code duplicated, block: B:36:0x0108  */
    /* JADX WARN: Code duplicated, block: B:37:0x010e  */
    /* JADX WARN: Code duplicated, block: B:39:0x0112  */
    /* JADX WARN: Code duplicated, block: B:40:0x0118  */
    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int measuredHeight;
        fw4 fw4Var;
        int i3;
        tv4 mv4Var;
        m453e();
        measureChildWithMargins(this.f537d, i, 0, i2, 0);
        C0509c5 c0509c5 = (C0509c5) this.f537d.getLayoutParams();
        int iMax = Math.max(0, this.f537d.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) c0509c5).leftMargin + ((ViewGroup.MarginLayoutParams) c0509c5).rightMargin);
        int iMax2 = Math.max(0, this.f537d.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) c0509c5).topMargin + ((ViewGroup.MarginLayoutParams) c0509c5).bottomMargin);
        int iCombineMeasuredStates = View.combineMeasuredStates(0, this.f537d.getMeasuredState());
        WeakHashMap weakHashMap = cs4.f3237a;
        boolean z = (getWindowSystemUiVisibility() & 256) != 0;
        if (z) {
            measuredHeight = this.f534a;
            if (this.f541w && this.f537d.getTabContainer() != null) {
                measuredHeight += this.f534a;
            }
        } else {
            measuredHeight = this.f537d.getVisibility() != 8 ? this.f537d.getMeasuredHeight() : 0;
        }
        Rect rect = this.f518B;
        Rect rect2 = this.f520D;
        rect2.set(rect);
        this.f524H = this.f522F;
        if (this.f540v || z) {
            jx1 jx1VarM6611a = jx1.m6611a(this.f524H.f5432a.mo2812l().f8770a, this.f524H.f5432a.mo2812l().f8771b + measuredHeight, this.f524H.f5432a.mo2812l().f8772c, this.f524H.f5432a.mo2812l().f8773d);
            fw4Var = this.f524H;
            i3 = Build.VERSION.SDK_INT;
            if (i3 >= 36) {
                mv4Var = new sv4(fw4Var);
            } else if (i3 >= 35) {
                mv4Var = new rv4(fw4Var);
            } else if (i3 >= 34) {
                mv4Var = new qv4(fw4Var);
            } else if (i3 >= 31) {
                mv4Var = new pv4(fw4Var);
            } else if (i3 >= 30) {
                mv4Var = new ov4(fw4Var);
            } else if (i3 >= 29) {
                mv4Var = new nv4(fw4Var);
            } else {
                mv4Var = new mv4(fw4Var);
            }
            mv4Var.mo7585e(jx1VarM6611a);
            this.f524H = mv4Var.mo7583b();
        } else {
            C1300d5 c1300d5 = this.f533Q;
            fw4 fw4Var2 = f515S;
            Rect rect3 = this.f521E;
            vr4.m10715b(c1300d5, fw4Var2, rect3);
            if (rect3.equals(f516T)) {
                jx1 jx1VarM6611a2 = jx1.m6611a(this.f524H.f5432a.mo2812l().f8770a, this.f524H.f5432a.mo2812l().f8771b + measuredHeight, this.f524H.f5432a.mo2812l().f8772c, this.f524H.f5432a.mo2812l().f8773d);
                fw4Var = this.f524H;
                i3 = Build.VERSION.SDK_INT;
                if (i3 >= 36) {
                    mv4Var = new sv4(fw4Var);
                } else if (i3 >= 35) {
                    mv4Var = new rv4(fw4Var);
                } else if (i3 >= 34) {
                    mv4Var = new qv4(fw4Var);
                } else if (i3 >= 31) {
                    mv4Var = new pv4(fw4Var);
                } else if (i3 >= 30) {
                    mv4Var = new ov4(fw4Var);
                } else if (i3 >= 29) {
                    mv4Var = new nv4(fw4Var);
                } else {
                    mv4Var = new mv4(fw4Var);
                }
                mv4Var.mo7585e(jx1VarM6611a2);
                this.f524H = mv4Var.mo7583b();
            } else {
                rect2.top += measuredHeight;
                rect2.bottom = rect2.bottom;
                this.f524H = this.f524H.f5432a.mo2814p(0, measuredHeight, 0, 0);
            }
        }
        m449a(this.f536c, rect2, true);
        if (!this.f525I.equals(this.f524H)) {
            fw4 fw4Var3 = this.f524H;
            this.f525I = fw4Var3;
            cs4.m2769b(this.f536c, fw4Var3);
        }
        measureChildWithMargins(this.f536c, i, 0, i2, 0);
        C0509c5 c0509c6 = (C0509c5) this.f536c.getLayoutParams();
        int iMax3 = Math.max(iMax, this.f536c.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) c0509c6).leftMargin + ((ViewGroup.MarginLayoutParams) c0509c6).rightMargin);
        int iMax4 = Math.max(iMax2, this.f536c.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) c0509c6).topMargin + ((ViewGroup.MarginLayoutParams) c0509c6).bottomMargin);
        int iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates, this.f536c.getMeasuredState());
        setMeasuredDimension(View.resolveSizeAndState(Math.max(getPaddingRight() + getPaddingLeft() + iMax3, getSuggestedMinimumWidth()), i, iCombineMeasuredStates2), View.resolveSizeAndState(Math.max(getPaddingBottom() + getPaddingTop() + iMax4, getSuggestedMinimumHeight()), i2, iCombineMeasuredStates2 << 16));
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedFling(View view, float f, float f2, boolean z) {
        if (!this.f542x || !z) {
            return false;
        }
        this.f527K.fling(0, 0, 0, (int) f2, 0, 0, Integer.MIN_VALUE, Integer.MAX_VALUE);
        if (this.f527K.getFinalY() > this.f537d.getHeight()) {
            m450b();
            this.f531O.run();
        } else {
            m450b();
            this.f530N.run();
        }
        this.f543y = true;
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedPreFling(View view, float f, float f2) {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScroll(View view, int i, int i2, int i3, int i4) {
        int i5 = this.f544z + i2;
        this.f544z = i5;
        setActionBarHideOffset(i5);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScrollAccepted(View view, View view2, int i) {
        gv4 gv4Var;
        xs4 xs4Var;
        this.f532P.f4561a = i;
        this.f544z = getActionBarHideOffset();
        m450b();
        InterfaceC0459b5 interfaceC0459b5 = this.f526J;
        if (interfaceC0459b5 == null || (xs4Var = (gv4Var = (gv4) interfaceC0459b5).f6200t) == null) {
            return;
        }
        xs4Var.m11390a();
        gv4Var.f6200t = null;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onStartNestedScroll(View view, View view2, int i) {
        if ((i & 2) == 0 || this.f537d.getVisibility() != 0) {
            return false;
        }
        return this.f542x;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onStopNestedScroll(View view) {
        if (!this.f542x || this.f543y) {
            return;
        }
        if (this.f544z <= this.f537d.getHeight()) {
            m450b();
            postDelayed(this.f530N, 600L);
        } else {
            m450b();
            postDelayed(this.f531O, 600L);
        }
    }

    @Override // android.view.View
    public final void onWindowSystemUiVisibilityChanged(int i) {
        super.onWindowSystemUiVisibilityChanged(i);
        m453e();
        int i2 = this.f517A ^ i;
        this.f517A = i;
        boolean z = (i & 4) == 0;
        boolean z2 = (i & 256) != 0;
        InterfaceC0459b5 interfaceC0459b5 = this.f526J;
        if (interfaceC0459b5 != null) {
            gv4 gv4Var = (gv4) interfaceC0459b5;
            gv4Var.f6195o = !z2;
            if (z || !z2) {
                if (gv4Var.f6197q) {
                    gv4Var.f6197q = false;
                    gv4Var.m4338y(true);
                }
            } else if (!gv4Var.f6197q) {
                gv4Var.f6197q = true;
                gv4Var.m4338y(true);
            }
        }
        if ((i2 & 256) == 0 || this.f526J == null) {
            return;
        }
        WeakHashMap weakHashMap = cs4.f3237a;
        requestApplyInsets();
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
        this.f535b = i;
        InterfaceC0459b5 interfaceC0459b5 = this.f526J;
        if (interfaceC0459b5 != null) {
            ((gv4) interfaceC0459b5).f6194n = i;
        }
    }

    public void setActionBarHideOffset(int i) {
        m450b();
        this.f537d.setTranslationY(-Math.max(0, Math.min(i, this.f537d.getHeight())));
    }

    public void setActionBarVisibilityCallback(InterfaceC0459b5 interfaceC0459b5) {
        this.f526J = interfaceC0459b5;
        if (getWindowToken() != null) {
            ((gv4) this.f526J).f6194n = this.f535b;
            int i = this.f517A;
            if (i != 0) {
                onWindowSystemUiVisibilityChanged(i);
                WeakHashMap weakHashMap = cs4.f3237a;
                requestApplyInsets();
            }
        }
    }

    public void setHasNonEmbeddedTabs(boolean z) {
        this.f541w = z;
    }

    public void setHideOnContentScrollEnabled(boolean z) {
        if (z != this.f542x) {
            this.f542x = z;
            if (z) {
                return;
            }
            m450b();
            setActionBarHideOffset(0);
        }
    }

    public void setIcon(int i) {
        m453e();
        ij4 ij4Var = (ij4) this.f538e;
        ij4Var.f7251d = i != 0 ? vx5.m10766e(ij4Var.f7248a.getContext(), i) : null;
        ij4Var.m4951c();
    }

    public void setLogo(int i) {
        m453e();
        ij4 ij4Var = (ij4) this.f538e;
        ij4Var.f7252e = i != 0 ? vx5.m10766e(ij4Var.f7248a.getContext(), i) : null;
        ij4Var.m4951c();
    }

    public void setOverlayMode(boolean z) {
        this.f540v = z;
    }

    public void setWindowCallback(Window.Callback callback) {
        m453e();
        ((ij4) this.f538e).f7258k = callback;
    }

    public void setWindowTitle(CharSequence charSequence) {
        m453e();
        ij4 ij4Var = (ij4) this.f538e;
        if (ij4Var.f7254g) {
            return;
        }
        Toolbar toolbar = ij4Var.f7248a;
        ij4Var.f7255h = charSequence;
        if ((ij4Var.f7249b & 8) != 0) {
            toolbar.setTitle(charSequence);
            if (ij4Var.f7254g) {
                cs4.m2777j(toolbar.getRootView(), charSequence);
            }
        }
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    @Override // p000.cs2
    public final void onNestedPreScroll(View view, int i, int i2, int[] iArr, int i3) {
    }

    @Override // p000.cs2
    public final void onNestedScroll(View view, int i, int i2, int i3, int i4, int i5) {
        if (i5 == 0) {
            onNestedScroll(view, i, i2, i3, i4);
        }
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new C0509c5(layoutParams);
    }

    @Override // p000.ds2
    public final void onNestedScroll(View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        onNestedScroll(view, i, i2, i3, i4, i5);
    }

    @Override // p000.cs2
    public final boolean onStartNestedScroll(View view, View view2, int i, int i2) {
        return i2 == 0 && onStartNestedScroll(view, view2, i);
    }

    public void setShowingForActionMode(boolean z) {
    }

    public void setUiOptions(int i) {
    }

    public void setIcon(Drawable drawable) {
        m453e();
        ij4 ij4Var = (ij4) this.f538e;
        ij4Var.f7251d = drawable;
        ij4Var.m4951c();
    }

    @Override // p000.cs2
    public final void onNestedScrollAccepted(View view, View view2, int i, int i2) {
        if (i2 == 0) {
            onNestedScrollAccepted(view, view2, i);
        }
    }

    @Override // p000.cs2
    public final void onStopNestedScroll(View view, int i) {
        if (i == 0) {
            onStopNestedScroll(view);
        }
    }

    public ActionBarOverlayLayout(Context context) {
        this(context, null);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedPreScroll(View view, int i, int i2, int[] iArr) {
    }
}
