package p000;

import android.view.animation.Animation;
import android.view.animation.Transformation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class sa4 extends Animation {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f15305a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ wa4 f15306b;

    public /* synthetic */ sa4(wa4 wa4Var, int i) {
        this.f15305a = i;
        this.f15306b = wa4Var;
    }

    @Override // android.view.animation.Animation
    public final void applyTransformation(float f, Transformation transformation) {
        int i = this.f15305a;
        wa4 wa4Var = this.f15306b;
        switch (i) {
            case 0:
                boolean z = wa4Var.mUsingCustomStart;
                int iAbs = wa4Var.mSpinnerOffsetEnd;
                if (!z) {
                    iAbs -= Math.abs(wa4Var.mOriginalOffsetTop);
                }
                int i2 = wa4Var.mFrom;
                wa4Var.setTargetOffsetTopAndBottom((i2 + ((int) ((iAbs - i2) * f))) - wa4Var.mCircleView.getTop());
                C3115zy c3115zy = wa4Var.mProgress;
                float f2 = 1.0f - f;
                C3065yy c3065yy = c3115zy.f20835a;
                if (f2 != c3065yy.f20131p) {
                    c3065yy.f20131p = f2;
                }
                c3115zy.invalidateSelf();
                break;
            case 1:
                float f3 = wa4Var.mStartingScale;
                wa4Var.setAnimationProgress(((-f3) * f) + f3);
                wa4Var.moveToStart(f);
                break;
            case 2:
                wa4Var.setAnimationProgress(f);
                break;
            case 3:
                wa4Var.setAnimationProgress(1.0f - f);
                break;
            default:
                wa4Var.moveToStart(f);
                break;
        }
    }
}
