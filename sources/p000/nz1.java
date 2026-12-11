package p000;

import android.app.ActionBar;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.pm.ResolveInfo;
import android.content.pm.Signature;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.util.Log;
import android.util.SparseArray;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import androidx.media3.exoplayer.analytics.AnalyticsListener;
import com.zen.music.zenmusic.C1261R;
import io.ktor.http.ContentDisposition;
import io.ktor.util.date.GMTDateParser;
import java.io.File;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.WeakHashMap;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class nz1 {

    /* JADX INFO: renamed from: b */
    public static final lx4 f11479b;

    /* JADX INFO: renamed from: c */
    public static lx4 f11480c = null;

    /* JADX INFO: renamed from: e */
    public static final sw0 f11482e;

    /* JADX INFO: renamed from: f */
    public static final sw0[] f11483f;

    /* JADX INFO: renamed from: v */
    public static boolean f11484v = false;

    /* JADX INFO: renamed from: w */
    public static Method f11485w = null;

    /* JADX INFO: renamed from: x */
    public static boolean f11486x = false;

    /* JADX INFO: renamed from: y */
    public static Field f11487y;

    /* JADX INFO: renamed from: z */
    public static sl4 f11488z;

    /* JADX INFO: renamed from: a */
    public static final C3108zu f11478a = new C3108zu("io.grpc.ClientStreamTracer.NAME_RESOLUTION_DELAYED");

    /* JADX INFO: renamed from: d */
    public static final char[] f11481d = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', GMTDateParser.DAY_OF_MONTH, 'e', 'f'};

    static {
        Object obj = null;
        f11479b = new lx4(obj, obj, obj, 19);
        sw0 sw0Var = new sw0("register", -1, 1L, true);
        f11482e = sw0Var;
        f11483f = new sw0[]{sw0Var, new sw0("unregister", -1, 1L, true)};
    }

    /* JADX INFO: renamed from: F */
    public static void m7892F(RuntimeException runtimeException, String str) {
        StackTraceElement[] stackTrace = runtimeException.getStackTrace();
        int length = stackTrace.length;
        int i = -1;
        for (int i2 = 0; i2 < length; i2++) {
            if (str.equals(stackTrace[i2].getClassName())) {
                i = i2;
            }
        }
        runtimeException.setStackTrace((StackTraceElement[]) Arrays.copyOfRange(stackTrace, i + 1, length));
    }

    /* JADX INFO: renamed from: I */
    public static final long m7893I(long j, long j2, String str, long j3) {
        String property;
        int i = rb4.f14688a;
        try {
            property = System.getProperty(str);
        } catch (SecurityException unused) {
            property = null;
        }
        if (property == null) {
            return j;
        }
        Long lM10607U0 = v74.m10607U0(property);
        if (lM10607U0 == null) {
            throw new IllegalStateException(("System property '" + str + "' has unrecognized value '" + property + '\'').toString());
        }
        long jLongValue = lM10607U0.longValue();
        if (j2 <= jLongValue && jLongValue <= j3) {
            return jLongValue;
        }
        throw new IllegalStateException(("System property '" + str + "' should be in range " + j2 + ".." + j3 + ", but is '" + jLongValue + '\'').toString());
    }

    /* JADX INFO: renamed from: J */
    public static int m7894J(int i, int i2, String str) {
        return (int) m7893I(i, 1L, str, (i2 & 8) != 0 ? Integer.MAX_VALUE : 2097150);
    }

    /* JADX INFO: renamed from: K */
    public static void m7895K() {
        throw new UnsupportedOperationException("This function has a reified type parameter and thus can only be inlined at compilation time, not called directly.");
    }

    /* JADX INFO: renamed from: L */
    public static void m7896L(String str) {
        j40 j40Var = new j40(n32.m7633i("lateinit property ", str, " has not been initialized"), 9);
        m7892F(j40Var, nz1.class.getName());
        throw j40Var;
    }

    /* JADX INFO: renamed from: M */
    public static String m7897M(Map map) {
        int size = map.size();
        dc0.m2970K(size, ContentDisposition.Parameters.Size);
        StringBuilder sb = new StringBuilder((int) Math.min(((long) size) * 8, 1073741824L));
        sb.append('{');
        boolean z = true;
        for (Map.Entry entry : map.entrySet()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append(entry.getKey());
            sb.append('=');
            sb.append(entry.getValue());
            z = false;
        }
        sb.append('}');
        return sb.toString();
    }

    /* JADX INFO: renamed from: N */
    public static void m7898N(int i, Object[] objArr) {
        for (int i2 = 0; i2 < i; i2++) {
            if (objArr[i2] == null) {
                C0522cg.m1954n(vc4.m10663p(i2, "at index ", new StringBuilder(String.valueOf(i2).length() + 9)));
                return;
            }
        }
    }

    /* JADX INFO: renamed from: O */
    public static void m7899O(int i, int i2) {
        String strM10908C;
        if (i < 0 || i >= i2) {
            if (i < 0) {
                strM10908C = w95.m10908C("%s (%s) must not be negative", "index", Integer.valueOf(i));
            } else {
                if (i2 < 0) {
                    C0522cg.m1952l(vc4.m10663p(i2, "negative size: ", new StringBuilder(String.valueOf(i2).length() + 15)));
                    return;
                }
                strM10908C = w95.m10908C("%s (%s) must be less than size (%s)", "index", Integer.valueOf(i), Integer.valueOf(i2));
            }
            throw new IndexOutOfBoundsException(strM10908C);
        }
    }

    /* JADX INFO: renamed from: P */
    public static void m7900P(int i, int i2, int i3) {
        String strM7901Q;
        if (i < 0 || i2 < i || i2 > i3) {
            if (i < 0 || i > i3) {
                strM7901Q = m7901Q(i, i3, "start index");
            } else {
                strM7901Q = (i2 < 0 || i2 > i3) ? m7901Q(i2, i3, "end index") : w95.m10908C("end index (%s) must not be less than start index (%s)", Integer.valueOf(i2), Integer.valueOf(i));
            }
            throw new IndexOutOfBoundsException(strM7901Q);
        }
    }

    /* JADX INFO: renamed from: Q */
    public static String m7901Q(int i, int i2, String str) {
        if (i < 0) {
            return w95.m10908C("%s (%s) must not be negative", str, Integer.valueOf(i));
        }
        if (i2 >= 0) {
            return w95.m10908C("%s (%s) must not be greater than size (%s)", str, Integer.valueOf(i), Integer.valueOf(i2));
        }
        C0522cg.m1952l(vc4.m10663p(i2, "negative size: ", new StringBuilder(String.valueOf(i2).length() + 15)));
        return null;
    }

    /* JADX INFO: renamed from: a */
    public static void m7902a(Parcel parcel, Bundle bundle) {
        if (bundle == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            bundle.writeToParcel(parcel, 1);
        }
    }

    /* JADX INFO: renamed from: b */
    public static boolean m7903b(Object obj, Object obj2) {
        if (obj == null) {
            return obj2 == null;
        }
        return obj.equals(obj2);
    }

    /* JADX INFO: renamed from: c */
    public static final String m7904c(String str) {
        str.getClass();
        StringBuilder sb = new StringBuilder(str.length());
        int length = str.length();
        for (int i = 0; i < length; i++) {
            sb.append(Character.toLowerCase(str.charAt(i)));
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: d */
    public static int m7905d(int i) {
        if (i < 3) {
            dc0.m2970K(i, "expectedSize");
            return i + 1;
        }
        if (i < 1073741824) {
            return (int) Math.ceil(((double) i) / 0.75d);
        }
        return Integer.MAX_VALUE;
    }

    /* JADX INFO: renamed from: e */
    public static final void m7906e(long j, long j2, long j3) {
        if (j2 < 0 || j3 > j) {
            StringBuilder sbM7640p = n32.m7640p(j2, "startIndex (", ") and endIndex (");
            sbM7640p.append(j3);
            sbM7640p.append(") are not within the range [0..size(");
            sbM7640p.append(j);
            sbM7640p.append("))");
            throw new IndexOutOfBoundsException(sbM7640p.toString());
        }
        if (j2 <= j3) {
            return;
        }
        StringBuilder sbM7640p2 = n32.m7640p(j2, "startIndex (", ") > endIndex (");
        sbM7640p2.append(j3);
        sbM7640p2.append(')');
        throw new IllegalArgumentException(sbM7640p2.toString());
    }

    /* JADX INFO: renamed from: f */
    public static void m7907f(Object obj, String str) {
        if (obj != null) {
            return;
        }
        C0522cg.m1954n(str);
    }

    /* JADX INFO: renamed from: g */
    public static final void m7908g(long j, long j2, long j3) {
        if (j2 < 0 || j2 > j || j - j2 < j3 || j3 < 0) {
            StringBuilder sbM7640p = n32.m7640p(j2, "offset (", ") and byteCount (");
            sbM7640p.append(j3);
            sbM7640p.append(") are not within the range [0..size(");
            sbM7640p.append(j);
            sbM7640p.append("))");
            throw new IllegalArgumentException(sbM7640p.toString());
        }
    }

    /* JADX INFO: renamed from: h */
    public static byte m7909h(long j) {
        jd1.m6435k(j, "out of range: %s", (j >> 8) == 0);
        return (byte) j;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0048 A[PHI: r6
  0x0048: PHI (r6v35 int) = (r6v4 int), (r6v20 int), (r6v20 int), (r6v22 int), (r6v31 int), (r6v31 int), (r6v42 int) binds: [B:94:0x016c, B:63:0x00e5, B:65:0x00eb, B:57:0x00cd, B:39:0x0087, B:41:0x008d, B:22:0x0046] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:30:0x0066 A[PHI: r6
  0x0066: PHI (r6v32 int) = (r6v5 int), (r6v20 int), (r6v20 int), (r6v23 int), (r6v31 int), (r6v40 int), (r6v41 int) binds: [B:93:0x0164, B:67:0x00ef, B:69:0x00f5, B:56:0x00c6, B:41:0x008d, B:29:0x005e, B:28:0x0057] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX INFO: renamed from: i */
    public static final String m7910i(byte[] bArr, int i, int i2) {
        int i3;
        int i4;
        int i5;
        int i6 = i;
        if (i6 < 0 || i2 > bArr.length || i6 > i2) {
            throw new IndexOutOfBoundsException("size=" + bArr.length + " beginIndex=" + i6 + " endIndex=" + i2);
        }
        char[] cArr = new char[i2 - i6];
        int i7 = 0;
        while (i6 < i2) {
            byte b = bArr[i6];
            if (b >= 0) {
                int i8 = i7 + 1;
                cArr[i7] = (char) b;
                i6++;
                while (i6 < i2) {
                    byte b2 = bArr[i6];
                    if (b2 < 0) {
                        break;
                    }
                    i6++;
                    cArr[i8] = (char) b2;
                    i8++;
                }
                Unit unit = Unit.INSTANCE;
                i7 = i8;
            } else {
                if ((b >> 5) == -2) {
                    int i9 = i6 + 1;
                    if (i2 <= i9) {
                        i3 = i7 + 1;
                        cArr[i7] = 65533;
                    } else {
                        byte b3 = bArr[i9];
                        if ((b3 & 192) == 128) {
                            int i10 = (b << 6) ^ (b3 ^ 3968);
                            if (i10 < 128) {
                                i3 = i7 + 1;
                                cArr[i7] = 65533;
                                Unit unit2 = Unit.INSTANCE;
                            } else {
                                int i11 = i7 + 1;
                                cArr[i7] = (char) i10;
                                Unit unit3 = Unit.INSTANCE;
                                i3 = i11;
                            }
                            i5 = 2;
                            i6 += i5;
                        } else {
                            i3 = i7 + 1;
                            cArr[i7] = 65533;
                        }
                    }
                    Unit unit4 = Unit.INSTANCE;
                    i5 = 1;
                    i6 += i5;
                } else if ((b >> 4) == -2) {
                    int i12 = i6 + 2;
                    if (i2 <= i12) {
                        i3 = i7 + 1;
                        cArr[i7] = 65533;
                        Unit unit5 = Unit.INSTANCE;
                        int i13 = i6 + 1;
                        if (i2 <= i13 || (bArr[i13] & 192) != 128) {
                            i5 = 1;
                        } else {
                            i5 = 2;
                        }
                    } else {
                        byte b4 = bArr[i6 + 1];
                        if ((b4 & 192) == 128) {
                            byte b5 = bArr[i12];
                            if ((b5 & 192) == 128) {
                                int i14 = (b << 12) ^ ((b5 ^ (-123008)) ^ (b4 << 6));
                                if (i14 < 2048) {
                                    i3 = i7 + 1;
                                    cArr[i7] = 65533;
                                } else {
                                    if (55296 > i14 || i14 >= 57344) {
                                        int i15 = i7 + 1;
                                        cArr[i7] = (char) i14;
                                        Unit unit6 = Unit.INSTANCE;
                                        i3 = i15;
                                    } else {
                                        i3 = i7 + 1;
                                        cArr[i7] = 65533;
                                    }
                                    i5 = 3;
                                }
                                Unit unit7 = Unit.INSTANCE;
                                i5 = 3;
                            } else {
                                i3 = i7 + 1;
                                cArr[i7] = 65533;
                                Unit unit8 = Unit.INSTANCE;
                                i5 = 2;
                            }
                        } else {
                            i3 = i7 + 1;
                            cArr[i7] = 65533;
                            Unit unit9 = Unit.INSTANCE;
                            i5 = 1;
                        }
                    }
                    i6 += i5;
                } else if ((b >> 3) == -2) {
                    int i16 = i6 + 3;
                    if (i2 <= i16) {
                        i3 = i7 + 1;
                        cArr[i7] = 65533;
                        Unit unit10 = Unit.INSTANCE;
                        int i17 = i6 + 1;
                        if (i2 <= i17 || (bArr[i17] & 192) != 128) {
                            i5 = 1;
                        } else {
                            int i18 = i6 + 2;
                            if (i2 <= i18 || (bArr[i18] & 192) != 128) {
                                i5 = 2;
                            } else {
                                i5 = 3;
                            }
                        }
                    } else {
                        byte b6 = bArr[i6 + 1];
                        if ((b6 & 192) == 128) {
                            byte b7 = bArr[i6 + 2];
                            if ((b7 & 192) == 128) {
                                byte b8 = bArr[i16];
                                if ((b8 & 192) == 128) {
                                    int i19 = (b << 18) ^ (((b8 ^ 3678080) ^ (b7 << 6)) ^ (b6 << 12));
                                    if (i19 > 1114111) {
                                        i3 = i7 + 1;
                                        cArr[i7] = 65533;
                                    } else {
                                        if ((55296 > i19 || i19 >= 57344) && i19 >= 65536) {
                                            if (i19 != 65533) {
                                                cArr[i7] = (char) ((i19 >>> 10) + 55232);
                                                i4 = i7 + 2;
                                                cArr[i7 + 1] = (char) ((i19 & AnalyticsListener.EVENT_DRM_KEYS_LOADED) + 56320);
                                            } else {
                                                cArr[i7] = 65533;
                                                i4 = i7 + 1;
                                            }
                                            Unit unit11 = Unit.INSTANCE;
                                            i3 = i4;
                                        } else {
                                            i3 = i7 + 1;
                                            cArr[i7] = 65533;
                                        }
                                        i5 = 4;
                                    }
                                    Unit unit12 = Unit.INSTANCE;
                                    i5 = 4;
                                } else {
                                    i3 = i7 + 1;
                                    cArr[i7] = 65533;
                                    Unit unit13 = Unit.INSTANCE;
                                    i5 = 3;
                                }
                            } else {
                                i3 = i7 + 1;
                                cArr[i7] = 65533;
                                Unit unit14 = Unit.INSTANCE;
                                i5 = 2;
                            }
                        } else {
                            i3 = i7 + 1;
                            cArr[i7] = 65533;
                            Unit unit15 = Unit.INSTANCE;
                            i5 = 1;
                        }
                    }
                    i6 += i5;
                } else {
                    i3 = i7 + 1;
                    cArr[i7] = 65533;
                    i6++;
                }
                i7 = i3;
            }
        }
        return v74.m10594H0(cArr, 0, i7);
    }

    /* JADX INFO: renamed from: j */
    public static int m7911j(int i, int i2) {
        if (i < i2) {
            return -1;
        }
        return i == i2 ? 0 : 1;
    }

    /* JADX INFO: renamed from: k */
    public static int m7912k(long j, long j2) {
        if (j < j2) {
            return -1;
        }
        return j == j2 ? 0 : 1;
    }

    /* JADX INFO: renamed from: l */
    public static h51 m7913l(Context context) {
        ProviderInfo providerInfo;
        f51 f51Var;
        ApplicationInfo applicationInfo;
        int i = 13;
        jc4 ti0Var = Build.VERSION.SDK_INT >= 28 ? new ti0(i) : new jc4(i);
        PackageManager packageManager = context.getPackageManager();
        t93.m9972g(packageManager, "Package manager required to locate emoji font provider");
        Iterator<ResolveInfo> it = packageManager.queryIntentContentProviders(new Intent("androidx.content.action.LOAD_EMOJI_FONT"), 0).iterator();
        while (true) {
            if (!it.hasNext()) {
                providerInfo = null;
                break;
            }
            providerInfo = it.next().providerInfo;
            if (providerInfo != null && (applicationInfo = providerInfo.applicationInfo) != null && (applicationInfo.flags & 1) == 1) {
                break;
            }
        }
        if (providerInfo == null) {
            f51Var = null;
        } else {
            try {
                String str = providerInfo.authority;
                String str2 = providerInfo.packageName;
                Signature[] signatureArrMo6399x = ti0Var.mo6399x(packageManager, str2);
                ArrayList arrayList = new ArrayList();
                for (Signature signature : signatureArrMo6399x) {
                    arrayList.add(signature.toByteArray());
                }
                f51Var = new f51(str, str2, "emojicompat-emoji-font", Collections.singletonList(arrayList), null, null);
            } catch (PackageManager.NameNotFoundException e) {
                Log.wtf("emoji2.text.DefaultEmojiConfig", e);
                f51Var = null;
            }
        }
        if (f51Var == null) {
            return null;
        }
        return new h51(new g51(context, f51Var));
    }

    /* JADX INFO: renamed from: n */
    public static boolean m7914n(File file) {
        if (!file.isDirectory()) {
            file.delete();
            return true;
        }
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null) {
            return false;
        }
        boolean z = true;
        for (File file2 : fileArrListFiles) {
            z = m7914n(file2) && z;
        }
        return z;
    }

    /* JADX INFO: renamed from: o */
    public static boolean m7915o(View view, KeyEvent keyEvent) {
        ArrayList arrayList;
        int size;
        int iIndexOfKey;
        WeakHashMap weakHashMap = cs4.f3237a;
        if (Build.VERSION.SDK_INT < 28) {
            ArrayList arrayList2 = bs4.f1720d;
            bs4 bs4Var = (bs4) view.getTag(C1261R.id.tag_unhandled_key_event_manager);
            WeakReference weakReference = null;
            if (bs4Var == null) {
                bs4Var = new bs4();
                bs4Var.f1721a = null;
                bs4Var.f1722b = null;
                bs4Var.f1723c = null;
                view.setTag(C1261R.id.tag_unhandled_key_event_manager, bs4Var);
            }
            WeakReference weakReference2 = bs4Var.f1723c;
            if (weakReference2 == null || weakReference2.get() != keyEvent) {
                bs4Var.f1723c = new WeakReference(keyEvent);
                if (bs4Var.f1722b == null) {
                    bs4Var.f1722b = new SparseArray();
                }
                SparseArray sparseArray = bs4Var.f1722b;
                if (keyEvent.getAction() == 1 && (iIndexOfKey = sparseArray.indexOfKey(keyEvent.getKeyCode())) >= 0) {
                    weakReference = (WeakReference) sparseArray.valueAt(iIndexOfKey);
                    sparseArray.removeAt(iIndexOfKey);
                }
                if (weakReference == null) {
                    weakReference = (WeakReference) sparseArray.get(keyEvent.getKeyCode());
                }
                if (weakReference != null) {
                    View view2 = (View) weakReference.get();
                    if (view2 == null || !view2.isAttachedToWindow() || (arrayList = (ArrayList) view2.getTag(C1261R.id.tag_unhandled_key_listeners)) == null || (size = arrayList.size() - 1) < 0) {
                        return true;
                    }
                    arrayList.get(size).getClass();
                    xh2.m11303i();
                    return false;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: p */
    public static boolean m7916p(e52 e52Var, View view, Window.Callback callback, KeyEvent keyEvent) {
        DialogInterface.OnKeyListener onKeyListener;
        boolean zBooleanValue = false;
        if (e52Var != null) {
            if (Build.VERSION.SDK_INT >= 28) {
                return e52Var.superDispatchKeyEvent(keyEvent);
            }
            if (callback instanceof Activity) {
                Activity activity = (Activity) callback;
                activity.onUserInteraction();
                Window window = activity.getWindow();
                if (window.hasFeature(8)) {
                    ActionBar actionBar = activity.getActionBar();
                    if (keyEvent.getKeyCode() == 82 && actionBar != null) {
                        if (!f11484v) {
                            try {
                                f11485w = actionBar.getClass().getMethod("onMenuKeyEvent", KeyEvent.class);
                            } catch (NoSuchMethodException unused) {
                            }
                            f11484v = true;
                        }
                        Method method = f11485w;
                        if (method != null) {
                            try {
                                Object objInvoke = method.invoke(actionBar, keyEvent);
                                if (objInvoke != null) {
                                    zBooleanValue = ((Boolean) objInvoke).booleanValue();
                                }
                            } catch (IllegalAccessException | InvocationTargetException unused2) {
                            }
                        }
                        if (zBooleanValue) {
                            return true;
                        }
                    }
                }
                if (window.superDispatchKeyEvent(keyEvent)) {
                    return true;
                }
                View decorView = window.getDecorView();
                if (cs4.m2770c(decorView, keyEvent)) {
                    return true;
                }
                return keyEvent.dispatch(activity, decorView != null ? decorView.getKeyDispatcherState() : null, activity);
            }
            if (callback instanceof Dialog) {
                Dialog dialog = (Dialog) callback;
                if (!f11486x) {
                    try {
                        Field declaredField = Dialog.class.getDeclaredField("mOnKeyListener");
                        f11487y = declaredField;
                        declaredField.setAccessible(true);
                    } catch (NoSuchFieldException unused3) {
                    }
                    f11486x = true;
                }
                Field field = f11487y;
                if (field != null) {
                    try {
                        onKeyListener = (DialogInterface.OnKeyListener) field.get(dialog);
                    } catch (IllegalAccessException unused4) {
                        onKeyListener = null;
                    }
                } else {
                    onKeyListener = null;
                }
                if (onKeyListener != null && onKeyListener.onKey(dialog, keyEvent.getKeyCode(), keyEvent)) {
                    return true;
                }
                Window window2 = dialog.getWindow();
                if (window2.superDispatchKeyEvent(keyEvent)) {
                    return true;
                }
                View decorView2 = window2.getDecorView();
                if (cs4.m2770c(decorView2, keyEvent)) {
                    return true;
                }
                return keyEvent.dispatch(dialog, decorView2 != null ? decorView2.getKeyDispatcherState() : null, dialog);
            }
            if ((view != null && cs4.m2770c(view, keyEvent)) || e52Var.superDispatchKeyEvent(keyEvent)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: q */
    public static boolean m7917q(Map map, Object obj) {
        if (map == obj) {
            return true;
        }
        if (obj instanceof Map) {
            return map.entrySet().equals(((Map) obj).entrySet());
        }
        return false;
    }

    /* JADX INFO: renamed from: r */
    public static String m7918r(int i) {
        switch (i) {
            case -1:
                return "SUCCESS_CACHE";
            case 0:
                return "SUCCESS";
            case 1:
            case 9:
            case 11:
            case 12:
            default:
                return vc4.m10663p(i, "unknown status code: ", new StringBuilder(String.valueOf(i).length() + 21));
            case 2:
                return "SERVICE_VERSION_UPDATE_REQUIRED";
            case 3:
                return "SERVICE_DISABLED";
            case 4:
                return "SIGN_IN_REQUIRED";
            case 5:
                return "INVALID_ACCOUNT";
            case 6:
                return "RESOLUTION_REQUIRED";
            case 7:
                return "NETWORK_ERROR";
            case 8:
                return "INTERNAL_ERROR";
            case 10:
                return "DEVELOPER_ERROR";
            case 13:
                return "ERROR";
            case 14:
                return "INTERRUPTED";
            case 15:
                return "TIMEOUT";
            case 16:
                return "CANCELED";
            case 17:
                return "API_NOT_CONNECTED";
            case 18:
                return "DEAD_CLIENT";
            case 19:
                return "REMOTE_EXCEPTION";
            case 20:
                return "CONNECTION_SUSPENDED_DURING_CALL";
            case 21:
                return "RECONNECTION_TIMED_OUT_DURING_UPDATE";
            case 22:
                return "RECONNECTION_TIMED_OUT";
        }
    }

    /* JADX INFO: renamed from: y */
    public static String m7919y(String str) {
        return str != null ? str.toLowerCase(Locale.ROOT) : "";
    }

    /* JADX INFO: renamed from: z */
    public static String m7920z(String str) {
        return m7919y(str).trim();
    }

    /* JADX INFO: renamed from: A */
    public void mo7415A() {
    }

    /* JADX INFO: renamed from: m */
    public void mo7421m() {
    }

    /* JADX INFO: renamed from: s */
    public void mo7422s() {
    }

    /* JADX INFO: renamed from: B */
    public void mo7416B(int i) {
    }

    /* JADX INFO: renamed from: D */
    public void mo7418D(long j) {
    }

    /* JADX INFO: renamed from: E */
    public void mo3154E(long j) {
    }

    /* JADX INFO: renamed from: G */
    public void mo7419G(j64 j64Var) {
    }

    /* JADX INFO: renamed from: t */
    public void mo7423t(int i) {
    }

    /* JADX INFO: renamed from: v */
    public void mo7425v(fl2 fl2Var) {
    }

    /* JADX INFO: renamed from: w */
    public void mo7426w(long j) {
    }

    /* JADX INFO: renamed from: x */
    public void mo7427x(long j) {
    }

    /* JADX INFO: renamed from: H */
    public void mo7420H(C3045yf c3045yf, fl2 fl2Var) {
    }

    /* JADX INFO: renamed from: u */
    public void mo7424u(int i, long j) {
    }

    /* JADX INFO: renamed from: C */
    public void mo7417C(int i, long j, long j2) {
    }
}
