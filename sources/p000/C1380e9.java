package p000;

import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.animation.AnimatorSet;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.AnimatedVectorDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import java.io.IOException;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: renamed from: e9 */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C1380e9 extends sq4 implements Animatable {

    /* JADX INFO: renamed from: c */
    public final Context f4154c;

    /* JADX INFO: renamed from: d */
    public C3073z4 f4155d = null;

    /* JADX INFO: renamed from: e */
    public ArrayList f4156e = null;

    /* JADX INFO: renamed from: f */
    public final C0463b9 f4157f = new C0463b9(this);

    /* JADX INFO: renamed from: b */
    public final C0513c9 f4153b = new C0513c9();

    public C1380e9(Context context) {
        this.f4154c = context;
    }

    @Override // p000.sq4, android.graphics.drawable.Drawable
    public final void applyTheme(Resources.Theme theme) {
        Drawable drawable = this.f15646a;
        if (drawable != null) {
            drawable.applyTheme(theme);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean canApplyTheme() {
        Drawable drawable = this.f15646a;
        if (drawable != null) {
            return drawable.canApplyTheme();
        }
        return false;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Drawable drawable = this.f15646a;
        if (drawable != null) {
            drawable.draw(canvas);
            return;
        }
        C0513c9 c0513c9 = this.f4153b;
        c0513c9.f2118a.draw(canvas);
        if (c0513c9.f2119b.isStarted()) {
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        Drawable drawable = this.f15646a;
        return drawable != null ? drawable.getAlpha() : this.f4153b.f2118a.getAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getChangingConfigurations() {
        Drawable drawable = this.f15646a;
        if (drawable != null) {
            return drawable.getChangingConfigurations();
        }
        int changingConfigurations = super.getChangingConfigurations();
        this.f4153b.getClass();
        return changingConfigurations;
    }

    @Override // android.graphics.drawable.Drawable
    public final ColorFilter getColorFilter() {
        Drawable drawable = this.f15646a;
        return drawable != null ? drawable.getColorFilter() : this.f4153b.f2118a.getColorFilter();
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        if (this.f15646a != null) {
            return new C1305d9(this.f15646a.getConstantState());
        }
        return null;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        Drawable drawable = this.f15646a;
        return drawable != null ? drawable.getIntrinsicHeight() : this.f4153b.f2118a.getIntrinsicHeight();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        Drawable drawable = this.f15646a;
        return drawable != null ? drawable.getIntrinsicWidth() : this.f4153b.f2118a.getIntrinsicWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        Drawable drawable = this.f15646a;
        return drawable != null ? drawable.getOpacity() : this.f4153b.f2118a.getOpacity();
    }

    @Override // android.graphics.drawable.Drawable
    public final void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        C0513c9 c0513c9;
        Drawable drawable = this.f15646a;
        if (drawable != null) {
            drawable.inflate(resources, xmlPullParser, attributeSet, theme);
            return;
        }
        int eventType = xmlPullParser.getEventType();
        int depth = xmlPullParser.getDepth() + 1;
        while (true) {
            c0513c9 = this.f4153b;
            if (eventType == 1 || (xmlPullParser.getDepth() < depth && eventType == 3)) {
                break;
            }
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                if ("animated-vector".equals(name)) {
                    TypedArray typedArrayM8836C = pd6.m8836C(resources, theme, attributeSet, AbstractC3062yw.f20055e);
                    int resourceId = typedArrayM8836C.getResourceId(0, 0);
                    if (resourceId != 0) {
                        br4 br4Var = new br4();
                        ThreadLocal threadLocal = bp3.f1658a;
                        br4Var.f15646a = resources.getDrawable(resourceId, theme);
                        new ar4(br4Var.f15646a.getConstantState());
                        br4Var.f1703f = false;
                        br4Var.setCallback(this.f4157f);
                        br4 br4Var2 = c0513c9.f2118a;
                        if (br4Var2 != null) {
                            br4Var2.setCallback(null);
                        }
                        c0513c9.f2118a = br4Var;
                    }
                    typedArrayM8836C.recycle();
                } else if ("target".equals(name)) {
                    TypedArray typedArrayObtainAttributes = resources.obtainAttributes(attributeSet, AbstractC3062yw.f20056f);
                    String string = typedArrayObtainAttributes.getString(0);
                    int resourceId2 = typedArrayObtainAttributes.getResourceId(1, 0);
                    if (resourceId2 != 0) {
                        Context context = this.f4154c;
                        if (context == null) {
                            typedArrayObtainAttributes.recycle();
                            C0522cg.m1953m("Context can't be null when inflating animators");
                            return;
                        }
                        Animator animatorLoadAnimator = AnimatorInflater.loadAnimator(context, resourceId2);
                        animatorLoadAnimator.setTarget(c0513c9.f2118a.f1699b.f20697b.f19946o.get(string));
                        if (c0513c9.f2120c == null) {
                            c0513c9.f2120c = new ArrayList();
                            c0513c9.f2121d = new C1478ge(0);
                        }
                        c0513c9.f2120c.add(animatorLoadAnimator);
                        c0513c9.f2121d.put(animatorLoadAnimator, string);
                    }
                    typedArrayObtainAttributes.recycle();
                } else {
                    continue;
                }
            }
            eventType = xmlPullParser.next();
        }
        if (c0513c9.f2119b == null) {
            c0513c9.f2119b = new AnimatorSet();
        }
        c0513c9.f2119b.playTogether(c0513c9.f2120c);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isAutoMirrored() {
        Drawable drawable = this.f15646a;
        return drawable != null ? drawable.isAutoMirrored() : this.f4153b.f2118a.isAutoMirrored();
    }

    @Override // android.graphics.drawable.Animatable
    public final boolean isRunning() {
        Drawable drawable = this.f15646a;
        return drawable != null ? ((AnimatedVectorDrawable) drawable).isRunning() : this.f4153b.f2119b.isRunning();
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        Drawable drawable = this.f15646a;
        return drawable != null ? drawable.isStateful() : this.f4153b.f2118a.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable mutate() {
        Drawable drawable = this.f15646a;
        if (drawable != null) {
            drawable.mutate();
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        Drawable drawable = this.f15646a;
        if (drawable != null) {
            drawable.setBounds(rect);
        } else {
            this.f4153b.f2118a.setBounds(rect);
        }
    }

    @Override // p000.sq4, android.graphics.drawable.Drawable
    public final boolean onLevelChange(int i) {
        Drawable drawable = this.f15646a;
        return drawable != null ? drawable.setLevel(i) : this.f4153b.f2118a.setLevel(i);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onStateChange(int[] iArr) {
        Drawable drawable = this.f15646a;
        return drawable != null ? drawable.setState(iArr) : this.f4153b.f2118a.setState(iArr);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        Drawable drawable = this.f15646a;
        if (drawable != null) {
            drawable.setAlpha(i);
        } else {
            this.f4153b.f2118a.setAlpha(i);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAutoMirrored(boolean z) {
        Drawable drawable = this.f15646a;
        if (drawable != null) {
            drawable.setAutoMirrored(z);
        } else {
            this.f4153b.f2118a.setAutoMirrored(z);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        Drawable drawable = this.f15646a;
        if (drawable != null) {
            drawable.setColorFilter(colorFilter);
        } else {
            this.f4153b.f2118a.setColorFilter(colorFilter);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTint(int i) {
        Drawable drawable = this.f15646a;
        if (drawable != null) {
            drawable.setTint(i);
        } else {
            this.f4153b.f2118a.setTint(i);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintList(ColorStateList colorStateList) {
        Drawable drawable = this.f15646a;
        if (drawable != null) {
            drawable.setTintList(colorStateList);
        } else {
            this.f4153b.f2118a.setTintList(colorStateList);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintMode(PorterDuff.Mode mode) {
        Drawable drawable = this.f15646a;
        if (drawable != null) {
            drawable.setTintMode(mode);
        } else {
            this.f4153b.f2118a.setTintMode(mode);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean setVisible(boolean z, boolean z2) {
        Drawable drawable = this.f15646a;
        if (drawable != null) {
            return drawable.setVisible(z, z2);
        }
        this.f4153b.f2118a.setVisible(z, z2);
        return super.setVisible(z, z2);
    }

    @Override // android.graphics.drawable.Animatable
    public final void start() {
        Drawable drawable = this.f15646a;
        if (drawable != null) {
            ((AnimatedVectorDrawable) drawable).start();
            return;
        }
        C0513c9 c0513c9 = this.f4153b;
        if (c0513c9.f2119b.isStarted()) {
            return;
        }
        c0513c9.f2119b.start();
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Animatable
    public final void stop() {
        Drawable drawable = this.f15646a;
        if (drawable != null) {
            ((AnimatedVectorDrawable) drawable).stop();
        } else {
            this.f4153b.f2119b.end();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet) throws XmlPullParserException, IOException {
        inflate(resources, xmlPullParser, attributeSet, null);
    }
}
