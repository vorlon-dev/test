package p000;

import androidx.media3.exoplayer.audio.SilenceSkippingAudioProcessor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class qc4 {

    /* JADX INFO: renamed from: a */
    public static final String f14074a;

    /* JADX INFO: renamed from: b */
    public static final long f14075b;

    /* JADX INFO: renamed from: c */
    public static final int f14076c;

    /* JADX INFO: renamed from: d */
    public static final int f14077d;

    /* JADX INFO: renamed from: e */
    public static final long f14078e;

    /* JADX INFO: renamed from: f */
    public static final xp0 f14079f;

    static {
        String property;
        int i = rb4.f14688a;
        try {
            property = System.getProperty("kotlinx.coroutines.scheduler.default.name");
        } catch (SecurityException unused) {
            property = null;
        }
        if (property == null) {
            property = "DefaultDispatcher";
        }
        f14074a = property;
        f14075b = nz1.m7893I(SilenceSkippingAudioProcessor.DEFAULT_MINIMUM_SILENCE_DURATION_US, 1L, "kotlinx.coroutines.scheduler.resolution.ns", Long.MAX_VALUE);
        int i2 = rb4.f14688a;
        if (i2 < 2) {
            i2 = 2;
        }
        f14076c = nz1.m7894J(i2, 8, "kotlinx.coroutines.scheduler.core.pool.size");
        f14077d = nz1.m7894J(2097150, 4, "kotlinx.coroutines.scheduler.max.pool.size");
        f14078e = TimeUnit.SECONDS.toNanos(nz1.m7893I(60L, 1L, "kotlinx.coroutines.scheduler.keep.alive.sec", Long.MAX_VALUE));
        f14079f = xp0.f19106e;
    }
}
