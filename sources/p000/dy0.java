package p000;

import java.util.Collections;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class dy0 {

    /* JADX INFO: renamed from: a */
    public final String f3959a;

    /* JADX INFO: renamed from: b */
    public final Map f3960b;

    public dy0(String str, Map map) {
        this.f3959a = str;
        this.f3960b = map;
    }

    /* JADX INFO: renamed from: a */
    public static dy0 m3237a(String str) {
        return new dy0(str, Collections.EMPTY_MAP);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dy0)) {
            return false;
        }
        dy0 dy0Var = (dy0) obj;
        return this.f3959a.equals(dy0Var.f3959a) && this.f3960b.equals(dy0Var.f3960b);
    }

    public final int hashCode() {
        return this.f3960b.hashCode() + (this.f3959a.hashCode() * 31);
    }

    public final String toString() {
        return "FieldDescriptor{name=" + this.f3959a + ", properties=" + this.f3960b.values() + "}";
    }
}
