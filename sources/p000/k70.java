package p000;

import android.net.Uri;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class k70 {

    /* JADX INFO: renamed from: a */
    public final Uri f8987a;

    /* JADX INFO: renamed from: b */
    public final boolean f8988b;

    public k70(Uri uri, boolean z) {
        this.f8987a = uri;
        this.f8988b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!k70.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        obj.getClass();
        k70 k70Var = (k70) obj;
        return this.f8987a.equals(k70Var.f8987a) && this.f8988b == k70Var.f8988b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f8988b) + (this.f8987a.hashCode() * 31);
    }
}
