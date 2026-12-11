package androidx.appcompat.view.menu;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import p000.AbstractC2448l5;
import p000.C2401k5;
import p000.C2408kc;
import p000.InterfaceC2690q5;
import p000.gk2;
import p000.hk3;
import p000.jj2;
import p000.kj2;
import p000.rj2;
import p000.w95;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public class ActionMenuItemView extends C2408kc implements gk2, View.OnClickListener, InterfaceC2690q5 {

    /* JADX INFO: renamed from: A */
    public C2401k5 f455A;

    /* JADX INFO: renamed from: B */
    public AbstractC2448l5 f456B;

    /* JADX INFO: renamed from: C */
    public boolean f457C;

    /* JADX INFO: renamed from: D */
    public boolean f458D;

    /* JADX INFO: renamed from: E */
    public final int f459E;

    /* JADX INFO: renamed from: F */
    public int f460F;

    /* JADX INFO: renamed from: G */
    public final int f461G;

    /* JADX INFO: renamed from: w */
    public rj2 f462w;

    /* JADX INFO: renamed from: x */
    public CharSequence f463x;

    /* JADX INFO: renamed from: y */
    public Drawable f464y;

    /* JADX INFO: renamed from: z */
    public jj2 f465z;

    public ActionMenuItemView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Resources resources = context.getResources();
        this.f457C = m436g();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, hk3.f6660c, i, 0);
        this.f459E = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        typedArrayObtainStyledAttributes.recycle();
        this.f461G = (int) ((resources.getDisplayMetrics().density * 32.0f) + 0.5f);
        setOnClickListener(this);
        this.f460F = -1;
        setSaveEnabled(false);
    }

    @Override // p000.gk2
    /* JADX INFO: renamed from: a */
    public final void mo433a(rj2 rj2Var) {
        this.f462w = rj2Var;
        setIcon(rj2Var.getIcon());
        setTitle(rj2Var.getTitleCondensed());
        setId(rj2Var.f14799a);
        setVisibility(rj2Var.isVisible() ? 0 : 8);
        setEnabled(rj2Var.isEnabled());
        if (rj2Var.hasSubMenu() && this.f455A == null) {
            this.f455A = new C2401k5(this);
        }
    }

    @Override // p000.InterfaceC2690q5
    /* JADX INFO: renamed from: b */
    public final boolean mo434b() {
        return !TextUtils.isEmpty(getText());
    }

    @Override // p000.InterfaceC2690q5
    /* JADX INFO: renamed from: c */
    public final boolean mo435c() {
        return !TextUtils.isEmpty(getText()) && this.f462w.getIcon() == null;
    }

    /* JADX INFO: renamed from: g */
    public final boolean m436g() {
        Configuration configuration = getContext().getResources().getConfiguration();
        int i = configuration.screenWidthDp;
        int i2 = configuration.screenHeightDp;
        if (i < 480) {
            return (i >= 640 && i2 >= 480) || configuration.orientation == 2;
        }
        return true;
    }

    @Override // android.widget.TextView, android.view.View
    public CharSequence getAccessibilityClassName() {
        return Button.class.getName();
    }

    @Override // p000.gk2
    public rj2 getItemData() {
        return this.f462w;
    }

    /* JADX INFO: renamed from: h */
    public final void m437h() {
        boolean z = true;
        boolean z2 = !TextUtils.isEmpty(this.f463x);
        if (this.f464y != null && ((this.f462w.f14823y & 4) != 4 || (!this.f457C && !this.f458D))) {
            z = false;
        }
        boolean z3 = z2 & z;
        setText(z3 ? this.f463x : null);
        CharSequence charSequence = this.f462w.f14815q;
        if (TextUtils.isEmpty(charSequence)) {
            setContentDescription(z3 ? null : this.f462w.f14803e);
        } else {
            setContentDescription(charSequence);
        }
        CharSequence charSequence2 = this.f462w.f14816r;
        if (TextUtils.isEmpty(charSequence2)) {
            w95.m10960v(this, z3 ? null : this.f462w.f14803e);
        } else {
            w95.m10960v(this, charSequence2);
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        jj2 jj2Var = this.f465z;
        if (jj2Var != null) {
            jj2Var.mo439b(this.f462w);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.f457C = m436g();
        m437h();
    }

    @Override // p000.C2408kc, android.widget.TextView, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        boolean zIsEmpty = TextUtils.isEmpty(getText());
        if (!zIsEmpty && (i3 = this.f460F) >= 0) {
            super.setPadding(i3, getPaddingTop(), getPaddingRight(), getPaddingBottom());
        }
        super.onMeasure(i, i2);
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        int measuredWidth = getMeasuredWidth();
        int i4 = this.f459E;
        int iMin = mode == Integer.MIN_VALUE ? Math.min(size, i4) : i4;
        if (mode != 1073741824 && i4 > 0 && measuredWidth < iMin) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(iMin, 1073741824), i2);
        }
        if (!zIsEmpty || this.f464y == null) {
            return;
        }
        super.setPadding((getMeasuredWidth() - this.f464y.getBounds().width()) / 2, getPaddingTop(), getPaddingRight(), getPaddingBottom());
    }

    @Override // android.widget.TextView, android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        super.onRestoreInstanceState(null);
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        C2401k5 c2401k5;
        if (this.f462w.hasSubMenu() && (c2401k5 = this.f455A) != null && c2401k5.onTouch(this, motionEvent)) {
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setExpandedFormat(boolean z) {
        if (this.f458D != z) {
            this.f458D = z;
            rj2 rj2Var = this.f462w;
            if (rj2Var != null) {
                kj2 kj2Var = rj2Var.f14812n;
                kj2Var.f9279k = true;
                kj2Var.m6836p(true);
            }
        }
    }

    public void setIcon(Drawable drawable) {
        this.f464y = drawable;
        if (drawable != null) {
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = drawable.getIntrinsicHeight();
            int i = this.f461G;
            if (intrinsicWidth > i) {
                intrinsicHeight = (int) (intrinsicHeight * (i / intrinsicWidth));
                intrinsicWidth = i;
            }
            if (intrinsicHeight > i) {
                intrinsicWidth = (int) (intrinsicWidth * (i / intrinsicHeight));
            } else {
                i = intrinsicHeight;
            }
            drawable.setBounds(0, 0, intrinsicWidth, i);
        }
        setCompoundDrawables(drawable, null, null, null);
        m437h();
    }

    public void setItemInvoker(jj2 jj2Var) {
        this.f465z = jj2Var;
    }

    @Override // android.widget.TextView, android.view.View
    public final void setPadding(int i, int i2, int i3, int i4) {
        this.f460F = i;
        super.setPadding(i, i2, i3, i4);
    }

    public void setPopupCallback(AbstractC2448l5 abstractC2448l5) {
        this.f456B = abstractC2448l5;
    }

    public void setTitle(CharSequence charSequence) {
        this.f463x = charSequence;
        m437h();
    }

    public void setCheckable(boolean z) {
    }

    public void setChecked(boolean z) {
    }

    public ActionMenuItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ActionMenuItemView(Context context) {
        this(context, null);
    }
}
