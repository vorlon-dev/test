package p000;

import android.app.AppOpsManager;
import android.content.Context;
import android.os.Binder;
import android.os.Build;
import android.os.Process;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.ViewParent;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.TextView;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.SortedSet;
import kotlin.AbstractC2425a;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class rl5 {

    /* JADX INFO: renamed from: a */
    public static final jg1 f14868a = new jg1(16);

    /* JADX INFO: renamed from: b */
    public static final cx3 f14869b = new cx3();

    /* JADX INFO: renamed from: c */
    public static final qb4 f14870c = new qb4(23);

    /* JADX INFO: renamed from: d */
    public static final byte[][] f14871d = {new byte[]{0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, new byte[]{1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, new byte[]{-32, -21, 122, 124, 59, 65, -72, -82, 22, 86, -29, -6, -15, -97, -60, 106, -38, 9, -115, -21, -100, 50, -79, -3, -122, 98, 5, 22, 95, 73, -72, 0}, new byte[]{95, -100, -107, -68, -93, 80, -116, 36, -79, -48, -79, 85, -100, -125, -17, 91, 4, 68, 92, -60, 88, 28, -114, -122, -40, 34, 78, -35, -48, -97, 17, 87}, new byte[]{-20, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 127}, new byte[]{-19, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 127}, new byte[]{-18, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 127}};

    /* JADX INFO: renamed from: A */
    public static u11 m9565A(Object obj) {
        return new u11(obj.getClass().getSimpleName());
    }

    /* JADX INFO: renamed from: C */
    public static final boolean m9566C(String str, l91 l91Var) {
        try {
            boolean zBooleanValue = ((Boolean) l91Var.invoke()).booleanValue();
            if (!zBooleanValue) {
                Log.e("ReflectionGuard", str);
            }
            return zBooleanValue;
        } catch (ClassNotFoundException unused) {
            Log.e("ReflectionGuard", "ClassNotFound: ".concat(str));
            return false;
        } catch (NoSuchMethodException unused2) {
            Log.e("ReflectionGuard", "NoSuchMethod: ".concat(str));
            return false;
        }
    }

    /* JADX INFO: renamed from: D */
    public static int m9567D(byte[] bArr, int i, r85 r85Var) {
        int i2 = i + 1;
        byte b = bArr[i];
        if (b < 0) {
            return m9571H(b, bArr, i2, r85Var);
        }
        r85Var.f14653a = b;
        return i2;
    }

    /* JADX INFO: renamed from: E */
    public static void m9568E(int i, int i2) {
        String strM10782w;
        if (i < 0 || i >= i2) {
            if (i < 0) {
                strM10782w = vx5.m10782w("%s (%s) must not be negative", "index", Integer.valueOf(i));
            } else {
                if (i2 < 0) {
                    C0522cg.m1952l(n32.m7629e(i2, "negative size: "));
                    return;
                }
                strM10782w = vx5.m10782w("%s (%s) must be less than size (%s)", "index", Integer.valueOf(i), Integer.valueOf(i2));
            }
            throw new IndexOutOfBoundsException(strM10782w);
        }
    }

    /* JADX INFO: renamed from: F */
    public static void m9569F(long[] jArr, long[] jArr2, int i) {
        int i2 = -i;
        for (int i3 = 0; i3 < 10; i3++) {
            int i4 = (int) jArr[i3];
            int i5 = (((int) jArr2[i3]) ^ i4) & i2;
            jArr[i3] = i4 ^ i5;
            jArr2[i3] = ((int) jArr2[i3]) ^ i5;
        }
    }

    /* JADX INFO: renamed from: G */
    public static /* synthetic */ boolean m9570G(int i, we6 we6Var, StringBuilder sb) {
        if (i - 1 != 0 || we6Var == we6.f18280a) {
            return false;
        }
        sb.append(we6Var.mo9828a());
        sb.append('.');
        sb.append(we6Var.mo9829b());
        sb.append(':');
        sb.append(we6Var.mo9830c());
        return true;
    }

    /* JADX INFO: renamed from: H */
    public static int m9571H(int i, byte[] bArr, int i2, r85 r85Var) {
        byte b = bArr[i2];
        int i3 = i2 + 1;
        int i4 = i & 127;
        if (b >= 0) {
            r85Var.f14653a = i4 | (b << 7);
            return i3;
        }
        int i5 = i4 | ((b & 127) << 7);
        int i6 = i2 + 2;
        byte b2 = bArr[i3];
        if (b2 >= 0) {
            r85Var.f14653a = i5 | (b2 << 14);
            return i6;
        }
        int i7 = i5 | ((b2 & 127) << 14);
        int i8 = i2 + 3;
        byte b3 = bArr[i6];
        if (b3 >= 0) {
            r85Var.f14653a = i7 | (b3 << 21);
            return i8;
        }
        int i9 = i7 | ((b3 & 127) << 21);
        int i10 = i2 + 4;
        byte b4 = bArr[i8];
        if (b4 >= 0) {
            r85Var.f14653a = i9 | (b4 << 28);
            return i10;
        }
        int i11 = i9 | ((b4 & 127) << 28);
        while (true) {
            int i12 = i10 + 1;
            if (bArr[i10] >= 0) {
                r85Var.f14653a = i11;
                return i12;
            }
            i10 = i12;
        }
    }

    /* JADX INFO: renamed from: I */
    public static int m9572I(byte[] bArr, int i, r85 r85Var) {
        long j = bArr[i];
        int i2 = i + 1;
        if (j >= 0) {
            r85Var.f14654b = j;
            return i2;
        }
        int i3 = i + 2;
        byte b = bArr[i2];
        long j2 = (j & 127) | (((long) (b & 127)) << 7);
        int i4 = 7;
        while (b < 0) {
            int i5 = i3 + 1;
            byte b2 = bArr[i3];
            i4 += 7;
            j2 |= ((long) (b2 & 127)) << i4;
            b = b2;
            i3 = i5;
        }
        r85Var.f14654b = j2;
        return i3;
    }

    /* JADX INFO: renamed from: J */
    public static int m9573J(int i, byte[] bArr) {
        int i2 = bArr[i] & 255;
        int i3 = bArr[i + 1] & 255;
        int i4 = bArr[i + 2] & 255;
        return ((bArr[i + 3] & 255) << 24) | (i3 << 8) | i2 | (i4 << 16);
    }

    /* JADX INFO: renamed from: K */
    public static long m9574K(int i, byte[] bArr) {
        return (((long) bArr[i]) & 255) | ((((long) bArr[i + 1]) & 255) << 8) | ((((long) bArr[i + 2]) & 255) << 16) | ((((long) bArr[i + 3]) & 255) << 24) | ((((long) bArr[i + 4]) & 255) << 32) | ((((long) bArr[i + 5]) & 255) << 40) | ((((long) bArr[i + 6]) & 255) << 48) | ((((long) bArr[i + 7]) & 255) << 56);
    }

    /* JADX INFO: renamed from: L */
    public static void m9575L(int i, int i2, int i3) {
        String strM9577N;
        if (i < 0 || i2 < i || i2 > i3) {
            if (i < 0 || i > i3) {
                strM9577N = m9577N(i, i3, "start index");
            } else {
                strM9577N = (i2 < 0 || i2 > i3) ? m9577N(i2, i3, "end index") : vx5.m10782w("end index (%s) must not be less than start index (%s)", Integer.valueOf(i2), Integer.valueOf(i));
            }
            throw new IndexOutOfBoundsException(strM9577N);
        }
    }

    /* JADX INFO: renamed from: M */
    public static int m9576M(byte[] bArr, int i, r85 r85Var) throws pa5 {
        int iM9567D = m9567D(bArr, i, r85Var);
        int i2 = r85Var.f14653a;
        if (i2 < 0) {
            nl5.m7799g("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            return 0;
        }
        if (i2 == 0) {
            r85Var.f14655c = "";
            return iM9567D;
        }
        r85Var.f14655c = rc5.m9497d(bArr, iM9567D, i2);
        return iM9567D + i2;
    }

    /* JADX INFO: renamed from: N */
    public static String m9577N(int i, int i2, String str) {
        if (i < 0) {
            return vx5.m10782w("%s (%s) must not be negative", str, Integer.valueOf(i));
        }
        if (i2 >= 0) {
            return vx5.m10782w("%s (%s) must not be greater than size (%s)", str, Integer.valueOf(i), Integer.valueOf(i2));
        }
        C0522cg.m1952l(n32.m7629e(i2, "negative size: "));
        return null;
    }

    /* JADX INFO: renamed from: O */
    public static int m9578O(byte[] bArr, int i, r85 r85Var) throws pa5 {
        int iM9567D = m9567D(bArr, i, r85Var);
        int i2 = r85Var.f14653a;
        if (i2 < 0) {
            nl5.m7799g("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            return 0;
        }
        if (i2 > bArr.length - iM9567D) {
            nl5.m7799g("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            return 0;
        }
        if (i2 == 0) {
            r85Var.f14655c = v85.f17534b;
            return iM9567D;
        }
        r85Var.f14655c = v85.m10618h(bArr, iM9567D, i2);
        return iM9567D + i2;
    }

    /* JADX INFO: renamed from: P */
    public static int m9579P(Object obj, yb5 yb5Var, byte[] bArr, int i, int i2, r85 r85Var) throws pa5 {
        int iM9571H = i + 1;
        int i3 = bArr[i];
        if (i3 < 0) {
            iM9571H = m9571H(i3, bArr, iM9571H, r85Var);
            i3 = r85Var.f14653a;
        }
        int i4 = iM9571H;
        if (i3 < 0 || i3 > i2 - i4) {
            nl5.m7799g("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            return 0;
        }
        int i5 = r85Var.f14656d + 1;
        r85Var.f14656d = i5;
        if (i5 >= 100) {
            nl5.m7799g("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
            return 0;
        }
        int i6 = i4 + i3;
        yb5Var.mo7165g(obj, bArr, i4, i6, r85Var);
        r85Var.f14656d--;
        r85Var.f14655c = obj;
        return i6;
    }

    /* JADX INFO: renamed from: Q */
    public static int m9580Q(Object obj, yb5 yb5Var, byte[] bArr, int i, int i2, int i3, r85 r85Var) throws pa5 {
        lb5 lb5Var = (lb5) yb5Var;
        int i4 = r85Var.f14656d + 1;
        r85Var.f14656d = i4;
        if (i4 >= 100) {
            nl5.m7799g("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
            return 0;
        }
        int iM7175w = lb5Var.m7175w(obj, bArr, i, i2, i3, r85Var);
        r85Var.f14656d--;
        r85Var.f14655c = obj;
        return iM7175w;
    }

    /* JADX INFO: renamed from: R */
    public static int m9581R(int i, byte[] bArr, int i2, int i3, ma5 ma5Var, r85 r85Var) {
        ca5 ca5Var = (ca5) ma5Var;
        int iM9567D = m9567D(bArr, i2, r85Var);
        ca5Var.zzh(r85Var.f14653a);
        while (iM9567D < i3) {
            int iM9567D2 = m9567D(bArr, iM9567D, r85Var);
            if (i != r85Var.f14653a) {
                break;
            }
            iM9567D = m9567D(bArr, iM9567D2, r85Var);
            ca5Var.zzh(r85Var.f14653a);
        }
        return iM9567D;
    }

    /* JADX INFO: renamed from: S */
    public static int m9582S(byte[] bArr, int i, ma5 ma5Var, r85 r85Var) throws pa5 {
        ca5 ca5Var = (ca5) ma5Var;
        int iM9567D = m9567D(bArr, i, r85Var);
        int i2 = r85Var.f14653a + iM9567D;
        while (iM9567D < i2) {
            iM9567D = m9567D(bArr, iM9567D, r85Var);
            ca5Var.zzh(r85Var.f14653a);
        }
        if (iM9567D == i2) {
            return iM9567D;
        }
        nl5.m7799g("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        return 0;
    }

    /* JADX INFO: renamed from: T */
    public static int m9583T(yb5 yb5Var, int i, byte[] bArr, int i2, int i3, ma5 ma5Var, r85 r85Var) throws pa5 {
        aa5 aa5VarZza = yb5Var.zza();
        yb5 yb5Var2 = yb5Var;
        byte[] bArr2 = bArr;
        int i4 = i3;
        r85 r85Var2 = r85Var;
        int iM9579P = m9579P(aa5VarZza, yb5Var2, bArr2, i2, i4, r85Var2);
        yb5Var2.mo7166h(aa5VarZza);
        r85Var2.f14655c = aa5VarZza;
        ma5Var.add(aa5VarZza);
        while (iM9579P < i4) {
            r85 r85Var3 = r85Var2;
            int i5 = i4;
            int iM9567D = m9567D(bArr2, iM9579P, r85Var3);
            if (i != r85Var3.f14653a) {
                break;
            }
            byte[] bArr3 = bArr2;
            yb5 yb5Var3 = yb5Var2;
            aa5 aa5VarZza2 = yb5Var3.zza();
            iM9579P = m9579P(aa5VarZza2, yb5Var3, bArr3, iM9567D, i5, r85Var3);
            yb5Var2 = yb5Var3;
            bArr2 = bArr3;
            i4 = i5;
            r85Var2 = r85Var3;
            yb5Var2.mo7166h(aa5VarZza2);
            r85Var2.f14655c = aa5VarZza2;
            ma5Var.add(aa5VarZza2);
        }
        return iM9579P;
    }

    /* JADX INFO: renamed from: U */
    public static int m9584U(int i, byte[] bArr, int i2, int i3, hc5 hc5Var, r85 r85Var) throws pa5 {
        if ((i >>> 3) == 0) {
            nl5.m7799g("Protocol message contained an invalid tag (zero).");
            return 0;
        }
        int i4 = i & 7;
        if (i4 == 0) {
            int iM9572I = m9572I(bArr, i2, r85Var);
            hc5Var.m4480d(i, Long.valueOf(r85Var.f14654b));
            return iM9572I;
        }
        if (i4 == 1) {
            hc5Var.m4480d(i, Long.valueOf(m9574K(i2, bArr)));
            return i2 + 8;
        }
        if (i4 == 2) {
            int iM9567D = m9567D(bArr, i2, r85Var);
            int i5 = r85Var.f14653a;
            if (i5 < 0) {
                nl5.m7799g("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                return 0;
            }
            if (i5 > bArr.length - iM9567D) {
                nl5.m7799g("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                return 0;
            }
            if (i5 == 0) {
                hc5Var.m4480d(i, v85.f17534b);
            } else {
                hc5Var.m4480d(i, v85.m10618h(bArr, iM9567D, i5));
            }
            return iM9567D + i5;
        }
        if (i4 != 3) {
            if (i4 == 5) {
                hc5Var.m4480d(i, Integer.valueOf(m9573J(i2, bArr)));
                return i2 + 4;
            }
            nl5.m7799g("Protocol message contained an invalid tag (zero).");
            return 0;
        }
        int i6 = (i & (-8)) | 4;
        hc5 hc5VarM4477a = hc5.m4477a();
        int i7 = r85Var.f14656d + 1;
        r85Var.f14656d = i7;
        if (i7 >= 100) {
            nl5.m7799g("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
            return 0;
        }
        int i8 = 0;
        while (i2 < i3) {
            int iM9567D2 = m9567D(bArr, i2, r85Var);
            int i9 = r85Var.f14653a;
            if (i9 == i6) {
                i8 = i9;
                i2 = iM9567D2;
                break;
            }
            i2 = m9584U(i9, bArr, iM9567D2, i3, hc5VarM4477a, r85Var);
            i8 = i9;
        }
        r85Var.f14656d--;
        if (i2 > i3 || i8 != i6) {
            nl5.m7799g("Failed to parse the message.");
            return 0;
        }
        hc5Var.m4480d(i, hc5VarM4477a);
        return i2;
    }

    /* JADX INFO: renamed from: V */
    public static int m9585V(int i, byte[] bArr, int i2, int i3, r85 r85Var) throws pa5 {
        if ((i >>> 3) == 0) {
            nl5.m7799g("Protocol message contained an invalid tag (zero).");
            return 0;
        }
        int i4 = i & 7;
        if (i4 == 0) {
            return m9572I(bArr, i2, r85Var);
        }
        if (i4 == 1) {
            return i2 + 8;
        }
        if (i4 == 2) {
            return m9567D(bArr, i2, r85Var) + r85Var.f14653a;
        }
        if (i4 != 3) {
            if (i4 == 5) {
                return i2 + 4;
            }
            nl5.m7799g("Protocol message contained an invalid tag (zero).");
            return 0;
        }
        int i5 = (i & (-8)) | 4;
        int i6 = 0;
        while (i2 < i3) {
            i2 = m9567D(bArr, i2, r85Var);
            i6 = r85Var.f14653a;
            if (i6 == i5) {
                break;
            }
            i2 = m9585V(i6, bArr, i2, i3, r85Var);
        }
        if (i2 <= i3 && i6 == i5) {
            return i2;
        }
        nl5.m7799g("Failed to parse the message.");
        return 0;
    }

    /* JADX INFO: renamed from: a */
    public static int m9586a(Context context, String str) {
        int iNoteProxyOpNoThrow;
        int iMyPid = Process.myPid();
        int iMyUid = Process.myUid();
        String packageName = context.getPackageName();
        if (context.checkPermission(str, iMyPid, iMyUid) != -1) {
            String strPermissionToOp = AppOpsManager.permissionToOp(str);
            if (strPermissionToOp != null) {
                if (packageName == null) {
                    String[] packagesForUid = context.getPackageManager().getPackagesForUid(iMyUid);
                    if (packagesForUid != null && packagesForUid.length > 0) {
                        packageName = packagesForUid[0];
                    }
                }
                int iMyUid2 = Process.myUid();
                String packageName2 = context.getPackageName();
                if (iMyUid2 == iMyUid && Objects.equals(packageName2, packageName) && Build.VERSION.SDK_INT >= 29) {
                    AppOpsManager appOpsManager = (AppOpsManager) context.getSystemService(AppOpsManager.class);
                    iNoteProxyOpNoThrow = appOpsManager == null ? 1 : appOpsManager.checkOpNoThrow(strPermissionToOp, Binder.getCallingUid(), packageName);
                    if (iNoteProxyOpNoThrow == 0) {
                        iNoteProxyOpNoThrow = appOpsManager != null ? appOpsManager.checkOpNoThrow(strPermissionToOp, iMyUid, AbstractC3041yc.m11572a(context)) : 1;
                    }
                } else {
                    iNoteProxyOpNoThrow = ((AppOpsManager) context.getSystemService(AppOpsManager.class)).noteProxyOpNoThrow(strPermissionToOp, packageName);
                }
                if (iNoteProxyOpNoThrow != 0) {
                    return -2;
                }
            }
            return 0;
        }
        return -1;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m9587b(Object obj, Object obj2) {
        if (obj == obj2) {
            return true;
        }
        if (obj != null && obj2 != null) {
            if ((obj instanceof byte[]) && (obj2 instanceof byte[])) {
                return Arrays.equals((byte[]) obj, (byte[]) obj2);
            }
            if ((obj instanceof int[]) && (obj2 instanceof int[])) {
                return Arrays.equals((int[]) obj, (int[]) obj2);
            }
            if ((obj instanceof long[]) && (obj2 instanceof long[])) {
                return Arrays.equals((long[]) obj, (long[]) obj2);
            }
            if ((obj instanceof double[]) && (obj2 instanceof double[])) {
                double[] dArr = (double[]) obj;
                double[] dArr2 = (double[]) obj2;
                if (dArr.length == dArr2.length) {
                    int length = dArr.length;
                    for (int i = 0; i < length; i++) {
                        if (m9590e(dArr[i], dArr2[i])) {
                        }
                    }
                    return true;
                }
            } else if ((obj instanceof float[]) && (obj2 instanceof float[])) {
                float[] fArr = (float[]) obj;
                float[] fArr2 = (float[]) obj2;
                if (fArr.length == fArr2.length) {
                    int length2 = fArr.length;
                    for (int i2 = 0; i2 < length2; i2++) {
                        if (m9592g(fArr[i2], fArr2[i2])) {
                        }
                    }
                    return true;
                }
            } else if ((obj instanceof Object[]) && (obj2 instanceof Object[])) {
                Object[] objArr = (Object[]) obj;
                Object[] objArr2 = (Object[]) obj2;
                if (objArr.length == objArr2.length) {
                    int length3 = objArr.length;
                    for (int i3 = 0; i3 < length3; i3++) {
                        if (m9587b(objArr[i3], objArr2[i3])) {
                        }
                    }
                    return true;
                }
            } else if ((obj instanceof List) && (obj2 instanceof List)) {
                List list = (List) obj;
                List list2 = (List) obj2;
                if (list.size() == list2.size()) {
                    Iterator it = list.iterator();
                    Iterator it2 = list2.iterator();
                    while (it.hasNext() && it2.hasNext()) {
                        if (!m9587b(it.next(), it2.next())) {
                        }
                    }
                    return true;
                }
            } else {
                if (!(obj instanceof Map) || !(obj2 instanceof Map)) {
                    if ((obj instanceof Double) && (obj2 instanceof Double)) {
                        return m9590e(((Number) obj).doubleValue(), ((Number) obj2).doubleValue());
                    }
                    return ((obj instanceof Float) && (obj2 instanceof Float)) ? m9592g(((Number) obj).floatValue(), ((Number) obj2).floatValue()) : obj.equals(obj2);
                }
                Map map = (Map) obj;
                Map map2 = (Map) obj2;
                if (map.size() == map2.size()) {
                    loop4: for (Map.Entry entry : map.entrySet()) {
                        Object key = entry.getKey();
                        for (Map.Entry entry2 : map2.entrySet()) {
                            if (m9587b(key, entry2.getKey())) {
                                if (!m9587b(entry.getValue(), entry2.getValue())) {
                                    break loop4;
                                }
                            }
                        }
                    }
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: c */
    public static int m9588c(Object obj) {
        int iM9588c = 0;
        if (obj == null) {
            return 0;
        }
        if (obj instanceof byte[]) {
            return Arrays.hashCode((byte[]) obj);
        }
        if (obj instanceof int[]) {
            return Arrays.hashCode((int[]) obj);
        }
        if (obj instanceof long[]) {
            return Arrays.hashCode((long[]) obj);
        }
        int iM9588c2 = 1;
        if (obj instanceof double[]) {
            double[] dArr = (double[]) obj;
            int length = dArr.length;
            while (iM9588c < length) {
                double d = dArr[iM9588c];
                int i = iM9588c2 * 31;
                if (d == 0.0d) {
                    d = 0.0d;
                }
                long jDoubleToLongBits = Double.doubleToLongBits(d);
                iM9588c2 = i + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                iM9588c++;
            }
            return iM9588c2;
        }
        if (obj instanceof float[]) {
            float[] fArr = (float[]) obj;
            int length2 = fArr.length;
            while (iM9588c < length2) {
                float f = fArr[iM9588c];
                int i2 = iM9588c2 * 31;
                if (f == 0.0f) {
                    f = 0.0f;
                }
                iM9588c2 = i2 + Float.floatToIntBits(f);
                iM9588c++;
            }
            return iM9588c2;
        }
        if (obj instanceof Object[]) {
            Object[] objArr = (Object[]) obj;
            int length3 = objArr.length;
            while (iM9588c < length3) {
                iM9588c2 = (iM9588c2 * 31) + m9588c(objArr[iM9588c]);
                iM9588c++;
            }
            return iM9588c2;
        }
        if (obj instanceof List) {
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                iM9588c2 = (iM9588c2 * 31) + m9588c(it.next());
            }
            return iM9588c2;
        }
        if (obj instanceof Map) {
            for (Map.Entry entry : ((Map) obj).entrySet()) {
                iM9588c += m9588c(entry.getValue()) ^ (m9588c(entry.getKey()) * 31);
            }
            return iM9588c;
        }
        if (obj instanceof Double) {
            double dDoubleValue = ((Number) obj).doubleValue();
            long jDoubleToLongBits2 = Double.doubleToLongBits(dDoubleValue != 0.0d ? dDoubleValue : 0.0d);
            return (int) (jDoubleToLongBits2 ^ (jDoubleToLongBits2 >>> 32));
        }
        if (!(obj instanceof Float)) {
            return obj.hashCode();
        }
        float fFloatValue = ((Number) obj).floatValue();
        return Float.floatToIntBits(fFloatValue != 0.0f ? fFloatValue : 0.0f);
    }

    /* JADX INFO: renamed from: d */
    public static final void m9589d(Throwable th, Continuation continuation) {
        if (th instanceof zm0) {
            th = ((zm0) th).f20621a;
        }
        continuation.resumeWith(Result.m12273constructorimpl(AbstractC2425a.m6889a(th)));
        throw th;
    }

    /* JADX INFO: renamed from: e */
    public static boolean m9590e(double d, double d2) {
        if ((d == 0.0d ? 0.0d : d) == (d2 != 0.0d ? d2 : 0.0d)) {
            return true;
        }
        return Double.isNaN(d) && Double.isNaN(d2);
    }

    /* JADX INFO: renamed from: f */
    public static Object m9591f(Object obj, Object obj2) {
        if (obj != null) {
            return obj;
        }
        if (obj2 != null) {
            return obj2;
        }
        C0522cg.m1954n("Both parameters are null");
        return null;
    }

    /* JADX INFO: renamed from: g */
    public static boolean m9592g(float f, float f2) {
        if ((f == 0.0f ? 0.0f : f) == (f2 != 0.0f ? f2 : 0.0f)) {
            return true;
        }
        return Float.isNaN(f) && Float.isNaN(f2);
    }

    /* JADX INFO: renamed from: h */
    public static Object m9593h(da0 da0Var, Object obj, ba1 ba1Var) {
        ba1Var.getClass();
        return ba1Var.invoke(obj, da0Var);
    }

    /* JADX INFO: renamed from: i */
    public static da0 m9594i(da0 da0Var, ea0 ea0Var) {
        ea0Var.getClass();
        if (nz1.m7903b(da0Var.getKey(), ea0Var)) {
            return da0Var;
        }
        return null;
    }

    /* JADX INFO: renamed from: n */
    public static lq0 m9595n(String str, String str2) {
        C1557i5 c1557i5;
        boolean z = false;
        if (!TextUtils.isEmpty(str2)) {
            bj5 bj5Var = C1557i5.f6963d;
            lh0.m7225h(str2);
            try {
                c1557i5 = new C1557i5(str2);
            } catch (IllegalArgumentException unused) {
                c1557i5 = null;
            }
            if (c1557i5 != null) {
                bj5 bj5Var2 = C1557i5.f6963d;
                String str3 = c1557i5.f6965b;
                if ((bj5Var2.containsKey(str3) ? ((Integer) bj5Var2.get(str3)).intValue() : 3) == 4) {
                    z = true;
                }
            }
        }
        if (z) {
            return new lq0(str, null, str2, null, false);
        }
        C0522cg.m1952l("Given link is not a valid email link. Please use FirebaseAuth#isSignInWithEmailLink(String) to determine this before calling this function");
        return null;
    }

    /* JADX INFO: renamed from: p */
    public static final Object m9596p(xq2 xq2Var, xe3 xe3Var, Serializable serializable) {
        xq2Var.getClass();
        xe3Var.getClass();
        Object objM11369c = xq2Var.m11369c(xe3Var);
        return objM11369c == null ? serializable : objM11369c;
    }

    /* JADX INFO: renamed from: q */
    public static boolean m9597q(Comparator comparator, Collection collection) {
        Object objComparator;
        comparator.getClass();
        collection.getClass();
        if (collection instanceof SortedSet) {
            objComparator = ((SortedSet) collection).comparator();
            if (objComparator == null) {
                objComparator = rr2.f14961b;
            }
        } else {
            if (!(collection instanceof cs1)) {
                return false;
            }
            objComparator = ((cs1) collection).f3229d;
        }
        return comparator.equals(objComparator);
    }

    /* JADX INFO: renamed from: r */
    public static fa0 m9598r(da0 da0Var, ea0 ea0Var) {
        ea0Var.getClass();
        return nz1.m7903b(da0Var.getKey(), ea0Var) ? jr0.f8629a : da0Var;
    }

    /* JADX INFO: renamed from: s */
    public static void m9599s(EditorInfo editorInfo, InputConnection inputConnection, TextView textView) {
        if (inputConnection == null || editorInfo.hintText != null) {
            return;
        }
        for (ViewParent parent = textView.getParent(); parent instanceof View; parent = parent.getParent()) {
        }
    }

    /* JADX INFO: renamed from: t */
    public static fa0 m9600t(da0 da0Var, fa0 fa0Var) {
        fa0Var.getClass();
        return fa0Var == jr0.f8629a ? da0Var : (fa0) fa0Var.fold(da0Var, new C2996xd(10));
    }

    /* JADX INFO: renamed from: y */
    public static final void m9601y(ba1 ba1Var, AbstractC2897v abstractC2897v, AbstractC2897v abstractC2897v2) {
        try {
            oq4.m8571K(Result.m12273constructorimpl(Unit.INSTANCE), uz1.intercepted(uz1.createCoroutineUnintercepted(ba1Var, abstractC2897v, abstractC2897v2)));
        } catch (Throwable th) {
            m9589d(th, abstractC2897v2);
            throw null;
        }
    }

    /* JADX INFO: renamed from: z */
    public static final void m9602z(Continuation continuation, AbstractC2897v abstractC2897v) {
        try {
            oq4.m8571K(Result.m12273constructorimpl(Unit.INSTANCE), uz1.intercepted(continuation));
        } catch (Throwable th) {
            m9589d(th, abstractC2897v);
            throw null;
        }
    }

    /* JADX INFO: renamed from: B */
    public abstract void mo3076B(List list);

    /* JADX WARN: Code duplicated, block: B:7:0x000f  */
    /* JADX INFO: renamed from: j */
    public ls0 m9603j() {
        boolean z;
        List listMo3077k = mo3077k();
        if (listMo3077k != null) {
            z = listMo3077k.size() == 1;
        }
        jd1.m6453y(listMo3077k, "%s does not have exactly one group", z);
        return (ls0) listMo3077k.get(0);
    }

    /* JADX INFO: renamed from: k */
    public abstract List mo3077k();

    /* JADX INFO: renamed from: l */
    public abstract C3045yf mo3078l();

    /* JADX INFO: renamed from: m */
    public abstract AbstractC3062yw mo3079m();

    /* JADX INFO: renamed from: o */
    public abstract Object mo3080o();

    /* JADX INFO: renamed from: u */
    public abstract int m9604u();

    /* JADX INFO: renamed from: v */
    public abstract void mo3081v();

    /* JADX INFO: renamed from: w */
    public abstract void mo3082w();

    /* JADX INFO: renamed from: x */
    public abstract void mo3083x(n92 n92Var);
}
