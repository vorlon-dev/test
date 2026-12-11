package p000;

import android.os.Build;
import androidx.media3.common.PlaybackException;

/* JADX INFO: renamed from: ct */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1285ct {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int f3254a = 0;

    static {
        int i = Build.VERSION.SDK_INT;
        if (i >= 30) {
            AbstractC2942w2.m10820c(30);
        }
        if (i >= 30) {
            AbstractC2942w2.m10820c(31);
        }
        if (i >= 30) {
            AbstractC2942w2.m10820c(33);
        }
        if (i >= 30) {
            AbstractC2942w2.m10820c(PlaybackException.CUSTOM_ERROR_CODE_BASE);
        }
    }
}
