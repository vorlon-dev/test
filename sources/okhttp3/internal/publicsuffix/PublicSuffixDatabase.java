package okhttp3.internal.publicsuffix;

import androidx.webkit.ProxyConfig;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.IDN;
import java.util.List;
import okhttp3.internal._UtilCommonKt;
import okhttp3.internal.platform.Platform;
import p000.C0522cg;
import p000.C1331du;
import p000.C1545hu;
import p000.C2542my;
import p000.C2561ne;
import p000.a73;
import p000.dc0;
import p000.h10;
import p000.jd1;
import p000.mr0;
import p000.nz1;
import p000.o74;
import p000.qw3;
import p000.vc4;
import p000.xo0;
import p000.yo0;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class PublicSuffixDatabase {
    public static final Companion Companion = new Companion();

    /* JADX INFO: renamed from: b */
    public static final C1545hu f12663b;

    /* JADX INFO: renamed from: c */
    public static final List f12664c;

    /* JADX INFO: renamed from: d */
    public static final PublicSuffixDatabase f12665d;

    /* JADX INFO: renamed from: a */
    public final AssetPublicSuffixList f12666a;

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Companion {
        /* JADX INFO: renamed from: a */
        public static final String m8516a(Companion companion, C1545hu c1545hu, C1545hu[] c1545huArr, int i) {
            int i2;
            boolean z;
            int i3;
            int i4;
            companion.getClass();
            int iMo3213d = c1545hu.mo3213d();
            int i5 = 0;
            while (i5 < iMo3213d) {
                int i6 = (i5 + iMo3213d) / 2;
                while (i6 > -1 && c1545hu.mo3217i(i6) != 10) {
                    i6--;
                }
                int i7 = i6 + 1;
                int i8 = 1;
                while (true) {
                    i2 = i7 + i8;
                    if (c1545hu.mo3217i(i2) == 10) {
                        break;
                    }
                    i8++;
                }
                int i9 = i2 - i7;
                int i10 = i;
                boolean z2 = false;
                int i11 = 0;
                int i12 = 0;
                while (true) {
                    if (z2) {
                        i3 = 46;
                        z = false;
                    } else {
                        byte bMo3217i = c1545huArr[i10].mo3217i(i11);
                        byte[] bArr = _UtilCommonKt.f12192a;
                        int i13 = bMo3217i & 255;
                        z = z2;
                        i3 = i13;
                    }
                    byte bMo3217i2 = c1545hu.mo3217i(i7 + i12);
                    byte[] bArr2 = _UtilCommonKt.f12192a;
                    i4 = i3 - (bMo3217i2 & 255);
                    if (i4 != 0) {
                        break;
                    }
                    i12++;
                    i11++;
                    if (i12 == i9) {
                        break;
                    }
                    if (c1545huArr[i10].mo3213d() != i11) {
                        z2 = z;
                    } else {
                        if (i10 == c1545huArr.length - 1) {
                            break;
                        }
                        i10++;
                        i11 = -1;
                        z2 = true;
                    }
                }
                if (i4 >= 0) {
                    if (i4 <= 0) {
                        int i14 = i9 - i12;
                        int iMo3213d2 = c1545huArr[i10].mo3213d() - i11;
                        int length = c1545huArr.length;
                        for (int i15 = i10 + 1; i15 < length; i15++) {
                            iMo3213d2 += c1545huArr[i15].mo3213d();
                        }
                        if (iMo3213d2 >= i14) {
                            if (iMo3213d2 <= i14) {
                                return c1545hu.mo3222o(i7, i9 + i7).mo3221n(C2542my.f10865b);
                            }
                        }
                    }
                    i5 = i2 + 1;
                }
                iMo3213d = i6;
            }
            return null;
        }
    }

    static {
        C1545hu.Companion.getClass();
        f12663b = C1331du.m3193d(42);
        f12664c = jd1.m6413S(ProxyConfig.MATCH_ALL_SCHEMES);
        PublicSuffixList.Companion.getClass();
        f12665d = new PublicSuffixDatabase(new AssetPublicSuffixList());
    }

    public PublicSuffixDatabase(AssetPublicSuffixList assetPublicSuffixList) {
        this.f12666a = assetPublicSuffixList;
    }

    /* JADX INFO: renamed from: b */
    public static List m8514b(String str) {
        List listM8002w1 = o74.m8002w1(str, new char[]{'.'});
        return nz1.m7903b(h10.m4368J0(listM8002w1), "") ? h10.m4396z0(listM8002w1) : listM8002w1;
    }

    /* JADX INFO: renamed from: a */
    public final String m8515a(String str) {
        String strM8516a;
        String strM8516a2;
        String strM8516a3;
        List listM8002w1;
        int size;
        int size2;
        String unicode = IDN.toUnicode(str);
        unicode.getClass();
        List listM8514b = m8514b(unicode);
        List listM8002w2 = mr0.f10746a;
        AssetPublicSuffixList assetPublicSuffixList = this.f12666a;
        int i = 0;
        if (assetPublicSuffixList.f12659a.get() || !assetPublicSuffixList.f12659a.compareAndSet(false, true)) {
            try {
                assetPublicSuffixList.f12660b.await();
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            }
        } else {
            boolean z = false;
            while (true) {
                try {
                    try {
                        assetPublicSuffixList.m8513c();
                        break;
                    } catch (InterruptedIOException unused2) {
                        Thread.interrupted();
                        z = true;
                    } catch (IOException e) {
                        Platform.Companion.getClass();
                        Platform.f12639a.mo8498j("Failed to read public suffix list", e, 5);
                        if (z) {
                        }
                    }
                } catch (Throwable th) {
                    if (z) {
                        Thread.currentThread().interrupt();
                    }
                    throw th;
                }
            }
            if (z) {
                Thread.currentThread().interrupt();
            }
        }
        if (assetPublicSuffixList.f12661c == null) {
            a73.m201l(assetPublicSuffixList.f12658e, " resource.", "Unable to load ");
            return null;
        }
        int size3 = listM8514b.size();
        C1545hu[] c1545huArr = new C1545hu[size3];
        for (int i2 = 0; i2 < size3; i2++) {
            C1331du c1331du = C1545hu.Companion;
            String str2 = (String) listM8514b.get(i2);
            c1331du.getClass();
            c1545huArr[i2] = C1331du.m3192c(str2);
        }
        int i3 = 0;
        while (true) {
            if (i3 >= size3) {
                strM8516a = null;
                break;
            }
            strM8516a = Companion.m8516a(Companion, assetPublicSuffixList.m8512a(), c1545huArr, i3);
            if (strM8516a != null) {
                break;
            }
            i3++;
        }
        if (size3 <= 1) {
            strM8516a2 = null;
            break;
        }
        C1545hu[] c1545huArr2 = (C1545hu[]) c1545huArr.clone();
        int length = c1545huArr2.length - 1;
        int i4 = 0;
        while (true) {
            if (i4 >= length) {
                strM8516a2 = null;
                break;
            }
            c1545huArr2[i4] = f12663b;
            strM8516a2 = Companion.m8516a(Companion, assetPublicSuffixList.m8512a(), c1545huArr2, i4);
            if (strM8516a2 != null) {
                break;
            }
            i4++;
        }
        if (strM8516a2 == null) {
            strM8516a3 = null;
            break;
        }
        int i5 = size3 - 1;
        int i6 = 0;
        while (true) {
            if (i6 >= i5) {
                strM8516a3 = null;
                break;
            }
            Companion companion = Companion;
            C1545hu c1545hu = assetPublicSuffixList.f12662d;
            if (c1545hu == null) {
                nz1.m7896L("exceptionBytes");
                throw null;
            }
            strM8516a3 = Companion.m8516a(companion, c1545hu, c1545huArr, i6);
            if (strM8516a3 != null) {
                break;
            }
            i6++;
        }
        if (strM8516a3 != null) {
            listM8002w1 = o74.m8002w1("!".concat(strM8516a3), new char[]{'.'});
        } else if (strM8516a == null && strM8516a2 == null) {
            listM8002w1 = f12664c;
        } else {
            List listM8002w3 = strM8516a != null ? o74.m8002w1(strM8516a, new char[]{'.'}) : listM8002w2;
            if (strM8516a2 != null) {
                listM8002w2 = o74.m8002w1(strM8516a2, new char[]{'.'});
            }
            listM8002w1 = listM8002w3.size() > listM8002w2.size() ? listM8002w3 : listM8002w2;
        }
        if (listM8514b.size() == listM8002w1.size() && ((String) listM8002w1.get(0)).charAt(0) != '!') {
            return null;
        }
        if (((String) listM8002w1.get(0)).charAt(0) == '!') {
            size = listM8514b.size();
            size2 = listM8002w1.size();
        } else {
            size = listM8514b.size();
            size2 = listM8002w1.size() + 1;
        }
        int i7 = size - size2;
        qw3 c2561ne = new C2561ne(m8514b(str), 1);
        if (i7 < 0) {
            C0522cg.m1951k(vc4.m10662o(i7, "Requested element count ", " is less than zero."));
            return null;
        }
        if (i7 != 0) {
            c2561ne = c2561ne instanceof yo0 ? ((yo0) c2561ne).mo3571a(i7) : new xo0(c2561ne, i7, 0);
        }
        StringBuilder sb = new StringBuilder();
        sb.append((CharSequence) "");
        for (Object obj : c2561ne) {
            i++;
            if (i > 1) {
                sb.append((CharSequence) ".");
            }
            dc0.m2967H(sb, obj, null);
        }
        sb.append((CharSequence) "");
        return sb.toString();
    }
}
