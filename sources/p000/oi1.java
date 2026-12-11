package p000;

import java.io.IOException;
import java.util.Locale;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class oi1 {

    /* JADX INFO: renamed from: a */
    public static final Logger f11844a = Logger.getLogger(li1.class.getName());

    /* JADX INFO: renamed from: b */
    public static final C1545hu f11845b;

    static {
        C1545hu.Companion.getClass();
        f11845b = C1331du.m3192c("PRI * HTTP/2.0\r\n\r\nSM\r\n\r\n");
    }

    /* JADX INFO: renamed from: a */
    public static int m8142a(ll3 ll3Var) {
        return (ll3Var.readByte() & 255) | ((ll3Var.readByte() & 255) << 16) | ((ll3Var.readByte() & 255) << 8);
    }

    /* JADX INFO: renamed from: b */
    public static int m8143b(int i, byte b, short s) throws IOException {
        if ((b & 8) != 0) {
            i--;
        }
        if (s <= i) {
            return (short) (i - s);
        }
        m8144c("PROTOCOL_ERROR padding %s > remaining length %s", Short.valueOf(s), Integer.valueOf(i));
        throw null;
    }

    /* JADX INFO: renamed from: c */
    public static void m8144c(String str, Object... objArr) throws IOException {
        throw new IOException(String.format(Locale.US, str, objArr));
    }
}
