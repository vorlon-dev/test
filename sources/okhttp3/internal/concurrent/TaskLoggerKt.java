package okhttp3.internal.concurrent;

import androidx.media3.common.C0104C;
import java.util.Arrays;
import java.util.logging.Logger;
import p000.n32;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class TaskLoggerKt {
    /* JADX INFO: renamed from: a */
    public static final void m8307a(Logger logger, Task task, TaskQueue taskQueue, String str) {
        logger.fine(taskQueue.f12268b + ' ' + String.format("%-22s", Arrays.copyOf(new Object[]{str}, 1)) + ": " + task.f12263a);
    }

    /* JADX INFO: renamed from: b */
    public static final String m8308b(long j) {
        String strM7635k;
        if (j <= -999500000) {
            strM7635k = n32.m7635k(new StringBuilder(), (j - 500000000) / C0104C.NANOS_PER_SECOND, " s ");
        } else if (j <= -999500) {
            strM7635k = n32.m7635k(new StringBuilder(), (j - 500000) / 1000000, " ms");
        } else if (j <= 0) {
            strM7635k = n32.m7635k(new StringBuilder(), (j - 500) / 1000, " µs");
        } else if (j < 999500) {
            strM7635k = n32.m7635k(new StringBuilder(), (j + 500) / 1000, " µs");
        } else {
            strM7635k = j < 999500000 ? n32.m7635k(new StringBuilder(), (j + 500000) / 1000000, " ms") : n32.m7635k(new StringBuilder(), (j + 500000000) / C0104C.NANOS_PER_SECOND, " s ");
        }
        return String.format("%6s", Arrays.copyOf(new Object[]{strM7635k}, 1));
    }
}
