package p000;

import java.util.Arrays;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class kq3 {

    /* JADX INFO: renamed from: a */
    public final int f9408a;

    /* JADX INFO: renamed from: b */
    public final int f9409b;

    /* JADX INFO: renamed from: c */
    public final int f9410c;

    /* JADX INFO: renamed from: d */
    public final AtomicInteger f9411d;

    public kq3(float f, float f2) {
        AtomicInteger atomicInteger = new AtomicInteger();
        this.f9411d = atomicInteger;
        this.f9410c = (int) (f2 * 1000.0f);
        int i = (int) (f * 1000.0f);
        this.f9408a = i;
        this.f9409b = i / 2;
        atomicInteger.set(i);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m6903a() {
        AtomicInteger atomicInteger;
        int i;
        int i2;
        do {
            atomicInteger = this.f9411d;
            i = atomicInteger.get();
            if (i == 0) {
                return false;
            }
            i2 = i - 1000;
        } while (!atomicInteger.compareAndSet(i, Math.max(i2, 0)));
        return i2 > this.f9409b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kq3)) {
            return false;
        }
        kq3 kq3Var = (kq3) obj;
        return this.f9408a == kq3Var.f9408a && this.f9410c == kq3Var.f9410c;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f9408a), Integer.valueOf(this.f9410c)});
    }
}
