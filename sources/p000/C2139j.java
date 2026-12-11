package p000;

import android.graphics.RectF;
import java.util.Arrays;

/* JADX INFO: renamed from: j */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C2139j implements aa0 {

    /* JADX INFO: renamed from: a */
    public final float f7674a;

    public C2139j(float f) {
        this.f7674a = f;
    }

    @Override // p000.aa0
    /* JADX INFO: renamed from: a */
    public final float mo269a(RectF rectF) {
        return this.f7674a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C2139j) && this.f7674a == ((C2139j) obj).f7674a;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.f7674a)});
    }
}
