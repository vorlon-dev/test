package p000;

import java.io.Serializable;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class aa4 implements x94, Serializable {

    /* JADX INFO: renamed from: a */
    public final Object f177a;

    public aa4(Object obj) {
        this.f177a = obj;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof aa4) {
            return tx3.m10184l(this.f177a, ((aa4) obj).f177a);
        }
        return false;
    }

    @Override // p000.x94
    public final Object get() {
        return this.f177a;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f177a});
    }

    public final String toString() {
        return "Suppliers.ofInstance(" + this.f177a + ")";
    }
}
