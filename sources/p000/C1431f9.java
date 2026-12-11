package p000;

import android.os.SystemClock;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: renamed from: f9 */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1431f9 {
    public static final a Companion = new a(null);

    /* JADX INFO: renamed from: a */
    public final long f4887a;

    /* JADX INFO: renamed from: b */
    public final long f4888b;

    /* JADX INFO: renamed from: c */
    public final long f4889c;

    /* JADX INFO: renamed from: d */
    public final long f4890d;

    /* JADX INFO: renamed from: e */
    public final long f4891e;

    /* JADX INFO: renamed from: f */
    public final AtomicLong f4892f;

    /* JADX INFO: renamed from: g */
    public final AtomicLong f4893g;

    /* JADX INFO: renamed from: h */
    public final AtomicLong f4894h;

    /* JADX INFO: renamed from: i */
    public final AtomicBoolean f4895i;

    public C1431f9(long j, long j2, long j3, long j4, long j5, qm2 qm2Var) {
        qm2Var.getClass();
        this.f4887a = j;
        this.f4888b = j2;
        this.f4889c = j3;
        this.f4890d = j4;
        this.f4891e = j5;
        int i = C2909v8.f17515k;
        this.f4892f = new AtomicLong(SystemClock.uptimeMillis());
        this.f4893g = new AtomicLong(0L);
        this.f4894h = new AtomicLong(0L);
        this.f4895i = new AtomicBoolean(false);
    }

    /* JADX INFO: renamed from: a */
    public final InterfaceC2513m9 m3573a(long j, AtomicLong atomicLong, boolean z) {
        int i = C2909v8.f17515k;
        long jUptimeMillis = SystemClock.uptimeMillis();
        long j2 = atomicLong.get();
        if (j2 != 0) {
            long j3 = jUptimeMillis - j2;
            if (j3 <= this.f4891e) {
                return new C1561i9(j, j3, z);
            }
        }
        atomicLong.set(jUptimeMillis);
        return z ? new C2357j9(j) : new C1513h9(j);
    }

    /* JADX INFO: renamed from: f9$a */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class a {
        public /* synthetic */ a(si0 si0Var) {
            this();
        }

        private a() {
        }
    }
}
