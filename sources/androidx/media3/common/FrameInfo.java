package androidx.media3.common;

import p000.jd1;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public class FrameInfo {
    public final Format format;
    public final long offsetToAddUs;

    public FrameInfo(Format format, long j) {
        jd1.m6443o(format.colorInfo != null, "format colorInfo must be set");
        int i = format.width;
        jd1.m6433j(i, "format width must be positive, but is: %s", i > 0);
        int i2 = format.height;
        jd1.m6433j(i2, "format height must be positive, but is: %s", i2 > 0);
        this.format = format;
        this.offsetToAddUs = j;
    }
}
