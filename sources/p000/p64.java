package p000;

import androidx.media3.common.C0104C;
import androidx.media3.exoplayer.upstream.CmcdData;
import io.ktor.sse.ServerSentEventKt;
import java.util.Locale;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class p64 {

    /* JADX INFO: renamed from: a */
    public final ke4 f13187a = le4.f9851a;

    /* JADX INFO: renamed from: b */
    public boolean f13188b;

    /* JADX INFO: renamed from: c */
    public long f13189c;

    /* JADX INFO: renamed from: a */
    public final long m8756a() {
        if (!this.f13188b) {
            return 0L;
        }
        this.f13187a.getClass();
        return System.nanoTime() - this.f13189c;
    }

    /* JADX INFO: renamed from: b */
    public final void m8757b() {
        jd1.m6401A(!this.f13188b, "This stopwatch is already running.");
        this.f13188b = true;
        this.f13187a.getClass();
        this.f13189c = System.nanoTime();
    }

    public final String toString() {
        long jNanoTime;
        TimeUnit timeUnit;
        String str;
        if (this.f13188b) {
            this.f13187a.getClass();
            jNanoTime = System.nanoTime() - this.f13189c;
        } else {
            jNanoTime = 0;
        }
        long j = jNanoTime / 86400000000000L;
        TimeUnit timeUnit2 = TimeUnit.NANOSECONDS;
        if (j > 0) {
            timeUnit = TimeUnit.DAYS;
        } else if (jNanoTime / 3600000000000L > 0) {
            timeUnit = TimeUnit.HOURS;
        } else if (jNanoTime / 60000000000L > 0) {
            timeUnit = TimeUnit.MINUTES;
        } else if (jNanoTime / C0104C.NANOS_PER_SECOND > 0) {
            timeUnit = TimeUnit.SECONDS;
        } else if (jNanoTime / 1000000 > 0) {
            timeUnit = TimeUnit.MILLISECONDS;
        } else {
            timeUnit = jNanoTime / 1000 > 0 ? TimeUnit.MICROSECONDS : timeUnit2;
        }
        double dConvert = jNanoTime / timeUnit2.convert(1L, timeUnit);
        StringBuilder sb = new StringBuilder();
        sb.append(String.format(Locale.ROOT, "%.4g", Double.valueOf(dConvert)));
        sb.append(ServerSentEventKt.SPACE);
        switch (o64.f11639a[timeUnit.ordinal()]) {
            case 1:
                str = "ns";
                break;
            case 2:
                str = "μs";
                break;
            case 3:
                str = "ms";
                break;
            case 4:
                str = CmcdData.STREAMING_FORMAT_SS;
                break;
            case 5:
                str = "min";
                break;
            case 6:
                str = CmcdData.STREAMING_FORMAT_HLS;
                break;
            case 7:
                str = "d";
                break;
            default:
                a73.m199j();
                return null;
        }
        sb.append(str);
        return sb.toString();
    }
}
