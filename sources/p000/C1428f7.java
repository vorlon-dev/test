package p000;

import android.graphics.RectF;
import java.util.Arrays;

/* JADX INFO: renamed from: f7 */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C1428f7 implements aa0 {

    /* JADX INFO: renamed from: a */
    public final aa0 f4858a;

    /* JADX INFO: renamed from: b */
    public final float f4859b;

    public C1428f7(float f, aa0 aa0Var) {
        while (aa0Var instanceof C1428f7) {
            aa0Var = ((C1428f7) aa0Var).f4858a;
            f += ((C1428f7) aa0Var).f4859b;
        }
        this.f4858a = aa0Var;
        this.f4859b = f;
    }

    @Override // p000.aa0
    /* JADX INFO: renamed from: a */
    public final float mo269a(RectF rectF) {
        return Math.max(0.0f, this.f4858a.mo269a(rectF) + this.f4859b);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1428f7)) {
            return false;
        }
        C1428f7 c1428f7 = (C1428f7) obj;
        return this.f4858a.equals(c1428f7.f4858a) && this.f4859b == c1428f7.f4859b;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f4858a, Float.valueOf(this.f4859b)});
    }
}
