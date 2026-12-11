package p000;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import com.zen.music.zenmusic.C1261R;

/* JADX INFO: renamed from: ob */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C2599ob extends bm0 {

    /* JADX INFO: renamed from: f */
    public final C2558nb f11699f;

    /* JADX INFO: renamed from: v */
    public Drawable f11700v;

    /* JADX INFO: renamed from: w */
    public ColorStateList f11701w;

    /* JADX INFO: renamed from: x */
    public PorterDuff.Mode f11702x;

    /* JADX INFO: renamed from: y */
    public boolean f11703y;

    /* JADX INFO: renamed from: z */
    public boolean f11704z;

    public C2599ob(C2558nb c2558nb) {
        super(c2558nb);
        this.f11701w = null;
        this.f11702x = null;
        this.f11703y = false;
        this.f11704z = false;
        this.f11699f = c2558nb;
    }

    /* JADX INFO: renamed from: X */
    public final void m8023X() {
        Drawable drawable = this.f11700v;
        if (drawable != null) {
            if (this.f11703y || this.f11704z) {
                Drawable drawableMutate = drawable.mutate();
                this.f11700v = drawableMutate;
                if (this.f11703y) {
                    drawableMutate.setTintList(this.f11701w);
                }
                if (this.f11704z) {
                    this.f11700v.setTintMode(this.f11702x);
                }
                if (this.f11700v.isStateful()) {
                    this.f11700v.setState(this.f11699f.getDrawableState());
                }
            }
        }
    }

    /* JADX INFO: renamed from: Y */
    public final void m8024Y(Canvas canvas) {
        if (this.f11700v != null) {
            C2558nb c2558nb = this.f11699f;
            int max = c2558nb.getMax();
            if (max > 1) {
                int intrinsicWidth = this.f11700v.getIntrinsicWidth();
                int intrinsicHeight = this.f11700v.getIntrinsicHeight();
                int i = intrinsicWidth >= 0 ? intrinsicWidth / 2 : 1;
                int i2 = intrinsicHeight >= 0 ? intrinsicHeight / 2 : 1;
                this.f11700v.setBounds(-i, -i2, i, i2);
                float width = ((c2558nb.getWidth() - c2558nb.getPaddingLeft()) - c2558nb.getPaddingRight()) / max;
                int iSave = canvas.save();
                canvas.translate(c2558nb.getPaddingLeft(), c2558nb.getHeight() / 2);
                for (int i3 = 0; i3 <= max; i3++) {
                    this.f11700v.draw(canvas);
                    canvas.translate(width, 0.0f);
                }
                canvas.restoreToCount(iSave);
            }
        }
    }

    @Override // p000.bm0
    /* JADX INFO: renamed from: r */
    public final void mo1562r(AttributeSet attributeSet, int i) {
        super.mo1562r(attributeSet, C1261R.attr.seekBarStyle);
        C2558nb c2558nb = this.f11699f;
        Context context = c2558nb.getContext();
        int[] iArr = hk3.f6664g;
        jf4 jf4VarM6474i = jf4.m6474i(context, attributeSet, iArr, C1261R.attr.seekBarStyle);
        TypedArray typedArray = (TypedArray) jf4VarM6474i.f8404c;
        cs4.m2775h(c2558nb, c2558nb.getContext(), iArr, attributeSet, (TypedArray) jf4VarM6474i.f8404c, C1261R.attr.seekBarStyle);
        Drawable drawableM6480g = jf4VarM6474i.m6480g(0);
        if (drawableM6480g != null) {
            c2558nb.setThumb(drawableM6480g);
        }
        Drawable drawableM6479f = jf4VarM6474i.m6479f(1);
        Drawable drawable = this.f11700v;
        if (drawable != null) {
            drawable.setCallback(null);
        }
        this.f11700v = drawableM6479f;
        if (drawableM6479f != null) {
            drawableM6479f.setCallback(c2558nb);
            drawableM6479f.setLayoutDirection(c2558nb.getLayoutDirection());
            if (drawableM6479f.isStateful()) {
                drawableM6479f.setState(c2558nb.getDrawableState());
            }
            m8023X();
        }
        c2558nb.invalidate();
        if (typedArray.hasValue(3)) {
            this.f11702x = oo0.m8553b(typedArray.getInt(3, -1), this.f11702x);
            this.f11704z = true;
        }
        if (typedArray.hasValue(2)) {
            this.f11701w = jf4VarM6474i.m6478e(2);
            this.f11703y = true;
        }
        jf4VarM6474i.m6483k();
        m8023X();
    }
}
