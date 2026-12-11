package p000;

import android.view.animation.Interpolator;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class o33 implements Interpolator {

    /* JADX INFO: renamed from: a */
    public final double f11572a;

    /* JADX INFO: renamed from: b */
    public final double f11573b;

    public o33(double d, double d2) {
        this.f11572a = d;
        this.f11573b = d2;
    }

    @Override // android.animation.TimeInterpolator
    public final float getInterpolation(float f) {
        return (float) ((Math.cos(this.f11573b * ((double) f)) * Math.pow(2.718281828459045d, ((double) (-f)) / this.f11572a) * (-1.0d)) + 1.0d);
    }
}
