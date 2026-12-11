package p000;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.os.Build;
import android.os.Bundle;
import android.os.Looper;
import android.os.Trace;
import android.util.AttributeSet;
import android.util.Log;
import android.widget.EdgeEffect;
import androidx.media3.exoplayer.analytics.AnalyticsListener;
import androidx.media3.extractor.p003ts.PsExtractor;
import com.google.protobuf.DescriptorProtos;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.charset.StandardCharsets;
import java.security.Provider;
import java.security.Security;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlin.coroutines.Continuation;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class gk5 {

    /* JADX INFO: renamed from: a */
    public static ClassLoader f5975a;

    /* JADX INFO: renamed from: b */
    public static Thread f5976b;

    /* JADX INFO: renamed from: e */
    public static final xp0 f5979e;

    /* JADX INFO: renamed from: f */
    public static final jg1 f5980f;

    /* JADX INFO: renamed from: i */
    public static long f5983i;

    /* JADX INFO: renamed from: j */
    public static Method f5984j;

    /* JADX INFO: renamed from: k */
    public static Method f5985k;

    /* JADX INFO: renamed from: l */
    public static Method f5986l;

    /* JADX INFO: renamed from: m */
    public static Field f5987m;

    /* JADX INFO: renamed from: n */
    public static boolean f5988n;

    /* JADX INFO: renamed from: c */
    public static final xp0 f5977c = new xp0(16);

    /* JADX INFO: renamed from: d */
    public static final sn5 f5978d = new sn5(25);

    /* JADX INFO: renamed from: g */
    public static final rn5 f5981g = new rn5();

    /* JADX INFO: renamed from: h */
    public static final String[] f5982h = {"GmsCore_OpenSSL", "AndroidOpenSSL", "Conscrypt"};

    static {
        int i = 26;
        f5979e = new xp0(i);
        f5980f = new jg1(i);
    }

    /* JADX INFO: renamed from: A */
    public static final Integer m4187A(String str, JSONObject jSONObject) {
        jSONObject.getClass();
        if (jSONObject.has(str)) {
            return Integer.valueOf(jSONObject.getInt(str));
        }
        return null;
    }

    /* JADX INFO: renamed from: B */
    public static final JSONObject m4188B(String str, JSONObject jSONObject) {
        if (jSONObject.has(str)) {
            return jSONObject.getJSONObject(str);
        }
        return null;
    }

    /* JADX INFO: renamed from: C */
    public static final Long m4189C(String str, JSONObject jSONObject) {
        if (jSONObject.has(str)) {
            return Long.valueOf(jSONObject.getLong(str));
        }
        return null;
    }

    /* JADX INFO: renamed from: D */
    public static final String m4190D(String str, JSONObject jSONObject) {
        jSONObject.getClass();
        if (jSONObject.has(str)) {
            return jSONObject.getString(str);
        }
        return null;
    }

    /* JADX INFO: renamed from: E */
    public static int m4191E(Context context, int i) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(R.style.Animation.Activity, new int[]{i});
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, -1);
        typedArrayObtainStyledAttributes.recycle();
        return resourceId;
    }

    /* JADX INFO: renamed from: F */
    public static final ArrayList m4192F(JSONArray jSONArray) {
        int length = jSONArray.length();
        ArrayList arrayList = new ArrayList(length);
        for (int i = 0; i < length; i++) {
            Object objOpt = jSONArray.opt(i);
            if (JSONObject.NULL.equals(objOpt)) {
                arrayList.add(null);
            } else if (objOpt instanceof JSONArray) {
                arrayList.add(m4192F((JSONArray) objOpt));
            } else if (objOpt instanceof JSONObject) {
                arrayList.add(m4193G((JSONObject) objOpt));
            } else {
                arrayList.add(objOpt);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: G */
    public static final HashMap m4193G(JSONObject jSONObject) throws JSONException {
        HashMap map = new HashMap();
        Iterator<String> itKeys = jSONObject.keys();
        itKeys.getClass();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            Object objM4192F = jSONObject.get(next);
            next.getClass();
            if (JSONObject.NULL.equals(objM4192F)) {
                objM4192F = null;
            } else if (objM4192F instanceof JSONObject) {
                objM4192F = m4193G((JSONObject) objM4192F);
            } else if (objM4192F instanceof JSONArray) {
                objM4192F = m4192F((JSONArray) objM4192F);
            }
            map.put(next, objM4192F);
        }
        return map;
    }

    /* JADX INFO: renamed from: H */
    public static String m4194H(String str) {
        return str.length() <= 127 ? str : str.substring(0, 127);
    }

    /* JADX INFO: renamed from: J */
    public static int m4195J(int i) {
        int[] iArr = {1, 2, 3, 4, 5, 6};
        for (int i2 = 0; i2 < 6; i2++) {
            int i3 = iArr[i2];
            int i4 = i3 - 1;
            if (i3 == 0) {
                throw null;
            }
            if (i4 == i) {
                return i3;
            }
        }
        return 1;
    }

    /* JADX INFO: renamed from: K */
    public static int m4196K(String str) {
        int length = str.length();
        int i = 0;
        while (i < length && str.charAt(i) < 128) {
            i++;
        }
        int i2 = length;
        while (i < length) {
            char cCharAt = str.charAt(i);
            if (cCharAt >= 2048) {
                try {
                    int length2 = str.length();
                    int i3 = 0;
                    while (i < length2) {
                        char cCharAt2 = str.charAt(i);
                        if (cCharAt2 < 2048) {
                            i3 += (127 - cCharAt2) >>> 31;
                        } else {
                            i3 += 2;
                            if (55296 <= cCharAt2 && cCharAt2 <= 57343) {
                                if (Character.codePointAt(str, i) < 65536) {
                                    throw new vi5("Unpaired surrogate at index " + i + " of " + length2);
                                }
                                i++;
                            }
                        }
                        i++;
                    }
                    i2 += i3;
                    break;
                } catch (vi5 unused) {
                    return str.getBytes(StandardCharsets.UTF_8).length;
                }
            }
            i2 += (127 - cCharAt) >>> 31;
            i++;
        }
        if (i2 >= length) {
            return i2;
        }
        C0522cg.m1952l(ba0.m1372k(((long) i2) + 4294967296L, "UTF-8 length does not fit in int: "));
        return 0;
    }

    /* JADX INFO: renamed from: L */
    public static int m4197L(String str, byte[] bArr, int i, int i2) {
        int i3;
        int length;
        int i4;
        char cCharAt;
        int length2 = str.length();
        int i5 = i + i2;
        int i6 = 0;
        while (i6 < length2 && (i4 = i6 + i) < i5 && (cCharAt = str.charAt(i6)) < 128) {
            bArr[i4] = (byte) cCharAt;
            i6++;
        }
        if (i6 == length2) {
            return i + length2;
        }
        int i7 = i + i6;
        while (i6 < length2) {
            char cCharAt2 = str.charAt(i6);
            if (cCharAt2 < 128 && i7 < i5) {
                bArr[i7] = (byte) cCharAt2;
                i7++;
            } else if (cCharAt2 < 2048 && i7 <= i5 - 2) {
                int i8 = i7 + 1;
                bArr[i7] = (byte) ((cCharAt2 >>> 6) | 960);
                i7 += 2;
                bArr[i8] = (byte) ((cCharAt2 & '?') | 128);
            } else {
                if ((cCharAt2 >= 55296 && 57343 >= cCharAt2) || i7 > i5 - 3) {
                    if (i7 <= i5 - 4) {
                        i6++;
                        if (i6 != str.length()) {
                            char cCharAt3 = str.charAt(i6);
                            if (Character.isSurrogatePair(cCharAt2, cCharAt3)) {
                                int codePoint = Character.toCodePoint(cCharAt2, cCharAt3);
                                bArr[i7] = (byte) ((codePoint >>> 18) | PsExtractor.VIDEO_STREAM_MASK);
                                bArr[i7 + 1] = (byte) (((codePoint >>> 12) & 63) | 128);
                                int i9 = i7 + 3;
                                bArr[i7 + 2] = (byte) (((codePoint >>> 6) & 63) | 128);
                                i7 += 4;
                                bArr[i9] = (byte) ((codePoint & 63) | 128);
                            }
                        }
                        byte[] bytes = str.getBytes(StandardCharsets.UTF_8);
                        if (bytes.length - i > i2) {
                            throw new ArrayIndexOutOfBoundsException("Not enough space in output buffer to encode UTF-8 string");
                        }
                        System.arraycopy(bytes, 0, bArr, i, bytes.length);
                        length = bytes.length;
                    } else {
                        if (55296 > cCharAt2 || cCharAt2 > 57343 || ((i3 = i6 + 1) != str.length() && Character.isSurrogatePair(cCharAt2, str.charAt(i3)))) {
                            throw new ArrayIndexOutOfBoundsException("Not enough space in output buffer to encode UTF-8 string");
                        }
                        byte[] bytes2 = str.getBytes(StandardCharsets.UTF_8);
                        if (bytes2.length - i > i2) {
                            throw new ArrayIndexOutOfBoundsException("Not enough space in output buffer to encode UTF-8 string");
                        }
                        System.arraycopy(bytes2, 0, bArr, i, bytes2.length);
                        length = bytes2.length;
                    }
                    return i + length;
                }
                bArr[i7] = (byte) ((cCharAt2 >>> '\f') | 480);
                int i10 = i7 + 2;
                bArr[i7 + 1] = (byte) (((cCharAt2 >>> 6) & 63) | 128);
                i7 += 3;
                bArr[i10] = (byte) ((cCharAt2 & '?') | 128);
            }
            i6++;
        }
        return i7;
    }

    /* JADX WARN: Code duplicated, block: B:53:0x00b7 A[Catch: all -> 0x00b3, PHI: r2
  0x00b7: PHI (r2v1 java.lang.Thread) = (r2v0 java.lang.Thread), (r2v11 java.lang.Thread) binds: [B:7:0x000c, B:47:0x00b0] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #3 {, blocks: (B:4:0x0003, B:6:0x0007, B:8:0x000e, B:46:0x00ae, B:61:0x00e5, B:12:0x0023, B:52:0x00b6, B:53:0x00b7, B:64:0x00e9, B:65:0x00ea, B:13:0x0024, B:15:0x0031, B:25:0x004b, B:26:0x0052, B:28:0x005d, B:34:0x0072, B:35:0x0079, B:43:0x008a, B:44:0x00ac, B:18:0x0040, B:54:0x00b8, B:60:0x00e4, B:59:0x00c2), top: B:76:0x0003, inners: #2, #6 }] */
    /* JADX WARN: Code duplicated, block: B:70:0x00b8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX INFO: renamed from: M */
    public static synchronized ClassLoader m4198M() {
        SecurityException e;
        Thread thread;
        ThreadGroup threadGroup;
        if (f5975a == null) {
            Thread thread2 = f5976b;
            ClassLoader contextClassLoader = null;
            if (thread2 != null) {
                synchronized (thread2) {
                    try {
                        contextClassLoader = f5976b.getContextClassLoader();
                    } catch (SecurityException e2) {
                        String message = e2.getMessage();
                        StringBuilder sb = new StringBuilder(String.valueOf(message).length() + 41);
                        sb.append("Failed to get thread context classloader ");
                        sb.append(message);
                        Log.w("DynamiteLoaderV2CL", sb.toString());
                    }
                }
                f5975a = contextClassLoader;
            } else {
                ThreadGroup threadGroup2 = Looper.getMainLooper().getThread().getThreadGroup();
                if (threadGroup2 == null) {
                    thread2 = null;
                } else {
                    synchronized (Void.class) {
                        try {
                            try {
                                int iActiveGroupCount = threadGroup2.activeGroupCount();
                                ThreadGroup[] threadGroupArr = new ThreadGroup[iActiveGroupCount];
                                threadGroup2.enumerate(threadGroupArr);
                                int i = 0;
                                int i2 = 0;
                                while (true) {
                                    if (i2 >= iActiveGroupCount) {
                                        threadGroup = null;
                                        break;
                                    }
                                    threadGroup = threadGroupArr[i2];
                                    if ("dynamiteLoader".equals(threadGroup.getName())) {
                                        break;
                                    }
                                    i2++;
                                }
                                if (threadGroup == null) {
                                    threadGroup = new ThreadGroup(threadGroup2, "dynamiteLoader");
                                }
                                int iActiveCount = threadGroup.activeCount();
                                Thread[] threadArr = new Thread[iActiveCount];
                                threadGroup.enumerate(threadArr);
                                while (true) {
                                    if (i >= iActiveCount) {
                                        thread = null;
                                        break;
                                    }
                                    thread = threadArr[i];
                                    if ("GmsDynamite".equals(thread.getName())) {
                                        break;
                                    }
                                    i++;
                                }
                                if (thread == null) {
                                    try {
                                        C1479gf c1479gf = new C1479gf(threadGroup, "GmsDynamite");
                                        try {
                                            c1479gf.setContextClassLoader(null);
                                            c1479gf.start();
                                            thread = c1479gf;
                                        } catch (SecurityException e3) {
                                            e = e3;
                                            thread = c1479gf;
                                            String message2 = e.getMessage();
                                            StringBuilder sb2 = new StringBuilder(String.valueOf(message2).length() + 39);
                                            sb2.append("Failed to enumerate thread/threadgroup ");
                                            sb2.append(message2);
                                            Log.w("DynamiteLoaderV2CL", sb2.toString());
                                        }
                                    } catch (SecurityException e4) {
                                        e = e4;
                                    }
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        } catch (SecurityException e5) {
                            e = e5;
                            thread = null;
                        }
                    }
                    thread2 = thread;
                }
                f5976b = thread2;
                if (thread2 != null) {
                    synchronized (thread2) {
                        contextClassLoader = f5976b.getContextClassLoader();
                    }
                }
                f5975a = contextClassLoader;
            }
        }
        return f5975a;
    }

    /* JADX INFO: renamed from: N */
    public static String m4199N(Object obj) {
        if (obj == null) {
            return "null";
        }
        try {
            return obj.toString();
        } catch (Exception e) {
            String strM1375n = ba0.m1375n(obj.getClass().getName(), "@", Integer.toHexString(System.identityHashCode(obj)));
            Logger.getLogger("com.google.common.base.Strings").logp(Level.WARNING, "com.google.common.base.Strings", "lenientToString", "Exception during lenientFormat for ".concat(strM1375n), (Throwable) e);
            return vc4.m10664q("<", strM1375n, " threw ", e.getClass().getName(), ">");
        }
    }

    /* JADX INFO: renamed from: O */
    public static String m4200O(String str, Object... objArr) {
        int iIndexOf;
        StringBuilder sb = new StringBuilder((objArr.length * 16) + str.length());
        int i = 0;
        int i2 = 0;
        while (i < objArr.length && (iIndexOf = str.indexOf("%s", i2)) != -1) {
            sb.append((CharSequence) str, i2, iIndexOf);
            sb.append(m4199N(objArr[i]));
            i2 = iIndexOf + 2;
            i++;
        }
        sb.append((CharSequence) str, i2, str.length());
        if (i < objArr.length) {
            String str2 = " [";
            while (i < objArr.length) {
                sb.append(str2);
                sb.append(m4199N(objArr[i]));
                i++;
                str2 = ", ";
            }
            sb.append(']');
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: P */
    public static String m4201P(byte[] bArr, int i, int i2) throws th5 {
        if (i2 == 0) {
            return "";
        }
        if ((i | i2 | ((bArr.length - i) - i2)) < 0) {
            a34.m139l("buffer length=%d, index=%d, size=%d", new Object[]{Integer.valueOf(bArr.length), Integer.valueOf(i), Integer.valueOf(i2)});
            return null;
        }
        int i3 = i + i2;
        char[] cArr = new char[i2];
        int i4 = 0;
        while (i < i3) {
            byte b = bArr[i];
            if (b < 0) {
                break;
            }
            i++;
            cArr[i4] = (char) b;
            i4++;
        }
        while (i < i3) {
            int i5 = i + 1;
            byte b2 = bArr[i];
            if (b2 >= 0) {
                int i6 = i4 + 1;
                cArr[i4] = (char) b2;
                while (i5 < i3) {
                    byte b3 = bArr[i5];
                    if (b3 < 0) {
                        break;
                    }
                    i5++;
                    cArr[i6] = (char) b3;
                    i6++;
                }
                i4 = i6;
                i = i5;
            } else if (b2 < -32) {
                if (i5 >= i3) {
                    throw th5.m10042c();
                }
                i += 2;
                byte b4 = bArr[i5];
                int i7 = i4 + 1;
                if (b2 < -62 || w95.m10913H(b4)) {
                    throw th5.m10042c();
                }
                cArr[i4] = (char) ((b4 & 63) | ((b2 & 31) << 6));
                i4 = i7;
            } else {
                if (b2 >= -16) {
                    if (i5 >= i3 - 2) {
                        throw th5.m10042c();
                    }
                    byte b5 = bArr[i5];
                    int i8 = i + 3;
                    byte b6 = bArr[i + 2];
                    i += 4;
                    byte b7 = bArr[i8];
                    int i9 = i4 + 1;
                    if (!w95.m10913H(b5)) {
                        if ((((b5 + 112) + (b2 << 28)) >> 30) == 0 && !w95.m10913H(b6) && !w95.m10913H(b7)) {
                            int i10 = ((b5 & 63) << 12) | ((b2 & 7) << 18) | ((b6 & 63) << 6) | (b7 & 63);
                            cArr[i4] = (char) ((i10 >>> 10) + 55232);
                            cArr[i9] = (char) ((i10 & AnalyticsListener.EVENT_DRM_KEYS_LOADED) + 56320);
                            i4 += 2;
                        }
                    }
                    throw th5.m10042c();
                }
                if (i5 >= i3 - 1) {
                    throw th5.m10042c();
                }
                int i11 = i + 2;
                byte b8 = bArr[i5];
                i += 3;
                byte b9 = bArr[i11];
                int i12 = i4 + 1;
                if (w95.m10913H(b8) || ((b2 == -32 && b8 < -96) || ((b2 == -19 && b8 >= -96) || w95.m10913H(b9)))) {
                    throw th5.m10042c();
                }
                cArr[i4] = (char) (((b8 & 63) << 6) | ((b2 & 15) << 12) | (b9 & 63));
                i4 = i12;
            }
        }
        return new String(cArr, 0, i4);
    }

    /* JADX INFO: renamed from: Q */
    public static Provider m4202Q() {
        for (int i = 0; i < 3; i++) {
            Provider provider = Security.getProvider(f5982h[i]);
            if (provider != null) {
                return provider;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: R */
    public static boolean m4203R(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    /* JADX INFO: renamed from: S */
    public static boolean m4204S(byte[] bArr, int i, int i2) {
        while (i < i2 && bArr[i] >= 0) {
            i++;
        }
        if (i >= i2) {
            return true;
        }
        while (i < i2) {
            int i3 = i + 1;
            byte b = bArr[i];
            if (b < 0) {
                if (b < -32) {
                    if (i3 < i2 && b >= -62) {
                        i += 2;
                        if (bArr[i3] > -65) {
                        }
                    }
                    return false;
                }
                if (b < -16) {
                    if (i3 >= i2 - 1) {
                        return false;
                    }
                    int i4 = i + 2;
                    byte b2 = bArr[i3];
                    if (b2 <= -65 && ((b != -32 || b2 >= -96) && (b != -19 || b2 < -96))) {
                        i += 3;
                        if (bArr[i4] > -65) {
                        }
                    }
                    return false;
                }
                if (i3 >= i2 - 2) {
                    return false;
                }
                int i5 = i + 2;
                byte b3 = bArr[i3];
                if (b3 <= -65) {
                    if ((((b3 + 112) + (b << 28)) >> 30) == 0) {
                        int i6 = i + 3;
                        if (bArr[i5] <= -65) {
                            i += 4;
                            if (bArr[i6] > -65) {
                            }
                        }
                    }
                }
                return false;
            }
            i = i3;
        }
        return true;
    }

    /* JADX INFO: renamed from: a */
    public static C2488lv m4205a(nk0 nk0Var) {
        C2387jv c2387jv = new C2387jv();
        c2387jv.f8739c = new uo3();
        C2488lv c2488lv = new C2488lv(c2387jv);
        c2387jv.f8738b = c2488lv;
        c2387jv.f8737a = ba0.class;
        try {
            nk0Var.invokeOnCompletion(new ca0(c2387jv, nk0Var));
            c2387jv.f8737a = "Deferred.asListenableFuture";
            return c2488lv;
        } catch (Exception e) {
            c2488lv.f10199b.mo4407k(e);
            return c2488lv;
        }
    }

    /* JADX INFO: renamed from: d */
    public static final void m4206d(int i, int i2) {
        String strM10662o;
        if (i <= 0 || i2 <= 0) {
            if (i != i2) {
                strM10662o = "Both size " + i + " and step " + i2 + " must be greater than zero.";
            } else {
                strM10662o = vc4.m10662o(i, "size ", " must be greater than zero.");
            }
            C0522cg.m1951k(strM10662o);
        }
    }

    /* JADX INFO: renamed from: e */
    public static float[] m4207e(float[] fArr, int i) {
        if (i < 0) {
            a73.m203n();
            return null;
        }
        int length = fArr.length;
        if (length < 0) {
            throw new ArrayIndexOutOfBoundsException();
        }
        int iMin = Math.min(i, length);
        float[] fArr2 = new float[i];
        System.arraycopy(fArr, 0, fArr2, 0, iMin);
        return fArr2;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x002c  */
    /* JADX WARN: Code duplicated, block: B:17:0x0042  */
    /* JADX WARN: Code duplicated, block: B:41:0x0091  */
    /* JADX WARN: Code duplicated, block: B:46:0x009c A[Catch: NumberFormatException -> 0x00aa, TryCatch #0 {NumberFormatException -> 0x00aa, blocks: (B:22:0x0054, B:25:0x0068, B:27:0x006e, B:31:0x007a, B:44:0x0096, B:46:0x009c, B:52:0x00b1, B:53:0x00b4), top: B:68:0x0054 }] */
    /* JADX WARN: Code duplicated, block: B:50:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:52:0x00b1 A[Catch: NumberFormatException -> 0x00aa, TryCatch #0 {NumberFormatException -> 0x00aa, blocks: (B:22:0x0054, B:25:0x0068, B:27:0x006e, B:31:0x007a, B:44:0x0096, B:46:0x009c, B:52:0x00b1, B:53:0x00b4), top: B:68:0x0054 }] */
    /* JADX WARN: Code duplicated, block: B:57:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:72:0x00d6 A[SYNTHETIC] */
    /* JADX INFO: renamed from: f */
    public static ea3[] m4208f(String str) {
        int i;
        String strTrim;
        float[] fArrM4207e;
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        int i3 = 0;
        int i4 = 1;
        while (i4 < str.length()) {
            while (i4 < str.length()) {
                char cCharAt = str.charAt(i4);
                if ((cCharAt - 'Z') * (cCharAt - 'A') > 0) {
                    if ((cCharAt - 'z') * (cCharAt - 'a') > 0) {
                        continue;
                    } else if (cCharAt != 'e' && cCharAt != 'E') {
                        strTrim = str.substring(i3, i4).trim();
                        if (strTrim.isEmpty()) {
                            if (strTrim.charAt(i2) != 'z' || strTrim.charAt(i2) == 'Z') {
                                fArrM4207e = new float[i2];
                            } else {
                                try {
                                    float[] fArr = new float[strTrim.length()];
                                    int length = strTrim.length();
                                    int i5 = i2;
                                    int i6 = 1;
                                    while (i6 < length) {
                                        int i7 = i2;
                                        int i8 = i7;
                                        int i9 = i8;
                                        int i10 = i9;
                                        for (int i11 = i6; i11 < strTrim.length(); i11++) {
                                            char cCharAt2 = strTrim.charAt(i11);
                                            if (cCharAt2 == ' ') {
                                                i7 = 0;
                                                i9 = 1;
                                            } else if (cCharAt2 != 'E' && cCharAt2 != 'e') {
                                                switch (cCharAt2) {
                                                    case DescriptorProtos.FileOptions.PHP_METADATA_NAMESPACE_FIELD_NUMBER /* 44 */:
                                                        i7 = 0;
                                                        i9 = 1;
                                                        break;
                                                    case '-':
                                                        if (i11 == i6 || i7 != 0) {
                                                            i7 = 0;
                                                        } else {
                                                            i7 = 0;
                                                            i9 = 1;
                                                            i10 = 1;
                                                        }
                                                        break;
                                                    case '.':
                                                        if (i8 == 0) {
                                                            i7 = 0;
                                                            i8 = 1;
                                                        } else {
                                                            i7 = 0;
                                                            i9 = 1;
                                                            i10 = 1;
                                                        }
                                                        break;
                                                    default:
                                                        i7 = 0;
                                                        break;
                                                }
                                            } else {
                                                i7 = 1;
                                            }
                                            if (i9 != 0) {
                                                if (i6 < i11) {
                                                    fArr[i5] = Float.parseFloat(strTrim.substring(i6, i11));
                                                    i5++;
                                                }
                                                if (i10 != 0) {
                                                    i6 = i11;
                                                } else {
                                                    i6 = i11 + 1;
                                                }
                                                i2 = 0;
                                            }
                                        }
                                        if (i6 < i11) {
                                            fArr[i5] = Float.parseFloat(strTrim.substring(i6, i11));
                                            i5++;
                                        }
                                        if (i10 != 0) {
                                            i6 = i11;
                                        } else {
                                            i6 = i11 + 1;
                                        }
                                        i2 = 0;
                                    }
                                    fArrM4207e = m4207e(fArr, i5);
                                    i2 = 0;
                                } catch (NumberFormatException e) {
                                    xh2.m11308n(n32.m7633i("error in parsing \"", strTrim, "\""), e);
                                    return null;
                                }
                            }
                            arrayList.add(new ea3(strTrim.charAt(i2), fArrM4207e));
                        }
                        i3 = i4;
                        i4++;
                        i2 = 0;
                    }
                } else if (cCharAt != 'e') {
                    continue;
                }
                i4++;
            }
            strTrim = str.substring(i3, i4).trim();
            if (strTrim.isEmpty()) {
                if (strTrim.charAt(i2) != 'z') {
                    fArrM4207e = new float[i2];
                } else {
                    fArrM4207e = new float[i2];
                }
                arrayList.add(new ea3(strTrim.charAt(i2), fArrM4207e));
            }
            i3 = i4;
            i4++;
            i2 = 0;
        }
        if (i4 - i3 != 1 || i3 >= str.length()) {
            i = 0;
        } else {
            i = 0;
            arrayList.add(new ea3(str.charAt(i3), new float[0]));
        }
        return (ea3[]) arrayList.toArray(new ea3[i]);
    }

    /* JADX INFO: renamed from: g */
    public static final dt3 m4209g(vq2 vq2Var) {
        LinkedHashMap linkedHashMap = vq2Var.f14082a;
        pt3 pt3Var = (pt3) linkedHashMap.get(f5978d);
        Bundle bundle = null;
        if (pt3Var == null) {
            C0522cg.m1952l("CreationExtras must have a value by `SAVED_STATE_REGISTRY_OWNER_KEY`");
            return null;
        }
        ts4 ts4Var = (ts4) linkedHashMap.get(f5979e);
        if (ts4Var == null) {
            C0522cg.m1952l("CreationExtras must have a value by `VIEW_MODEL_STORE_OWNER_KEY`");
            return null;
        }
        Bundle bundle2 = (Bundle) linkedHashMap.get(f5980f);
        String str = (String) linkedHashMap.get(rs4.f14992a);
        if (str == null) {
            C0522cg.m1952l("CreationExtras must have a value by `VIEW_MODEL_KEY`");
            return null;
        }
        jt3 jt3VarM6922b = pt3Var.getSavedStateRegistry().m6922b();
        gt3 gt3Var = jt3VarM6922b instanceof gt3 ? (gt3) jt3VarM6922b : null;
        if (gt3Var == null) {
            C0522cg.m1953m("enableSavedStateHandles() wasn't called prior to createSavedStateHandle() call");
            return null;
        }
        LinkedHashMap linkedHashMap2 = m4215p(ts4Var).f6786b;
        dt3 dt3Var = (dt3) linkedHashMap2.get(str);
        if (dt3Var != null) {
            return dt3Var;
        }
        ct3 ct3Var = dt3.Companion;
        gt3Var.m4308a();
        Bundle bundle3 = gt3Var.f6129c;
        if (bundle3 != null && bundle3.containsKey(str)) {
            Bundle bundle4 = bundle3.getBundle(str);
            if (bundle4 == null) {
                bundle4 = i15.m4774e((c93[]) Arrays.copyOf(new c93[0], 0));
            }
            bundle3.remove(str);
            if (bundle3.isEmpty()) {
                gt3Var.f6129c = null;
            }
            bundle = bundle4;
        }
        ct3Var.getClass();
        dt3 dt3VarM2789a = ct3.m2789a(bundle, bundle2);
        linkedHashMap2.put(str, dt3VarM2789a);
        return dt3VarM2789a;
    }

    /* JADX INFO: renamed from: i */
    public static final void m4210i(pt3 pt3Var) {
        v62 v62Var = ((i72) pt3Var.getLifecycle()).f7024d;
        if (v62Var != v62.f17490b && v62Var != v62.f17491c) {
            C0522cg.m1952l("Failed requirement.");
        } else if (pt3Var.getSavedStateRegistry().m6922b() == null) {
            gt3 gt3Var = new gt3(pt3Var.getSavedStateRegistry(), (ts4) pt3Var);
            pt3Var.getSavedStateRegistry().m6923c("androidx.lifecycle.internal.SavedStateHandlesProvider", gt3Var);
            pt3Var.getLifecycle().mo4828a(new o61(gt3Var, 3));
        }
    }

    /* JADX INFO: renamed from: j */
    public static final void m4211j(JSONObject jSONObject, String str, n91 n91Var) throws JSONException {
        jSONObject.getClass();
        if (jSONObject.has(str)) {
            JSONObject jSONObject2 = jSONObject.getJSONObject(str);
            jSONObject2.getClass();
            n91Var.invoke(jSONObject2);
        }
    }

    /* JADX INFO: renamed from: l */
    public static float m4212l(EdgeEffect edgeEffect) {
        if (Build.VERSION.SDK_INT >= 31) {
            return wp0.m11052b(edgeEffect);
        }
        return 0.0f;
    }

    /* JADX INFO: renamed from: n */
    public static final C2891uv m4213n(Continuation continuation) {
        C2891uv c2891uv;
        C2891uv c2891uv2;
        if (!(continuation instanceof an0)) {
            return new C2891uv(1, continuation);
        }
        an0 an0Var = (an0) continuation;
        po5 po5Var = oq4.f12852b;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = an0.f437w;
        loop0: while (true) {
            Object obj = atomicReferenceFieldUpdater.get(an0Var);
            c2891uv = null;
            if (obj == null) {
                atomicReferenceFieldUpdater.set(an0Var, po5Var);
                c2891uv2 = null;
                break;
            }
            if (obj instanceof C2891uv) {
                do {
                    if (atomicReferenceFieldUpdater.compareAndSet(an0Var, obj, po5Var)) {
                        c2891uv2 = (C2891uv) obj;
                        break loop0;
                    }
                } while (atomicReferenceFieldUpdater.get(an0Var) == obj);
            } else if (obj != po5Var && !(obj instanceof Throwable)) {
                ff0.m3611f(obj, "Inconsistent state ");
                return null;
            }
        }
        if (c2891uv2 != null) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = C2891uv.f17262v;
            Object obj2 = atomicReferenceFieldUpdater2.get(c2891uv2);
            if (!(obj2 instanceof g40) || ((g40) obj2).f5603d == null) {
                C2891uv.f17261f.set(c2891uv2, 536870911);
                atomicReferenceFieldUpdater2.set(c2891uv2, C2903v5.f17469a);
                c2891uv = c2891uv2;
            } else {
                c2891uv2.m10475n();
            }
            if (c2891uv != null) {
                return c2891uv;
            }
        }
        return new C2891uv(2, continuation);
    }

    /* JADX INFO: renamed from: o */
    public static xl3 m4214o(Context context, AttributeSet attributeSet, int i, int i2) {
        xl3 xl3Var = new xl3();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, ek3.f4453a, i, i2);
        xl3Var.f19051a = typedArrayObtainStyledAttributes.getInt(0, 1);
        xl3Var.f19052b = typedArrayObtainStyledAttributes.getInt(10, 1);
        xl3Var.f19053c = typedArrayObtainStyledAttributes.getBoolean(9, false);
        xl3Var.f19054d = typedArrayObtainStyledAttributes.getBoolean(11, false);
        typedArrayObtainStyledAttributes.recycle();
        return xl3Var;
    }

    /* JADX INFO: renamed from: p */
    public static final ht3 m4215p(ts4 ts4Var) {
        ms4 ms4Var = rs4.Companion;
        ft3 ft3Var = new ft3();
        qd0 defaultViewModelCreationExtras = ts4Var instanceof xf1 ? ((xf1) ts4Var).getDefaultViewModelCreationExtras() : pd0.f13341b;
        ms4Var.getClass();
        defaultViewModelCreationExtras.getClass();
        ss4 viewModelStore = ts4Var.getViewModelStore();
        viewModelStore.getClass();
        return (ht3) new lb4(viewModelStore, ft3Var, defaultViewModelCreationExtras).m7123h(fm3.m3701a(ht3.class), "androidx.lifecycle.internal.SavedStateHandlesVM");
    }

    /* JADX INFO: renamed from: s */
    public static void m4216s(String str, Exception exc) {
        if (exc instanceof InvocationTargetException) {
            Throwable cause = exc.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            qg1.m9205m(cause);
            return;
        }
        Log.v("Trace", "Unable to call " + str + " via reflection", exc);
    }

    /* JADX INFO: renamed from: t */
    public static boolean m4217t() {
        if (Build.VERSION.SDK_INT >= 29) {
            return tj4.m10061c();
        }
        try {
            if (f5984j == null) {
                f5983i = Trace.class.getField("TRACE_TAG_APP").getLong(null);
                f5984j = Trace.class.getMethod("isTagEnabled", Long.TYPE);
            }
            return ((Boolean) f5984j.invoke(null, Long.valueOf(f5983i))).booleanValue();
        } catch (Exception e) {
            m4216s("isTagEnabled", e);
            return false;
        }
    }

    /* JADX INFO: renamed from: u */
    public static float m4218u(EdgeEffect edgeEffect, float f, float f2) {
        if (Build.VERSION.SDK_INT >= 31) {
            return wp0.m11053c(edgeEffect, f, f2);
        }
        edgeEffect.onPull(f, f2);
        return f;
    }

    /* JADX INFO: renamed from: v */
    public static final void m4219v(JSONObject jSONObject, Map map) throws JSONException {
        jSONObject.getClass();
        map.getClass();
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            Object value = entry.getValue();
            if (value == null) {
                value = JSONObject.NULL;
            }
            jSONObject.put(str, value);
        }
    }

    /* JADX INFO: renamed from: x */
    public static Executor m4220x(Executor executor, v31 v31Var) {
        executor.getClass();
        return executor == vm0.f17763a ? executor : new wf2(executor, v31Var);
    }

    /* JADX INFO: renamed from: y */
    public static final Boolean m4221y(String str, JSONObject jSONObject) {
        jSONObject.getClass();
        if (jSONObject.has(str)) {
            return Boolean.valueOf(jSONObject.getBoolean(str));
        }
        return null;
    }

    /* JADX INFO: renamed from: z */
    public static final Double m4222z(String str, JSONObject jSONObject) {
        if (jSONObject.has(str)) {
            return Double.valueOf(jSONObject.getDouble(str));
        }
        return null;
    }

    /* JADX INFO: renamed from: I */
    public abstract void mo1844I(x60 x60Var, m92 m92Var);

    /* JADX INFO: renamed from: b */
    public od1 mo4223b(Context context, Looper looper, kz0 kz0Var, Object obj, ee1 ee1Var, fe1 fe1Var) {
        return mo4224c(context, looper, kz0Var, obj, ee1Var, fe1Var);
    }

    /* JADX INFO: renamed from: c */
    public od1 mo4224c(Context context, Looper looper, kz0 kz0Var, Object obj, ee1 ee1Var, fe1 fe1Var) {
        throw new UnsupportedOperationException("buildClient must be implemented");
    }

    /* JADX INFO: renamed from: h */
    public abstract rl5 mo1846h(j92 j92Var);

    /* JADX INFO: renamed from: k */
    public abstract AbstractC3062yw mo1847k();

    /* JADX INFO: renamed from: m */
    public List mo4225m() {
        return Collections.EMPTY_LIST;
    }

    /* JADX INFO: renamed from: q */
    public abstract ScheduledExecutorService mo1848q();

    /* JADX INFO: renamed from: r */
    public abstract dd0 mo1849r();

    /* JADX INFO: renamed from: w */
    public abstract void mo1850w();
}
