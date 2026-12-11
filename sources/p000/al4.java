package p000;

import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class al4 {

    /* JADX INFO: renamed from: a */
    public static final Logger f420a = Logger.getLogger(al4.class.getName());

    /* JADX INFO: renamed from: b */
    public static final byte[] f421b = "-bin".getBytes(AbstractC2582ny.f11451a);

    /* JADX INFO: renamed from: a */
    public static boolean m400a(byte[] bArr, byte[] bArr2) {
        int length = bArr.length - bArr2.length;
        if (length < 0) {
            return false;
        }
        for (int i = length; i < bArr.length; i++) {
            if (bArr[i] != bArr2[i - length]) {
                return false;
            }
        }
        return true;
    }
}
