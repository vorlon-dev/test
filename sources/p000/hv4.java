package p000;

import android.view.ViewGroup;
import android.view.WindowId;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class hv4 {

    /* JADX INFO: renamed from: a */
    public final WindowId f6817a;

    public hv4(ViewGroup viewGroup) {
        this.f6817a = viewGroup.getWindowId();
    }

    public final boolean equals(Object obj) {
        return (obj instanceof hv4) && ((hv4) obj).f6817a.equals(this.f6817a);
    }

    public final int hashCode() {
        return this.f6817a.hashCode();
    }
}
