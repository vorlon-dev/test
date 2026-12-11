package p000;

import io.ktor.sse.ServerSentEventKt;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class d93 {

    /* JADX INFO: renamed from: a */
    public final Object f3529a;

    /* JADX INFO: renamed from: b */
    public final Object f3530b;

    public d93(Object obj, Object obj2) {
        this.f3529a = obj;
        this.f3530b = obj2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof d93)) {
            return false;
        }
        d93 d93Var = (d93) obj;
        return Objects.equals(d93Var.f3529a, this.f3529a) && Objects.equals(d93Var.f3530b, this.f3530b);
    }

    public final int hashCode() {
        Object obj = this.f3529a;
        int iHashCode = obj == null ? 0 : obj.hashCode();
        Object obj2 = this.f3530b;
        return iHashCode ^ (obj2 != null ? obj2.hashCode() : 0);
    }

    public final String toString() {
        return "Pair{" + this.f3529a + ServerSentEventKt.SPACE + this.f3530b + "}";
    }
}
