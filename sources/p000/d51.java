package p000;

import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class d51 {

    /* JADX INFO: renamed from: a */
    public String f3439a;

    /* JADX INFO: renamed from: b */
    public String f3440b;

    /* JADX INFO: renamed from: c */
    public List f3441c;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d51)) {
            return false;
        }
        d51 d51Var = (d51) obj;
        return Objects.equals(this.f3439a, d51Var.f3439a) && Objects.equals(this.f3440b, d51Var.f3440b) && Objects.equals(this.f3441c, d51Var.f3441c);
    }

    public final int hashCode() {
        return Objects.hash(this.f3439a, this.f3440b, this.f3441c);
    }
}
