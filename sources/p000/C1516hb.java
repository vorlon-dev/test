package p000;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.widget.ImageView;

/* JADX INFO: renamed from: hb */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public class C1516hb extends ImageView {

    /* JADX INFO: renamed from: a */
    public final C1307da f6473a;

    /* JADX INFO: renamed from: b */
    public final C1474gb f6474b;

    /* JADX INFO: renamed from: c */
    public boolean f6475c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1516hb(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        hf4.m4509a(context);
        this.f6475c = false;
        zc4.m11955a(this, getContext());
        C1307da c1307da = new C1307da(this);
        this.f6473a = c1307da;
        c1307da.m2936d(attributeSet, i);
        C1474gb c1474gb = new C1474gb(this);
        this.f6474b = c1474gb;
        c1474gb.m4103h(attributeSet, i);
    }

    @Override // android.widget.ImageView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        C1307da c1307da = this.f6473a;
        if (c1307da != null) {
            c1307da.m2933a();
        }
        C1474gb c1474gb = this.f6474b;
        if (c1474gb != null) {
            c1474gb.m4100d();
        }
    }

    public ColorStateList getSupportBackgroundTintList() {
        C1307da c1307da = this.f6473a;
        if (c1307da != null) {
            return c1307da.m2934b();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C1307da c1307da = this.f6473a;
        if (c1307da != null) {
            return c1307da.m2935c();
        }
        return null;
    }

    public ColorStateList getSupportImageTintList() {
        o60 o60Var;
        C1474gb c1474gb = this.f6474b;
        if (c1474gb == null || (o60Var = (o60) c1474gb.f5732d) == null) {
            return null;
        }
        return (ColorStateList) o60Var.f11634c;
    }

    public PorterDuff.Mode getSupportImageTintMode() {
        o60 o60Var;
        C1474gb c1474gb = this.f6474b;
        if (c1474gb == null || (o60Var = (o60) c1474gb.f5732d) == null) {
            return null;
        }
        return (PorterDuff.Mode) o60Var.f11635d;
    }

    @Override // android.widget.ImageView, android.view.View
    public final boolean hasOverlappingRendering() {
        return !(((ImageView) this.f6474b.f5731c).getBackground() instanceof RippleDrawable) && super.hasOverlappingRendering();
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C1307da c1307da = this.f6473a;
        if (c1307da != null) {
            c1307da.m2937e();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        C1307da c1307da = this.f6473a;
        if (c1307da != null) {
            c1307da.m2938f(i);
        }
    }

    @Override // android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        super.setImageBitmap(bitmap);
        C1474gb c1474gb = this.f6474b;
        if (c1474gb != null) {
            c1474gb.m4100d();
        }
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        C1474gb c1474gb = this.f6474b;
        if (c1474gb != null && drawable != null && !this.f6475c) {
            c1474gb.f5730b = drawable.getLevel();
        }
        super.setImageDrawable(drawable);
        if (c1474gb != null) {
            c1474gb.m4100d();
            if (this.f6475c) {
                return;
            }
            ImageView imageView = (ImageView) c1474gb.f5731c;
            if (imageView.getDrawable() != null) {
                imageView.getDrawable().setLevel(c1474gb.f5730b);
            }
        }
    }

    @Override // android.widget.ImageView
    public void setImageLevel(int i) {
        super.setImageLevel(i);
        this.f6475c = true;
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i) {
        C1474gb c1474gb = this.f6474b;
        if (c1474gb != null) {
            ImageView imageView = (ImageView) c1474gb.f5731c;
            if (i != 0) {
                Drawable drawableM10766e = vx5.m10766e(imageView.getContext(), i);
                if (drawableM10766e != null) {
                    oo0.m8552a(drawableM10766e);
                }
                imageView.setImageDrawable(drawableM10766e);
            } else {
                imageView.setImageDrawable(null);
            }
            c1474gb.m4100d();
        }
    }

    @Override // android.widget.ImageView
    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        C1474gb c1474gb = this.f6474b;
        if (c1474gb != null) {
            c1474gb.m4100d();
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C1307da c1307da = this.f6473a;
        if (c1307da != null) {
            c1307da.m2940h(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C1307da c1307da = this.f6473a;
        if (c1307da != null) {
            c1307da.m2941i(mode);
        }
    }

    public void setSupportImageTintList(ColorStateList colorStateList) {
        C1474gb c1474gb = this.f6474b;
        if (c1474gb != null) {
            if (((o60) c1474gb.f5732d) == null) {
                c1474gb.f5732d = new o60();
            }
            o60 o60Var = (o60) c1474gb.f5732d;
            o60Var.f11634c = colorStateList;
            o60Var.f11633b = true;
            c1474gb.m4100d();
        }
    }

    public void setSupportImageTintMode(PorterDuff.Mode mode) {
        C1474gb c1474gb = this.f6474b;
        if (c1474gb != null) {
            if (((o60) c1474gb.f5732d) == null) {
                c1474gb.f5732d = new o60();
            }
            o60 o60Var = (o60) c1474gb.f5732d;
            o60Var.f11635d = mode;
            o60Var.f11632a = true;
            c1474gb.m4100d();
        }
    }
}
