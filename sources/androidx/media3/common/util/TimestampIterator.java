package androidx.media3.common.util;

import androidx.media3.common.C0104C;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public interface TimestampIterator {
    TimestampIterator copyOf();

    default long getLastTimestampUs() {
        return C0104C.TIME_UNSET;
    }

    boolean hasNext();

    long next();
}
