package p000;

import android.view.DisplayCutout;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class kn0 {

    /* JADX INFO: renamed from: a */
    public final DisplayCutout f9355a;

    public kn0(DisplayCutout displayCutout) {
        this.f9355a = displayCutout;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || kn0.class != obj.getClass()) {
            return false;
        }
        return this.f9355a.equals(((kn0) obj).f9355a);
    }

    public final int hashCode() {
        return this.f9355a.hashCode();
    }

    public final String toString() {
        return "DisplayCutoutCompat{" + this.f9355a + "}";
    }
}
