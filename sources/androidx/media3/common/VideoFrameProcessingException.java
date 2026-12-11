package androidx.media3.common;

import p000.ba0;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class VideoFrameProcessingException extends Exception {
    public final long presentationTimeUs;

    /* JADX WARN: Illegal instructions before constructor call */
    public VideoFrameProcessingException(String str, long j) {
        StringBuilder sbM1381t = ba0.m1381t(str);
        sbM1381t.append(getPresentationTimeUsString(j));
        super(sbM1381t.toString());
        this.presentationTimeUs = j;
    }

    public static VideoFrameProcessingException from(Exception exc, long j) {
        return exc instanceof VideoFrameProcessingException ? (VideoFrameProcessingException) exc : new VideoFrameProcessingException(exc, j);
    }

    private static String getPresentationTimeUsString(long j) {
        return j == C0104C.TIME_UNSET ? " @UNSET" : ba0.m1372k(j, " @");
    }

    public static VideoFrameProcessingException from(Exception exc) {
        return from(exc, C0104C.TIME_UNSET);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public VideoFrameProcessingException(String str, Throwable th, long j) {
        StringBuilder sbM1381t = ba0.m1381t(str);
        sbM1381t.append(getPresentationTimeUsString(j));
        super(sbM1381t.toString(), th);
        this.presentationTimeUs = j;
    }

    public VideoFrameProcessingException(String str) {
        this(str, C0104C.TIME_UNSET);
    }

    public VideoFrameProcessingException(String str, Throwable th) {
        this(str, th, C0104C.TIME_UNSET);
    }

    public VideoFrameProcessingException(Throwable th) {
        this(th, C0104C.TIME_UNSET);
    }

    public VideoFrameProcessingException(Throwable th, long j) {
        super(getPresentationTimeUsString(j), th);
        this.presentationTimeUs = j;
    }
}
