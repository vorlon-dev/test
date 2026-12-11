package p000;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.PopupWindow;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public class p82 implements h24 {

    /* JADX INFO: renamed from: P */
    public static final Method f13221P;

    /* JADX INFO: renamed from: Q */
    public static final Method f13222Q;

    /* JADX INFO: renamed from: C */
    public m82 f13225C;

    /* JADX INFO: renamed from: D */
    public View f13226D;

    /* JADX INFO: renamed from: E */
    public AdapterView.OnItemClickListener f13227E;

    /* JADX INFO: renamed from: F */
    public AdapterView.OnItemSelectedListener f13228F;

    /* JADX INFO: renamed from: K */
    public final Handler f13233K;

    /* JADX INFO: renamed from: M */
    public Rect f13235M;

    /* JADX INFO: renamed from: N */
    public boolean f13236N;

    /* JADX INFO: renamed from: O */
    public final C2359jb f13237O;

    /* JADX INFO: renamed from: a */
    public final Context f13238a;

    /* JADX INFO: renamed from: b */
    public ListAdapter f13239b;

    /* JADX INFO: renamed from: c */
    public vo0 f13240c;

    /* JADX INFO: renamed from: f */
    public int f13243f;

    /* JADX INFO: renamed from: v */
    public int f13244v;

    /* JADX INFO: renamed from: x */
    public boolean f13246x;

    /* JADX INFO: renamed from: y */
    public boolean f13247y;

    /* JADX INFO: renamed from: z */
    public boolean f13248z;

    /* JADX INFO: renamed from: d */
    public final int f13241d = -2;

    /* JADX INFO: renamed from: e */
    public int f13242e = -2;

    /* JADX INFO: renamed from: w */
    public final int f13245w = 1002;

    /* JADX INFO: renamed from: A */
    public int f13223A = 0;

    /* JADX INFO: renamed from: B */
    public final int f13224B = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: G */
    public final l82 f13229G = new l82(this, 1);

    /* JADX INFO: renamed from: H */
    public final o82 f13230H = new o82(this);

    /* JADX INFO: renamed from: I */
    public final n82 f13231I = new n82(this);

    /* JADX INFO: renamed from: J */
    public final l82 f13232J = new l82(this, 0);

    /* JADX INFO: renamed from: L */
    public final Rect f13234L = new Rect();

    static {
        if (Build.VERSION.SDK_INT <= 28) {
            try {
                f13221P = PopupWindow.class.getDeclaredMethod("setClipToScreenEnabled", Boolean.TYPE);
            } catch (NoSuchMethodException unused) {
                Log.i("ListPopupWindow", "Could not find method setClipToScreenEnabled() on PopupWindow. Oh well.");
            }
            try {
                f13222Q = PopupWindow.class.getDeclaredMethod("setEpicenterBounds", Rect.class);
            } catch (NoSuchMethodException unused2) {
                Log.i("ListPopupWindow", "Could not find method setEpicenterBounds(Rect) on PopupWindow. Oh well.");
            }
        }
    }

    public p82(Context context, AttributeSet attributeSet, int i, int i2) {
        int resourceId;
        this.f13238a = context;
        this.f13233K = new Handler(context.getMainLooper());
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, hk3.f6672o, i, 0);
        this.f13243f = typedArrayObtainStyledAttributes.getDimensionPixelOffset(0, 0);
        int dimensionPixelOffset = typedArrayObtainStyledAttributes.getDimensionPixelOffset(1, 0);
        this.f13244v = dimensionPixelOffset;
        if (dimensionPixelOffset != 0) {
            this.f13246x = true;
        }
        typedArrayObtainStyledAttributes.recycle();
        C2359jb c2359jb = new C2359jb(context, attributeSet, i, 0);
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, hk3.f6676s, i, 0);
        if (typedArrayObtainStyledAttributes2.hasValue(2)) {
            c2359jb.setOverlapAnchor(typedArrayObtainStyledAttributes2.getBoolean(2, false));
        }
        c2359jb.setBackgroundDrawable((!typedArrayObtainStyledAttributes2.hasValue(0) || (resourceId = typedArrayObtainStyledAttributes2.getResourceId(0, 0)) == 0) ? typedArrayObtainStyledAttributes2.getDrawable(0) : vx5.m10766e(context, resourceId));
        typedArrayObtainStyledAttributes2.recycle();
        this.f13237O = c2359jb;
        c2359jb.setInputMethodMode(1);
    }

    @Override // p000.h24
    /* JADX INFO: renamed from: a */
    public final boolean mo1265a() {
        return this.f13237O.isShowing();
    }

    /* JADX INFO: renamed from: b */
    public final int m8789b() {
        return this.f13243f;
    }

    /* JADX INFO: renamed from: c */
    public final void m8790c(int i) {
        this.f13243f = i;
    }

    @Override // p000.h24
    public final void dismiss() {
        C2359jb c2359jb = this.f13237O;
        c2359jb.dismiss();
        c2359jb.setContentView(null);
        this.f13240c = null;
        this.f13233K.removeCallbacks(this.f13229G);
    }

    /* JADX INFO: renamed from: f */
    public final Drawable m8791f() {
        return this.f13237O.getBackground();
    }

    /* JADX INFO: renamed from: i */
    public final void m8792i(int i) {
        this.f13244v = i;
        this.f13246x = true;
    }

    /* JADX INFO: renamed from: l */
    public final int m8793l() {
        if (this.f13246x) {
            return this.f13244v;
        }
        return 0;
    }

    /* JADX INFO: renamed from: m */
    public void mo8794m(ListAdapter listAdapter) {
        m82 m82Var = this.f13225C;
        if (m82Var == null) {
            this.f13225C = new m82(this);
        } else {
            ListAdapter listAdapter2 = this.f13239b;
            if (listAdapter2 != null) {
                listAdapter2.unregisterDataSetObserver(m82Var);
            }
        }
        this.f13239b = listAdapter;
        if (listAdapter != null) {
            listAdapter.registerDataSetObserver(this.f13225C);
        }
        vo0 vo0Var = this.f13240c;
        if (vo0Var != null) {
            vo0Var.setAdapter(this.f13239b);
        }
    }

    @Override // p000.h24
    /* JADX INFO: renamed from: n */
    public final vo0 mo1274n() {
        return this.f13240c;
    }

    /* JADX INFO: renamed from: o */
    public final void m8795o(Drawable drawable) {
        this.f13237O.setBackgroundDrawable(drawable);
    }

    /* JADX INFO: renamed from: p */
    public vo0 mo1990p(Context context, boolean z) {
        return new vo0(context, z);
    }

    /* JADX INFO: renamed from: q */
    public final void m8796q(int i) {
        Drawable background = this.f13237O.getBackground();
        if (background == null) {
            this.f13242e = i;
            return;
        }
        Rect rect = this.f13234L;
        background.getPadding(rect);
        this.f13242e = rect.left + rect.right + i;
    }

    @Override // p000.h24
    public final void show() {
        int i;
        int iMakeMeasureSpec;
        int paddingBottom;
        vo0 vo0Var;
        vo0 vo0Var2 = this.f13240c;
        Context context = this.f13238a;
        C2359jb c2359jb = this.f13237O;
        if (vo0Var2 == null) {
            vo0 vo0VarMo1990p = mo1990p(context, !this.f13236N);
            this.f13240c = vo0VarMo1990p;
            vo0VarMo1990p.setAdapter(this.f13239b);
            this.f13240c.setOnItemClickListener(this.f13227E);
            this.f13240c.setFocusable(true);
            this.f13240c.setFocusableInTouchMode(true);
            this.f13240c.setOnItemSelectedListener(new i82(this));
            this.f13240c.setOnScrollListener(this.f13231I);
            AdapterView.OnItemSelectedListener onItemSelectedListener = this.f13228F;
            if (onItemSelectedListener != null) {
                this.f13240c.setOnItemSelectedListener(onItemSelectedListener);
            }
            c2359jb.setContentView(this.f13240c);
        }
        Drawable background = c2359jb.getBackground();
        Rect rect = this.f13234L;
        if (background != null) {
            background.getPadding(rect);
            int i2 = rect.top;
            i = rect.bottom + i2;
            if (!this.f13246x) {
                this.f13244v = -i2;
            }
        } else {
            rect.setEmpty();
            i = 0;
        }
        int iM6354a = j82.m6354a(c2359jb, this.f13226D, this.f13244v, c2359jb.getInputMethodMode() == 2);
        int i3 = this.f13241d;
        if (i3 == -1) {
            paddingBottom = iM6354a + i;
        } else {
            int i4 = this.f13242e;
            if (i4 != -2) {
                iMakeMeasureSpec = i4 != -1 ? View.MeasureSpec.makeMeasureSpec(i4, 1073741824) : View.MeasureSpec.makeMeasureSpec(context.getResources().getDisplayMetrics().widthPixels - (rect.left + rect.right), 1073741824);
            } else {
                iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(context.getResources().getDisplayMetrics().widthPixels - (rect.left + rect.right), Integer.MIN_VALUE);
            }
            int iM10697a = this.f13240c.m10697a(iMakeMeasureSpec, iM6354a);
            paddingBottom = iM10697a + (iM10697a > 0 ? this.f13240c.getPaddingBottom() + this.f13240c.getPaddingTop() + i : 0);
        }
        boolean z = c2359jb.getInputMethodMode() == 2;
        c2359jb.setWindowLayoutType(this.f13245w);
        if (c2359jb.isShowing()) {
            if (this.f13226D.isAttachedToWindow()) {
                int width = this.f13242e;
                if (width == -1) {
                    width = -1;
                } else if (width == -2) {
                    width = this.f13226D.getWidth();
                }
                if (i3 == -1) {
                    i3 = z ? paddingBottom : -1;
                    int i5 = this.f13242e;
                    if (z) {
                        c2359jb.setWidth(i5 == -1 ? -1 : 0);
                        c2359jb.setHeight(0);
                    } else {
                        c2359jb.setWidth(i5 == -1 ? -1 : 0);
                        c2359jb.setHeight(-1);
                    }
                } else if (i3 == -2) {
                    i3 = paddingBottom;
                }
                c2359jb.setOutsideTouchable(true);
                int i6 = width;
                View view = this.f13226D;
                int i7 = this.f13243f;
                int i8 = this.f13244v;
                int i9 = i6 < 0 ? -1 : i6;
                if (i3 < 0) {
                    i3 = -1;
                }
                c2359jb.update(view, i7, i8, i9, i3);
                return;
            }
            return;
        }
        int width2 = this.f13242e;
        if (width2 == -1) {
            width2 = -1;
        } else if (width2 == -2) {
            width2 = this.f13226D.getWidth();
        }
        if (i3 == -1) {
            i3 = -1;
        } else if (i3 == -2) {
            i3 = paddingBottom;
        }
        c2359jb.setWidth(width2);
        c2359jb.setHeight(i3);
        if (Build.VERSION.SDK_INT <= 28) {
            Method method = f13221P;
            if (method != null) {
                try {
                    method.invoke(c2359jb, Boolean.TRUE);
                } catch (Exception unused) {
                    Log.i("ListPopupWindow", "Could not call setClipToScreenEnabled() on PopupWindow. Oh well.");
                }
            }
        } else {
            k82.m6699b(c2359jb, true);
        }
        c2359jb.setOutsideTouchable(true);
        c2359jb.setTouchInterceptor(this.f13230H);
        if (this.f13248z) {
            c2359jb.setOverlapAnchor(this.f13247y);
        }
        if (Build.VERSION.SDK_INT <= 28) {
            Method method2 = f13222Q;
            if (method2 != null) {
                try {
                    method2.invoke(c2359jb, this.f13235M);
                } catch (Exception e) {
                    Log.e("ListPopupWindow", "Could not invoke setEpicenterBounds on PopupWindow", e);
                }
            }
        } else {
            k82.m6698a(c2359jb, this.f13235M);
        }
        c2359jb.showAsDropDown(this.f13226D, this.f13243f, this.f13244v, this.f13223A);
        this.f13240c.setSelection(-1);
        if ((!this.f13236N || this.f13240c.isInTouchMode()) && (vo0Var = this.f13240c) != null) {
            vo0Var.setListSelectionHidden(true);
            vo0Var.requestLayout();
        }
        if (this.f13236N) {
            return;
        }
        this.f13233K.post(this.f13232J);
    }
}
