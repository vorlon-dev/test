package androidx.core.widget;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.os.Build;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.FocusFinder;
import android.view.InputDevice;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.AnimationUtils;
import android.widget.EdgeEffect;
import android.widget.FrameLayout;
import android.widget.OverScroller;
import com.google.firebase.firestore.FirebaseFirestoreSettings;
import com.zen.music.zenmusic.C1261R;
import java.util.ArrayList;
import java.util.Map;
import java.util.Objects;
import java.util.WeakHashMap;
import p000.AbstractC3025y2;
import p000.C0522cg;
import p000.as2;
import p000.bs2;
import p000.cq0;
import p000.cs4;
import p000.dr4;
import p000.ds2;
import p000.ds4;
import p000.er4;
import p000.es2;
import p000.fu3;
import p000.gk5;
import p000.gr3;
import p000.sm0;
import p000.wp0;
import p000.yr2;
import p000.zr2;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public class NestedScrollView extends FrameLayout implements ds2 {

    /* JADX INFO: renamed from: R */
    public static final float f640R = (float) (Math.log(0.78d) / Math.log(0.9d));

    /* JADX INFO: renamed from: S */
    public static final yr2 f641S = new yr2();

    /* JADX INFO: renamed from: T */
    public static final int[] f642T = {R.attr.fillViewport};

    /* JADX INFO: renamed from: A */
    public boolean f643A;

    /* JADX INFO: renamed from: B */
    public VelocityTracker f644B;

    /* JADX INFO: renamed from: C */
    public boolean f645C;

    /* JADX INFO: renamed from: D */
    public boolean f646D;

    /* JADX INFO: renamed from: E */
    public final int f647E;

    /* JADX INFO: renamed from: F */
    public final int f648F;

    /* JADX INFO: renamed from: G */
    public final int f649G;

    /* JADX INFO: renamed from: H */
    public int f650H;

    /* JADX INFO: renamed from: I */
    public final int[] f651I;

    /* JADX INFO: renamed from: J */
    public final int[] f652J;

    /* JADX INFO: renamed from: K */
    public int f653K;

    /* JADX INFO: renamed from: L */
    public int f654L;

    /* JADX INFO: renamed from: M */
    public as2 f655M;

    /* JADX INFO: renamed from: N */
    public final es2 f656N;

    /* JADX INFO: renamed from: O */
    public final bs2 f657O;

    /* JADX INFO: renamed from: P */
    public float f658P;

    /* JADX INFO: renamed from: Q */
    public final sm0 f659Q;

    /* JADX INFO: renamed from: a */
    public final float f660a;

    /* JADX INFO: renamed from: b */
    public long f661b;

    /* JADX INFO: renamed from: c */
    public final Rect f662c;

    /* JADX INFO: renamed from: d */
    public final OverScroller f663d;

    /* JADX INFO: renamed from: e */
    public final EdgeEffect f664e;

    /* JADX INFO: renamed from: f */
    public final EdgeEffect f665f;

    /* JADX INFO: renamed from: v */
    public fu3 f666v;

    /* JADX INFO: renamed from: w */
    public int f667w;

    /* JADX INFO: renamed from: x */
    public boolean f668x;

    /* JADX INFO: renamed from: y */
    public boolean f669y;

    /* JADX INFO: renamed from: z */
    public View f670z;

    public NestedScrollView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f662c = new Rect();
        this.f668x = true;
        this.f669y = false;
        this.f670z = null;
        this.f643A = false;
        this.f646D = true;
        this.f650H = -1;
        this.f651I = new int[2];
        this.f652J = new int[2];
        this.f659Q = new sm0(getContext(), new gr3(this, 17));
        int i2 = Build.VERSION.SDK_INT;
        this.f664e = i2 >= 31 ? wp0.m11051a(context, attributeSet) : new EdgeEffect(context);
        this.f665f = i2 >= 31 ? wp0.m11051a(context, attributeSet) : new EdgeEffect(context);
        this.f660a = context.getResources().getDisplayMetrics().density * 160.0f * 386.0878f * 0.84f;
        this.f663d = new OverScroller(getContext());
        setFocusable(true);
        setDescendantFocusability(FirebaseFirestoreSettings.DEFAULT_GRPC_FLOW_CONTROL_WINDOW);
        setWillNotDraw(false);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        this.f647E = viewConfiguration.getScaledTouchSlop();
        this.f648F = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f649G = viewConfiguration.getScaledMaximumFlingVelocity();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f642T, i, 0);
        setFillViewport(typedArrayObtainStyledAttributes.getBoolean(0, false));
        typedArrayObtainStyledAttributes.recycle();
        this.f656N = new es2();
        this.f657O = new bs2(this);
        setNestedScrollingEnabled(true);
        cs4.m2776i(this, f641S);
    }

    /* JADX INFO: renamed from: g */
    public static boolean m507g(View view, NestedScrollView nestedScrollView) {
        if (view == nestedScrollView) {
            return true;
        }
        Object parent = view.getParent();
        return (parent instanceof ViewGroup) && m507g((View) parent, nestedScrollView);
    }

    private fu3 getScrollFeedbackProvider() {
        if (this.f666v == null) {
            this.f666v = new fu3(this);
        }
        return this.f666v;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m508a(int i) {
        View viewFindFocus = findFocus();
        if (viewFindFocus == this) {
            viewFindFocus = null;
        }
        View view = viewFindFocus;
        View viewFindNextFocus = FocusFinder.getInstance().findNextFocus(this, view, i);
        int maxScrollAmount = getMaxScrollAmount();
        if (viewFindNextFocus == null || !m514h(viewFindNextFocus, maxScrollAmount, getHeight())) {
            if (i == 33 && getScrollY() < maxScrollAmount) {
                maxScrollAmount = getScrollY();
            } else if (i == 130 && getChildCount() > 0) {
                View childAt = getChildAt(0);
                maxScrollAmount = Math.min((childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin) - ((getHeight() + getScrollY()) - getPaddingBottom()), maxScrollAmount);
            }
            if (maxScrollAmount == 0) {
                return false;
            }
            if (i != 130) {
                maxScrollAmount = -maxScrollAmount;
            }
            m520n(maxScrollAmount, -1, null, 0, 1, true);
        } else {
            Rect rect = this.f662c;
            viewFindNextFocus.getDrawingRect(rect);
            offsetDescendantRectToMyCoords(viewFindNextFocus, rect);
            m520n(m509b(rect), -1, null, 0, 1, true);
            viewFindNextFocus.requestFocus(i);
        }
        if (view != null && view.isFocused() && !m514h(view, 0, getHeight())) {
            int descendantFocusability = getDescendantFocusability();
            setDescendantFocusability(131072);
            requestFocus();
            setDescendantFocusability(descendantFocusability);
        }
        return true;
    }

    @Override // android.view.ViewGroup
    public final void addView(View view) {
        if (getChildCount() <= 0) {
            super.addView(view);
        } else {
            C0522cg.m1953m("ScrollView can host only one direct child");
        }
    }

    /* JADX INFO: renamed from: b */
    public final int m509b(Rect rect) {
        if (getChildCount() == 0) {
            return 0;
        }
        int height = getHeight();
        int scrollY = getScrollY();
        int i = scrollY + height;
        int verticalFadingEdgeLength = getVerticalFadingEdgeLength();
        if (rect.top > 0) {
            scrollY += verticalFadingEdgeLength;
        }
        View childAt = getChildAt(0);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
        int i2 = rect.bottom < (childAt.getHeight() + layoutParams.topMargin) + layoutParams.bottomMargin ? i - verticalFadingEdgeLength : i;
        int i3 = rect.bottom;
        if (i3 > i2 && rect.top > scrollY) {
            return Math.min(rect.height() > height ? rect.top - scrollY : rect.bottom - i2, (childAt.getBottom() + layoutParams.bottomMargin) - i);
        }
        if (rect.top >= scrollY || i3 >= i2) {
            return 0;
        }
        return Math.max(rect.height() > height ? 0 - (i2 - rect.bottom) : 0 - (scrollY - rect.top), -getScrollY());
    }

    /* JADX INFO: renamed from: c */
    public final boolean m510c(int i, int i2, int[] iArr, int[] iArr2, int i3) {
        return this.f657O.m1629c(i, i2, iArr, null, i3);
    }

    @Override // android.view.View
    public final int computeHorizontalScrollExtent() {
        return super.computeHorizontalScrollExtent();
    }

    @Override // android.view.View
    public final int computeHorizontalScrollOffset() {
        return super.computeHorizontalScrollOffset();
    }

    @Override // android.view.View
    public final int computeHorizontalScrollRange() {
        return super.computeHorizontalScrollRange();
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0080  */
    /* JADX WARN: Code duplicated, block: B:23:0x008d  */
    /* JADX WARN: Code duplicated, block: B:24:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:26:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:30:0x00c0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:31:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:33:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:34:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:36:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:40:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:42:0x00ef  */
    @Override // android.view.View
    public final void computeScroll() {
        int iRound;
        int[] iArr;
        int i;
        int scrollRange;
        int i2;
        int overScrollMode;
        OverScroller overScroller = this.f663d;
        if (overScroller.isFinished()) {
            return;
        }
        overScroller.computeScrollOffset();
        int currY = overScroller.getCurrY();
        int i3 = currY - this.f654L;
        int height = getHeight();
        EdgeEffect edgeEffect = this.f664e;
        EdgeEffect edgeEffect2 = this.f665f;
        if (i3 <= 0 || gk5.m4212l(edgeEffect) == 0.0f) {
            if (i3 < 0 && gk5.m4212l(edgeEffect2) != 0.0f) {
                float f = height;
                iRound = Math.round(gk5.m4218u(edgeEffect2, (i3 * 4.0f) / f, 0.5f) * (f / 4.0f));
                if (iRound != i3) {
                    edgeEffect2.finish();
                }
            }
            this.f654L = currY;
            iArr = this.f652J;
            iArr[1] = 0;
            m510c(0, i3, iArr, null, 1);
            i = i3 - iArr[1];
            scrollRange = getScrollRange();
            if (Build.VERSION.SDK_INT >= 35) {
                cq0.m2760a(this, Math.abs(overScroller.getCurrVelocity()));
            }
            if (i != 0) {
                int scrollY = getScrollY();
                m517k(i, getScrollX(), scrollY, scrollRange);
                int scrollY2 = getScrollY() - scrollY;
                int i4 = i - scrollY2;
                iArr[1] = 0;
                i2 = 1;
                this.f657O.m1630d(0, scrollY2, 0, i4, this.f651I, 1, iArr);
                i = i4 - iArr[1];
            } else {
                i2 = 1;
            }
            if (i != 0) {
                overScrollMode = getOverScrollMode();
                if (overScrollMode != 0 || (overScrollMode == i2 && scrollRange > 0)) {
                    if (i < 0) {
                        if (edgeEffect.isFinished()) {
                            edgeEffect.onAbsorb((int) overScroller.getCurrVelocity());
                        }
                    } else if (edgeEffect2.isFinished()) {
                        edgeEffect2.onAbsorb((int) overScroller.getCurrVelocity());
                    }
                }
                overScroller.abortAnimation();
                m525s(i2);
            }
            if (overScroller.isFinished()) {
                m525s(i2);
            } else {
                postInvalidateOnAnimation();
            }
        }
        iRound = Math.round(gk5.m4218u(edgeEffect, ((-i3) * 4.0f) / height, 0.5f) * ((-height) / 4.0f));
        if (iRound != i3) {
            edgeEffect.finish();
        }
        i3 -= iRound;
        this.f654L = currY;
        iArr = this.f652J;
        iArr[1] = 0;
        m510c(0, i3, iArr, null, 1);
        i = i3 - iArr[1];
        scrollRange = getScrollRange();
        if (Build.VERSION.SDK_INT >= 35) {
            cq0.m2760a(this, Math.abs(overScroller.getCurrVelocity()));
        }
        if (i != 0) {
            int scrollY3 = getScrollY();
            m517k(i, getScrollX(), scrollY3, scrollRange);
            int scrollY4 = getScrollY() - scrollY3;
            int i5 = i - scrollY4;
            iArr[1] = 0;
            i2 = 1;
            this.f657O.m1630d(0, scrollY4, 0, i5, this.f651I, 1, iArr);
            i = i5 - iArr[1];
        } else {
            i2 = 1;
        }
        if (i != 0) {
            overScrollMode = getOverScrollMode();
            if (overScrollMode != 0) {
                if (i < 0) {
                    if (edgeEffect.isFinished()) {
                        edgeEffect.onAbsorb((int) overScroller.getCurrVelocity());
                    }
                } else if (edgeEffect2.isFinished()) {
                    edgeEffect2.onAbsorb((int) overScroller.getCurrVelocity());
                }
            } else if (i < 0) {
                if (edgeEffect.isFinished()) {
                    edgeEffect.onAbsorb((int) overScroller.getCurrVelocity());
                }
            } else if (edgeEffect2.isFinished()) {
                edgeEffect2.onAbsorb((int) overScroller.getCurrVelocity());
            }
            overScroller.abortAnimation();
            m525s(i2);
        }
        if (overScroller.isFinished()) {
            postInvalidateOnAnimation();
        } else {
            m525s(i2);
        }
    }

    @Override // android.view.View
    public final int computeVerticalScrollExtent() {
        return super.computeVerticalScrollExtent();
    }

    @Override // android.view.View
    public final int computeVerticalScrollOffset() {
        return Math.max(0, super.computeVerticalScrollOffset());
    }

    @Override // android.view.View
    public final int computeVerticalScrollRange() {
        int childCount = getChildCount();
        int height = (getHeight() - getPaddingBottom()) - getPaddingTop();
        if (childCount == 0) {
            return height;
        }
        View childAt = getChildAt(0);
        int bottom = childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin;
        int scrollY = getScrollY();
        int iMax = Math.max(0, bottom - height);
        if (scrollY < 0) {
            return bottom - scrollY;
        }
        return scrollY > iMax ? (scrollY - iMax) + bottom : bottom;
    }

    /* JADX WARN: Code duplicated, block: B:48:0x0098  */
    /* JADX WARN: Code duplicated, block: B:54:0x00ab  */
    /* JADX INFO: renamed from: d */
    public final boolean m511d(KeyEvent keyEvent) {
        View viewFindFocus;
        View viewFindNextFocus;
        this.f662c.setEmpty();
        if (getChildCount() > 0) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            if (childAt.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin > (getHeight() - getPaddingTop()) - getPaddingBottom()) {
                if (keyEvent.getAction() == 0) {
                    int keyCode = keyEvent.getKeyCode();
                    if (keyCode == 19) {
                        return keyEvent.isAltPressed() ? m513f(33) : m508a(33);
                    }
                    if (keyCode == 20) {
                        return keyEvent.isAltPressed() ? m513f(130) : m508a(130);
                    }
                    if (keyCode == 62) {
                        m518l(keyEvent.isShiftPressed() ? 33 : 130);
                        return false;
                    }
                    if (keyCode == 92) {
                        return m513f(33);
                    }
                    if (keyCode == 93) {
                        return m513f(130);
                    }
                    if (keyCode == 122) {
                        m518l(33);
                        return false;
                    }
                    if (keyCode == 123) {
                        m518l(130);
                        return false;
                    }
                }
            } else if (isFocused() && keyEvent.getKeyCode() != 4) {
                viewFindFocus = findFocus();
                if (viewFindFocus == this) {
                    viewFindFocus = null;
                }
                viewFindNextFocus = FocusFinder.getInstance().findNextFocus(this, viewFindFocus, 130);
                if (viewFindNextFocus == null && viewFindNextFocus != this && viewFindNextFocus.requestFocus(130)) {
                    return true;
                }
            }
        } else if (isFocused()) {
            viewFindFocus = findFocus();
            if (viewFindFocus == this) {
                viewFindFocus = null;
            }
            viewFindNextFocus = FocusFinder.getInstance().findNextFocus(this, viewFindFocus, 130);
            if (viewFindNextFocus == null) {
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent) || m511d(keyEvent);
    }

    @Override // android.view.View
    public final boolean dispatchNestedFling(float f, float f2, boolean z) {
        return this.f657O.m1627a(f, f2, z);
    }

    @Override // android.view.View
    public final boolean dispatchNestedPreFling(float f, float f2) {
        return this.f657O.m1628b(f, f2);
    }

    @Override // android.view.View
    public final boolean dispatchNestedPreScroll(int i, int i2, int[] iArr, int[] iArr2) {
        return this.f657O.m1629c(i, i2, iArr, iArr2, 0);
    }

    @Override // android.view.View
    public final boolean dispatchNestedScroll(int i, int i2, int i3, int i4, int[] iArr) {
        return this.f657O.m1630d(i, i2, i3, i4, iArr, 0, null);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        int paddingLeft;
        super.draw(canvas);
        int scrollY = getScrollY();
        EdgeEffect edgeEffect = this.f664e;
        int paddingLeft2 = 0;
        if (!edgeEffect.isFinished()) {
            int iSave = canvas.save();
            int width = getWidth();
            int height = getHeight();
            int iMin = Math.min(0, scrollY);
            if (getClipToPadding()) {
                width -= getPaddingRight() + getPaddingLeft();
                paddingLeft = getPaddingLeft();
                height -= getPaddingBottom() + getPaddingTop();
                iMin += getPaddingTop();
            } else {
                paddingLeft = 0;
            }
            canvas.translate(paddingLeft, iMin);
            edgeEffect.setSize(width, height);
            if (edgeEffect.draw(canvas)) {
                postInvalidateOnAnimation();
            }
            canvas.restoreToCount(iSave);
        }
        EdgeEffect edgeEffect2 = this.f665f;
        if (edgeEffect2.isFinished()) {
            return;
        }
        int iSave2 = canvas.save();
        int width2 = getWidth();
        int height2 = getHeight();
        int iMax = Math.max(getScrollRange(), scrollY) + height2;
        if (getClipToPadding()) {
            width2 -= getPaddingRight() + getPaddingLeft();
            paddingLeft2 = getPaddingLeft();
        }
        if (getClipToPadding()) {
            height2 -= getPaddingBottom() + getPaddingTop();
            iMax -= getPaddingBottom();
        }
        canvas.translate(paddingLeft2 - width2, iMax);
        canvas.rotate(180.0f, width2, 0.0f);
        edgeEffect2.setSize(width2, height2);
        if (edgeEffect2.draw(canvas)) {
            postInvalidateOnAnimation();
        }
        canvas.restoreToCount(iSave2);
    }

    /* JADX INFO: renamed from: e */
    public final void m512e(int i) {
        if (getChildCount() > 0) {
            this.f663d.fling(getScrollX(), getScrollY(), 0, i, 0, 0, Integer.MIN_VALUE, Integer.MAX_VALUE, 0, 0);
            m523q(2, 1);
            this.f654L = getScrollY();
            postInvalidateOnAnimation();
            if (Build.VERSION.SDK_INT >= 35) {
                cq0.m2760a(this, Math.abs(this.f663d.getCurrVelocity()));
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public final boolean m513f(int i) {
        int childCount;
        boolean z = i == 130;
        int height = getHeight();
        Rect rect = this.f662c;
        rect.top = 0;
        rect.bottom = height;
        if (z && (childCount = getChildCount()) > 0) {
            View childAt = getChildAt(childCount - 1);
            int paddingBottom = getPaddingBottom() + childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin;
            rect.bottom = paddingBottom;
            rect.top = paddingBottom - height;
        }
        return m519m(i, rect.top, rect.bottom);
    }

    @Override // android.view.View
    public float getBottomFadingEdgeStrength() {
        if (getChildCount() == 0) {
            return 0.0f;
        }
        View childAt = getChildAt(0);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
        int verticalFadingEdgeLength = getVerticalFadingEdgeLength();
        int bottom = ((childAt.getBottom() + layoutParams.bottomMargin) - getScrollY()) - (getHeight() - getPaddingBottom());
        if (bottom < verticalFadingEdgeLength) {
            return bottom / verticalFadingEdgeLength;
        }
        return 1.0f;
    }

    public int getMaxScrollAmount() {
        return (int) (getHeight() * 0.5f);
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        es2 es2Var = this.f656N;
        return es2Var.f4562b | es2Var.f4561a;
    }

    public int getScrollRange() {
        if (getChildCount() <= 0) {
            return 0;
        }
        View childAt = getChildAt(0);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
        return Math.max(0, ((childAt.getHeight() + layoutParams.topMargin) + layoutParams.bottomMargin) - ((getHeight() - getPaddingTop()) - getPaddingBottom()));
    }

    @Override // android.view.View
    public float getTopFadingEdgeStrength() {
        if (getChildCount() == 0) {
            return 0.0f;
        }
        int verticalFadingEdgeLength = getVerticalFadingEdgeLength();
        int scrollY = getScrollY();
        if (scrollY < verticalFadingEdgeLength) {
            return scrollY / verticalFadingEdgeLength;
        }
        return 1.0f;
    }

    public float getVerticalScrollFactorCompat() {
        if (this.f658P == 0.0f) {
            TypedValue typedValue = new TypedValue();
            Context context = getContext();
            if (!context.getTheme().resolveAttribute(R.attr.listPreferredItemHeight, typedValue, true)) {
                C0522cg.m1953m("Expected theme to define listPreferredItemHeight.");
                return 0.0f;
            }
            this.f658P = typedValue.getDimension(context.getResources().getDisplayMetrics());
        }
        return this.f658P;
    }

    /* JADX INFO: renamed from: h */
    public final boolean m514h(View view, int i, int i2) {
        Rect rect = this.f662c;
        view.getDrawingRect(rect);
        offsetDescendantRectToMyCoords(view, rect);
        return rect.bottom + i >= getScrollY() && rect.top - i <= getScrollY() + i2;
    }

    @Override // android.view.View
    public final boolean hasNestedScrollingParent() {
        return this.f657O.m1632f(0);
    }

    /* JADX INFO: renamed from: i */
    public final void m515i(int i, int i2, int[] iArr) {
        int scrollY = getScrollY();
        scrollBy(0, i);
        int scrollY2 = getScrollY() - scrollY;
        if (iArr != null) {
            iArr[1] = iArr[1] + scrollY2;
        }
        this.f657O.m1630d(0, scrollY2, 0, i - scrollY2, null, i2, iArr);
    }

    @Override // android.view.View
    public final boolean isNestedScrollingEnabled() {
        return this.f657O.f1713d;
    }

    /* JADX INFO: renamed from: j */
    public final void m516j(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.f650H) {
            int i = actionIndex == 0 ? 1 : 0;
            this.f667w = (int) motionEvent.getY(i);
            this.f650H = motionEvent.getPointerId(i);
            VelocityTracker velocityTracker = this.f644B;
            if (velocityTracker != null) {
                velocityTracker.clear();
            }
        }
    }

    /* JADX INFO: renamed from: k */
    public final boolean m517k(int i, int i2, int i3, int i4) {
        int i5;
        boolean z;
        int i6;
        boolean z2;
        getOverScrollMode();
        super.computeHorizontalScrollRange();
        super.computeHorizontalScrollExtent();
        computeVerticalScrollRange();
        super.computeVerticalScrollExtent();
        int i7 = i3 + i;
        if (i2 <= 0 && i2 >= 0) {
            i5 = i2;
            z = false;
        } else {
            i5 = 0;
            z = true;
        }
        if (i7 <= i4) {
            if (i7 < 0) {
                i6 = 0;
            } else {
                i6 = i7;
                z2 = false;
            }
            if (z2 && !this.f657O.m1632f(1)) {
                this.f663d.springBack(i5, i6, 0, 0, 0, getScrollRange());
            }
            super.scrollTo(i5, i6);
            return !z || z2;
        }
        i6 = i4;
        z2 = true;
        if (z2) {
            this.f663d.springBack(i5, i6, 0, 0, 0, getScrollRange());
        }
        super.scrollTo(i5, i6);
        if (z) {
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m518l(int i) {
        boolean z = i == 130;
        int height = getHeight();
        Rect rect = this.f662c;
        if (z) {
            rect.top = getScrollY() + height;
            int childCount = getChildCount();
            if (childCount > 0) {
                View childAt = getChildAt(childCount - 1);
                int paddingBottom = getPaddingBottom() + childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin;
                if (rect.top + height > paddingBottom) {
                    rect.top = paddingBottom - height;
                }
            }
        } else {
            int scrollY = getScrollY() - height;
            rect.top = scrollY;
            if (scrollY < 0) {
                rect.top = 0;
            }
        }
        int i2 = rect.top;
        int i3 = height + i2;
        rect.bottom = i3;
        m519m(i, i2, i3);
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0068  */
    /* JADX INFO: renamed from: m */
    public final boolean m519m(int i, int i2, int i3) {
        boolean z;
        int height = getHeight();
        int scrollY = getScrollY();
        int i4 = height + scrollY;
        boolean z2 = i == 33;
        ArrayList<View> focusables = getFocusables(2);
        int size = focusables.size();
        View view = null;
        boolean z3 = false;
        for (int i5 = 0; i5 < size; i5++) {
            View view2 = focusables.get(i5);
            int top = view2.getTop();
            int bottom = view2.getBottom();
            if (i2 < bottom && top < i3) {
                boolean z4 = i2 < top && bottom < i3;
                if (view == null) {
                    view = view2;
                    z3 = z4;
                } else {
                    boolean z5 = (z2 && top < view.getTop()) || (!z2 && bottom > view.getBottom());
                    if (z3) {
                        if (z4 && z5) {
                            view = view2;
                        }
                    } else if (z4) {
                        view = view2;
                        z3 = true;
                    } else if (z5) {
                        view = view2;
                    }
                }
            }
        }
        View view3 = view == null ? this : view;
        if (i2 < scrollY || i3 > i4) {
            m520n(z2 ? i2 - scrollY : i3 - i4, -1, null, 0, 1, true);
            z = true;
        } else {
            z = false;
        }
        if (view3 != findFocus()) {
            view3.requestFocus(i);
        }
        return z;
    }

    @Override // android.view.ViewGroup
    public final void measureChild(View view, int i, int i2) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        view.measure(ViewGroup.getChildMeasureSpec(i, getPaddingRight() + getPaddingLeft(), layoutParams.width), View.MeasureSpec.makeMeasureSpec(0, 0));
    }

    @Override // android.view.ViewGroup
    public final void measureChildWithMargins(View view, int i, int i2, int i3, int i4) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        view.measure(ViewGroup.getChildMeasureSpec(i, getPaddingRight() + getPaddingLeft() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i2, marginLayoutParams.width), View.MeasureSpec.makeMeasureSpec(marginLayoutParams.topMargin + marginLayoutParams.bottomMargin, 0));
    }

    /* JADX WARN: Code duplicated, block: B:52:0x0115  */
    /* JADX WARN: Code duplicated, block: B:59:0x0126  */
    /* JADX INFO: renamed from: n */
    public final int m520n(int i, int i2, MotionEvent motionEvent, int i3, int i4, boolean z) {
        int i5;
        int i6;
        boolean z2;
        boolean z3;
        VelocityTracker velocityTracker;
        if (i4 == 1) {
            m523q(2, i4);
        }
        boolean zM1629c = this.f657O.m1629c(0, i, this.f652J, this.f651I, i4);
        int[] iArr = this.f651I;
        int[] iArr2 = this.f652J;
        if (zM1629c) {
            i5 = i - iArr2[1];
            i6 = iArr[1];
        } else {
            i5 = i;
            i6 = 0;
        }
        int scrollY = getScrollY();
        int scrollRange = getScrollRange();
        int overScrollMode = getOverScrollMode();
        boolean z4 = (overScrollMode == 0 || (overScrollMode == 1 && getScrollRange() > 0)) && !z;
        boolean z5 = m517k(i5, 0, scrollY, scrollRange) && !this.f657O.m1632f(i4);
        int scrollY2 = getScrollY() - scrollY;
        if (motionEvent != null && scrollY2 != 0) {
            getScrollFeedbackProvider().f5409a.onScrollProgress(motionEvent.getDeviceId(), motionEvent.getSource(), i2, scrollY2);
        }
        iArr2[1] = 0;
        this.f657O.m1630d(0, scrollY2, 0, i5 - scrollY2, this.f651I, i4, iArr2);
        int i7 = i6 + iArr[1];
        int i8 = i5 - iArr2[1];
        int i9 = scrollY + i8;
        EdgeEffect edgeEffect = this.f665f;
        EdgeEffect edgeEffect2 = this.f664e;
        if (i9 >= 0) {
            if (i9 > scrollRange && z4) {
                gk5.m4218u(edgeEffect, i8 / getHeight(), 1.0f - (i3 / getWidth()));
                if (motionEvent != null) {
                    z2 = false;
                    getScrollFeedbackProvider().f5409a.mo3196b(false, motionEvent.getDeviceId(), motionEvent.getSource(), i2);
                } else {
                    z2 = false;
                }
                if (!edgeEffect2.isFinished()) {
                    edgeEffect2.onRelease();
                }
            }
            if (edgeEffect2.isFinished() || !edgeEffect.isFinished()) {
                postInvalidateOnAnimation();
                z3 = z2;
            } else {
                z3 = z5;
            }
            if (z3 && i4 == 0 && (velocityTracker = this.f644B) != null) {
                velocityTracker.clear();
            }
            if (i4 == 1) {
                m525s(i4);
                edgeEffect2.onRelease();
                edgeEffect.onRelease();
            }
            return i7;
        }
        if (z4) {
            gk5.m4218u(edgeEffect2, (-i8) / getHeight(), i3 / getWidth());
            if (motionEvent != null) {
                getScrollFeedbackProvider().f5409a.mo3196b(true, motionEvent.getDeviceId(), motionEvent.getSource(), i2);
            }
            if (!edgeEffect.isFinished()) {
                edgeEffect.onRelease();
            }
        }
        z2 = false;
        if (edgeEffect2.isFinished()) {
            postInvalidateOnAnimation();
            z3 = z2;
        } else {
            postInvalidateOnAnimation();
            z3 = z2;
        }
        if (z3) {
            velocityTracker.clear();
        }
        if (i4 == 1) {
            m525s(i4);
            edgeEffect2.onRelease();
            edgeEffect.onRelease();
        }
        return i7;
    }

    /* JADX INFO: renamed from: o */
    public final boolean m521o(EdgeEffect edgeEffect, int i) {
        if (i > 0) {
            return true;
        }
        float fM4212l = gk5.m4212l(edgeEffect) * getHeight();
        float fAbs = Math.abs(-i) * 0.35f;
        float f = this.f660a * 0.015f;
        double dLog = Math.log(fAbs / f);
        double d = f640R;
        return ((float) (Math.exp((d / (d - 1.0d)) * dLog) * ((double) f))) < fM4212l;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f669y = false;
    }

    /* JADX WARN: Code duplicated, block: B:133:0x029d  */
    /* JADX WARN: Code duplicated, block: B:134:0x02a5  */
    /* JADX WARN: Code duplicated, block: B:136:0x02af  */
    /* JADX WARN: Code duplicated, block: B:49:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:70:0x012c  */
    @Override // android.view.View
    public final boolean onGenericMotionEvent(MotionEvent motionEvent) {
        float f;
        int i;
        int width;
        boolean z;
        int i2;
        int scaledMinimumFlingVelocity;
        int scaledMaximumFlingVelocity;
        boolean z2;
        boolean z3;
        float yVelocity;
        float f2;
        long j;
        float f3;
        int i3;
        float fSqrt;
        boolean z4;
        float f4;
        if (motionEvent.getAction() != 8 || this.f643A) {
            return false;
        }
        if ((motionEvent.getSource() & 2) == 2) {
            float axisValue = motionEvent.getAxisValue(9);
            width = (int) motionEvent.getX();
            i = 9;
            f = axisValue;
        } else if ((motionEvent.getSource() & 4194304) == 4194304) {
            float axisValue2 = motionEvent.getAxisValue(26);
            width = getWidth() / 2;
            f = axisValue2;
            i = 26;
        } else {
            f = 0.0f;
            i = 0;
            width = 0;
        }
        if (f == 0.0f) {
            return false;
        }
        m520n(-((int) (getVerticalScrollFactorCompat() * f)), i, motionEvent, width, 1, (motionEvent.getSource() & 8194) == 8194);
        if (i != 0) {
            sm0 sm0Var = this.f659Q;
            NestedScrollView nestedScrollView = (NestedScrollView) sm0Var.f15575b.f6099b;
            int[] iArr = sm0Var.f15581h;
            int source = motionEvent.getSource();
            int deviceId = motionEvent.getDeviceId();
            if (sm0Var.f15579f == source && sm0Var.f15580g == deviceId && sm0Var.f15578e == i) {
                z2 = false;
                z = true;
                i2 = 0;
            } else {
                Context context = sm0Var.f15574a;
                z = true;
                ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
                int deviceId2 = motionEvent.getDeviceId();
                int source2 = motionEvent.getSource();
                i2 = 0;
                int i4 = Build.VERSION.SDK_INT;
                if (i4 >= 34) {
                    int i5 = ds4.f3887a;
                    scaledMinimumFlingVelocity = AbstractC3025y2.m11463f(viewConfiguration, deviceId2, i, source2);
                } else {
                    int i6 = ds4.f3887a;
                    InputDevice device = InputDevice.getDevice(deviceId2);
                    if (device == null || device.getMotionRange(i, source2) == null) {
                        scaledMinimumFlingVelocity = Integer.MAX_VALUE;
                    } else {
                        Resources resources = context.getResources();
                        int identifier = (source2 == 4194304 && i == 26) ? resources.getIdentifier("config_viewMinRotaryEncoderFlingVelocity", "dimen", "android") : -1;
                        Objects.requireNonNull(viewConfiguration);
                        if (identifier == -1) {
                            scaledMinimumFlingVelocity = viewConfiguration.getScaledMinimumFlingVelocity();
                        } else if (identifier == 0 || (scaledMinimumFlingVelocity = resources.getDimensionPixelSize(identifier)) < 0) {
                            scaledMinimumFlingVelocity = Integer.MAX_VALUE;
                        }
                    }
                }
                iArr[0] = scaledMinimumFlingVelocity;
                int deviceId3 = motionEvent.getDeviceId();
                int source3 = motionEvent.getSource();
                if (i4 >= 34) {
                    scaledMaximumFlingVelocity = AbstractC3025y2.m11462e(viewConfiguration, deviceId3, i, source3);
                } else {
                    InputDevice device2 = InputDevice.getDevice(deviceId3);
                    if (device2 == null || device2.getMotionRange(i, source3) == null) {
                        scaledMaximumFlingVelocity = Integer.MIN_VALUE;
                    } else {
                        Resources resources2 = context.getResources();
                        int identifier2 = (source3 == 4194304 && i == 26) ? resources2.getIdentifier("config_viewMaxRotaryEncoderFlingVelocity", "dimen", "android") : -1;
                        Objects.requireNonNull(viewConfiguration);
                        if (identifier2 == -1) {
                            scaledMaximumFlingVelocity = viewConfiguration.getScaledMaximumFlingVelocity();
                        } else if (identifier2 == 0 || (scaledMaximumFlingVelocity = resources2.getDimensionPixelSize(identifier2)) < 0) {
                            scaledMaximumFlingVelocity = Integer.MIN_VALUE;
                        }
                    }
                }
                iArr[1] = scaledMaximumFlingVelocity;
                sm0Var.f15579f = source;
                sm0Var.f15580g = deviceId;
                sm0Var.f15578e = i;
                z2 = true;
            }
            int i7 = iArr[i2];
            VelocityTracker velocityTracker = sm0Var.f15576c;
            if (i7 == Integer.MAX_VALUE) {
                if (velocityTracker == null) {
                    return z;
                }
                velocityTracker.recycle();
                sm0Var.f15576c = null;
                return z;
            }
            if (velocityTracker == null) {
                sm0Var.f15576c = VelocityTracker.obtain();
            }
            VelocityTracker velocityTracker2 = sm0Var.f15576c;
            Map map = dr4.f3876a;
            velocityTracker2.addMovement(motionEvent);
            if (Build.VERSION.SDK_INT < 34 && motionEvent.getSource() == 4194304) {
                Map map2 = dr4.f3876a;
                if (!map2.containsKey(velocityTracker2)) {
                    map2.put(velocityTracker2, new er4());
                }
                er4 er4Var = (er4) map2.get(velocityTracker2);
                long[] jArr = er4Var.f4542b;
                long eventTime = motionEvent.getEventTime();
                if (er4Var.f4544d != 0 && eventTime - jArr[er4Var.f4545e] > 40) {
                    er4Var.f4544d = i2;
                    er4Var.f4543c = 0.0f;
                }
                int i8 = (er4Var.f4545e + 1) % 20;
                er4Var.f4545e = i8;
                int i9 = er4Var.f4544d;
                if (i9 != 20) {
                    er4Var.f4544d = i9 + 1;
                }
                er4Var.f4541a[i8] = motionEvent.getAxisValue(26);
                jArr[er4Var.f4545e] = eventTime;
            }
            float f5 = Float.MAX_VALUE;
            velocityTracker2.computeCurrentVelocity(1000, Float.MAX_VALUE);
            er4 er4Var2 = (er4) dr4.f3876a.get(velocityTracker2);
            if (er4Var2 != null) {
                float[] fArr = er4Var2.f4541a;
                long[] jArr2 = er4Var2.f4542b;
                int i10 = er4Var2.f4544d;
                if (i10 < 2) {
                    f3 = Float.MAX_VALUE;
                } else {
                    int i11 = er4Var2.f4545e;
                    int i12 = ((i11 + 20) - (i10 - 1)) % 20;
                    long j2 = jArr2[i11];
                    while (true) {
                        j = jArr2[i12];
                        long j3 = j2 - j;
                        f3 = f5;
                        i3 = er4Var2.f4544d;
                        if (j3 <= 100) {
                            break;
                        }
                        er4Var2.f4544d = i3 - 1;
                        i12 = (i12 + 1) % 20;
                        f5 = f3;
                    }
                    if (i3 >= 2) {
                        if (i3 == 2) {
                            int i13 = (i12 + 1) % 20;
                            long j4 = jArr2[i13];
                            if (j != j4) {
                                fSqrt = fArr[i13] / (j4 - j);
                                z3 = z2;
                            }
                        } else {
                            float fAbs = 0.0f;
                            int i14 = 0;
                            int i15 = 0;
                            while (true) {
                                if (i14 >= er4Var2.f4544d - 1) {
                                    break;
                                }
                                int i16 = i14 + i12;
                                long j5 = jArr2[i16 % 20];
                                int i17 = (i16 + 1) % 20;
                                if (jArr2[i17] == j5) {
                                    z4 = z2;
                                } else {
                                    i15++;
                                    float f6 = fAbs;
                                    z4 = z2;
                                    float fSqrt2 = (fAbs < 0.0f ? -1.0f : 1.0f) * ((float) Math.sqrt(2.0f * Math.abs(fAbs)));
                                    float f7 = fArr[i17] / (jArr2[i17] - j5);
                                    fAbs = (Math.abs(f7) * (f7 - fSqrt2)) + f6;
                                    if (i15 == z) {
                                        fAbs *= 0.5f;
                                    }
                                }
                                i14++;
                                z2 = z4;
                                z = true;
                            }
                            float f8 = fAbs;
                            z3 = z2;
                            fSqrt = ((float) Math.sqrt(Math.abs(f8) * 2.0f)) * (f8 < 0.0f ? -1.0f : 1.0f);
                        }
                    }
                    f4 = fSqrt * 1000.0f;
                    er4Var2.f4543c = f4;
                    if (f4 < (-Math.abs(f3))) {
                        er4Var2.f4543c = -Math.abs(f3);
                    } else if (er4Var2.f4543c > Math.abs(f3)) {
                        er4Var2.f4543c = Math.abs(f3);
                    }
                }
                z3 = z2;
                fSqrt = 0.0f;
                f4 = fSqrt * 1000.0f;
                er4Var2.f4543c = f4;
                if (f4 < (-Math.abs(f3))) {
                    er4Var2.f4543c = -Math.abs(f3);
                } else if (er4Var2.f4543c > Math.abs(f3)) {
                    er4Var2.f4543c = Math.abs(f3);
                }
            } else {
                z3 = z2;
            }
            if (Build.VERSION.SDK_INT >= 34) {
                yVelocity = AbstractC3025y2.m11459b(velocityTracker2, i);
            } else if (i == 0) {
                yVelocity = velocityTracker2.getXVelocity();
            } else if (i == 1) {
                yVelocity = velocityTracker2.getYVelocity();
            } else {
                er4 er4Var3 = (er4) dr4.f3876a.get(velocityTracker2);
                yVelocity = (er4Var3 == null || i != 26) ? 0.0f : er4Var3.f4543c;
            }
            float f9 = yVelocity * (-nestedScrollView.getVerticalScrollFactorCompat());
            float fSignum = Math.signum(f9);
            if (z3 || (fSignum != Math.signum(sm0Var.f15577d) && fSignum != 0.0f)) {
                nestedScrollView.f663d.abortAnimation();
            }
            if (Math.abs(f9) >= iArr[0]) {
                int i18 = iArr[1];
                float fMax = Math.max(-i18, Math.min(f9, i18));
                if (fMax == 0.0f) {
                    f2 = 0.0f;
                } else {
                    nestedScrollView.f663d.abortAnimation();
                    nestedScrollView.m512e((int) fMax);
                    f2 = fMax;
                }
                sm0Var.f15577d = f2;
                return true;
            }
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0083  */
    /* JADX WARN: Code duplicated, block: B:36:0x008b  */
    /* JADX WARN: Code duplicated, block: B:39:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:62:0x0115  */
    /* JADX WARN: Code duplicated, block: B:70:0x0129  */
    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        VelocityTracker velocityTracker;
        VelocityTracker velocityTracker2;
        int action = motionEvent.getAction();
        boolean z = true;
        if (action == 2 && this.f643A) {
            return true;
        }
        int i = action & 255;
        if (i == 0) {
            int y = (int) motionEvent.getY();
            int x = (int) motionEvent.getX();
            int childCount = getChildCount();
            OverScroller overScroller = this.f663d;
            if (childCount > 0) {
                int scrollY = getScrollY();
                View childAt = getChildAt(0);
                if (y < childAt.getTop() - scrollY || y >= childAt.getBottom() - scrollY || x < childAt.getLeft() || x >= childAt.getRight()) {
                    if (!m524r(motionEvent) && overScroller.isFinished()) {
                        z = false;
                    }
                    this.f643A = z;
                    velocityTracker = this.f644B;
                    if (velocityTracker != null) {
                        velocityTracker.recycle();
                        this.f644B = null;
                    }
                } else {
                    this.f667w = y;
                    this.f650H = motionEvent.getPointerId(0);
                    VelocityTracker velocityTracker3 = this.f644B;
                    if (velocityTracker3 == null) {
                        this.f644B = VelocityTracker.obtain();
                    } else {
                        velocityTracker3.clear();
                    }
                    this.f644B.addMovement(motionEvent);
                    overScroller.computeScrollOffset();
                    if (!m524r(motionEvent) && overScroller.isFinished()) {
                        z = false;
                    }
                    this.f643A = z;
                    m523q(2, 0);
                }
            } else {
                if (!m524r(motionEvent)) {
                    z = false;
                }
                this.f643A = z;
                velocityTracker = this.f644B;
                if (velocityTracker != null) {
                    velocityTracker.recycle();
                    this.f644B = null;
                }
            }
        } else if (i == 1) {
            this.f643A = false;
            this.f650H = -1;
            velocityTracker2 = this.f644B;
            if (velocityTracker2 != null) {
                velocityTracker2.recycle();
                this.f644B = null;
            }
            if (this.f663d.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                postInvalidateOnAnimation();
            }
            m525s(0);
        } else if (i == 2) {
            int i2 = this.f650H;
            if (i2 != -1) {
                int iFindPointerIndex = motionEvent.findPointerIndex(i2);
                if (iFindPointerIndex == -1) {
                    Log.e("NestedScrollView", "Invalid pointerId=" + i2 + " in onInterceptTouchEvent");
                } else {
                    int y2 = (int) motionEvent.getY(iFindPointerIndex);
                    if (Math.abs(y2 - this.f667w) > this.f647E && (2 & getNestedScrollAxes()) == 0) {
                        this.f643A = true;
                        this.f667w = y2;
                        if (this.f644B == null) {
                            this.f644B = VelocityTracker.obtain();
                        }
                        this.f644B.addMovement(motionEvent);
                        this.f653K = 0;
                        ViewParent parent = getParent();
                        if (parent != null) {
                            parent.requestDisallowInterceptTouchEvent(true);
                        }
                    }
                }
            }
        } else if (i == 3) {
            this.f643A = false;
            this.f650H = -1;
            velocityTracker2 = this.f644B;
            if (velocityTracker2 != null) {
                velocityTracker2.recycle();
                this.f644B = null;
            }
            if (this.f663d.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                postInvalidateOnAnimation();
            }
            m525s(0);
        } else if (i == 6) {
            m516j(motionEvent);
        }
        return this.f643A;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int measuredHeight;
        super.onLayout(z, i, i2, i3, i4);
        int i5 = 0;
        this.f668x = false;
        View view = this.f670z;
        if (view != null && m507g(view, this)) {
            View view2 = this.f670z;
            Rect rect = this.f662c;
            view2.getDrawingRect(rect);
            offsetDescendantRectToMyCoords(view2, rect);
            int iM509b = m509b(rect);
            if (iM509b != 0) {
                scrollBy(0, iM509b);
            }
        }
        this.f670z = null;
        if (!this.f669y) {
            if (this.f655M != null) {
                scrollTo(getScrollX(), this.f655M.f1075a);
                this.f655M = null;
            }
            if (getChildCount() > 0) {
                View childAt = getChildAt(0);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
                measuredHeight = childAt.getMeasuredHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
            } else {
                measuredHeight = 0;
            }
            int paddingTop = ((i4 - i2) - getPaddingTop()) - getPaddingBottom();
            int scrollY = getScrollY();
            if (paddingTop < measuredHeight && scrollY >= 0) {
                i5 = paddingTop + scrollY > measuredHeight ? measuredHeight - paddingTop : scrollY;
            }
            if (i5 != scrollY) {
                scrollTo(getScrollX(), i5);
            }
        }
        scrollTo(getScrollX(), getScrollY());
        this.f669y = true;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (this.f645C && View.MeasureSpec.getMode(i2) != 0 && getChildCount() > 0) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            int measuredHeight = childAt.getMeasuredHeight();
            int measuredHeight2 = (((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom()) - layoutParams.topMargin) - layoutParams.bottomMargin;
            if (measuredHeight < measuredHeight2) {
                childAt.measure(ViewGroup.getChildMeasureSpec(i, getPaddingRight() + getPaddingLeft() + layoutParams.leftMargin + layoutParams.rightMargin, layoutParams.width), View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824));
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedFling(View view, float f, float f2, boolean z) {
        if (z) {
            return false;
        }
        dispatchNestedFling(0.0f, f2, true);
        m512e((int) f2);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedPreFling(View view, float f, float f2) {
        return this.f657O.m1628b(f, f2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedPreScroll(View view, int i, int i2, int[] iArr) {
        m510c(i, i2, iArr, null, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScroll(View view, int i, int i2, int i3, int i4) {
        m515i(i4, 0, null);
    }

    @Override // p000.cs2
    public final void onNestedScrollAccepted(View view, View view2, int i, int i2) {
        es2 es2Var = this.f656N;
        if (i2 == 1) {
            es2Var.f4562b = i;
        } else {
            es2Var.f4561a = i;
        }
        m523q(2, i2);
    }

    @Override // android.view.View
    public final void onOverScrolled(int i, int i2, boolean z, boolean z2) {
        super.scrollTo(i, i2);
    }

    @Override // android.view.ViewGroup
    public final boolean onRequestFocusInDescendants(int i, Rect rect) {
        if (i == 2) {
            i = 130;
        } else if (i == 1) {
            i = 33;
        }
        View viewFindNextFocus = rect == null ? FocusFinder.getInstance().findNextFocus(this, null, i) : FocusFinder.getInstance().findNextFocusFromRect(this, rect, i);
        if (viewFindNextFocus != null && m514h(viewFindNextFocus, 0, getHeight())) {
            return viewFindNextFocus.requestFocus(i, rect);
        }
        return false;
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof as2)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        as2 as2Var = (as2) parcelable;
        super.onRestoreInstanceState(as2Var.getSuperState());
        this.f655M = as2Var;
        requestLayout();
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        as2 as2Var = new as2(super.onSaveInstanceState());
        as2Var.f1075a = getScrollY();
        return as2Var;
    }

    @Override // android.view.View
    public final void onScrollChanged(int i, int i2, int i3, int i4) {
        super.onScrollChanged(i, i2, i3, i4);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        View viewFindFocus = findFocus();
        if (viewFindFocus == null || this == viewFindFocus || !m514h(viewFindFocus, 0, i4)) {
            return;
        }
        Rect rect = this.f662c;
        viewFindFocus.getDrawingRect(rect);
        offsetDescendantRectToMyCoords(viewFindFocus, rect);
        int iM509b = m509b(rect);
        if (iM509b != 0) {
            if (this.f646D) {
                m522p(0, iM509b, false);
            } else {
                scrollBy(0, iM509b);
            }
        }
    }

    @Override // p000.cs2
    public final boolean onStartNestedScroll(View view, View view2, int i, int i2) {
        return (i & 2) != 0;
    }

    @Override // p000.cs2
    public final void onStopNestedScroll(View view, int i) {
        es2 es2Var = this.f656N;
        if (i == 1) {
            es2Var.f4562b = 0;
        } else {
            es2Var.f4561a = 0;
        }
        m525s(i);
    }

    /* JADX WARN: Code duplicated, block: B:49:0x011d  */
    /* JADX WARN: Code duplicated, block: B:52:0x0125  */
    /* JADX WARN: Code duplicated, block: B:54:0x012d  */
    /* JADX WARN: Code duplicated, block: B:56:0x0133  */
    /* JADX WARN: Code duplicated, block: B:59:0x013a  */
    /* JADX WARN: Code duplicated, block: B:60:0x013c  */
    /* JADX WARN: Code duplicated, block: B:63:0x0141  */
    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        ViewParent parent;
        float fM4218u;
        int iRound;
        int i;
        int iAbs;
        int i2;
        ViewParent parent2;
        if (this.f644B == null) {
            this.f644B = VelocityTracker.obtain();
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f653K = 0;
        }
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
        float f = 0.0f;
        motionEventObtain.offsetLocation(0.0f, this.f653K);
        if (actionMasked != 0) {
            EdgeEffect edgeEffect = this.f664e;
            EdgeEffect edgeEffect2 = this.f665f;
            if (actionMasked == 1) {
                VelocityTracker velocityTracker = this.f644B;
                velocityTracker.computeCurrentVelocity(1000, this.f649G);
                int yVelocity = (int) velocityTracker.getYVelocity(this.f650H);
                if (Math.abs(yVelocity) >= this.f648F) {
                    if (gk5.m4212l(edgeEffect) != 0.0f) {
                        if (m521o(edgeEffect, yVelocity)) {
                            edgeEffect.onAbsorb(yVelocity);
                        } else {
                            m512e(-yVelocity);
                        }
                    } else if (gk5.m4212l(edgeEffect2) != 0.0f) {
                        int i3 = -yVelocity;
                        if (m521o(edgeEffect2, i3)) {
                            edgeEffect2.onAbsorb(i3);
                        } else {
                            m512e(i3);
                        }
                    } else {
                        int i4 = -yVelocity;
                        float f2 = i4;
                        if (!this.f657O.m1628b(0.0f, f2)) {
                            dispatchNestedFling(0.0f, f2, true);
                            m512e(i4);
                        }
                    }
                } else if (this.f663d.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                    postInvalidateOnAnimation();
                }
                this.f650H = -1;
                this.f643A = false;
                VelocityTracker velocityTracker2 = this.f644B;
                if (velocityTracker2 != null) {
                    velocityTracker2.recycle();
                    this.f644B = null;
                }
                m525s(0);
                edgeEffect.onRelease();
                edgeEffect2.onRelease();
            } else if (actionMasked == 2) {
                int iFindPointerIndex = motionEvent.findPointerIndex(this.f650H);
                if (iFindPointerIndex == -1) {
                    Log.e("NestedScrollView", "Invalid pointerId=" + this.f650H + " in onTouchEvent");
                } else {
                    int y = (int) motionEvent.getY(iFindPointerIndex);
                    int i5 = this.f667w - y;
                    float x = motionEvent.getX(iFindPointerIndex) / getWidth();
                    float height = i5 / getHeight();
                    if (gk5.m4212l(edgeEffect) != 0.0f) {
                        fM4218u = -gk5.m4218u(edgeEffect, -height, x);
                        if (gk5.m4212l(edgeEffect) == 0.0f) {
                            edgeEffect.onRelease();
                        }
                    } else if (gk5.m4212l(edgeEffect2) != 0.0f) {
                        fM4218u = gk5.m4218u(edgeEffect2, height, 1.0f - x);
                        if (gk5.m4212l(edgeEffect2) == 0.0f) {
                            edgeEffect2.onRelease();
                        }
                    } else {
                        iRound = Math.round(f * getHeight());
                        if (iRound != 0) {
                            invalidate();
                        }
                        i = i5 - iRound;
                        if (!this.f643A) {
                            iAbs = Math.abs(i);
                            i2 = this.f647E;
                            if (iAbs > i2) {
                                parent2 = getParent();
                                if (parent2 != null) {
                                    parent2.requestDisallowInterceptTouchEvent(true);
                                }
                                this.f643A = true;
                                if (i > 0) {
                                    i -= i2;
                                } else {
                                    i += i2;
                                }
                            }
                        }
                        if (this.f643A) {
                            int iM520n = m520n(i, 1, motionEvent, (int) motionEvent.getX(iFindPointerIndex), 0, false);
                            this.f667w = y - iM520n;
                            this.f653K += iM520n;
                        }
                    }
                    f = fM4218u;
                    iRound = Math.round(f * getHeight());
                    if (iRound != 0) {
                        invalidate();
                    }
                    i = i5 - iRound;
                    if (!this.f643A) {
                        iAbs = Math.abs(i);
                        i2 = this.f647E;
                        if (iAbs > i2) {
                            parent2 = getParent();
                            if (parent2 != null) {
                                parent2.requestDisallowInterceptTouchEvent(true);
                            }
                            this.f643A = true;
                            if (i > 0) {
                                i -= i2;
                            } else {
                                i += i2;
                            }
                        }
                    }
                    if (this.f643A) {
                        int iM520n2 = m520n(i, 1, motionEvent, (int) motionEvent.getX(iFindPointerIndex), 0, false);
                        this.f667w = y - iM520n2;
                        this.f653K += iM520n2;
                    }
                }
            } else if (actionMasked == 3) {
                if (this.f643A && getChildCount() > 0) {
                    if (this.f663d.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                        postInvalidateOnAnimation();
                    }
                }
                this.f650H = -1;
                this.f643A = false;
                VelocityTracker velocityTracker3 = this.f644B;
                if (velocityTracker3 != null) {
                    velocityTracker3.recycle();
                    this.f644B = null;
                }
                m525s(0);
                edgeEffect.onRelease();
                edgeEffect2.onRelease();
            } else if (actionMasked == 5) {
                int actionIndex = motionEvent.getActionIndex();
                this.f667w = (int) motionEvent.getY(actionIndex);
                this.f650H = motionEvent.getPointerId(actionIndex);
            } else if (actionMasked == 6) {
                m516j(motionEvent);
                this.f667w = (int) motionEvent.getY(motionEvent.findPointerIndex(this.f650H));
            }
        } else {
            if (getChildCount() == 0) {
                return false;
            }
            if (this.f643A && (parent = getParent()) != null) {
                parent.requestDisallowInterceptTouchEvent(true);
            }
            OverScroller overScroller = this.f663d;
            if (!overScroller.isFinished()) {
                overScroller.abortAnimation();
                m525s(1);
            }
            int y2 = (int) motionEvent.getY();
            int pointerId = motionEvent.getPointerId(0);
            this.f667w = y2;
            this.f650H = pointerId;
            m523q(2, 0);
        }
        VelocityTracker velocityTracker4 = this.f644B;
        if (velocityTracker4 != null) {
            velocityTracker4.addMovement(motionEventObtain);
        }
        motionEventObtain.recycle();
        return true;
    }

    /* JADX INFO: renamed from: p */
    public final void m522p(int i, int i2, boolean z) {
        if (getChildCount() == 0) {
            return;
        }
        if (AnimationUtils.currentAnimationTimeMillis() - this.f661b > 250) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            int height = childAt.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
            int height2 = (getHeight() - getPaddingTop()) - getPaddingBottom();
            int scrollY = getScrollY();
            int iMax = Math.max(0, Math.min(i2 + scrollY, Math.max(0, height - height2))) - scrollY;
            this.f663d.startScroll(getScrollX(), scrollY, 0, iMax, 250);
            if (z) {
                m523q(2, 1);
            } else {
                m525s(1);
            }
            this.f654L = getScrollY();
            postInvalidateOnAnimation();
        } else {
            OverScroller overScroller = this.f663d;
            if (!overScroller.isFinished()) {
                overScroller.abortAnimation();
                m525s(1);
            }
            scrollBy(i, i2);
        }
        this.f661b = AnimationUtils.currentAnimationTimeMillis();
    }

    /* JADX INFO: renamed from: q */
    public final boolean m523q(int i, int i2) {
        return this.f657O.m1633g(2, i2);
    }

    /* JADX INFO: renamed from: r */
    public final boolean m524r(MotionEvent motionEvent) {
        boolean z;
        EdgeEffect edgeEffect = this.f664e;
        if (gk5.m4212l(edgeEffect) != 0.0f) {
            gk5.m4218u(edgeEffect, 0.0f, motionEvent.getX() / getWidth());
            z = true;
        } else {
            z = false;
        }
        EdgeEffect edgeEffect2 = this.f665f;
        if (gk5.m4212l(edgeEffect2) == 0.0f) {
            return z;
        }
        gk5.m4218u(edgeEffect2, 0.0f, 1.0f - (motionEvent.getX() / getWidth()));
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestChildFocus(View view, View view2) {
        if (this.f668x) {
            this.f670z = view2;
        } else {
            Rect rect = this.f662c;
            view2.getDrawingRect(rect);
            offsetDescendantRectToMyCoords(view2, rect);
            int iM509b = m509b(rect);
            if (iM509b != 0) {
                scrollBy(0, iM509b);
            }
        }
        super.requestChildFocus(view, view2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z) {
        rect.offset(view.getLeft() - view.getScrollX(), view.getTop() - view.getScrollY());
        int iM509b = m509b(rect);
        boolean z2 = iM509b != 0;
        if (z2) {
            if (z) {
                scrollBy(0, iM509b);
                return z2;
            }
            m522p(0, iM509b, false);
        }
        return z2;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        VelocityTracker velocityTracker;
        if (z && (velocityTracker = this.f644B) != null) {
            velocityTracker.recycle();
            this.f644B = null;
        }
        super.requestDisallowInterceptTouchEvent(z);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        this.f668x = true;
        super.requestLayout();
    }

    /* JADX INFO: renamed from: s */
    public final void m525s(int i) {
        this.f657O.m1634h(i);
    }

    @Override // android.view.View
    public final void scrollTo(int i, int i2) {
        if (getChildCount() > 0) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            int width = (getWidth() - getPaddingLeft()) - getPaddingRight();
            int width2 = childAt.getWidth() + layoutParams.leftMargin + layoutParams.rightMargin;
            int height = (getHeight() - getPaddingTop()) - getPaddingBottom();
            int height2 = childAt.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
            if (width >= width2 || i < 0) {
                i = 0;
            } else if (width + i > width2) {
                i = width2 - width;
            }
            if (height >= height2 || i2 < 0) {
                i2 = 0;
            } else if (height + i2 > height2) {
                i2 = height2 - height;
            }
            if (i == getScrollX() && i2 == getScrollY()) {
                return;
            }
            super.scrollTo(i, i2);
        }
    }

    public void setFillViewport(boolean z) {
        if (z != this.f645C) {
            this.f645C = z;
            requestLayout();
        }
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z) {
        bs2 bs2Var = this.f657O;
        if (bs2Var.f1713d) {
            ViewGroup viewGroup = bs2Var.f1712c;
            WeakHashMap weakHashMap = cs4.f3237a;
            viewGroup.stopNestedScroll();
        }
        bs2Var.f1713d = z;
    }

    public void setSmoothScrollingEnabled(boolean z) {
        this.f646D = z;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return true;
    }

    @Override // android.view.View
    public final boolean startNestedScroll(int i) {
        return this.f657O.m1633g(i, 0);
    }

    @Override // android.view.View
    public final void stopNestedScroll() {
        m525s(0);
    }

    @Override // p000.cs2
    public final void onNestedScroll(View view, int i, int i2, int i3, int i4, int i5) {
        m515i(i4, i5, null);
    }

    @Override // p000.ds2
    public final void onNestedScroll(View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        m515i(i4, i5, iArr);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onStartNestedScroll(View view, View view2, int i) {
        return onStartNestedScroll(view, view2, i, 0);
    }

    @Override // p000.cs2
    public final void onNestedPreScroll(View view, int i, int i2, int[] iArr, int i3) {
        m510c(i, i2, iArr, null, i3);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScrollAccepted(View view, View view2, int i) {
        onNestedScrollAccepted(view, view2, i, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onStopNestedScroll(View view) {
        onStopNestedScroll(view, 0);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i) {
        if (getChildCount() <= 0) {
            super.addView(view, i);
        } else {
            C0522cg.m1953m("ScrollView can host only one direct child");
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void addView(View view, ViewGroup.LayoutParams layoutParams) {
        if (getChildCount() <= 0) {
            super.addView(view, layoutParams);
        } else {
            C0522cg.m1953m("ScrollView can host only one direct child");
        }
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        if (getChildCount() <= 0) {
            super.addView(view, i, layoutParams);
        } else {
            C0522cg.m1953m("ScrollView can host only one direct child");
        }
    }

    public void setOnScrollChangeListener(zr2 zr2Var) {
    }

    public NestedScrollView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C1261R.attr.nestedScrollViewStyle);
    }

    public NestedScrollView(Context context) {
        this(context, null);
    }
}
