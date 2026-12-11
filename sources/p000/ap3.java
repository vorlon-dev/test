package p000;

import android.content.res.Resources;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class ap3 {

    /* JADX INFO: renamed from: a */
    public final Resources f1048a;

    /* JADX INFO: renamed from: b */
    public final Resources.Theme f1049b;

    public ap3(Resources resources, Resources.Theme theme) {
        this.f1048a = resources;
        this.f1049b = theme;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && ap3.class == obj.getClass()) {
            ap3 ap3Var = (ap3) obj;
            if (this.f1048a.equals(ap3Var.f1048a) && Objects.equals(this.f1049b, ap3Var.f1049b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.f1048a, this.f1049b);
    }
}
