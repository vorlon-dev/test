package p000;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ly1 {

    /* JADX INFO: renamed from: a */
    public static final Charset f10266a;

    /* JADX INFO: renamed from: b */
    public static final byte[] f10267b;

    static {
        Charset.forName("US-ASCII");
        f10266a = Charset.forName("UTF-8");
        Charset.forName("ISO-8859-1");
        byte[] bArr = new byte[0];
        f10267b = bArr;
        ByteBuffer.wrap(bArr);
        try {
            new y00(bArr, 0, 0, false).mo6951e(0);
        } catch (yz1 e) {
            throw new IllegalArgumentException(e);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m7349a(Object obj, String str) {
        if (obj != null) {
            return;
        }
        C0522cg.m1954n(str);
    }

    /* JADX INFO: renamed from: b */
    public static int m7350b(long j) {
        return (int) (j ^ (j >>> 32));
    }
}
