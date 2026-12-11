package p000;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.os.SystemClock;
import android.support.v4.media.session.MediaSessionCompat;
import android.util.Log;
import androidx.media3.exoplayer.rtsp.SessionDescription;
import androidx.media3.exoplayer.upstream.CmcdConfiguration;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.metadata.icy.IcyHeaders;
import androidx.media3.extractor.text.ttml.TtmlNode;
import androidx.versionedparcelable.ParcelImpl;
import com.pichillilorenzo.flutter_inappwebview_android.plugin_scripts_js.JavaScriptBridgeJS;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.InvocationTargetException;
import java.security.GeneralSecurityException;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.TreeMap;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class t93 {

    /* JADX INFO: renamed from: a */
    public static final Object[] f15959a = new Object[0];

    /* JADX INFO: renamed from: b */
    public static final po5 f15960b = new po5("NO_OWNER", 5);

    /* JADX INFO: renamed from: c */
    public static final byte[] f15961c = new byte[0];

    /* JADX INFO: renamed from: d */
    public static final k46 f15962d = new k46(lr5.class, new dp5(19));

    /* JADX INFO: renamed from: e */
    public static final g46 f15963e = new g46("type.googleapis.com/google.crypto.tink.XAesGcmKey", new bp5(19));

    /* JADX INFO: renamed from: f */
    public static final u26 f15964f = new u26(fr5.class, new fp5(19));

    /* JADX INFO: renamed from: g */
    public static final n26 f15965g = new n26("type.googleapis.com/google.crypto.tink.XAesGcmKey", new ep5(19));

    /* JADX INFO: renamed from: A */
    public static final Object[] m9957A(Collection collection) {
        collection.getClass();
        int size = collection.size();
        Object[] objArr = f15959a;
        if (size == 0) {
            return objArr;
        }
        Iterator it = collection.iterator();
        if (!it.hasNext()) {
            return objArr;
        }
        Object[] objArrCopyOf = new Object[size];
        int i = 0;
        while (true) {
            int i2 = i + 1;
            objArrCopyOf[i] = it.next();
            if (i2 >= objArrCopyOf.length) {
                if (!it.hasNext()) {
                    return objArrCopyOf;
                }
                int i3 = ((i2 * 3) + 1) >>> 1;
                if (i3 <= i2) {
                    i3 = 2147483645;
                    if (i2 >= 2147483645) {
                        throw new OutOfMemoryError();
                    }
                }
                objArrCopyOf = Arrays.copyOf(objArrCopyOf, i3);
            } else if (!it.hasNext()) {
                return Arrays.copyOf(objArrCopyOf, i2);
            }
            i = i2;
        }
    }

    /* JADX INFO: renamed from: B */
    public static final Object[] m9958B(Collection collection, Object[] objArr) {
        Object[] objArrCopyOf;
        collection.getClass();
        int size = collection.size();
        int i = 0;
        if (size != 0) {
            Iterator it = collection.iterator();
            if (it.hasNext()) {
                if (size <= objArr.length) {
                    objArrCopyOf = objArr;
                } else {
                    Object objNewInstance = Array.newInstance(objArr.getClass().getComponentType(), size);
                    objNewInstance.getClass();
                    objArrCopyOf = (Object[]) objNewInstance;
                }
                while (true) {
                    int i2 = i + 1;
                    objArrCopyOf[i] = it.next();
                    if (i2 >= objArrCopyOf.length) {
                        if (!it.hasNext()) {
                            return objArrCopyOf;
                        }
                        int i3 = ((i2 * 3) + 1) >>> 1;
                        if (i3 <= i2) {
                            i3 = 2147483645;
                            if (i2 >= 2147483645) {
                                throw new OutOfMemoryError();
                            }
                        }
                        objArrCopyOf = Arrays.copyOf(objArrCopyOf, i3);
                    } else if (!it.hasNext()) {
                        if (objArrCopyOf != objArr) {
                            return Arrays.copyOf(objArrCopyOf, i2);
                        }
                        objArr[i2] = null;
                        return objArr;
                    }
                    i = i2;
                }
            } else if (objArr.length > 0) {
                objArr[0] = null;
            }
        } else if (objArr.length > 0) {
            objArr[0] = null;
            return objArr;
        }
        return objArr;
    }

    /* JADX INFO: renamed from: C */
    public static final String m9959C(boolean z) {
        return z ? IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE : SessionDescription.SUPPORTED_SDP_VERSION;
    }

    /* JADX INFO: renamed from: D */
    public static final String m9960D(byte b) {
        if (b == 1) {
            return "quotation mark '\"'";
        }
        if (b == 2) {
            return "string escape sequence '\\'";
        }
        if (b == 4) {
            return "comma ','";
        }
        if (b == 5) {
            return "colon ':'";
        }
        if (b == 6) {
            return "start of the object '{'";
        }
        if (b == 7) {
            return "end of the object '}'";
        }
        if (b == 8) {
            return "start of the array '['";
        }
        if (b == 9) {
            return "end of the array ']'";
        }
        if (b == 10) {
            return "end of the input";
        }
        return b == 127 ? "invalid token" : "valid token";
    }

    /* JADX INFO: renamed from: E */
    public static int m9961E(int i, int i2) {
        int i3;
        if (i <= 57) {
            i3 = i - 48;
            if (i3 < 0) {
                return -1;
            }
        } else if (i <= 70) {
            if (65 > i) {
                return -1;
            }
            i3 = i - 55;
        } else {
            if (i > 102 || 97 > i) {
                return -1;
            }
            i3 = i - 87;
        }
        return i3 | (i2 << 4);
    }

    /* JADX INFO: renamed from: F */
    public static int m9962F(int i) {
        if (i == 0) {
            return 1;
        }
        if (i == 1) {
            return 2;
        }
        if (i == 2) {
            return 3;
        }
        if (i != 3) {
            return i != 4 ? 0 : 5;
        }
        return 4;
    }

    /* JADX INFO: renamed from: G */
    public static int m9963G(int i, int i2) {
        if (i2 < 0) {
            C0522cg.m1952l("cannot store more than Integer.MAX_VALUE elements");
            return 0;
        }
        if (i2 <= i) {
            return i;
        }
        int iHighestOneBit = i + (i >> 1) + 1;
        if (iHighestOneBit < i2) {
            iHighestOneBit = Integer.highestOneBit(i2 - 1) << 1;
        }
        if (iHighestOneBit < 0) {
            return Integer.MAX_VALUE;
        }
        return iHighestOneBit;
    }

    /* JADX INFO: renamed from: H */
    public static File m9964H(Context context) {
        File filesDir = context.getFilesDir();
        if (filesDir != null) {
            return filesDir;
        }
        SystemClock.sleep(100L);
        File filesDir2 = context.getFilesDir();
        if (filesDir2 != null) {
            return filesDir2;
        }
        C0522cg.m1953m("getFilesDir returned null twice.");
        return null;
    }

    /* JADX INFO: renamed from: I */
    public static xm5 m9965I(qo5 qo5Var) throws GeneralSecurityException {
        if (qo5Var.equals(qo5.f14298z)) {
            return xm5.f19065c;
        }
        if (qo5Var.equals(qo5.f14282A)) {
            return xm5.f19067e;
        }
        throw new GeneralSecurityException("Unable to serialize variant: ".concat(String.valueOf(qo5Var)));
    }

    /* JADX INFO: renamed from: a */
    public static final tf3 m9966a(String str) {
        sf3 sf3Var = sf3.f15420w;
        if (o74.m7986g1(str)) {
            C0522cg.m1952l("Blank serial names are prohibited");
            return null;
        }
        Object it = ((vg2) uf3.f16988a.values()).iterator();
        while (((sg2) it).hasNext()) {
            r42 r42Var = (r42) ((qg2) it).next();
            if (str.equals(r42Var.getDescriptor().mo356h())) {
                StringBuilder sbM7642r = n32.m7642r("\n                The name of serial descriptor should uniquely identify associated serializer.\n                For serial name ", str, " there already exists ");
                sbM7642r.append(fm3.m3701a(r42Var.getClass()).m3239f());
                sbM7642r.append(".\n                Please refer to SerialDescriptor documentation for additional information.\n            ");
                C0522cg.m1952l(p74.m8760D0(sbM7642r.toString()));
                return null;
            }
        }
        return new tf3(str, sf3Var);
    }

    /* JADX INFO: renamed from: b */
    public static void m9967b(String str, StringBuilder sb) {
        sb.append(JavaScriptBridgeJS.JAVASCRIPT_UTIL_VAR_NAME());
        sb.append(str);
    }

    /* JADX INFO: renamed from: c */
    public static final yw3 m9968c(String str, ww3[] ww3VarArr, n91 n91Var) {
        if (o74.m7986g1(str)) {
            C0522cg.m1952l("Blank serial names are prohibited");
            return null;
        }
        C1408ez c1408ez = new C1408ez(str);
        n91Var.invoke(c1408ez);
        return new yw3(str, d84.f3509o, c1408ez.f4683c.size(), AbstractC2606oe.m8077c0(ww3VarArr), c1408ez);
    }

    /* JADX INFO: renamed from: d */
    public static final yw3 m9969d(String str, yk3 yk3Var, ww3[] ww3VarArr, n91 n91Var) {
        if (o74.m7986g1(str)) {
            C0522cg.m1952l("Blank serial names are prohibited");
            return null;
        }
        if (yk3Var.equals(d84.f3509o)) {
            C0522cg.m1952l("For StructureKind.CLASS please use 'buildClassSerialDescriptor' instead");
            return null;
        }
        C1408ez c1408ez = new C1408ez(str);
        n91Var.invoke(c1408ez);
        return new yw3(str, yk3Var, c1408ez.f4683c.size(), AbstractC2606oe.m8077c0(ww3VarArr), c1408ez);
    }

    /* JADX INFO: renamed from: e */
    public static yw3 m9970e(String str, yk3 yk3Var, ww3[] ww3VarArr) {
        if (o74.m7986g1(str)) {
            C0522cg.m1952l("Blank serial names are prohibited");
            return null;
        }
        if (yk3Var.equals(d84.f3509o)) {
            C0522cg.m1952l("For StructureKind.CLASS please use 'buildClassSerialDescriptor' instead");
            return null;
        }
        C1408ez c1408ez = new C1408ez(str);
        Unit unit = Unit.INSTANCE;
        return new yw3(str, yk3Var, c1408ez.f4683c.size(), AbstractC2606oe.m8077c0(ww3VarArr), c1408ez);
    }

    /* JADX INFO: renamed from: f */
    public static final byte m9971f(char c) {
        if (c < '~') {
            return C2720qx.f14430b[c];
        }
        return (byte) 0;
    }

    /* JADX INFO: renamed from: g */
    public static void m9972g(Object obj, String str) {
        if (obj != null) {
            return;
        }
        C0522cg.m1954n(str);
    }

    /* JADX INFO: renamed from: h */
    public static Class m9973h(String str) {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException | IllegalArgumentException | LinkageError | SecurityException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: i */
    public static void m9974i() {
        IllegalStateException illegalStateException = new IllegalStateException("FAILED ASSERTION");
        illegalStateException.printStackTrace(System.err);
        throw illegalStateException;
    }

    /* JADX INFO: renamed from: j */
    public static Object m9975j(int i) {
        if (i < 2 || i > 1073741824 || Integer.highestOneBit(i) != i) {
            C0522cg.m1952l(n32.m7629e(i, "must be power of 2 between 2^1 and 2^30: "));
            return null;
        }
        if (i <= 256) {
            return new byte[i];
        }
        return i <= 65536 ? new short[i] : new int[i];
    }

    /* JADX INFO: renamed from: k */
    public static final Object m9976k(long j, Continuation continuation) {
        if (j <= 0) {
            return Unit.INSTANCE;
        }
        C2891uv c2891uv = new C2891uv(1, uz1.intercepted(continuation));
        c2891uv.m10478r();
        if (j < Long.MAX_VALUE) {
            m9979n(c2891uv.f17265e).mo2794b(j, c2891uv);
        }
        Object objM10477q = c2891uv.m10477q();
        if (objM10477q == vz1.getCOROUTINE_SUSPENDED()) {
            continuation.getClass();
        }
        return objM10477q == vz1.getCOROUTINE_SUSPENDED() ? objM10477q : Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: l */
    public static int m9977l(double d, long j) {
        if (Double.isNaN(d) || d < -9.223372036854776E18d) {
            return -1;
        }
        if (d >= 9.223372036854776E18d) {
            return 1;
        }
        int iCompare = Long.compare((long) d, j);
        return iCompare != 0 ? iCompare : m9978m(d, j);
    }

    /* JADX INFO: renamed from: m */
    public static int m9978m(double d, double d2) {
        if (d < d2) {
            return -1;
        }
        if (d > d2) {
            return 1;
        }
        if (d == d2) {
            return 0;
        }
        if (Double.isNaN(d2)) {
            return !Double.isNaN(d) ? 1 : 0;
        }
        return -1;
    }

    /* JADX INFO: renamed from: n */
    public static final rk0 m9979n(fa0 fa0Var) {
        da0 da0Var = fa0Var.get(jg1.f8423b);
        rk0 rk0Var = da0Var instanceof rk0 ? (rk0) da0Var : null;
        return rk0Var == null ? vi0.f17710a : rk0Var;
    }

    /* JADX INFO: renamed from: o */
    public static int m9980o(Object obj) {
        if (Build.VERSION.SDK_INT >= 28) {
            return p80.m8773i(obj);
        }
        try {
            return ((Integer) obj.getClass().getMethod("getResId", null).invoke(obj, null)).intValue();
        } catch (IllegalAccessException e) {
            Log.e("IconCompat", "Unable to get icon resource", e);
            return 0;
        } catch (NoSuchMethodException e2) {
            Log.e("IconCompat", "Unable to get icon resource", e2);
            return 0;
        } catch (InvocationTargetException e3) {
            Log.e("IconCompat", "Unable to get icon resource", e3);
            return 0;
        }
    }

    /* JADX INFO: renamed from: p */
    public static String m9981p(Object obj) {
        if (Build.VERSION.SDK_INT >= 28) {
            return p80.m8774j(obj);
        }
        try {
            return (String) obj.getClass().getMethod("getResPackage", null).invoke(obj, null);
        } catch (IllegalAccessException e) {
            Log.e("IconCompat", "Unable to get icon package", e);
            return null;
        } catch (NoSuchMethodException e2) {
            Log.e("IconCompat", "Unable to get icon package", e2);
            return null;
        } catch (InvocationTargetException e3) {
            Log.e("IconCompat", "Unable to get icon package", e3);
            return null;
        }
    }

    /* JADX INFO: renamed from: q */
    public static int m9982q(Object obj) {
        if (Build.VERSION.SDK_INT >= 28) {
            return p80.m8781q(obj);
        }
        try {
            return ((Integer) obj.getClass().getMethod("getType", null).invoke(obj, null)).intValue();
        } catch (IllegalAccessException e) {
            Log.e("IconCompat", "Unable to get icon type " + obj, e);
            return -1;
        } catch (NoSuchMethodException e2) {
            Log.e("IconCompat", "Unable to get icon type " + obj, e2);
            return -1;
        } catch (InvocationTargetException e3) {
            Log.e("IconCompat", "Unable to get icon type " + obj, e3);
            return -1;
        }
    }

    /* JADX INFO: renamed from: r */
    public static Uri m9983r(Object obj) {
        if (Build.VERSION.SDK_INT >= 28) {
            return p80.m8782r(obj);
        }
        try {
            return (Uri) obj.getClass().getMethod("getUri", null).invoke(obj, null);
        } catch (IllegalAccessException e) {
            Log.e("IconCompat", "Unable to get icon uri", e);
            return null;
        } catch (NoSuchMethodException e2) {
            Log.e("IconCompat", "Unable to get icon uri", e2);
            return null;
        } catch (InvocationTargetException e3) {
            Log.e("IconCompat", "Unable to get icon uri", e3);
            return null;
        }
    }

    /* JADX INFO: renamed from: s */
    public static jr4 m9984s(Bundle bundle) {
        try {
            Bundle bundle2 = (Bundle) bundle.getParcelable(MediaSessionCompat.KEY_SESSION2_TOKEN);
            if (bundle2 == null) {
                return null;
            }
            bundle2.setClassLoader(t93.class.getClassLoader());
            Parcelable parcelable = bundle2.getParcelable(CmcdData.OBJECT_TYPE_AUDIO_ONLY);
            if (parcelable instanceof ParcelImpl) {
                return ((ParcelImpl) parcelable).f979a;
            }
            throw new IllegalArgumentException("Invalid parcel");
        } catch (RuntimeException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: t */
    public static boolean m9985t(byte b) {
        return b > -65;
    }

    /* JADX INFO: renamed from: u */
    public static int m9986u(int i, int i2, int i3) {
        return (i & (~i3)) | (i2 & i3);
    }

    /* JADX INFO: renamed from: v */
    public static final List m9987v(Cursor cursor) {
        int columnIndex = cursor.getColumnIndex(TtmlNode.ATTR_ID);
        int columnIndex2 = cursor.getColumnIndex("seq");
        int columnIndex3 = cursor.getColumnIndex("from");
        int columnIndex4 = cursor.getColumnIndex("to");
        a82 a82VarM6405E = jd1.m6405E();
        while (cursor.moveToNext()) {
            int i = cursor.getInt(columnIndex);
            int i2 = cursor.getInt(columnIndex2);
            String string = cursor.getString(columnIndex3);
            string.getClass();
            String string2 = cursor.getString(columnIndex4);
            string2.getClass();
            a82VarM6405E.add(new wb4(i, i2, string, string2));
        }
        return h10.m4380V0(jd1.m6422c(a82VarM6405E));
    }

    /* JADX INFO: renamed from: w */
    public static final yb4 m9988w(a91 a91Var, String str, boolean z) throws IOException {
        Cursor cursorM228T = a91Var.m228T(new n34(n32.m7633i("PRAGMA index_xinfo(`", str, "`)")));
        try {
            int columnIndex = cursorM228T.getColumnIndex("seqno");
            int columnIndex2 = cursorM228T.getColumnIndex(CmcdConfiguration.KEY_CONTENT_ID);
            int columnIndex3 = cursorM228T.getColumnIndex("name");
            int columnIndex4 = cursorM228T.getColumnIndex("desc");
            if (columnIndex != -1 && columnIndex2 != -1 && columnIndex3 != -1 && columnIndex4 != -1) {
                TreeMap treeMap = new TreeMap();
                TreeMap treeMap2 = new TreeMap();
                while (cursorM228T.moveToNext()) {
                    if (cursorM228T.getInt(columnIndex2) >= 0) {
                        int i = cursorM228T.getInt(columnIndex);
                        String string = cursorM228T.getString(columnIndex3);
                        String str2 = cursorM228T.getInt(columnIndex4) > 0 ? "DESC" : "ASC";
                        Integer numValueOf = Integer.valueOf(i);
                        string.getClass();
                        treeMap.put(numValueOf, string);
                        treeMap2.put(Integer.valueOf(i), str2);
                    }
                }
                Collection collectionValues = treeMap.values();
                collectionValues.getClass();
                List listM4386b1 = h10.m4386b1(collectionValues);
                Collection collectionValues2 = treeMap2.values();
                collectionValues2.getClass();
                yb4 yb4Var = new yb4(str, z, listM4386b1, h10.m4386b1(collectionValues2));
                cursorM228T.close();
                return yb4Var;
            }
            cursorM228T.close();
            return null;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                AbstractC3062yw.m11776e(cursorM228T, th);
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: x */
    public static int m9989x(Object obj, Object obj2, int i, Object obj3, int[] iArr, Object[] objArr, Object[] objArr2) {
        int iM10776q = vx5.m10776q(obj);
        int i2 = iM10776q & i;
        int iM9990y = m9990y(i2, obj3);
        if (iM9990y != 0) {
            int i3 = ~i;
            int i4 = iM10776q & i3;
            int i5 = -1;
            while (true) {
                int i6 = iM9990y - 1;
                int i7 = iArr[i6];
                if ((i7 & i3) == i4 && tx3.m10184l(obj, objArr[i6]) && (objArr2 == null || tx3.m10184l(obj2, objArr2[i6]))) {
                    int i8 = i7 & i;
                    if (i5 == -1) {
                        m9991z(obj3, i2, i8);
                        return i6;
                    }
                    iArr[i5] = m9986u(iArr[i5], i8, i);
                    return i6;
                }
                int i9 = i7 & i;
                if (i9 == 0) {
                    break;
                }
                i5 = i6;
                iM9990y = i9;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: y */
    public static int m9990y(int i, Object obj) {
        if (obj instanceof byte[]) {
            return ((byte[]) obj)[i] & 255;
        }
        return obj instanceof short[] ? ((short[]) obj)[i] & 65535 : ((int[]) obj)[i];
    }

    /* JADX INFO: renamed from: z */
    public static void m9991z(Object obj, int i, int i2) {
        if (obj instanceof byte[]) {
            ((byte[]) obj)[i] = (byte) i2;
        } else if (obj instanceof short[]) {
            ((short[]) obj)[i] = (short) i2;
        } else {
            ((int[]) obj)[i] = i2;
        }
    }
}
