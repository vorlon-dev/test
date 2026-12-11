package p000;

import android.view.animation.Animation;
import android.view.animation.Transformation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class ra4 extends Animation {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f14674a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f14675b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ wa4 f14676c;

    public ra4(wa4 wa4Var, int i, int i2) {
        this.f14676c = wa4Var;
        this.f14674a = i;
        this.f14675b = i2;
    }

    @Override // android.view.animation.Animation
    public final void applyTransformation(float f, Transformation transformation) {
        C3115zy c3115zy = this.f14676c.mProgress;
        int i = this.f14674a;
        c3115zy.setAlpha((int) (((this.f14675b - i) * f) + i));
    }
}
