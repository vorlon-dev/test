package io.flutter.plugins.firebase.crashlytics.generated;

import android.util.Log;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p000.i10;
import p000.jd1;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class GeneratedAndroidFirebaseCrashlyticsPigeonUtils {
    public static final GeneratedAndroidFirebaseCrashlyticsPigeonUtils INSTANCE = new GeneratedAndroidFirebaseCrashlyticsPigeonUtils();

    private GeneratedAndroidFirebaseCrashlyticsPigeonUtils() {
    }

    public final boolean deepEquals(Object obj, Object obj2) {
        if (obj == obj2) {
            return true;
        }
        if (obj == null || obj2 == null) {
            return false;
        }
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
            if (dArr.length != dArr2.length) {
                return false;
            }
            int length = dArr.length;
            for (int i = 0; i < length; i++) {
                if (!doubleEquals(dArr[i], dArr2[i])) {
                    return false;
                }
            }
            return true;
        }
        if ((obj instanceof float[]) && (obj2 instanceof float[])) {
            float[] fArr = (float[]) obj;
            float[] fArr2 = (float[]) obj2;
            if (fArr.length != fArr2.length) {
                return false;
            }
            int length2 = fArr.length;
            for (int i2 = 0; i2 < length2; i2++) {
                if (!floatEquals(fArr[i2], fArr2[i2])) {
                    return false;
                }
            }
            return true;
        }
        if ((obj instanceof Object[]) && (obj2 instanceof Object[])) {
            Object[] objArr = (Object[]) obj;
            Object[] objArr2 = (Object[]) obj2;
            if (objArr.length != objArr2.length) {
                return false;
            }
            int length3 = objArr.length;
            for (int i3 = 0; i3 < length3; i3++) {
                if (!deepEquals(objArr[i3], objArr2[i3])) {
                    return false;
                }
            }
            return true;
        }
        if ((obj instanceof List) && (obj2 instanceof List)) {
            List list = (List) obj;
            List list2 = (List) obj2;
            if (list.size() != list2.size()) {
                return false;
            }
            Iterator it = list.iterator();
            Iterator it2 = list2.iterator();
            while (it.hasNext() && it2.hasNext()) {
                if (!deepEquals(it.next(), it2.next())) {
                    return false;
                }
            }
            return true;
        }
        if (!(obj instanceof Map) || !(obj2 instanceof Map)) {
            if ((obj instanceof Double) && (obj2 instanceof Double)) {
                return doubleEquals(((Number) obj).doubleValue(), ((Number) obj2).doubleValue());
            }
            return ((obj instanceof Float) && (obj2 instanceof Float)) ? floatEquals(((Number) obj).floatValue(), ((Number) obj2).floatValue()) : obj.equals(obj2);
        }
        Map map = (Map) obj;
        Map map2 = (Map) obj2;
        if (map.size() != map2.size()) {
            return false;
        }
        loop4: for (Map.Entry entry : map.entrySet()) {
            Object key = entry.getKey();
            for (Map.Entry entry2 : map2.entrySet()) {
                if (deepEquals(key, entry2.getKey())) {
                    if (!deepEquals(entry.getValue(), entry2.getValue())) {
                        break loop4;
                    }
                }
            }
            return false;
        }
        return true;
    }

    public final int deepHash(Object obj) {
        int iDeepHash = 0;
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
        int iDeepHash2 = 1;
        if (obj instanceof double[]) {
            double[] dArr = (double[]) obj;
            int length = dArr.length;
            while (iDeepHash < length) {
                iDeepHash2 = (iDeepHash2 * 31) + doubleHash(dArr[iDeepHash]);
                iDeepHash++;
            }
            return iDeepHash2;
        }
        if (obj instanceof float[]) {
            float[] fArr = (float[]) obj;
            int length2 = fArr.length;
            while (iDeepHash < length2) {
                iDeepHash2 = (iDeepHash2 * 31) + floatHash(fArr[iDeepHash]);
                iDeepHash++;
            }
            return iDeepHash2;
        }
        if (obj instanceof Object[]) {
            Object[] objArr = (Object[]) obj;
            int length3 = objArr.length;
            while (iDeepHash < length3) {
                iDeepHash2 = (iDeepHash2 * 31) + deepHash(objArr[iDeepHash]);
                iDeepHash++;
            }
            return iDeepHash2;
        }
        if (obj instanceof List) {
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                iDeepHash2 = (iDeepHash2 * 31) + deepHash(it.next());
            }
            return iDeepHash2;
        }
        if (!(obj instanceof Map)) {
            if (obj instanceof Double) {
                return doubleHash(((Number) obj).doubleValue());
            }
            return obj instanceof Float ? floatHash(((Number) obj).floatValue()) : obj.hashCode();
        }
        for (Map.Entry entry : ((Map) obj).entrySet()) {
            iDeepHash += deepHash(entry.getValue()) ^ (deepHash(entry.getKey()) * 31);
        }
        return iDeepHash;
    }

    public final boolean doubleEquals(double d, double d2) {
        if ((d == 0.0d ? 0.0d : d) == (d2 != 0.0d ? d2 : 0.0d)) {
            return true;
        }
        return Double.isNaN(d) && Double.isNaN(d2);
    }

    public final int doubleHash(double d) {
        if (d == 0.0d) {
            d = 0.0d;
        }
        long jDoubleToLongBits = Double.doubleToLongBits(d);
        return (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
    }

    public final boolean floatEquals(float f, float f2) {
        if ((f == 0.0f ? 0.0f : f) == (f2 != 0.0f ? f2 : 0.0f)) {
            return true;
        }
        return Float.isNaN(f) && Float.isNaN(f2);
    }

    public final int floatHash(float f) {
        if (f == 0.0f) {
            f = 0.0f;
        }
        return Float.floatToIntBits(f);
    }

    public final List<Object> wrapError(Throwable th) {
        th.getClass();
        if (th instanceof FlutterError) {
            FlutterError flutterError = (FlutterError) th;
            return i10.m4763p0(flutterError.getCode(), flutterError.getMessage(), flutterError.getDetails());
        }
        return i10.m4763p0(th.getClass().getSimpleName(), th.toString(), "Cause: " + th.getCause() + ", Stacktrace: " + Log.getStackTraceString(th));
    }

    public final List<Object> wrapResult(Object obj) {
        return jd1.m6413S(obj);
    }
}
