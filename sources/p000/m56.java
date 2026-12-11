package p000;

import android.os.Build;
import java.nio.charset.Charset;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class m56 {

    /* JADX INFO: renamed from: a */
    public static final Charset f10359a = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: a */
    public static boolean m7387a(bm0 bm0Var) {
        for (int i = 0; i < ((List) bm0Var.f1636b).size(); i++) {
            em5 em5VarM1533I = bm0Var.m1533I(i);
            if (em5VarM1533I.f4477e && em5VarM1533I.f4475c.equals(ll5.f10055c)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m7388b(byte[] bArr, byte[] bArr2) {
        if (bArr2.length < bArr.length) {
            return false;
        }
        for (int i = 0; i < bArr.length; i++) {
            if (bArr2[i] != bArr[i]) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: c */
    public static Integer m7389c() {
        if (Objects.equals(System.getProperty("java.vendor"), "The Android Project")) {
            return Integer.valueOf(Build.VERSION.SDK_INT);
        }
        return null;
    }
}
