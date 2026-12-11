package androidx.media3.exoplayer.hls;

import java.io.IOException;
import p000.n32;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class SampleQueueMappingException extends IOException {
    public SampleQueueMappingException(String str) {
        super(n32.m7633i("Unable to bind a sample queue to TrackGroup with MIME type ", str, "."));
    }
}
