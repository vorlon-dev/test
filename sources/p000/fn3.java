package p000;

import android.graphics.RectF;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class fn3 implements aa0 {

    /* JADX INFO: renamed from: a */
    public final float f5147a;

    public fn3(float f) {
        this.f5147a = f;
    }

    @Override // p000.aa0
    /* JADX INFO: renamed from: a */
    public final float mo269a(RectF rectF) {
        return rectF.height() * this.f5147a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof fn3) && this.f5147a == ((fn3) obj).f5147a;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.f5147a)});
    }
}
