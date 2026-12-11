package p000;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class z46 {

    /* JADX INFO: renamed from: a */
    public final Class f20316a;

    /* JADX INFO: renamed from: b */
    public final Class f20317b;

    public z46(Class cls, Class cls2) {
        this.f20316a = cls;
        this.f20317b = cls2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof z46)) {
            return false;
        }
        z46 z46Var = (z46) obj;
        return z46Var.f20316a.equals(this.f20316a) && z46Var.f20317b.equals(this.f20317b);
    }

    public final int hashCode() {
        return Objects.hash(this.f20316a, this.f20317b);
    }

    public final String toString() {
        return ba0.m1375n(this.f20316a.getSimpleName(), " with primitive type: ", this.f20317b.getSimpleName());
    }
}
