package p000;

import androidx.media3.common.C0104C;
import java.util.Arrays;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class ih0 implements Comparable {

    /* JADX INFO: renamed from: d */
    public static final jg1 f7205d = new jg1(13);

    /* JADX INFO: renamed from: e */
    public static final long f7206e = -3153600000000000000L;

    /* JADX INFO: renamed from: a */
    public final jg1 f7207a;

    /* JADX INFO: renamed from: b */
    public final long f7208b;

    /* JADX INFO: renamed from: c */
    public volatile boolean f7209c;

    public ih0(long j) {
        jg1 jg1Var = f7205d;
        long jNanoTime = System.nanoTime();
        this.f7207a = jg1Var;
        long jMin = Math.min(3153600000000000000L, Math.max(f7206e, j));
        this.f7208b = jNanoTime + jMin;
        this.f7209c = jMin <= 0;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m4936a() {
        if (!this.f7209c) {
            long j = this.f7208b;
            this.f7207a.getClass();
            if (j - System.nanoTime() > 0) {
                return false;
            }
            this.f7209c = true;
        }
        return true;
    }

    /* JADX INFO: renamed from: b */
    public final long m4937b() {
        this.f7207a.getClass();
        long jNanoTime = System.nanoTime();
        if (!this.f7209c && this.f7208b - jNanoTime <= 0) {
            this.f7209c = true;
        }
        return this.f7208b - jNanoTime;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        ih0 ih0Var = (ih0) obj;
        jg1 jg1Var = ih0Var.f7207a;
        jg1 jg1Var2 = this.f7207a;
        if (jg1Var2 == jg1Var) {
            long j = this.f7208b - ih0Var.f7208b;
            if (j < 0) {
                return -1;
            }
            return j > 0 ? 1 : 0;
        }
        StringBuilder sb = new StringBuilder("Tickers (");
        sb.append(jg1Var2);
        jg1 jg1Var3 = ih0Var.f7207a;
        sb.append(" and ");
        sb.append(jg1Var3);
        sb.append(") don't match. Custom Ticker should only be used in tests!");
        throw new AssertionError(sb.toString());
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ih0)) {
            return false;
        }
        ih0 ih0Var = (ih0) obj;
        jg1 jg1Var = ih0Var.f7207a;
        jg1 jg1Var2 = this.f7207a;
        if (jg1Var2 != null ? jg1Var2 == jg1Var : jg1Var == null) {
            return this.f7208b == ih0Var.f7208b;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.asList(this.f7207a, Long.valueOf(this.f7208b)).hashCode();
    }

    public final String toString() {
        long jM4937b = m4937b();
        long jAbs = Math.abs(jM4937b) / C0104C.NANOS_PER_SECOND;
        long jAbs2 = Math.abs(jM4937b) % C0104C.NANOS_PER_SECOND;
        StringBuilder sb = new StringBuilder();
        if (jM4937b < 0) {
            sb.append('-');
        }
        sb.append(jAbs);
        if (jAbs2 > 0) {
            sb.append(String.format(Locale.US, ".%09d", Long.valueOf(jAbs2)));
        }
        sb.append("s from now");
        jg1 jg1Var = f7205d;
        jg1 jg1Var2 = this.f7207a;
        if (jg1Var2 != jg1Var) {
            sb.append(" (ticker=" + jg1Var2 + ")");
        }
        return sb.toString();
    }
}
