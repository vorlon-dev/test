package p000;

import android.animation.ValueAnimator;
import com.google.android.material.bottomsheet.BottomSheetBehavior;

/* JADX INFO: renamed from: eq */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C1397eq implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ BottomSheetBehavior f4530a;

    public C1397eq(BottomSheetBehavior bottomSheetBehavior) {
        this.f4530a = bottomSheetBehavior;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        di2 di2Var = this.f4530a.f2497h;
        if (di2Var != null) {
            ci2 ci2Var = di2Var.f3718a;
            if (ci2Var.f2280i != fFloatValue) {
                ci2Var.f2280i = fFloatValue;
                di2Var.f3722e = true;
                di2Var.invalidateSelf();
            }
        }
    }
}
