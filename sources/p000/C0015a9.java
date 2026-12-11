package p000;

import android.content.res.ColorStateList;
import android.graphics.drawable.Animatable2;
import android.graphics.drawable.Drawable;

/* JADX INFO: renamed from: a9 */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C0015a9 extends Animatable2.AnimationCallback {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ yh2 f155a;

    public C0015a9(yh2 yh2Var) {
        this.f155a = yh2Var;
    }

    @Override // android.graphics.drawable.Animatable2.AnimationCallback
    public final void onAnimationEnd(Drawable drawable) {
        ColorStateList colorStateList = this.f155a.f19677b.f350D;
        if (colorStateList != null) {
            drawable.setTintList(colorStateList);
        }
    }

    @Override // android.graphics.drawable.Animatable2.AnimationCallback
    public final void onAnimationStart(Drawable drawable) {
        ai2 ai2Var = this.f155a.f19677b;
        ColorStateList colorStateList = ai2Var.f350D;
        if (colorStateList != null) {
            drawable.setTint(colorStateList.getColorForState(ai2Var.f354H, colorStateList.getDefaultColor()));
        }
    }
}
