package p000;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Build;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityManager;
import android.widget.TextView;
import androidx.media3.common.C0104C;
import com.zen.music.zenmusic.C1261R;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class lj4 implements View.OnLongClickListener, View.OnHoverListener, View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: A */
    public static lj4 f9986A;

    /* JADX INFO: renamed from: z */
    public static lj4 f9987z;

    /* JADX INFO: renamed from: a */
    public final View f9988a;

    /* JADX INFO: renamed from: b */
    public final CharSequence f9989b;

    /* JADX INFO: renamed from: c */
    public final int f9990c;

    /* JADX INFO: renamed from: d */
    public final kj4 f9991d;

    /* JADX INFO: renamed from: e */
    public final kj4 f9992e;

    /* JADX INFO: renamed from: f */
    public int f9993f;

    /* JADX INFO: renamed from: v */
    public int f9994v;

    /* JADX INFO: renamed from: w */
    public mj4 f9995w;

    /* JADX INFO: renamed from: x */
    public boolean f9996x;

    /* JADX INFO: renamed from: y */
    public boolean f9997y;

    /* JADX WARN: Type inference failed for: r0v0, types: [kj4] */
    /* JADX WARN: Type inference failed for: r0v1, types: [kj4] */
    public lj4(View view, CharSequence charSequence) {
        final int i = 0;
        this.f9991d = new Runnable(this) { // from class: kj4

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ lj4 f9297b;

            {
                this.f9297b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                int i2 = i;
                lj4 lj4Var = this.f9297b;
                switch (i2) {
                    case 0:
                        lj4Var.m7258c(false);
                        break;
                    default:
                        lj4Var.m7257a();
                        break;
                }
            }
        };
        final int i2 = 1;
        this.f9992e = new Runnable(this) { // from class: kj4

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ lj4 f9297b;

            {
                this.f9297b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                int i3 = i2;
                lj4 lj4Var = this.f9297b;
                switch (i3) {
                    case 0:
                        lj4Var.m7258c(false);
                        break;
                    default:
                        lj4Var.m7257a();
                        break;
                }
            }
        };
        this.f9988a = view;
        this.f9989b = charSequence;
        ViewConfiguration viewConfiguration = ViewConfiguration.get(view.getContext());
        int i3 = ds4.f3887a;
        this.f9990c = Build.VERSION.SDK_INT >= 28 ? p80.m8779o(viewConfiguration) : viewConfiguration.getScaledTouchSlop() / 2;
        this.f9997y = true;
        view.setOnLongClickListener(this);
        view.setOnHoverListener(this);
    }

    /* JADX INFO: renamed from: b */
    public static void m7256b(lj4 lj4Var) {
        lj4 lj4Var2 = f9987z;
        if (lj4Var2 != null) {
            lj4Var2.f9988a.removeCallbacks(lj4Var2.f9991d);
        }
        f9987z = lj4Var;
        if (lj4Var != null) {
            lj4Var.f9988a.postDelayed(lj4Var.f9991d, ViewConfiguration.getLongPressTimeout());
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m7257a() {
        lj4 lj4Var = f9986A;
        View view = this.f9988a;
        if (lj4Var == this) {
            f9986A = null;
            mj4 mj4Var = this.f9995w;
            if (mj4Var != null) {
                View view2 = (View) mj4Var.f10652b;
                if (view2.getParent() != null) {
                    ((WindowManager) ((Context) mj4Var.f10651a).getSystemService("window")).removeView(view2);
                }
                this.f9995w = null;
                this.f9997y = true;
                view.removeOnAttachStateChangeListener(this);
            } else {
                Log.e("TooltipCompatHandler", "sActiveHandler.mPopup == null");
            }
        }
        if (f9987z == this) {
            m7256b(null);
        }
        view.removeCallbacks(this.f9992e);
    }

    /* JADX INFO: renamed from: c */
    public final void m7258c(boolean z) {
        int height;
        int i;
        int i2;
        int i3;
        long longPressTimeout;
        long j;
        long j2;
        View view = this.f9988a;
        if (view.isAttachedToWindow()) {
            m7256b(null);
            lj4 lj4Var = f9986A;
            if (lj4Var != null) {
                lj4Var.m7257a();
            }
            f9986A = this;
            this.f9996x = z;
            Context context = view.getContext();
            mj4 mj4Var = new mj4();
            WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
            mj4Var.f10654d = layoutParams;
            mj4Var.f10655e = new Rect();
            mj4Var.f10656f = new int[2];
            mj4Var.f10657v = new int[2];
            mj4Var.f10651a = context;
            View viewInflate = LayoutInflater.from(context).inflate(C1261R.layout.abc_tooltip, (ViewGroup) null);
            mj4Var.f10652b = viewInflate;
            mj4Var.f10653c = (TextView) viewInflate.findViewById(C1261R.id.message);
            layoutParams.setTitle(mj4.class.getSimpleName());
            layoutParams.packageName = context.getPackageName();
            layoutParams.type = 1002;
            layoutParams.width = -2;
            layoutParams.height = -2;
            layoutParams.format = -3;
            layoutParams.windowAnimations = C1261R.style.Animation_AppCompat_Tooltip;
            layoutParams.flags = 24;
            View view2 = (View) mj4Var.f10652b;
            Context context2 = (Context) mj4Var.f10651a;
            this.f9995w = mj4Var;
            int width = this.f9993f;
            int i4 = this.f9994v;
            boolean z2 = this.f9996x;
            WindowManager.LayoutParams layoutParams2 = (WindowManager.LayoutParams) mj4Var.f10654d;
            if (view2.getParent() != null && view2.getParent() != null) {
                ((WindowManager) context2.getSystemService("window")).removeView(view2);
            }
            ((TextView) mj4Var.f10653c).setText(this.f9989b);
            int[] iArr = (int[]) mj4Var.f10657v;
            int[] iArr2 = (int[]) mj4Var.f10656f;
            Rect rect = (Rect) mj4Var.f10655e;
            layoutParams2.token = view.getApplicationWindowToken();
            int dimensionPixelOffset = context2.getResources().getDimensionPixelOffset(C1261R.dimen.tooltip_precise_anchor_threshold);
            if (view.getWidth() < dimensionPixelOffset) {
                width = view.getWidth() / 2;
            }
            if (view.getHeight() >= dimensionPixelOffset) {
                int dimensionPixelOffset2 = context2.getResources().getDimensionPixelOffset(C1261R.dimen.tooltip_precise_anchor_extra_offset);
                height = i4 + dimensionPixelOffset2;
                i = i4 - dimensionPixelOffset2;
            } else {
                height = view.getHeight();
                i = 0;
            }
            layoutParams2.gravity = 49;
            int dimensionPixelOffset3 = context2.getResources().getDimensionPixelOffset(z2 ? C1261R.dimen.tooltip_y_offset_touch : C1261R.dimen.tooltip_y_offset_non_touch);
            View rootView = view.getRootView();
            ViewGroup.LayoutParams layoutParams3 = rootView.getLayoutParams();
            int i5 = width;
            if (!(layoutParams3 instanceof WindowManager.LayoutParams) || ((WindowManager.LayoutParams) layoutParams3).type != 2) {
                for (Context context3 = view.getContext(); context3 instanceof ContextWrapper; context3 = ((ContextWrapper) context3).getBaseContext()) {
                    if (context3 instanceof Activity) {
                        rootView = ((Activity) context3).getWindow().getDecorView();
                        break;
                    }
                }
            }
            if (rootView == null) {
                Log.e("TooltipPopup", "Cannot find app view");
                i3 = 1;
            } else {
                rootView.getWindowVisibleDisplayFrame(rect);
                if (rect.left >= 0 || rect.top >= 0) {
                    i2 = 0;
                    i3 = 1;
                } else {
                    Resources resources = context2.getResources();
                    i3 = 1;
                    int identifier = resources.getIdentifier("status_bar_height", "dimen", "android");
                    int dimensionPixelSize = identifier != 0 ? resources.getDimensionPixelSize(identifier) : 0;
                    DisplayMetrics displayMetrics = resources.getDisplayMetrics();
                    i2 = 0;
                    rect.set(0, dimensionPixelSize, displayMetrics.widthPixels, displayMetrics.heightPixels);
                }
                rootView.getLocationOnScreen(iArr);
                view.getLocationOnScreen(iArr2);
                int i6 = iArr2[i2] - iArr[i2];
                iArr2[i2] = i6;
                iArr2[i3] = iArr2[i3] - iArr[i3];
                layoutParams2.x = (i6 + i5) - (rootView.getWidth() / 2);
                int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i2, i2);
                view2.measure(iMakeMeasureSpec, iMakeMeasureSpec);
                int measuredHeight = view2.getMeasuredHeight();
                int i7 = iArr2[i3];
                int i8 = ((i7 + i) - dimensionPixelOffset3) - measuredHeight;
                int i9 = i7 + height + dimensionPixelOffset3;
                if (z2) {
                    if (i8 >= 0) {
                        layoutParams2.y = i8;
                    } else {
                        layoutParams2.y = i9;
                    }
                } else if (measuredHeight + i9 <= rect.height()) {
                    layoutParams2.y = i9;
                } else {
                    layoutParams2.y = i8;
                }
            }
            ((WindowManager) context2.getSystemService("window")).addView(view2, layoutParams2);
            view.addOnAttachStateChangeListener(this);
            if (this.f9996x) {
                j2 = 2500;
            } else {
                WeakHashMap weakHashMap = cs4.f3237a;
                if ((view.getWindowSystemUiVisibility() & 1) == i3) {
                    longPressTimeout = ViewConfiguration.getLongPressTimeout();
                    j = C0104C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS;
                } else {
                    longPressTimeout = ViewConfiguration.getLongPressTimeout();
                    j = 15000;
                }
                j2 = j - longPressTimeout;
            }
            kj4 kj4Var = this.f9992e;
            view.removeCallbacks(kj4Var);
            view.postDelayed(kj4Var, j2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0066  */
    @Override // android.view.View.OnHoverListener
    public final boolean onHover(View view, MotionEvent motionEvent) {
        if (this.f9995w == null || !this.f9996x) {
            View view2 = this.f9988a;
            AccessibilityManager accessibilityManager = (AccessibilityManager) view2.getContext().getSystemService("accessibility");
            if (!accessibilityManager.isEnabled() || !accessibilityManager.isTouchExplorationEnabled()) {
                int action = motionEvent.getAction();
                if (action != 7) {
                    if (action == 10) {
                        this.f9997y = true;
                        m7257a();
                        return false;
                    }
                } else if (view2.isEnabled() && this.f9995w == null) {
                    int x = (int) motionEvent.getX();
                    int y = (int) motionEvent.getY();
                    if (this.f9997y) {
                        this.f9993f = x;
                        this.f9994v = y;
                        this.f9997y = false;
                        m7256b(this);
                    } else {
                        int iAbs = Math.abs(x - this.f9993f);
                        int i = this.f9990c;
                        if (iAbs > i || Math.abs(y - this.f9994v) > i) {
                            this.f9993f = x;
                            this.f9994v = y;
                            this.f9997y = false;
                            m7256b(this);
                        }
                    }
                }
            }
        }
        return false;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        this.f9993f = view.getWidth() / 2;
        this.f9994v = view.getHeight() / 2;
        m7258c(true);
        return true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        m7257a();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
    }
}
