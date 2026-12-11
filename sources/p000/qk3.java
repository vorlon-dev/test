package p000;

import io.ktor.sse.ServerSentEventKt;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class qk3 {

    /* JADX INFO: renamed from: a */
    public final int f14225a;

    /* JADX INFO: renamed from: b */
    public final int f14226b;

    /* JADX INFO: renamed from: c */
    public final int f14227c;

    public qk3(int i, int i2, int i3) {
        this.f14225a = i;
        this.f14226b = i2;
        this.f14227c = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && qk3.class == obj.getClass()) {
            qk3 qk3Var = (qk3) obj;
            if (this.f14225a == qk3Var.f14225a && this.f14226b == qk3Var.f14226b && this.f14227c == qk3Var.f14227c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.f14225a), Integer.valueOf(this.f14226b), Integer.valueOf(this.f14227c));
    }

    public final String toString() {
        return this.f14226b + "," + this.f14227c + ServerSentEventKt.COLON + this.f14225a;
    }
}
