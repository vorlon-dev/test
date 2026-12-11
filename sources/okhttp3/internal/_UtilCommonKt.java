package okhttp3.internal;

import androidx.media3.exoplayer.rtsp.RtspHeaders;
import java.io.Closeable;
import java.io.EOFException;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.NoSuchElementException;
import okhttp3.internal.cache.DiskLruCache$fileSystem$1;
import p000.C1331du;
import p000.C1545hu;
import p000.C2714qs;
import p000.InterfaceC0444at;
import p000.da3;
import p000.mz0;
import p000.n32;
import p000.nz1;
import p000.o74;
import p000.w63;
import p000.x63;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class _UtilCommonKt {

    /* JADX INFO: renamed from: a */
    public static final byte[] f12192a = new byte[0];

    /* JADX INFO: renamed from: b */
    public static final x63 f12193b;

    static {
        w63 w63Var = x63.Companion;
        C1545hu.Companion.getClass();
        C1545hu[] c1545huArr = {C1331du.m3191b("efbbbf"), C1331du.m3191b("feff"), C1331du.m3191b("fffe0000"), C1331du.m3191b("fffe"), C1331du.m3191b("0000feff")};
        w63Var.getClass();
        f12193b = w63.m10845b(c1545huArr);
    }

    /* JADX INFO: renamed from: a */
    public static final void m8256a(long j, long j2, long j3) {
        if ((j2 | j3) < 0 || j2 > j || j - j2 < j3) {
            StringBuilder sbM7640p = n32.m7640p(j, "length=", ", offset=");
            sbM7640p.append(j2);
            sbM7640p.append(", count=");
            sbM7640p.append(j2);
            throw new ArrayIndexOutOfBoundsException(sbM7640p.toString());
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m8257b(Closeable closeable) {
        closeable.getClass();
        try {
            closeable.close();
        } catch (RuntimeException e) {
            throw e;
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m8258c(mz0 mz0Var, da3 da3Var) throws IOException {
        mz0Var.getClass();
        try {
            IOException iOException = null;
            for (da3 da3Var2 : mz0Var.mo3269L(da3Var)) {
                try {
                    if (mz0Var.m7596Q(da3Var2).f5613c) {
                        m8258c(mz0Var, da3Var2);
                    }
                    mz0Var.mo3277p(da3Var2);
                } catch (IOException e) {
                    if (iOException == null) {
                        iOException = e;
                    }
                }
            }
            if (iOException != null) {
                throw iOException;
            }
        } catch (FileNotFoundException unused) {
        }
    }

    /* JADX INFO: renamed from: d */
    public static final void m8259d(DiskLruCache$fileSystem$1 diskLruCache$fileSystem$1, da3 da3Var) {
        diskLruCache$fileSystem$1.getClass();
        da3Var.getClass();
        try {
            diskLruCache$fileSystem$1.f12260b.mo3277p(da3Var);
        } catch (FileNotFoundException unused) {
        }
    }

    /* JADX INFO: renamed from: e */
    public static final int m8260e(int i, int i2, String str, String str2) {
        while (i < i2) {
            if (o74.m7976W0(str2, str.charAt(i))) {
                return i;
            }
            i++;
        }
        return i2;
    }

    /* JADX INFO: renamed from: f */
    public static final int m8261f(String str, int i, int i2, char c) {
        while (i < i2) {
            if (str.charAt(i) == c) {
                return i;
            }
            i++;
        }
        return i2;
    }

    /* JADX INFO: renamed from: g */
    public static /* synthetic */ int m8262g(String str, char c, int i, int i2, int i3) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = str.length();
        }
        return m8261f(str, i, i2, c);
    }

    /* JADX INFO: renamed from: h */
    public static final boolean m8263h(String[] strArr, String[] strArr2, Comparator comparator) {
        strArr.getClass();
        if (strArr.length != 0 && strArr2 != null && strArr2.length != 0) {
            for (String str : strArr) {
                int i = 0;
                while (true) {
                    if (i < strArr2.length) {
                        int i2 = i + 1;
                        try {
                            if (comparator.compare(str, strArr2[i]) == 0) {
                                return true;
                            }
                            i = i2;
                        } catch (ArrayIndexOutOfBoundsException e) {
                            throw new NoSuchElementException(e.getMessage());
                        }
                    }
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: i */
    public static final int m8264i(String str) {
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if (nz1.m7911j(cCharAt, 31) <= 0 || nz1.m7911j(cCharAt, 127) >= 0) {
                return i;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: j */
    public static final int m8265j(int i, int i2, String str) {
        while (i < i2) {
            char cCharAt = str.charAt(i);
            if (cCharAt != '\t' && cCharAt != '\n' && cCharAt != '\f' && cCharAt != '\r' && cCharAt != ' ') {
                return i;
            }
            i++;
        }
        return i2;
    }

    /* JADX INFO: renamed from: k */
    public static final int m8266k(int i, int i2, String str) {
        int i3 = i2 - 1;
        if (i <= i3) {
            while (true) {
                char cCharAt = str.charAt(i3);
                if (cCharAt != '\t' && cCharAt != '\n' && cCharAt != '\f' && cCharAt != '\r' && cCharAt != ' ') {
                    return i3 + 1;
                }
                if (i3 == i) {
                    break;
                }
                i3--;
            }
        }
        return i;
    }

    /* JADX INFO: renamed from: l */
    public static final String[] m8267l(String[] strArr, String[] strArr2, Comparator comparator) {
        strArr.getClass();
        strArr2.getClass();
        ArrayList arrayList = new ArrayList();
        for (String str : strArr) {
            for (String str2 : strArr2) {
                if (comparator.compare(str, str2) == 0) {
                    arrayList.add(str);
                    break;
                }
            }
        }
        return (String[]) arrayList.toArray(new String[0]);
    }

    /* JADX INFO: renamed from: m */
    public static final boolean m8268m(String str) {
        str.getClass();
        return str.equalsIgnoreCase(RtspHeaders.AUTHORIZATION) || str.equalsIgnoreCase("Cookie") || str.equalsIgnoreCase("Proxy-Authorization") || str.equalsIgnoreCase("Set-Cookie");
    }

    /* JADX INFO: renamed from: n */
    public static final int m8269n(char c) {
        if ('0' <= c && c < ':') {
            return c - '0';
        }
        if ('a' <= c && c < 'g') {
            return c - 'W';
        }
        if ('A' > c || c >= 'G') {
            return -1;
        }
        return c - '7';
    }

    /* JADX INFO: renamed from: o */
    public static final int m8270o(InterfaceC0444at interfaceC0444at) {
        interfaceC0444at.getClass();
        return (interfaceC0444at.readByte() & 255) | ((interfaceC0444at.readByte() & 255) << 16) | ((interfaceC0444at.readByte() & 255) << 8);
    }

    /* JADX INFO: renamed from: p */
    public static final int m8271p(C2714qs c2714qs) throws EOFException {
        int i = 0;
        while (!c2714qs.mo1224e() && c2714qs.m9347z(0L) == 61) {
            i++;
            c2714qs.readByte();
        }
        return i;
    }

    /* JADX INFO: renamed from: q */
    public static final int m8272q(int i, String str) {
        if (str == null) {
            return i;
        }
        try {
            long j = Long.parseLong(str);
            if (j > 2147483647L) {
                return Integer.MAX_VALUE;
            }
            if (j < 0) {
                return 0;
            }
            return (int) j;
        } catch (NumberFormatException unused) {
            return i;
        }
    }
}
