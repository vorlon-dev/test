package p000;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import android.os.Process;
import android.os.StrictMode;
import android.text.TextUtils;
import android.util.Log;
import androidx.media3.common.PlaybackException;
import androidx.media3.exoplayer.rtsp.SessionDescription;
import androidx.media3.extractor.AacUtil;
import com.google.firebase.C0618a;
import com.ryanheise.just_audio.AudioPlayer;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Proxy;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Set;
import kotlin.Unit;

/* JADX INFO: renamed from: oe */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC2606oe {

    /* JADX INFO: renamed from: a */
    public static final C2626os f11758a = new C2626os();

    /* JADX INFO: renamed from: b */
    public static final int[] f11759b = {1, 10, 100, 1000, 10000, AacUtil.AAC_LC_MAX_RATE_BYTES_PER_SECOND, PlaybackException.CUSTOM_ERROR_CODE_BASE, AudioPlayer.ERROR_ABORT, 100000000, 1000000000};

    /* JADX INFO: renamed from: c */
    public static final int[] f11760c = {1, 2, 4, 5, 7, 8, 10, 11, 13, 14};

    /* JADX INFO: renamed from: d */
    public static final int[] f11761d = {3, 6};

    /* JADX INFO: renamed from: e */
    public static final int[] f11762e = {1, 2, 4, 5, 7, 8};

    /* JADX INFO: renamed from: f */
    public static final po5 f11763f = new po5("NO_THREAD_ELEMENTS", 5);

    /* JADX INFO: renamed from: g */
    public static final C2996xd f11764g = new C2996xd(21);

    /* JADX INFO: renamed from: h */
    public static final C2996xd f11765h = new C2996xd(22);

    /* JADX INFO: renamed from: i */
    public static final C2996xd f11766i = new C2996xd(23);

    /* JADX INFO: renamed from: j */
    public static final k46 f11767j = new k46(yo5.class, new fp5(14));

    /* JADX INFO: renamed from: k */
    public static final g46 f11768k;

    /* JADX INFO: renamed from: l */
    public static final u26 f11769l;

    /* JADX INFO: renamed from: m */
    public static final n26 f11770m;

    /* JADX INFO: renamed from: n */
    public static u14 f11771n;

    static {
        int i = 15;
        f11768k = new g46("type.googleapis.com/google.crypto.tink.AesEaxKey", new ep5(i));
        f11769l = new u26(so5.class, new bp5(i));
        f11770m = new n26("type.googleapis.com/google.crypto.tink.AesEaxKey", new fp5(i));
    }

    /* JADX INFO: renamed from: A */
    public static final void m8046A(StringBuilder sb, StringBuilder sb2, int i) {
        if (i < 10) {
            sb.append('0');
        }
        sb2.append(i);
    }

    /* JADX INFO: renamed from: B */
    public static final gx4 m8047B(tx4 tx4Var) {
        tx4Var.getClass();
        return new gx4(tx4Var.f16559a, tx4Var.f16578t);
    }

    /* JADX INFO: renamed from: C */
    public static Object m8048C(int i, Object[] objArr) {
        objArr.getClass();
        if (i < 0 || i >= objArr.length) {
            return null;
        }
        return objArr[i];
    }

    /* JADX INFO: renamed from: D */
    public static Intent m8049D(AbstractActivityC0470ba abstractActivityC0470ba) {
        Intent parentActivityIntent = abstractActivityC0470ba.getParentActivityIntent();
        if (parentActivityIntent != null) {
            return parentActivityIntent;
        }
        try {
            String strM8051F = m8051F(abstractActivityC0470ba, abstractActivityC0470ba.getComponentName());
            if (strM8051F == null) {
                return null;
            }
            ComponentName componentName = new ComponentName(abstractActivityC0470ba, strM8051F);
            try {
                return m8051F(abstractActivityC0470ba, componentName) == null ? Intent.makeMainActivity(componentName) : new Intent().setComponent(componentName);
            } catch (PackageManager.NameNotFoundException unused) {
                Log.e("NavUtils", "getParentActivityIntent: bad parentActivityName '" + strM8051F + "' in manifest");
                return null;
            }
        } catch (PackageManager.NameNotFoundException e) {
            throw new IllegalArgumentException(e);
        }
    }

    /* JADX INFO: renamed from: E */
    public static Intent m8050E(AbstractActivityC0470ba abstractActivityC0470ba, ComponentName componentName) throws PackageManager.NameNotFoundException {
        String strM8051F = m8051F(abstractActivityC0470ba, componentName);
        if (strM8051F == null) {
            return null;
        }
        ComponentName componentName2 = new ComponentName(componentName.getPackageName(), strM8051F);
        return m8051F(abstractActivityC0470ba, componentName2) == null ? Intent.makeMainActivity(componentName2) : new Intent().setComponent(componentName2);
    }

    /* JADX INFO: renamed from: F */
    public static String m8051F(Context context, ComponentName componentName) throws PackageManager.NameNotFoundException {
        String string;
        ActivityInfo activityInfo = context.getPackageManager().getActivityInfo(componentName, Build.VERSION.SDK_INT >= 29 ? 269222528 : 787072);
        String str = activityInfo.parentActivityName;
        if (str != null) {
            return str;
        }
        Bundle bundle = activityInfo.metaData;
        if (bundle == null || (string = bundle.getString("android.support.PARENT_ACTIVITY")) == null) {
            return null;
        }
        if (string.charAt(0) != '.') {
            return string;
        }
        return context.getPackageName() + string;
    }

    /* JADX INFO: renamed from: G */
    public static File m8052G(Context context) {
        File cacheDir = context.getCacheDir();
        if (cacheDir == null) {
            return null;
        }
        String str = ".font" + Process.myPid() + "-" + Process.myTid() + "-";
        for (int i = 0; i < 100; i++) {
            File file = new File(cacheDir, str + i);
            try {
                if (file.createNewFile()) {
                    return file;
                }
            } catch (IOException unused) {
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: H */
    public static final int m8053H(ww3 ww3Var, ww3[] ww3VarArr) {
        ww3VarArr.getClass();
        int iHashCode = (ww3Var.mo356h().hashCode() * 31) + Arrays.hashCode(ww3VarArr);
        int iMo352d = ww3Var.mo352d();
        int i = 1;
        while (true) {
            int iHashCode2 = 0;
            if (!(iMo352d > 0)) {
                break;
            }
            int i2 = iMo352d - 1;
            int i3 = i * 31;
            String strMo356h = ww3Var.mo355g(ww3Var.mo352d() - iMo352d).mo356h();
            if (strMo356h != null) {
                iHashCode2 = strMo356h.hashCode();
            }
            i = i3 + iHashCode2;
            iMo352d = i2;
        }
        int iMo352d2 = ww3Var.mo352d();
        int iHashCode3 = 1;
        while (true) {
            if (!(iMo352d2 > 0)) {
                return (((iHashCode * 31) + i) * 31) + iHashCode3;
            }
            int i4 = iMo352d2 - 1;
            int i5 = iHashCode3 * 31;
            yk3 kind = ww3Var.mo355g(ww3Var.mo352d() - iMo352d2).getKind();
            iHashCode3 = i5 + (kind != null ? kind.hashCode() : 0);
            iMo352d2 = i4;
        }
    }

    /* JADX INFO: renamed from: I */
    public static int m8054I(Object[] objArr, Object obj) {
        objArr.getClass();
        int i = 0;
        if (obj == null) {
            int length = objArr.length;
            while (i < length) {
                if (objArr[i] == null) {
                    return i;
                }
                i++;
            }
            return -1;
        }
        int length2 = objArr.length;
        while (i < length2) {
            if (obj.equals(objArr[i])) {
                return i;
            }
            i++;
        }
        return -1;
    }

    /* JADX INFO: renamed from: J */
    public static boolean m8055J(char c) {
        return Character.isWhitespace(c) || Character.isSpaceChar(c);
    }

    /* JADX INFO: renamed from: K */
    public static final void m8056K(Object[] objArr, StringBuilder sb, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, CharSequence charSequence4, n91 n91Var) {
        objArr.getClass();
        sb.append(charSequence2);
        int i = 0;
        for (Object obj : objArr) {
            i++;
            if (i > 1) {
                sb.append(charSequence);
            }
            dc0.m2967H(sb, obj, n91Var);
        }
        sb.append(charSequence3);
    }

    /* JADX INFO: renamed from: L */
    public static String m8057L(byte[] bArr, String str, n91 n91Var, int i) {
        String str2 = (i & 2) != 0 ? "" : "[";
        String str3 = (i & 4) == 0 ? "]" : "";
        if ((i & 32) != 0) {
            n91Var = null;
        }
        StringBuilder sb = new StringBuilder();
        sb.append((CharSequence) str2);
        int i2 = 0;
        for (byte b : bArr) {
            i2++;
            if (i2 > 1) {
                sb.append((CharSequence) str);
            }
            if (n91Var != null) {
                sb.append((CharSequence) n91Var.invoke(Byte.valueOf(b)));
            } else {
                sb.append((CharSequence) String.valueOf((int) b));
            }
        }
        sb.append((CharSequence) str3);
        return sb.toString();
    }

    /* JADX INFO: renamed from: M */
    public static String m8058M(Object[] objArr, String str, n91 n91Var, int i) {
        if ((i & 1) != 0) {
            str = ", ";
        }
        String str2 = str;
        CharSequence charSequence = (i & 2) != 0 ? "" : "[";
        String str3 = (i & 4) == 0 ? "]" : "";
        if ((i & 32) != 0) {
            n91Var = null;
        }
        objArr.getClass();
        StringBuilder sb = new StringBuilder();
        m8056K(objArr, sb, str2, charSequence, str3, "...", n91Var);
        return sb.toString();
    }

    /* JADX INFO: renamed from: N */
    public static final e94 m8059N(Set set, String str, e94 e94Var) {
        Object next;
        e94 e94Var2;
        String str2;
        Object next2;
        str.getClass();
        e94Var.getClass();
        g94 g94Var = e94Var.f4162b;
        Iterator it = set.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!nz1.m7903b(((e94) next).f4161a, str));
        e94 e94Var3 = (e94) next;
        if (e94Var3 != null) {
            return e94Var3;
        }
        String str3 = e94Var.f4163c;
        if (str3 == null || o74.m7986g1(str3)) {
            e94Var2 = null;
        } else {
            boolean z = g94Var == g94.EMAIL;
            u83.f16831a.getClass();
            String strM10335a = u83.m10335a(str3);
            Iterator it2 = set.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    next2 = null;
                    break;
                }
                next2 = it2.next();
                String str4 = ((e94) next2).f4163c;
                if (str4 != null && !o74.m7986g1(str4) && (v74.m10599M0(str4, str3, z) || str4.equals(strM10335a))) {
                    break;
                }
            }
            e94Var2 = (e94) next2;
        }
        if (e94Var2 != null) {
            return e94Var2;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : set) {
            if (((e94) obj).f4162b == g94Var) {
                arrayList.add(obj);
            }
        }
        if (g94Var != g94.EMAIL && g94Var != g94.SMS) {
            return (e94) h10.m4362D0(arrayList);
        }
        e94 e94Var4 = (e94) h10.m4379U0(arrayList);
        if (e94Var4 == null || !((str2 = e94Var4.f4163c) == null || o74.m7986g1(str2))) {
            return null;
        }
        return e94Var4;
    }

    /* JADX INFO: renamed from: O */
    public static String m8060O(String str, String str2) {
        int length = str.length() - str2.length();
        if (length < 0 || length > 1) {
            C0522cg.m1952l("Invalid input received");
            return null;
        }
        StringBuilder sb = new StringBuilder(str2.length() + str.length());
        for (int i = 0; i < str.length(); i++) {
            sb.append(str.charAt(i));
            if (str2.length() > i) {
                sb.append(str2.charAt(i));
            }
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: P */
    public static MappedByteBuffer m8061P(Context context, Uri uri) {
        try {
            ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = context.getContentResolver().openFileDescriptor(uri, "r", null);
            if (parcelFileDescriptorOpenFileDescriptor == null) {
                if (parcelFileDescriptorOpenFileDescriptor != null) {
                    parcelFileDescriptorOpenFileDescriptor.close();
                    return null;
                }
                return null;
            }
            try {
                FileInputStream fileInputStream = new FileInputStream(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor());
                try {
                    FileChannel channel = fileInputStream.getChannel();
                    MappedByteBuffer map = channel.map(FileChannel.MapMode.READ_ONLY, 0L, channel.size());
                    fileInputStream.close();
                    parcelFileDescriptorOpenFileDescriptor.close();
                    return map;
                } catch (Throwable th) {
                    try {
                        fileInputStream.close();
                        throw th;
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                        throw th;
                    }
                }
            } catch (Throwable th3) {
                try {
                    parcelFileDescriptorOpenFileDescriptor.close();
                    throw th3;
                } catch (Throwable th4) {
                    th3.addSuppressed(th4);
                    throw th3;
                }
            }
        } catch (IOException unused) {
        }
    }

    /* JADX INFO: renamed from: Q */
    public static final void m8062Q() {
        try {
            if (f11771n == null) {
                u14.Companion.getClass();
                u14 u14Var = (u14) ((af0) ((f21) C0618a.m2196e().m2202c(f21.class))).f257o.get();
                u14Var.getClass();
                f11771n = u14Var;
            }
            u14 u14Var2 = f11771n;
            if (u14Var2 == null) {
                nz1.m7896L("sharedSessionRepository");
                throw null;
            }
            if (((a24) u14Var2).f45i) {
                if (u14Var2 != null) {
                    ((a24) u14Var2).m123b();
                } else {
                    nz1.m7896L("sharedSessionRepository");
                    throw null;
                }
            }
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: R */
    public static final tx1 m8063R(String str, String str2, int i, n91 n91Var) {
        char cCharAt = str.charAt(i);
        if (((Boolean) n91Var.invoke(Character.valueOf(cCharAt))).booleanValue()) {
            return null;
        }
        return m8064S(str, "Expected " + str2 + ", but got '" + cCharAt + "' at position " + i);
    }

    /* JADX INFO: renamed from: S */
    public static final tx1 m8064S(String str, String str2) {
        StringBuilder sbM7641q = n32.m7641q(str2, " when parsing an Instant from \"");
        sbM7641q.append(m8081e0(64, str));
        sbM7641q.append('\"');
        return new tx1(sbM7641q.toString(), str);
    }

    /* JADX INFO: renamed from: T */
    public static final int m8065T(int i, String str) {
        return (str.charAt(i + 1) - '0') + ((str.charAt(i) - '0') * 10);
    }

    /* JADX INFO: renamed from: U */
    public static void m8066U(d13 d13Var, String str, String[] strArr, String str2, String[] strArr2, String str3, String str4, n91 n91Var, int i) throws IOException {
        Cursor cursorQuery;
        String[] strArr3 = (i & 2) != 0 ? null : strArr;
        String str5 = (i & 4) != 0 ? null : str2;
        String[] strArr4 = (i & 8) != 0 ? null : strArr2;
        String str6 = (i & 64) != 0 ? null : str3;
        String str7 = (i & 128) != 0 ? null : str4;
        synchronized (d13.f3377b) {
            try {
                if (str7 == null) {
                    cursorQuery = d13Var.m2850o().query(str, strArr3, str5, strArr4, null, null, str6);
                    cursorQuery.getClass();
                } else {
                    cursorQuery = d13Var.m2850o().query(str, strArr3, str5, strArr4, null, null, str6, str7);
                    cursorQuery.getClass();
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
        try {
            n91Var.invoke(new bh0(cursorQuery));
            cursorQuery.close();
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                AbstractC3062yw.m11776e(cursorQuery, th2);
                throw th3;
            }
        }
    }

    /* JADX INFO: renamed from: V */
    public static final void m8067V(fa0 fa0Var, Object obj) {
        if (obj == f11763f) {
            return;
        }
        if (!(obj instanceof ed4)) {
            fa0Var.fold(null, f11765h).getClass();
            xh2.m11303i();
            return;
        }
        bf2[] bf2VarArr = ((ed4) obj).f4262b;
        int length = bf2VarArr.length - 1;
        if (length < 0) {
            return;
        }
        bf2 bf2Var = bf2VarArr[length];
        throw null;
    }

    /* JADX INFO: renamed from: W */
    public static final int m8068W(int i) {
        return ((i & 255) << 24) | (((-16777216) & i) >>> 24) | ((16711680 & i) >>> 8) | ((65280 & i) << 8);
    }

    /* JADX INFO: renamed from: X */
    public static char m8069X(char[] cArr) {
        cArr.getClass();
        int length = cArr.length;
        if (length == 0) {
            throw new NoSuchElementException("Array is empty.");
        }
        if (length == 1) {
            return cArr[0];
        }
        C0522cg.m1952l("Array has more than one element.");
        return (char) 0;
    }

    /* JADX INFO: renamed from: Y */
    public static final Object m8070Y(fa0 fa0Var) {
        Object objFold = fa0Var.fold(0, f11764g);
        objFold.getClass();
        return objFold;
    }

    /* JADX INFO: renamed from: Z */
    public static final String m8071Z(byte b) {
        char[] cArr = u30.f16713b;
        return new String(new char[]{cArr[(b >> 4) & 15], cArr[b & 15]});
    }

    /* JADX INFO: renamed from: a */
    public static z22 m8072a(n91 n91Var) {
        e22 e22Var = f22.f4743d;
        e22Var.getClass();
        n91Var.getClass();
        i22 i22Var = new i22();
        k22 k22Var = e22Var.f4744a;
        i22Var.f6930a = k22Var.f8863a;
        i22Var.f6931b = k22Var.f8867e;
        i22Var.f6932c = k22Var.f8864b;
        i22Var.f6933d = k22Var.f8865c;
        String str = k22Var.f8868f;
        String str2 = k22Var.f8869g;
        EnumC0499bz enumC0499bz = k22Var.f8872j;
        boolean z = k22Var.f8871i;
        i22Var.f6934e = k22Var.f8870h;
        i22Var.f6935f = k22Var.f8866d;
        kx3 kx3Var = e22Var.f4745b;
        n91Var.invoke(i22Var);
        if (!nz1.m7903b(str, "    ")) {
            C0522cg.m1952l("Indent should not be specified when default printing mode is used");
            return null;
        }
        k22 k22Var2 = new k22(i22Var.f6930a, i22Var.f6932c, i22Var.f6933d, i22Var.f6935f, i22Var.f6931b, str, str2, i22Var.f6934e, z, enumC0499bz);
        kx3Var.getClass();
        z22 z22Var = new z22(k22Var2, kx3Var);
        kx3Var.equals(rl5.f14869b);
        return z22Var;
    }

    /* JADX INFO: renamed from: a0 */
    public static final String m8073a0(int i) {
        if (i == 0) {
            return SessionDescription.SUPPORTED_SDP_VERSION;
        }
        char[] cArr = u30.f16713b;
        int i2 = 0;
        char[] cArr2 = {cArr[(i >> 28) & 15], cArr[(i >> 24) & 15], cArr[(i >> 20) & 15], cArr[(i >> 16) & 15], cArr[(i >> 12) & 15], cArr[(i >> 8) & 15], cArr[(i >> 4) & 15], cArr[i & 15]};
        while (i2 < 8 && cArr2[i2] == '0') {
            i2++;
        }
        return v74.m10594H0(cArr2, i2, 8);
    }

    /* JADX INFO: renamed from: b */
    public static final int m8074b(char c) {
        if ('0' <= c && c < ':') {
            return c - '0';
        }
        if ('a' <= c && c < 'g') {
            return c - 'W';
        }
        if ('A' <= c && c < 'G') {
            return c - '7';
        }
        throw new IllegalArgumentException("Unexpected hex digit: " + c);
    }

    /* JADX INFO: renamed from: b0 */
    public static List m8075b0(long[] jArr) {
        jArr.getClass();
        int length = jArr.length;
        if (length == 0) {
            return mr0.f10746a;
        }
        if (length == 1) {
            return jd1.m6413S(Long.valueOf(jArr[0]));
        }
        ArrayList arrayList = new ArrayList(jArr.length);
        for (long j : jArr) {
            arrayList.add(Long.valueOf(j));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: c */
    public static final boolean m8076c(byte[] bArr, int i, int i2, byte[] bArr2, int i3) {
        bArr.getClass();
        bArr2.getClass();
        for (int i4 = 0; i4 < i3; i4++) {
            if (bArr[i4 + i] != bArr2[i4 + i2]) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: c0 */
    public static List m8077c0(Object[] objArr) {
        objArr.getClass();
        int length = objArr.length;
        if (length == 0) {
            return mr0.f10746a;
        }
        if (length == 1) {
            return jd1.m6413S(objArr[0]);
        }
        List listAsList = Arrays.asList(Arrays.copyOf(objArr, objArr.length));
        listAsList.getClass();
        return listAsList;
    }

    /* JADX INFO: renamed from: d */
    public static qw3 m8078d(Object[] objArr) {
        objArr.getClass();
        return objArr.length == 0 ? or0.f12860a : new C2561ne(objArr, 0);
    }

    /* JADX INFO: renamed from: d0 */
    public static final String m8079d0(ww3 ww3Var) {
        return h10.m4367I0(w95.m10964z(0, ww3Var.mo352d()), ", ", ww3Var.mo356h() + '(', ")", new C2771s(ww3Var, 26), 24);
    }

    /* JADX INFO: renamed from: e */
    public static Object m8080e(Class cls, InvocationHandler invocationHandler) {
        if (invocationHandler == null) {
            return null;
        }
        return cls.cast(Proxy.newProxyInstance(AbstractC2606oe.class.getClassLoader(), new Class[]{cls}, invocationHandler));
    }

    /* JADX INFO: renamed from: e0 */
    public static final String m8081e0(int i, String str) {
        if (str.length() <= i) {
            return str.toString();
        }
        return str.subSequence(0, i).toString() + "...";
    }

    /* JADX INFO: renamed from: f */
    public static final void m8082f(long j, long j2, long j3) {
        if ((j2 | j3) < 0 || j2 > j || j - j2 < j3) {
            StringBuilder sbM7640p = n32.m7640p(j, "size=", " offset=");
            sbM7640p.append(j2);
            sbM7640p.append(" byteCount=");
            sbM7640p.append(j3);
            throw new ArrayIndexOutOfBoundsException(sbM7640p.toString());
        }
    }

    /* JADX INFO: renamed from: f0 */
    public static final Object m8083f0(fa0 fa0Var, Object obj) {
        if (obj == null) {
            obj = m8070Y(fa0Var);
        }
        if (obj == 0) {
            return f11763f;
        }
        if (obj instanceof Integer) {
            return fa0Var.fold(new ed4(((Number) obj).intValue(), fa0Var), f11766i);
        }
        xh2.m11303i();
        return null;
    }

    /* JADX INFO: renamed from: g */
    public static void m8084g(int i) {
        if (2 > i || i >= 37) {
            StringBuilder sbM7639o = n32.m7639o(i, "radix ", " was not in valid range ");
            sbM7639o.append(new ey1(2, 36, 1));
            throw new IllegalArgumentException(sbM7639o.toString());
        }
    }

    /* JADX INFO: renamed from: g0 */
    public static an2 m8085g0(cf5 cf5Var) {
        if (cf5Var == null) {
            return null;
        }
        if (TextUtils.isEmpty(cf5Var.f2229a)) {
            jg5 jg5Var = cf5Var.f2233e;
            if (jg5Var != null) {
                return new sj4(cf5Var.f2230b, cf5Var.f2231c, cf5Var.f2232d, jg5Var);
            }
            return null;
        }
        String str = cf5Var.f2230b;
        String str2 = cf5Var.f2231c;
        long j = cf5Var.f2232d;
        String str3 = cf5Var.f2229a;
        lh0.m7225h(str3);
        return new bb3(str, str2, j, str3);
    }

    /* JADX INFO: renamed from: h */
    public static void m8086h(int i, int i2, int i3, int[] iArr, int[] iArr2) {
        iArr.getClass();
        iArr2.getClass();
        System.arraycopy(iArr, i2, iArr2, i, i3 - i2);
    }

    /* JADX INFO: renamed from: h0 */
    public static String m8087h0(byte[] bArr) {
        StringBuilder sb = new StringBuilder(bArr.length);
        for (byte b : bArr) {
            if (b == 34) {
                sb.append("\\\"");
            } else if (b == 39) {
                sb.append("\\'");
            } else if (b != 92) {
                switch (b) {
                    case 7:
                        sb.append("\\a");
                        break;
                    case 8:
                        sb.append("\\b");
                        break;
                    case 9:
                        sb.append("\\t");
                        break;
                    case 10:
                        sb.append("\\n");
                        break;
                    case 11:
                        sb.append("\\v");
                        break;
                    case 12:
                        sb.append("\\f");
                        break;
                    case 13:
                        sb.append("\\r");
                        break;
                    default:
                        if (b < 32 || b > 126) {
                            sb.append('\\');
                            sb.append((char) (((b >>> 6) & 3) + 48));
                            sb.append((char) (((b >>> 3) & 7) + 48));
                            sb.append((char) ((b & 7) + 48));
                        } else {
                            sb.append((char) b);
                        }
                        break;
                }
            } else {
                sb.append("\\\\");
            }
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: i */
    public static void m8088i(int i, int i2, int i3, Object[] objArr, Object[] objArr2) {
        objArr.getClass();
        objArr2.getClass();
        System.arraycopy(objArr, i2, objArr2, i, i3 - i2);
    }

    /* JADX INFO: renamed from: i0 */
    public static ArrayList m8089i0(List list) {
        if (list == null || list.isEmpty()) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            an2 an2VarM8085g0 = m8085g0((cf5) it.next());
            if (an2VarM8085g0 != null) {
                arrayList.add(an2VarM8085g0);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: j */
    public static void m8090j(byte[] bArr, int i, int i2, byte[] bArr2, int i3) {
        bArr.getClass();
        bArr2.getClass();
        System.arraycopy(bArr, i2, bArr2, i, i3 - i2);
    }

    /* JADX INFO: renamed from: j0 */
    public static ll5 m8091j0(xm5 xm5Var) throws GeneralSecurityException {
        ll5 ll5Var = ll5.f10059v;
        if (xm5Var == xm5.f19065c) {
            return ll5.f10058f;
        }
        if (xm5Var == xm5.f19068f || xm5Var == xm5.f19066d) {
            return ll5Var;
        }
        if (xm5Var == xm5.f19067e) {
            return ll5.f10060w;
        }
        throw new GeneralSecurityException("Unable to parse OutputPrefixType: ".concat(String.valueOf(xm5Var)));
    }

    /* JADX INFO: renamed from: k */
    public static /* synthetic */ void m8092k(int i, int i2, int i3, Object[] objArr, Object[] objArr2) {
        if ((i3 & 4) != 0) {
            i = 0;
        }
        m8088i(0, i, i2, objArr, objArr2);
    }

    /* JADX INFO: renamed from: k0 */
    public static xm5 m8093k0(ll5 ll5Var) throws GeneralSecurityException {
        if (ll5Var.equals(ll5.f10058f)) {
            return xm5.f19065c;
        }
        if (ll5Var == ll5.f10059v) {
            return xm5.f19068f;
        }
        if (ll5Var == ll5.f10060w) {
            return xm5.f19067e;
        }
        throw new GeneralSecurityException("Unable to serialize variant: ".concat(String.valueOf(ll5Var)));
    }

    /* JADX INFO: renamed from: l */
    public static /* synthetic */ void m8094l(int i, int i2, int[] iArr, int[] iArr2) {
        if ((i2 & 8) != 0) {
            i = iArr.length;
        }
        m8086h(0, 0, i, iArr, iArr2);
    }

    /* JADX INFO: renamed from: l0 */
    public static e06 m8095l0(bm0 bm0Var, a56 a56Var) throws GeneralSecurityException {
        e75 e75VarM149E0;
        List arrayList;
        if (!m56.m7387a(bm0Var)) {
            nl5.m7797e("keyset doesn't contain a valid primary key");
            return null;
        }
        HashMap map = new HashMap();
        for (int i = 0; i < ((List) bm0Var.f1636b).size(); i++) {
            em5 em5VarM1533I = bm0Var.m1533I(i);
            if (em5VarM1533I.f4475c.equals(ll5.f10055c)) {
                gl5 gl5Var = (gl5) a56Var.mo175e(em5VarM1533I);
                dc0 dc0VarM3424a = em5VarM1533I.m3424a();
                if (dc0VarM3424a instanceof gy5) {
                    e75VarM149E0 = ((jy5) ((gy5) dc0VarM3424a).mo3479D0()).mo3236D0();
                } else {
                    if (!(dc0VarM3424a instanceof a36)) {
                        throw new GeneralSecurityException(n32.m7634j("Cannot get output prefix for key of class ", dc0VarM3424a.getClass().getName(), " with parameters ", String.valueOf(dc0VarM3424a.mo150w0())));
                    }
                    e75VarM149E0 = ((a36) dc0VarM3424a).m149E0();
                }
                g06 g06Var = new g06(gl5Var, em5VarM1533I.f4476d);
                byte[] bArr = e75VarM149E0.f4142a;
                if (bArr.length != 0 && bArr.length != 5) {
                    nl5.m7797e("PrefixMap only supports 0 and 5 byte prefixes");
                    return null;
                }
                if (map.containsKey(e75VarM149E0)) {
                    arrayList = (List) map.get(e75VarM149E0);
                } else {
                    arrayList = new ArrayList();
                    map.put(e75VarM149E0, arrayList);
                }
                arrayList.add(g06Var);
            }
        }
        bm0Var.m1536L();
        return new e06(new o46(map));
    }

    /* JADX INFO: renamed from: m */
    public static /* synthetic */ void m8096m(byte[] bArr, byte[] bArr2, int i, int i2, int i3, int i4) {
        if ((i4 & 2) != 0) {
            i = 0;
        }
        if ((i4 & 4) != 0) {
            i2 = 0;
        }
        if ((i4 & 8) != 0) {
            i3 = bArr.length;
        }
        m8090j(bArr, i, i2, bArr2, i3);
    }

    /* JADX INFO: renamed from: m0 */
    public static c96 m8097m0(yo5 yo5Var) throws GeneralSecurityException {
        if (yo5Var.f19898c != 16) {
            throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d. Currently Tink only supports aes eax keys with tag size equal to 16 bytes.", Integer.valueOf(yo5Var.f19898c)));
        }
        b96 b96VarM1887v = c96.m1887v();
        int i = yo5Var.f19897b;
        b96VarM1887v.m6826e();
        ((c96) b96VarM1887v.f9243b).zze = i;
        return (c96) b96VarM1887v.m6825d();
    }

    /* JADX INFO: renamed from: n */
    public static byte[] m8098n(byte[] bArr, int i, int i2) {
        bArr.getClass();
        m8100p(i2, bArr.length);
        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, i, i2);
        bArrCopyOfRange.getClass();
        return bArrCopyOfRange;
    }

    /* JADX INFO: renamed from: o */
    public static Object[] m8099o(Object[] objArr, int i, int i2) {
        objArr.getClass();
        m8100p(i2, objArr.length);
        Object[] objArrCopyOfRange = Arrays.copyOfRange(objArr, i, i2);
        objArrCopyOfRange.getClass();
        return objArrCopyOfRange;
    }

    /* JADX INFO: renamed from: p */
    public static final void m8100p(int i, int i2) {
        if (i <= i2) {
            return;
        }
        xh2.m11307m("toIndex (", i, ") is greater than size (", i2, ").");
    }

    /* JADX INFO: renamed from: q */
    public static boolean m8101q(File file, Resources resources, int i) throws Throwable {
        InputStream inputStreamOpenRawResource;
        try {
            inputStreamOpenRawResource = resources.openRawResource(i);
            try {
                boolean zM8102r = m8102r(file, inputStreamOpenRawResource);
                if (inputStreamOpenRawResource != null) {
                    try {
                        inputStreamOpenRawResource.close();
                    } catch (IOException unused) {
                    }
                }
                return zM8102r;
            } catch (Throwable th) {
                th = th;
                if (inputStreamOpenRawResource != null) {
                    try {
                        inputStreamOpenRawResource.close();
                    } catch (IOException unused2) {
                    }
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            inputStreamOpenRawResource = null;
        }
    }

    /* JADX INFO: renamed from: r */
    public static boolean m8102r(File file, InputStream inputStream) throws Throwable {
        StrictMode.ThreadPolicy threadPolicyAllowThreadDiskWrites = StrictMode.allowThreadDiskWrites();
        FileOutputStream fileOutputStream = null;
        try {
            try {
                FileOutputStream fileOutputStream2 = new FileOutputStream(file, false);
                try {
                    byte[] bArr = new byte[1024];
                    while (true) {
                        int i = inputStream.read(bArr);
                        if (i != -1) {
                            fileOutputStream2.write(bArr, 0, i);
                        } else {
                            try {
                                break;
                            } catch (IOException unused) {
                            }
                        }
                    }
                    fileOutputStream2.close();
                    StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskWrites);
                    return true;
                } catch (IOException e) {
                    e = e;
                    fileOutputStream = fileOutputStream2;
                    Log.e("TypefaceCompatUtil", "Error copying resource contents to temp file: " + e.getMessage());
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.close();
                        } catch (IOException unused2) {
                        }
                    }
                    StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskWrites);
                    return false;
                } catch (Throwable th) {
                    th = th;
                    fileOutputStream = fileOutputStream2;
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.close();
                        } catch (IOException unused3) {
                        }
                    }
                    StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskWrites);
                    throw th;
                }
            } catch (IOException e2) {
                e = e2;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* JADX INFO: renamed from: s */
    public static us3 m8103s(byte[] bArr, Parcelable.Creator creator) {
        lh0.m7228k(creator);
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.unmarshall(bArr, 0, bArr.length);
        parcelObtain.setDataPosition(0);
        us3 us3Var = (us3) creator.createFromParcel(parcelObtain);
        parcelObtain.recycle();
        return us3Var;
    }

    /* JADX INFO: renamed from: t */
    public static final hs0 m8104t(Enum[] enumArr) {
        enumArr.getClass();
        return new hs0(enumArr);
    }

    /* JADX INFO: renamed from: u */
    public static final boolean m8105u(char c, char c2, boolean z) {
        if (c == c2) {
            return true;
        }
        if (!z) {
            return false;
        }
        char upperCase = Character.toUpperCase(c);
        char upperCase2 = Character.toUpperCase(c2);
        return upperCase == upperCase2 || Character.toLowerCase(upperCase) == Character.toLowerCase(upperCase2);
    }

    /* JADX INFO: renamed from: v */
    public static void m8106v(Object[] objArr, int i, int i2) {
        objArr.getClass();
        Arrays.fill(objArr, i, i2, (Object) null);
    }

    /* JADX INFO: renamed from: w */
    public static void m8107w(float[] fArr) {
        int length = fArr.length;
        fArr.getClass();
        Arrays.fill(fArr, 0, length, 0.0f);
    }

    /* JADX INFO: renamed from: x */
    public static ArrayList m8108x(Object[] objArr) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : objArr) {
            if (obj != null) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: y */
    public static Object m8109y(Object[] objArr) {
        objArr.getClass();
        if (objArr.length != 0) {
            return objArr[0];
        }
        throw new NoSuchElementException("Array is empty.");
    }

    /* JADX INFO: renamed from: z */
    public static Object m8110z(Object[] objArr) {
        objArr.getClass();
        if (objArr.length == 0) {
            return null;
        }
        return objArr[0];
    }
}
