package p000;

import android.animation.ValueAnimator;

/* JADX INFO: renamed from: wy */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C2980wy implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C3065yy f18598a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C3115zy f18599b;

    public C2980wy(C3115zy c3115zy, C3065yy c3065yy) {
        this.f18599b = c3115zy;
        this.f18598a = c3065yy;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        C3065yy c3065yy = this.f18598a;
        C3115zy.m12118d(fFloatValue, c3065yy);
        C3115zy c3115zy = this.f18599b;
        c3115zy.m12119a(fFloatValue, c3065yy, false);
        c3115zy.invalidateSelf();
    }
}
