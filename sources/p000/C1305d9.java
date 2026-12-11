package p000;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;

/* JADX INFO: renamed from: d9 */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C1305d9 extends Drawable.ConstantState {

    /* JADX INFO: renamed from: a */
    public final Drawable.ConstantState f3524a;

    public C1305d9(Drawable.ConstantState constantState) {
        this.f3524a = constantState;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final boolean canApplyTheme() {
        return this.f3524a.canApplyTheme();
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final int getChangingConfigurations() {
        return this.f3524a.getChangingConfigurations();
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable() {
        C1380e9 c1380e9 = new C1380e9(null);
        Drawable drawableNewDrawable = this.f3524a.newDrawable();
        c1380e9.f15646a = drawableNewDrawable;
        drawableNewDrawable.setCallback(c1380e9.f4157f);
        return c1380e9;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable(Resources resources) {
        C1380e9 c1380e9 = new C1380e9(null);
        Drawable drawableNewDrawable = this.f3524a.newDrawable(resources);
        c1380e9.f15646a = drawableNewDrawable;
        drawableNewDrawable.setCallback(c1380e9.f4157f);
        return c1380e9;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable(Resources resources, Resources.Theme theme) {
        C1380e9 c1380e9 = new C1380e9(null);
        Drawable drawableNewDrawable = this.f3524a.newDrawable(resources, theme);
        c1380e9.f15646a = drawableNewDrawable;
        drawableNewDrawable.setCallback(c1380e9.f4157f);
        return c1380e9;
    }
}
