package okhttp3.internal.http2.flowcontrol;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class WindowCounter {

    /* JADX INFO: renamed from: a */
    public final int f12625a;

    /* JADX INFO: renamed from: b */
    public long f12626b;

    /* JADX INFO: renamed from: c */
    public long f12627c;

    public WindowCounter(int i) {
        this.f12625a = i;
    }

    /* JADX INFO: renamed from: b */
    public static void m8482b(WindowCounter windowCounter, long j, long j2, int i) {
        if ((i & 1) != 0) {
            j = 0;
        }
        if ((i & 2) != 0) {
            j2 = 0;
        }
        synchronized (windowCounter) {
            try {
                if (j < 0) {
                    throw new IllegalStateException("Check failed.");
                }
                if (j2 < 0) {
                    throw new IllegalStateException("Check failed.");
                }
                long j3 = windowCounter.f12626b + j;
                windowCounter.f12626b = j3;
                long j4 = windowCounter.f12627c + j2;
                windowCounter.f12627c = j4;
                if (j4 > j3) {
                    throw new IllegalStateException("Check failed.");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final synchronized long m8483a() {
        return this.f12626b - this.f12627c;
    }

    public final String toString() {
        return "WindowCounter(streamId=" + this.f12625a + ", total=" + this.f12626b + ", acknowledged=" + this.f12627c + ", unacknowledged=" + m8483a() + ')';
    }
}
