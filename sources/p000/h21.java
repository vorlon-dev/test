package p000;

import java.util.concurrent.CountDownLatch;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class h21 {

    /* JADX INFO: renamed from: a */
    public final CountDownLatch f6297a;

    /* JADX INFO: renamed from: b */
    public gb0 f6298b = null;

    public h21(CountDownLatch countDownLatch) {
        this.f6297a = countDownLatch;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h21)) {
            return false;
        }
        h21 h21Var = (h21) obj;
        return this.f6297a.equals(h21Var.f6297a) && nz1.m7903b(this.f6298b, h21Var.f6298b);
    }

    public final int hashCode() {
        int iHashCode = this.f6297a.hashCode() * 31;
        gb0 gb0Var = this.f6298b;
        return iHashCode + (gb0Var == null ? 0 : gb0Var.hashCode());
    }

    public final String toString() {
        return "Dependency(latch=" + this.f6297a + ", subscriber=" + this.f6298b + ')';
    }
}
