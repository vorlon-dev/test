package p008j$.nio.file;

import androidx.media3.exoplayer.rtsp.SessionDescription;
import java.security.AccessController;
import java.security.SecureRandom;
import p008j$.sun.security.action.C2226a;

/* JADX INFO: renamed from: j$.nio.file.b0 */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC2192b0 {

    /* JADX INFO: renamed from: a */
    public static final Path f7761a;

    /* JADX INFO: renamed from: b */
    public static final boolean f7762b;

    /* JADX INFO: renamed from: c */
    public static final SecureRandom f7763c;

    static {
        String property;
        if (System.getSecurityManager() == null) {
            property = System.getProperty("java.io.tmpdir");
        } else {
            C2226a c2226a = new C2226a();
            c2226a.f7802b = "java.io.tmpdir";
            property = (String) AccessController.doPrivileged(c2226a);
        }
        AbstractC2203h abstractC2203h = AbstractC2206j.f7774a;
        f7761a = abstractC2203h.mo5854b(property, new String[0]);
        f7762b = abstractC2203h.mo5862j().contains("posix");
        f7763c = new SecureRandom();
    }

    /* JADX INFO: renamed from: a */
    public static Path m5922a(String str, String str2, Path path) {
        String str3;
        long jNextLong = f7763c.nextLong();
        if (jNextLong == 0) {
            str3 = SessionDescription.SUPPORTED_SDP_VERSION;
        } else if (jNextLong > 0) {
            str3 = Long.toString(jNextLong, 10);
        } else {
            char[] cArr = new char[64];
            long j = (jNextLong >>> 1) / 5;
            int i = 63;
            cArr[63] = Character.forDigit((int) (jNextLong - (j * 10)), 10);
            while (j > 0) {
                i--;
                cArr[i] = Character.forDigit((int) (j % 10), 10);
                j /= 10;
            }
            str3 = new String(cArr, i, 64 - i);
        }
        Path pathMo5854b = path.getFileSystem().mo5854b(str + str3 + str2, new String[0]);
        if (pathMo5854b.getParent() == null) {
            return path.resolve(pathMo5854b);
        }
        C2207k.m5927a("Invalid prefix or suffix");
        return null;
    }
}
