package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.google.firebase.firestore.FirebaseFirestoreSettings;
import com.zen.music.zenmusic.C1261R;
import p000.C2945w4;
import p000.gu3;
import p000.hk3;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public class ActionBarContainer extends FrameLayout {

    /* JADX INFO: renamed from: a */
    public boolean f485a;

    /* JADX INFO: renamed from: b */
    public View f486b;

    /* JADX INFO: renamed from: c */
    public View f487c;

    /* JADX INFO: renamed from: d */
    public Drawable f488d;

    /* JADX INFO: renamed from: e */
    public Drawable f489e;

    /* JADX INFO: renamed from: f */
    public Drawable f490f;

    /* JADX INFO: renamed from: v */
    public final boolean f491v;

    /* JADX INFO: renamed from: w */
    public boolean f492w;

    /* JADX INFO: renamed from: x */
    public final int f493x;

    public ActionBarContainer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setBackground(new C2945w4(this));
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, hk3.f6658a);
        boolean z = false;
        this.f488d = typedArrayObtainStyledAttributes.getDrawable(0);
        this.f489e = typedArrayObtainStyledAttributes.getDrawable(2);
        this.f493x = typedArrayObtainStyledAttributes.getDimensionPixelSize(13, -1);
        if (getId() == C1261R.id.split_action_bar) {
            this.f491v = true;
            this.f490f = typedArrayObtainStyledAttributes.getDrawable(1);
        }
        typedArrayObtainStyledAttributes.recycle();
        if (!this.f491v ? !(this.f488d != null || this.f489e != null) : this.f490f == null) {
            z = true;
        }
        setWillNotDraw(z);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.f488d;
        if (drawable != null && drawable.isStateful()) {
            this.f488d.setState(getDrawableState());
        }
        Drawable drawable2 = this.f489e;
        if (drawable2 != null && drawable2.isStateful()) {
            this.f489e.setState(getDrawableState());
        }
        Drawable drawable3 = this.f490f;
        if (drawable3 == null || !drawable3.isStateful()) {
            return;
        }
        this.f490f.setState(getDrawableState());
    }

    public View getTabContainer() {
        return null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.f488d;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
        Drawable drawable2 = this.f489e;
        if (drawable2 != null) {
            drawable2.jumpToCurrentState();
        }
        Drawable drawable3 = this.f490f;
        if (drawable3 != null) {
            drawable3.jumpToCurrentState();
        }
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        this.f486b = findViewById(C1261R.id.action_bar);
        this.f487c = findViewById(C1261R.id.action_context_bar);
    }

    @Override // android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        super.onHoverEvent(motionEvent);
        return true;
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return this.f485a || super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        boolean z2 = true;
        if (this.f491v) {
            Drawable drawable = this.f490f;
            if (drawable != null) {
                drawable.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            } else {
                z2 = false;
            }
        } else {
            if (this.f488d == null) {
                z2 = false;
            } else if (this.f486b.getVisibility() == 0) {
                this.f488d.setBounds(this.f486b.getLeft(), this.f486b.getTop(), this.f486b.getRight(), this.f486b.getBottom());
            } else {
                View view = this.f487c;
                if (view == null || view.getVisibility() != 0) {
                    this.f488d.setBounds(0, 0, 0, 0);
                } else {
                    this.f488d.setBounds(this.f487c.getLeft(), this.f487c.getTop(), this.f487c.getRight(), this.f487c.getBottom());
                }
            }
            this.f492w = false;
        }
        if (z2) {
            invalidate();
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        if (this.f486b == null && View.MeasureSpec.getMode(i2) == Integer.MIN_VALUE && (i3 = this.f493x) >= 0) {
            i2 = View.MeasureSpec.makeMeasureSpec(Math.min(i3, View.MeasureSpec.getSize(i2)), Integer.MIN_VALUE);
        }
        super.onMeasure(i, i2);
        if (this.f486b == null) {
            return;
        }
        View.MeasureSpec.getMode(i2);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        super.onTouchEvent(motionEvent);
        return true;
    }

    public void setPrimaryBackground(Drawable drawable) {
        Drawable drawable2 = this.f488d;
        if (drawable2 != null) {
            drawable2.setCallback(null);
            unscheduleDrawable(this.f488d);
        }
        this.f488d = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            View view = this.f486b;
            if (view != null) {
                this.f488d.setBounds(view.getLeft(), this.f486b.getTop(), this.f486b.getRight(), this.f486b.getBottom());
            }
        }
        boolean z = false;
        if (!this.f491v ? !(this.f488d != null || this.f489e != null) : this.f490f == null) {
            z = true;
        }
        setWillNotDraw(z);
        invalidate();
        invalidateOutline();
    }

    public void setSplitBackground(Drawable drawable) {
        Drawable drawable2;
        Drawable drawable3 = this.f490f;
        if (drawable3 != null) {
            drawable3.setCallback(null);
            unscheduleDrawable(this.f490f);
        }
        this.f490f = drawable;
        boolean z = this.f491v;
        boolean z2 = false;
        if (drawable != null) {
            drawable.setCallback(this);
            if (z && (drawable2 = this.f490f) != null) {
                drawable2.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            }
        }
        if (!z ? !(this.f488d != null || this.f489e != null) : this.f490f == null) {
            z2 = true;
        }
        setWillNotDraw(z2);
        invalidate();
        invalidateOutline();
    }

    public void setStackedBackground(Drawable drawable) {
        Drawable drawable2 = this.f489e;
        if (drawable2 != null) {
            drawable2.setCallback(null);
            unscheduleDrawable(this.f489e);
        }
        this.f489e = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            if (this.f492w && this.f489e != null) {
                throw null;
            }
        }
        boolean z = false;
        if (!this.f491v ? !(this.f488d != null || this.f489e != null) : this.f490f == null) {
            z = true;
        }
        setWillNotDraw(z);
        invalidate();
        invalidateOutline();
    }

    public void setTransitioning(boolean z) {
        this.f485a = z;
        setDescendantFocusability(z ? 393216 : FirebaseFirestoreSettings.DEFAULT_GRPC_FLOW_CONTROL_WINDOW);
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        boolean z = i == 0;
        Drawable drawable = this.f488d;
        if (drawable != null) {
            drawable.setVisible(z, false);
        }
        Drawable drawable2 = this.f489e;
        if (drawable2 != null) {
            drawable2.setVisible(z, false);
        }
        Drawable drawable3 = this.f490f;
        if (drawable3 != null) {
            drawable3.setVisible(z, false);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final ActionMode startActionModeForChild(View view, ActionMode.Callback callback, int i) {
        if (i != 0) {
            return super.startActionModeForChild(view, callback, i);
        }
        return null;
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        Drawable drawable2 = this.f488d;
        boolean z = this.f491v;
        if (drawable == drawable2 && !z) {
            return true;
        }
        if (drawable == this.f489e && this.f492w) {
            return true;
        }
        return (drawable == this.f490f && z) || super.verifyDrawable(drawable);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final ActionMode startActionModeForChild(View view, ActionMode.Callback callback) {
        return null;
    }

    public void setTabContainer(gu3 gu3Var) {
    }

    public ActionBarContainer(Context context) {
        this(context, null);
    }
}
