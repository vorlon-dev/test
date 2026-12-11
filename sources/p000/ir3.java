package p000;

import androidx.media3.exoplayer.upstream.CmcdConfiguration;
import java.io.File;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class ir3 {

    /* JADX INFO: renamed from: a */
    public static final ir3 f7492a = new ir3();

    private ir3() {
    }

    /* JADX INFO: renamed from: a */
    public static boolean m5743a() {
        String[] strArr = {"/sbin/", "/system/bin/", "/system/xbin/", "/data/local/xbin/", "/data/local/bin/", "/system/sd/xbin/", "/system/bin/failsafe/", "/data/local/"};
        for (int i = 0; i < 8; i++) {
            try {
                if (new File(strArr[i] + CmcdConfiguration.KEY_STARTUP).exists()) {
                    return true;
                }
            } catch (Throwable unused) {
            }
        }
        return false;
    }
}
