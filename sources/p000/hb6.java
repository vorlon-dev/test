package p000;

import android.os.StrictMode;
import java.security.SecureRandom;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class hb6 {

    /* JADX INFO: renamed from: c */
    public static final hb6 f6494c;

    /* JADX INFO: renamed from: a */
    public final UUID f6495a;

    /* JADX INFO: renamed from: b */
    public final AtomicLong f6496b;

    static {
        StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
        try {
            f6494c = new hb6(UUID.randomUUID(), new SecureRandom().nextLong());
        } finally {
            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
        }
    }

    public hb6(UUID uuid, long j) {
        this.f6495a = uuid;
        this.f6496b = new AtomicLong((j ^ 25214903917L) & 281474976710655L);
    }

    /* JADX INFO: renamed from: a */
    public final long m4471a() {
        AtomicLong atomicLong;
        long j;
        long j2;
        long j3;
        do {
            atomicLong = this.f6496b;
            j = atomicLong.get();
            j2 = ((j * 25214903917L) + 11) & 281474976710655L;
            j3 = ((25214903917L * j2) + 11) & 281474976710655L;
        } while (!atomicLong.compareAndSet(j, j3));
        return (((long) ((int) (j2 >>> 16))) << 32) + ((long) ((int) (j3 >>> 16)));
    }

    /* JADX INFO: renamed from: b */
    public final UUID m4472b() {
        long jM4471a = m4471a() & (-61441);
        long jM4471a2 = m4471a() >>> 2;
        UUID uuid = this.f6495a;
        return new UUID(jM4471a ^ uuid.getMostSignificantBits(), jM4471a2 ^ uuid.getLeastSignificantBits());
    }
}
