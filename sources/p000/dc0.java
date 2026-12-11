package p000;

import android.app.AppOpsManager;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.TypedArray;
import android.media.MediaDrm;
import android.media.MediaMetadataRetriever;
import android.text.TextUtils;
import android.util.Log;
import android.util.Xml;
import androidx.media3.common.C0104C;
import androidx.media3.exoplayer.upstream.CmcdData;
import io.flutter.plugins.urllauncher.WebViewActivity;
import io.ktor.http.Parameters;
import io.ktor.http.QueryKt;
import io.ktor.http.URLBuilder;
import io.ktor.http.URLUtilsKt;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlSerializer;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class dc0 implements nh0, p50 {

    /* JADX INFO: renamed from: a */
    public static final Object f3575a = new Object();

    /* JADX INFO: renamed from: b */
    public static final xp0 f3576b = new xp0(14);

    /* JADX INFO: renamed from: c */
    public static final int[] f3577c = new int[0];

    /* JADX INFO: renamed from: d */
    public static final k46 f3578d = new k46(gp5.class, new dp5(16));

    /* JADX INFO: renamed from: e */
    public static final g46 f3579e = new g46("type.googleapis.com/google.crypto.tink.AesGcmKey", new bp5(16));

    /* JADX INFO: renamed from: f */
    public static final u26 f3580f = new u26(zo5.class, new fp5(16));

    /* JADX INFO: renamed from: g */
    public static final n26 f3581g = new n26("type.googleapis.com/google.crypto.tink.AesGcmKey", new ep5(16));

    /* JADX INFO: renamed from: h */
    public static jc4 f3582h;

    /* JADX INFO: renamed from: i */
    public static boolean f3583i;

    /* JADX INFO: renamed from: A0 */
    public static byte[] m2962A0(BigInteger bigInteger, int i) throws GeneralSecurityException {
        if (bigInteger.signum() == -1) {
            C0522cg.m1952l("integer must be nonnegative");
            return null;
        }
        byte[] byteArray = bigInteger.toByteArray();
        if (byteArray.length == i) {
            return byteArray;
        }
        int i2 = i + 1;
        if (byteArray.length > i2) {
            nl5.m7797e("integer too large");
            return null;
        }
        if (byteArray.length != i2) {
            byte[] bArr = new byte[i];
            System.arraycopy(byteArray, 0, bArr, i - byteArray.length, byteArray.length);
            return bArr;
        }
        if (byteArray[0] == 0) {
            return Arrays.copyOfRange(byteArray, 1, byteArray.length);
        }
        nl5.m7797e("integer too large");
        return null;
    }

    /* JADX INFO: renamed from: C0 */
    public static void m2963C0(gp5 gp5Var) throws GeneralSecurityException {
        int i = gp5Var.f6065c;
        int i2 = gp5Var.f6064b;
        if (i != 16) {
            throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d. Currently Tink only supports serialization of AES GCM keys with tag size equal to 16 bytes.", Integer.valueOf(gp5Var.f6065c)));
        }
        if (i2 != 12) {
            throw new GeneralSecurityException(String.format("Invalid IV size in bytes %d. Currently Tink only supports serialization of AES GCM keys with IV size equal to 12 bytes.", Integer.valueOf(i2)));
        }
    }

    /* JADX INFO: renamed from: F */
    public static void m2965F(y53 y53Var, v53 v53Var) {
        Object next;
        v53Var.getClass();
        synchronized (y53Var.f10082d) {
            try {
                Iterator it = y53Var.f10082d.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!nz1.m7903b(((fm2) next).getId(), v53Var.getId()));
                fm2 fm2Var = (fm2) next;
                if (fm2Var != null) {
                    y53Var.m7281m(fm2Var, "NORMAL");
                }
                y53Var.m7274b(v53Var, "NORMAL", 0);
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: G */
    public static void m2966G(Throwable th, Throwable th2) {
        th.getClass();
        th2.getClass();
        if (th != th2) {
            Integer num = t02.f15783a;
            if (num == null || num.intValue() >= 19) {
                th.addSuppressed(th2);
                return;
            }
            Method method = vb3.f17574a;
            if (method != null) {
                method.invoke(th, th2);
            }
        }
    }

    /* JADX INFO: renamed from: H */
    public static void m2967H(Appendable appendable, Object obj, n91 n91Var) {
        if (n91Var != null) {
            appendable.append((CharSequence) n91Var.invoke(obj));
            return;
        }
        if (obj == null ? true : obj instanceof CharSequence) {
            appendable.append((CharSequence) obj);
        } else if (obj instanceof Character) {
            appendable.append(((Character) obj).charValue());
        } else {
            appendable.append(obj.toString());
        }
    }

    /* JADX INFO: renamed from: I */
    public static final ww3 m2968I(ww3 ww3Var, kx3 kx3Var) {
        ww3Var.getClass();
        kx3Var.getClass();
        if (!nz1.m7903b(ww3Var.getKind(), ax3.f1185o)) {
            return ww3Var.isInline() ? m2968I(ww3Var.mo355g(0), kx3Var) : ww3Var;
        }
        d42 d42VarM8605o = oq4.m8605o(ww3Var);
        if (d42VarM8605o == null) {
            return ww3Var;
        }
        kx3.m6974b(kx3Var, d42VarM8605o);
        return ww3Var;
    }

    /* JADX INFO: renamed from: J */
    public static void m2969J(Object obj, Object obj2) {
        if (obj == null) {
            throw new NullPointerException("null key in entry: null=" + obj2);
        }
        if (obj2 != null) {
            return;
        }
        throw new NullPointerException("null value in entry: " + obj + "=null");
    }

    /* JADX INFO: renamed from: K */
    public static void m2970K(int i, String str) {
        if (i >= 0) {
            return;
        }
        throw new IllegalArgumentException(str + " cannot be negative but was: " + i);
    }

    /* JADX INFO: renamed from: L */
    public static void m2971L(List list) {
        for (int i = 0; i < list.size(); i++) {
            if (!(list.get(i) instanceof Map)) {
                throw new ClassCastException(String.format(Locale.US, "value %s for idx %d in %s is not object", list.get(i), Integer.valueOf(i), list));
            }
        }
    }

    /* JADX INFO: renamed from: M */
    public static final void m2972M(AutoCloseable autoCloseable, Throwable th) throws Exception {
        boolean zIsTerminated;
        if (autoCloseable != null) {
            if (th != null) {
                try {
                    vc4.m10668u(autoCloseable);
                    return;
                } catch (Throwable th2) {
                    m2966G(th, th2);
                    return;
                }
            }
            if (autoCloseable instanceof AutoCloseable) {
                autoCloseable.close();
                return;
            }
            if (!(autoCloseable instanceof ExecutorService)) {
                if (autoCloseable instanceof TypedArray) {
                    ((TypedArray) autoCloseable).recycle();
                    return;
                }
                if (autoCloseable instanceof MediaMetadataRetriever) {
                    ((MediaMetadataRetriever) autoCloseable).release();
                    return;
                } else if (autoCloseable instanceof MediaDrm) {
                    ((MediaDrm) autoCloseable).release();
                    return;
                } else {
                    a73.m203n();
                    return;
                }
            }
            ExecutorService executorService = (ExecutorService) autoCloseable;
            if (executorService == ForkJoinPool.commonPool() || (zIsTerminated = executorService.isTerminated())) {
                return;
            }
            executorService.shutdown();
            boolean z = false;
            while (!zIsTerminated) {
                try {
                    zIsTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
                } catch (InterruptedException unused) {
                    if (!z) {
                        executorService.shutdownNow();
                        z = true;
                    }
                }
            }
            if (z) {
                Thread.currentThread().interrupt();
            }
        }
    }

    /* JADX INFO: renamed from: N */
    public static me2 m2973N() {
        return hm3.f6708e == null ? new hm3() : new r55(6);
    }

    /* JADX INFO: renamed from: P */
    public static void m2974P(ArrayList arrayList) {
        HashMap map = new HashMap(arrayList.size());
        Iterator it = arrayList.iterator();
        while (true) {
            int i = 0;
            int i2 = 1;
            if (!it.hasNext()) {
                Iterator it2 = map.values().iterator();
                while (it2.hasNext()) {
                    for (ye0 ye0Var : (Set) it2.next()) {
                        for (xl0 xl0Var : ye0Var.f19628a.f13121c) {
                            if (xl0Var.f19048c == 0) {
                                Set<ye0> set = (Set) map.get(new ze0(xl0Var.f19046a, xl0Var.f19047b == 2));
                                if (set != null) {
                                    for (ye0 ye0Var2 : set) {
                                        ye0Var.f19629b.add(ye0Var2);
                                        ye0Var2.f19630c.add(ye0Var);
                                    }
                                }
                            }
                        }
                    }
                }
                HashSet<ye0> hashSet = new HashSet();
                Iterator it3 = map.values().iterator();
                while (it3.hasNext()) {
                    hashSet.addAll((Set) it3.next());
                }
                HashSet hashSet2 = new HashSet();
                for (ye0 ye0Var3 : hashSet) {
                    if (ye0Var3.f19630c.isEmpty()) {
                        hashSet2.add(ye0Var3);
                    }
                }
                while (!hashSet2.isEmpty()) {
                    ye0 ye0Var4 = (ye0) hashSet2.iterator().next();
                    hashSet2.remove(ye0Var4);
                    i++;
                    for (ye0 ye0Var5 : ye0Var4.f19629b) {
                        ye0Var5.f19630c.remove(ye0Var4);
                        if (ye0Var5.f19630c.isEmpty()) {
                            hashSet2.add(ye0Var5);
                        }
                    }
                }
                if (i == arrayList.size()) {
                    return;
                }
                ArrayList arrayList2 = new ArrayList();
                for (ye0 ye0Var6 : hashSet) {
                    if (!ye0Var6.f19630c.isEmpty() && !ye0Var6.f19629b.isEmpty()) {
                        arrayList2.add(ye0Var6.f19628a);
                    }
                }
                throw new zl0("Dependency cycle detected: " + Arrays.toString(arrayList2.toArray()), i2);
            }
            p40 p40Var = (p40) it.next();
            ye0 ye0Var7 = new ye0(p40Var);
            for (mj3 mj3Var : p40Var.f13120b) {
                boolean z = p40Var.f13123e == 0;
                ze0 ze0Var = new ze0(mj3Var, !z);
                if (!map.containsKey(ze0Var)) {
                    map.put(ze0Var, new HashSet());
                }
                Set set2 = (Set) map.get(ze0Var);
                if (!set2.isEmpty() && z) {
                    a34.m142o(mj3Var, ".", "Multiple components provide ");
                    return;
                }
                set2.add(ye0Var7);
            }
        }
    }

    /* JADX INFO: renamed from: Q */
    public static int m2975Q(int i, int i2) {
        int i3 = i < 0 ? 5 : 0;
        if (i == 10) {
            i3 |= 1;
        }
        if (i2 < 0) {
            i3 |= 10;
        }
        if (i2 == 10) {
            i3 |= 2;
        }
        return m2993i0(i) != m2993i0(i2) ? i3 | 16 : i3 | 32;
    }

    /* JADX INFO: renamed from: R */
    public static void m2976R(int i, StringBuilder sb) {
        if (i > 255 ? jd1.m6411Q(fo4.f5182I, i) || jd1.m6411Q(fo4.f5185J, i) || jd1.m6411Q(fo4.f5188K, i) || jd1.m6411Q(fo4.f5170E, i) || jd1.m6411Q(fo4.f5173F, i) : (i >= 32 && i < 127) || (i >= 161 && i != 173)) {
            if ("\\.+*?()|[]{}^$".indexOf((char) i) >= 0) {
                sb.append('\\');
            }
            sb.appendCodePoint(i);
            return;
        }
        if (i == 12) {
            sb.append("\\f");
            return;
        }
        if (i == 13) {
            sb.append("\\r");
            return;
        }
        if (i == 34) {
            sb.append("\\\"");
            return;
        }
        if (i == 92) {
            sb.append("\\\\");
            return;
        }
        switch (i) {
            case 8:
                sb.append("\\b");
                break;
            case 9:
                sb.append("\\t");
                break;
            case 10:
                sb.append("\\n");
                break;
            default:
                String hexString = Integer.toHexString(i);
                if (i >= 256) {
                    sb.append("\\x{");
                    sb.append(hexString);
                    sb.append('}');
                } else {
                    sb.append("\\x");
                    if (hexString.length() == 1) {
                        sb.append('0');
                    }
                    sb.append(hexString);
                }
                break;
        }
    }

    /* JADX INFO: renamed from: S */
    public static final r42 m2977S(AbstractC3070z1 abstractC3070z1, p50 p50Var, String str) {
        abstractC3070z1.getClass();
        r42 r42VarMo5751a = abstractC3070z1.mo5751a(p50Var, str);
        if (r42VarMo5751a != null) {
            return r42VarMo5751a;
        }
        yk3.m11653p(str, abstractC3070z1.mo1435c());
        throw null;
    }

    /* JADX INFO: renamed from: T */
    public static final r42 m2978T(AbstractC3070z1 abstractC3070z1, y64 y64Var, Object obj) {
        abstractC3070z1.getClass();
        obj.getClass();
        r42 r42VarMo5752b = abstractC3070z1.mo5752b(y64Var, obj);
        if (r42VarMo5752b != null) {
            return r42VarMo5752b;
        }
        C1337dz c1337dzM3701a = fm3.m3701a(obj.getClass());
        d42 d42VarMo1435c = abstractC3070z1.mo1435c();
        d42VarMo1435c.getClass();
        String strM3239f = c1337dzM3701a.m3239f();
        if (strM3239f == null) {
            strM3239f = String.valueOf(c1337dzM3701a);
        }
        yk3.m11653p(strM3239f, d42VarMo1435c);
        throw null;
    }

    /* JADX INFO: renamed from: U */
    public static Boolean m2979U(String str, Map map) {
        if (!map.containsKey(str)) {
            return null;
        }
        Object obj = map.get(str);
        if (obj instanceof Boolean) {
            return (Boolean) obj;
        }
        throw new ClassCastException(String.format("value '%s' for key '%s' in '%s' is not Boolean", obj, str, map));
    }

    /* JADX INFO: renamed from: V */
    public static final int m2980V(ww3 ww3Var, f22 f22Var, String str) {
        ww3Var.getClass();
        f22Var.getClass();
        str.getClass();
        m2995k0(f22Var, ww3Var);
        int iMo351c = ww3Var.mo351c(str);
        if (iMo351c != -3 || !f22Var.f4744a.f8871i) {
            return iMo351c;
        }
        kl5 kl5Var = f22Var.f4746c;
        is0 is0Var = new is0(4, ww3Var, f22Var);
        kl5Var.getClass();
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) kl5Var.f9339b;
        Map map = (Map) concurrentHashMap.get(ww3Var);
        xp0 xp0Var = f3576b;
        Object obj = map != null ? map.get(xp0Var) : null;
        Object objInvoke = obj != null ? obj : null;
        if (objInvoke == null) {
            objInvoke = is0Var.invoke();
            Object concurrentHashMap2 = concurrentHashMap.get(ww3Var);
            if (concurrentHashMap2 == null) {
                concurrentHashMap2 = new ConcurrentHashMap(2);
                concurrentHashMap.put(ww3Var, concurrentHashMap2);
            }
            ((Map) concurrentHashMap2).put(xp0Var, objInvoke);
        }
        Integer num = (Integer) ((Map) objInvoke).get(str);
        if (num != null) {
            return num.intValue();
        }
        return -3;
    }

    /* JADX INFO: renamed from: W */
    public static final int m2981W(ww3 ww3Var, f22 f22Var, String str, String str2) {
        ww3Var.getClass();
        f22Var.getClass();
        str.getClass();
        int iM2980V = m2980V(ww3Var, f22Var, str);
        if (iM2980V != -3) {
            return iM2980V;
        }
        throw new fx3(ww3Var.mo356h() + " does not contain element with name '" + str + '\'' + str2);
    }

    /* JADX INFO: renamed from: X */
    public static List m2982X(String str, Map map) {
        if (!map.containsKey(str)) {
            return null;
        }
        Object obj = map.get(str);
        if (obj instanceof List) {
            return (List) obj;
        }
        throw new ClassCastException(String.format("value '%s' for key '%s' in '%s' is not List", obj, str, map));
    }

    /* JADX INFO: renamed from: Y */
    public static List m2983Y(String str, Map map) {
        List listM2982X = m2982X(str, map);
        if (listM2982X == null) {
            return null;
        }
        for (int i = 0; i < listM2982X.size(); i++) {
            if (!(listM2982X.get(i) instanceof String)) {
                throw new ClassCastException(String.format(Locale.US, "value '%s' for idx %d in '%s' is not string", listM2982X.get(i), Integer.valueOf(i), listM2982X));
            }
        }
        return listM2982X;
    }

    /* JADX INFO: renamed from: Z */
    public static Double m2984Z(String str, Map map) {
        if (!map.containsKey(str)) {
            return null;
        }
        Object obj = map.get(str);
        if (obj instanceof Double) {
            return (Double) obj;
        }
        if (!(obj instanceof String)) {
            qg1.m9204l("value '%s' for key '%s' in '%s' is not a number", new Object[]{obj, str, map});
            return null;
        }
        try {
            return Double.valueOf(Double.parseDouble((String) obj));
        } catch (NumberFormatException unused) {
            qg1.m9204l("value '%s' for key '%s' is not a double", new Object[]{obj, str});
            return null;
        }
    }

    /* JADX INFO: renamed from: a0 */
    public static Integer m2985a0(String str, Map map) {
        if (!map.containsKey(str)) {
            return null;
        }
        Object obj = map.get(str);
        if (!(obj instanceof Double)) {
            if (!(obj instanceof String)) {
                qg1.m9204l("value '%s' for key '%s' is not an integer", new Object[]{obj, str});
                return null;
            }
            try {
                return Integer.valueOf(Integer.parseInt((String) obj));
            } catch (NumberFormatException unused) {
                qg1.m9204l("value '%s' for key '%s' is not an integer", new Object[]{obj, str});
                return null;
            }
        }
        Double d = (Double) obj;
        int iIntValue = d.intValue();
        if (iIntValue == d.doubleValue()) {
            return Integer.valueOf(iIntValue);
        }
        throw new ClassCastException("Number expected to be integer: " + d);
    }

    /* JADX INFO: renamed from: b0 */
    public static Map m2986b0(String str, Map map) {
        if (!map.containsKey(str)) {
            return null;
        }
        Object obj = map.get(str);
        if (obj instanceof Map) {
            return (Map) obj;
        }
        throw new ClassCastException(String.format("value '%s' for key '%s' in '%s' is not object", obj, str, map));
    }

    /* JADX INFO: renamed from: c0 */
    public static String m2987c0(gd3 gd3Var, String str) {
        URLBuilder URLBuilder;
        str.getClass();
        m2991g0();
        if (f3582h != null) {
            try {
                String str2 = gd3Var.f5788b;
                if (str2 != null) {
                    return z05.m11860c(str, str2);
                }
                String str3 = gd3Var.f5804r;
                if (str3 == null) {
                    throw new aa3("Could not find format url");
                }
                Parameters queryString$default = QueryKt.parseQueryString$default(str3, 0, 0, false, 14, null);
                if (queryString$default.get(CmcdData.STREAMING_FORMAT_SS) == null) {
                    throw new aa3("Could not parse cipher signature");
                }
                if (queryString$default.get("sp") == null) {
                    throw new aa3("Could not parse cipher signature parameter");
                }
                String str4 = queryString$default.get(WebViewActivity.URL_EXTRA);
                if (str4 == null || (URLBuilder = URLUtilsKt.URLBuilder(str4)) == null) {
                    throw new aa3("Could not parse cipher url");
                }
                URLBuilder.getParameters();
                aa3 aa3Var = z05.f20204f;
                if (aa3Var != null) {
                    throw aa3Var;
                }
                z05.m11858a(str);
                try {
                    a15.m91a(z05.f20200b);
                    throw null;
                } catch (aa3 e) {
                    z05.f20204f = e;
                    throw e;
                } catch (Exception e2) {
                    z05.f20204f = new aa3("Could not get signature parameter deobfuscation JavaScript function", e2);
                    throw e2;
                }
            } catch (Exception unused) {
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: d0 */
    public static String m2988d0(String str, Map map) {
        if (!map.containsKey(str)) {
            return null;
        }
        Object obj = map.get(str);
        if (obj instanceof String) {
            return (String) obj;
        }
        throw new ClassCastException(String.format("value '%s' for key '%s' in '%s' is not String", obj, str, map));
    }

    /* JADX INFO: renamed from: e0 */
    public static Long m2989e0(String str, Map map) {
        String strM2988d0 = m2988d0(str, map);
        if (strM2988d0 == null) {
            return null;
        }
        try {
            return Long.valueOf(m2996l0(strM2988d0));
        } catch (ParseException e) {
            qg1.m9205m(e);
            return null;
        }
    }

    /* JADX INFO: renamed from: f0 */
    public static final boolean m2990f0(f22 f22Var, ww3 ww3Var) {
        ww3Var.getClass();
        f22Var.getClass();
        if (f22Var.f4744a.f8864b) {
            return true;
        }
        List annotations = ww3Var.getAnnotations();
        if (annotations != null && annotations.isEmpty()) {
            return false;
        }
        Iterator it = annotations.iterator();
        while (it.hasNext()) {
            if (((Annotation) it.next()) instanceof y22) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: g0 */
    public static void m2991g0() {
        int i;
        int i2;
        sn5 sn5Var = w95.f18170a;
        sn5 sn5Var2 = w95.f18171b;
        if (f3583i) {
            return;
        }
        ty4 ty4Var = ty4.f16606a;
        cx1 cx1Var = ty4.f16607b;
        cx1Var.getClass();
        cx1Var.getClass();
        ws2 ws2Var = new ws2();
        jc4 jc4Var = new jc4(22);
        ws2 ws2Var2 = AbstractC3062yw.f20067q;
        if (sn5Var2 != sn5Var) {
            ba0.m1357C(1);
        }
        fa2 fa2Var = fa2.f4908a;
        if (sn5Var2 != sn5Var) {
            ba0.m1357C(1);
        }
        Object[] objArr = {ws2Var, fa2Var, new r70("GB")};
        if (sn5Var2 != sn5Var) {
            StringBuilder sb = new StringBuilder(Math.min(32, 48) + 60);
            int i3 = 0;
            int i4 = 0;
            while (i3 < 60) {
                char cCharAt = "Initializing with downloader={}, localization={}, country={}".charAt(i3);
                if ((cCharAt == '{' && (i2 = i3 + 1) < 60 && "Initializing with downloader={}, localization={}, country={}".charAt(i2) == '{') || (cCharAt == '}' && (i = i3 + 1) < 60 && "Initializing with downloader={}, localization={}, country={}".charAt(i) == '}')) {
                    i3 += 2;
                } else if (cCharAt == '{') {
                    int iIndexOf = "Initializing with downloader={}, localization={}, country={}".indexOf(125, i3 + 1);
                    if (iIndexOf < 0) {
                        sb.append((CharSequence) "Initializing with downloader={}, localization={}, country={}", i3, 60);
                        break;
                    }
                    if (i4 < 3) {
                        Objects.toString(objArr[i4]);
                        i4++;
                    } else {
                        sb.append((CharSequence) "Initializing with downloader={}, localization={}, country={}", i3, iIndexOf + 1);
                    }
                    i3 = iIndexOf + 1;
                } else {
                    i3++;
                }
            }
            if (sn5Var2 != sn5Var) {
                ba0.m1357C(1);
            }
        }
        AbstractC3062yw.f20067q = ws2Var;
        f3582h = jc4Var;
        f3583i = true;
    }

    /* JADX INFO: renamed from: h0 */
    public static boolean m2992h0(Context context, int i) {
        if (m3003s0(i, context, "com.google.android.gms")) {
            try {
                PackageInfo packageInfo = context.getPackageManager().getPackageInfo("com.google.android.gms", 64);
                re1 re1VarM9504a = re1.m9504a(context);
                re1VarM9504a.getClass();
                if (packageInfo != null) {
                    if (!re1.m9505c(packageInfo, false)) {
                        if (re1.m9505c(packageInfo, true)) {
                            if (!oe1.m8111a(re1VarM9504a.f14714a)) {
                                Log.w("GoogleSignatureVerifier", "Test-keys aren't accepted on this build.");
                            }
                        }
                    }
                    return true;
                }
                return false;
            } catch (PackageManager.NameNotFoundException unused) {
                if (Log.isLoggable("UidVerifier", 3)) {
                    Log.d("UidVerifier", "Package manager can't find google play services package, defaulting to false");
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: i0 */
    public static boolean m2993i0(int i) {
        if (65 <= i && i <= 90) {
            return true;
        }
        if (97 > i || i > 122) {
            return (48 <= i && i <= 57) || i == 95;
        }
        return true;
    }

    /* JADX INFO: renamed from: j0 */
    public static boolean m2994j0(int i) {
        if (48 <= i && i <= 57) {
            return true;
        }
        if (65 > i || i > 90) {
            return 97 <= i && i <= 122;
        }
        return true;
    }

    /* JADX INFO: renamed from: k0 */
    public static final void m2995k0(f22 f22Var, ww3 ww3Var) {
        ww3Var.getClass();
        f22Var.getClass();
        nz1.m7903b(ww3Var.getKind(), d84.f3509o);
    }

    /* JADX INFO: renamed from: l0 */
    public static long m2996l0(String str) throws ParseException {
        boolean z;
        String strSubstring;
        int iCharAt;
        String strSubstring2 = str;
        if (strSubstring2.isEmpty() || strSubstring2.charAt(strSubstring2.length() - 1) != 's') {
            throw new ParseException("Invalid duration string: ".concat(strSubstring2), 0);
        }
        if (strSubstring2.charAt(0) == '-') {
            strSubstring2 = strSubstring2.substring(1);
            z = true;
        } else {
            z = false;
        }
        String strSubstring3 = strSubstring2.substring(0, strSubstring2.length() - 1);
        int iIndexOf = strSubstring3.indexOf(46);
        if (iIndexOf != -1) {
            strSubstring = strSubstring3.substring(iIndexOf + 1);
            strSubstring3 = strSubstring3.substring(0, iIndexOf);
        } else {
            strSubstring = "";
        }
        long jM7232o = Long.parseLong(strSubstring3);
        if (strSubstring.isEmpty()) {
            iCharAt = 0;
        } else {
            iCharAt = 0;
            for (int i = 0; i < 9; i++) {
                iCharAt *= 10;
                if (i < strSubstring.length()) {
                    if (strSubstring.charAt(i) < '0' || strSubstring.charAt(i) > '9') {
                        throw new ParseException("Invalid nanoseconds.", 0);
                    }
                    iCharAt = (strSubstring.charAt(i) - '0') + iCharAt;
                }
            }
        }
        if (jM7232o < 0) {
            throw new ParseException("Invalid duration string: ".concat(strSubstring2), 0);
        }
        if (z) {
            jM7232o = -jM7232o;
            iCharAt = -iCharAt;
        }
        long j = iCharAt;
        if (j <= -1000000000 || j >= C0104C.NANOS_PER_SECOND) {
            try {
                jM7232o = lh0.m7232o(jM7232o, j / C0104C.NANOS_PER_SECOND);
                iCharAt = (int) (j % C0104C.NANOS_PER_SECOND);
            } catch (IllegalArgumentException unused) {
                throw new ParseException("Duration value is out of range.", 0);
            }
        }
        if (jM7232o > 0 && iCharAt < 0) {
            iCharAt = (int) (((long) iCharAt) + C0104C.NANOS_PER_SECOND);
            jM7232o--;
        }
        if (jM7232o < 0 && iCharAt > 0) {
            iCharAt = (int) (((long) iCharAt) - C0104C.NANOS_PER_SECOND);
            jM7232o++;
        }
        long j2 = jM7232o;
        if (j2 >= -315576000000L && j2 <= 315576000000L) {
            long j3 = iCharAt;
            if (j3 >= -999999999 && j3 < C0104C.NANOS_PER_SECOND && ((j2 >= 0 && iCharAt >= 0) || (j2 <= 0 && iCharAt <= 0))) {
                long nanos = TimeUnit.SECONDS.toNanos(j2);
                long j4 = iCharAt;
                long j5 = nanos + j4;
                return (((j4 ^ nanos) > 0L ? 1 : ((j4 ^ nanos) == 0L ? 0 : -1)) < 0) | ((nanos ^ j5) >= 0) ? j5 : ((j5 >>> 63) ^ 1) + Long.MAX_VALUE;
            }
        }
        qg1.m9201i("Duration is not valid. See proto definition for valid values. Seconds (", j2, ") must be in range [-315,576,000,000, +315,576,000,000]. Nanos (", iCharAt, ") must be in range [-999,999,999, +999,999,999]. Nanos must have the same sign as seconds");
        return 0L;
    }

    /* JADX WARN: Code duplicated, block: B:42:0x003e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX INFO: renamed from: m0 */
    public static void m2997m0(Context context, String str) {
        synchronized (f3575a) {
            if (str.equals("")) {
                context.deleteFile("androidx.appcompat.app.AppCompatDelegate.application_locales_record_file");
                return;
            }
            try {
                FileOutputStream fileOutputStreamOpenFileOutput = context.openFileOutput("androidx.appcompat.app.AppCompatDelegate.application_locales_record_file", 0);
                XmlSerializer xmlSerializerNewSerializer = Xml.newSerializer();
                try {
                    try {
                        xmlSerializerNewSerializer.setOutput(fileOutputStreamOpenFileOutput, null);
                        xmlSerializerNewSerializer.startDocument("UTF-8", Boolean.TRUE);
                        xmlSerializerNewSerializer.startTag(null, "locales");
                        xmlSerializerNewSerializer.attribute(null, "application_locales", str);
                        xmlSerializerNewSerializer.endTag(null, "locales");
                        xmlSerializerNewSerializer.endDocument();
                        if (fileOutputStreamOpenFileOutput != null) {
                            try {
                                fileOutputStreamOpenFileOutput.close();
                            } catch (IOException unused) {
                            }
                        }
                    } catch (Throwable th) {
                        if (fileOutputStreamOpenFileOutput != null) {
                            try {
                                fileOutputStreamOpenFileOutput.close();
                            } catch (IOException unused2) {
                            }
                        }
                        throw th;
                    }
                } catch (Exception e) {
                    Log.w("AppLocalesStorageHelper", "Storing App Locales : Failed to persist app-locales in storage ", e);
                    if (fileOutputStreamOpenFileOutput != null) {
                        fileOutputStreamOpenFileOutput.close();
                    }
                }
            } catch (FileNotFoundException unused3) {
                Log.w("AppLocalesStorageHelper", "Storing App Locales : FileNotFoundException: Cannot open file androidx.appcompat.app.AppCompatDelegate.application_locales_record_file for writing ");
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:48:0x0046 A[EXC_TOP_SPLITTER, PHI: r1
  0x0046: PHI (r1v2 java.lang.String) = (r1v0 java.lang.String), (r1v4 java.lang.String) binds: [B:29:0x0053, B:23:0x0044] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX INFO: renamed from: n0 */
    public static String m2998n0(Context context) {
        String attributeValue;
        synchronized (f3575a) {
            attributeValue = "";
            try {
                FileInputStream fileInputStreamOpenFileInput = context.openFileInput("androidx.appcompat.app.AppCompatDelegate.application_locales_record_file");
                try {
                    try {
                        XmlPullParser xmlPullParserNewPullParser = Xml.newPullParser();
                        xmlPullParserNewPullParser.setInput(fileInputStreamOpenFileInput, "UTF-8");
                        int depth = xmlPullParserNewPullParser.getDepth();
                        while (true) {
                            int next = xmlPullParserNewPullParser.next();
                            if (next != 1 && (next != 3 || xmlPullParserNewPullParser.getDepth() > depth)) {
                                if (next != 3 && next != 4 && xmlPullParserNewPullParser.getName().equals("locales")) {
                                    attributeValue = xmlPullParserNewPullParser.getAttributeValue(null, "application_locales");
                                    break;
                                }
                            } else {
                                break;
                            }
                        }
                        if (fileInputStreamOpenFileInput != null) {
                            try {
                                fileInputStreamOpenFileInput.close();
                            } catch (IOException unused) {
                            }
                        }
                    } catch (IOException | XmlPullParserException unused2) {
                        Log.w("AppLocalesStorageHelper", "Reading app Locales : Unable to parse through file :androidx.appcompat.app.AppCompatDelegate.application_locales_record_file");
                        if (fileInputStreamOpenFileInput != null) {
                            fileInputStreamOpenFileInput.close();
                        }
                    }
                    if (attributeValue.isEmpty()) {
                        context.deleteFile("androidx.appcompat.app.AppCompatDelegate.application_locales_record_file");
                    }
                } catch (Throwable th) {
                    if (fileInputStreamOpenFileInput != null) {
                        try {
                            fileInputStreamOpenFileInput.close();
                        } catch (IOException unused3) {
                        }
                    }
                    throw th;
                }
            } catch (FileNotFoundException unused4) {
                return "";
            }
        }
        return attributeValue;
    }

    /* JADX INFO: renamed from: p0 */
    public static String m3000p0(Throwable th) {
        th.getClass();
        StringWriter stringWriter = new StringWriter();
        PrintWriter printWriter = new PrintWriter(stringWriter);
        th.printStackTrace(printWriter);
        printWriter.flush();
        String string = stringWriter.toString();
        string.getClass();
        return string;
    }

    /* JADX INFO: renamed from: q0 */
    public static final ey4 m3001q0(f22 f22Var, ww3 ww3Var) {
        f22Var.getClass();
        ww3Var.getClass();
        yk3 kind = ww3Var.getKind();
        if (kind instanceof ae3) {
            return ey4.POLY_OBJ;
        }
        boolean zM7903b = nz1.m7903b(kind, d84.f3510p);
        ey4 ey4Var = ey4.LIST;
        if (zM7903b) {
            return ey4Var;
        }
        if (!nz1.m7903b(kind, d84.f3511q)) {
            return ey4.OBJ;
        }
        ww3 ww3VarM2968I = m2968I(ww3Var.mo355g(0), f22Var.f4745b);
        yk3 kind2 = ww3VarM2968I.getKind();
        if ((kind2 instanceof sf3) || nz1.m7903b(kind2, bx3.f1837o)) {
            return ey4.MAP;
        }
        if (f22Var.f4744a.f8866d) {
            return ey4Var;
        }
        throw u30.m10272d(ww3VarM2968I);
    }

    /* JADX WARN: Code duplicated, block: B:380:0x0448  */
    /* JADX INFO: renamed from: r0 */
    public static hy4 m3002r0(oq2 oq2Var) {
        cq2 cq2Var;
        wr3 wr3Var;
        List list;
        String str;
        cq2 cq2Var2;
        wr3 wr3Var2;
        List list2;
        tr3 tr3Var;
        xr2 xr2Var;
        fu4 fu4Var;
        kq2 kq2Var;
        jq2 jq2Var;
        iq2 iq2Var;
        xr2 xr2Var2;
        fu4 fu4Var2;
        fu4 fu4Var3;
        cq2 cq2Var3;
        wr3 wr3Var3;
        List list3;
        tr3 tr3Var2;
        String str2;
        C2692q7 c2692q7;
        ge4 ge4Var;
        String strM4146a;
        dq1 dq1Var;
        tr3 tr3Var3;
        String str3;
        tr3 tr3Var4;
        C3012xq c3012xq;
        C3012xq c3012xq2;
        fj2 fj2Var;
        C3012xq c3012xq3;
        String str4;
        cq2 cq2Var4;
        wr3 wr3Var4;
        List list4;
        tr3 tr3Var5;
        String str5;
        List list5;
        tr3 tr3Var6;
        cq2 cq2Var5;
        wr3 wr3Var5;
        List list6;
        tr3 tr3Var7;
        String str6;
        ge4 ge4Var2;
        String strM4146a2;
        kq2 kq2Var2;
        jq2 jq2Var2;
        iq2 iq2Var2;
        xr2 xr2Var3;
        fu4 fu4Var4;
        fj2 fj2Var2;
        List list7;
        Object next;
        vi2 vi2Var;
        xr2 xr2Var4;
        fu4 fu4Var5;
        Object next2;
        vi2 vi2Var2;
        xr2 xr2Var5;
        fu4 fu4Var6;
        vi2 vi2Var3;
        dq1 dq1Var2;
        vi2 vi2Var4;
        dq1 dq1Var3;
        C3012xq c3012xq4;
        C3012xq c3012xq5;
        C2970wq c2970wq;
        C2928vq c2928vq;
        C3012xq c3012xq6;
        String str7;
        kq2 kq2Var3;
        jq2 jq2Var3;
        iq2 iq2Var3;
        xr2 xr2Var6;
        String str8;
        dq2 dq2Var;
        cq2 cq2Var6;
        wr3 wr3Var6;
        List list8;
        tr3 tr3Var8;
        String str9;
        List list9;
        ge4 ge4Var3;
        String strM4146a3;
        dq1 dq1Var4;
        tr3 tr3Var9;
        String str10;
        C3012xq c3012xq7;
        C3012xq c3012xq8;
        String str11;
        dq2 dq2Var2;
        cq2 cq2Var7;
        wr3 wr3Var7;
        List list10;
        tr3 tr3Var10;
        String str12;
        ge4 ge4Var4;
        String strM4146a4;
        fj2 fj2Var3;
        List list11;
        Object next3;
        vi2 vi2Var5;
        xr2 xr2Var7;
        fu4 fu4Var7;
        Object next4;
        vi2 vi2Var6;
        xr2 xr2Var8;
        fu4 fu4Var8;
        vi2 vi2Var7;
        dq1 dq1Var5;
        vi2 vi2Var8;
        dq1 dq1Var6;
        oq2Var.getClass();
        List list12 = oq2Var.f12841a;
        lq2 lq2Var = oq2Var.f12847g;
        he4 he4Var = oq2Var.f12844d;
        xr2 xr2Var9 = oq2Var.f12848h;
        gj2 gj2Var = oq2Var.f12845e;
        List list13 = oq2Var.f12843c;
        dq2 dq2Var3 = (dq2) h10.m4364F0(1, list13);
        Object obj = null;
        if (dq2Var3 == null || (cq2Var = dq2Var3.f3862a) == null || (wr3Var = cq2Var.f3207a) == null || (list = wr3Var.f18515a) == null) {
            System.out.println((Object) ("[UPLOAD_DEBUG] SearchPage.toYTItem FAILED: secondaryLine is null for renderer: " + oq2Var));
            return null;
        }
        ArrayList arrayListM11381d = xr3.m11381d(list);
        if (xr2Var9 == null || xr2Var9.f19135a != null || xr2Var9.f19136b != null) {
            Set set = b93.f1387a;
            a93 a93VarM1347a = b93.m1347a((gj2Var == null || (fj2Var = gj2Var.f5948a) == null) ? null : fj2Var.f5084a);
            nq2 nq2Var = oq2Var.f12846f;
            if (nq2Var == null || (str = nq2Var.f11305b) == null) {
                str = (xr2Var9 == null || (fu4Var3 = xr2Var9.f19135a) == null) ? null : fu4Var3.f5410b;
                if (str == null) {
                    str = (lq2Var == null || (kq2Var = lq2Var.f10136a) == null || (jq2Var = kq2Var.f9407a) == null || (iq2Var = jq2Var.f8621a) == null || (xr2Var2 = iq2Var.f7474a) == null || (fu4Var2 = xr2Var2.f19135a) == null) ? null : fu4Var2.f5410b;
                    if (str == null) {
                        dq2 dq2Var4 = (dq2) h10.m4362D0(list13);
                        str = (dq2Var4 == null || (cq2Var2 = dq2Var4.f3862a) == null || (wr3Var2 = cq2Var2.f3207a) == null || (list2 = wr3Var2.f18515a) == null || (tr3Var = (tr3) h10.m4362D0(list2)) == null || (xr2Var = tr3Var.f16464b) == null || (fu4Var = xr2Var.f19135a) == null) ? null : fu4Var.f5410b;
                        if (str == null) {
                            System.out.println((Object) ("[UPLOAD_DEBUG] SearchPage.toYTItem FAILED: id is null for renderer: " + oq2Var));
                            return null;
                        }
                    }
                }
            }
            dq2 dq2Var5 = (dq2) h10.m4362D0(list13);
            if (dq2Var5 != null && (cq2Var3 = dq2Var5.f3862a) != null && (wr3Var3 = cq2Var3.f3207a) != null && (list3 = wr3Var3.f18515a) != null && (tr3Var2 = (tr3) h10.m4362D0(list3)) != null && (str2 = tr3Var2.f16463a) != null) {
                List list14 = (List) h10.m4362D0(arrayListM11381d);
                if (list14 != null) {
                    ArrayList<tr3> arrayListM11380c = xr3.m11380c(list14);
                    String str13 = str;
                    ArrayList arrayList = new ArrayList(j10.m6215t0(arrayListM11380c, 10));
                    for (tr3 tr3Var11 : arrayListM11380c) {
                        String str14 = tr3Var11.f16463a;
                        xr2 xr2Var10 = tr3Var11.f16464b;
                        arrayList.add(new C2657pe(str14, (xr2Var10 == null || (c3012xq2 = xr2Var10.f19137c) == null) ? null : c3012xq2.f19115b));
                    }
                    List list15 = (List) h10.m4364F0(1, arrayListM11381d);
                    if (list15 == null || (tr3Var4 = (tr3) h10.m4362D0(list15)) == null) {
                        c2692q7 = null;
                    } else {
                        xr2 xr2Var11 = tr3Var4.f16464b;
                        if ((xr2Var11 != null ? xr2Var11.f19137c : null) == null) {
                            tr3Var4 = null;
                        }
                        if (tr3Var4 != null) {
                            String str15 = tr3Var4.f16463a;
                            xr2 xr2Var12 = tr3Var4.f16464b;
                            String str16 = (xr2Var12 == null || (c3012xq = xr2Var12.f19137c) == null) ? null : c3012xq.f19115b;
                            str16.getClass();
                            c2692q7 = new C2692q7(str15, str16);
                        } else {
                            c2692q7 = null;
                        }
                    }
                    List list16 = (List) h10.m4369K0(arrayListM11381d);
                    Integer numM4999r = (list16 == null || (tr3Var3 = (tr3) h10.m4362D0(list16)) == null || (str3 = tr3Var3.f16463a) == null) ? null : im4.m4999r(str3);
                    String strM8556a = oq2Var.m8556a();
                    if (he4Var != null && (ge4Var = he4Var.f6576a) != null && (strM4146a = ge4Var.m4146a()) != null) {
                        if (list12 != null) {
                            for (Object obj2 : list12) {
                                C2530mn c2530mn = ((C2570nn) obj2).f11273a;
                                if (nz1.m7903b((c2530mn == null || (dq1Var = c2530mn.f10701a) == null) ? null : dq1Var.f3861a, "MUSIC_EXPLICIT_BADGE")) {
                                    obj = obj2;
                                    break;
                                }
                            }
                            obj = (C2570nn) obj;
                        }
                        return new f44(str13, str2, arrayList, c2692q7, numM4999r, strM8556a, strM4146a, obj != null, null, null, a93VarM1347a.f163a, a93VarM1347a.f164b, 19648);
                    }
                } else {
                    System.out.println((Object) ("[UPLOAD_DEBUG] SearchPage.toYTItem FAILED: artists is null for renderer: " + oq2Var));
                    Unit unit = Unit.INSTANCE;
                }
            }
        } else if (oq2Var.m8558c()) {
            if (xr2Var9 != null && (c3012xq8 = xr2Var9.f19137c) != null && (str11 = c3012xq8.f19115b) != null && (dq2Var2 = (dq2) h10.m4362D0(list13)) != null && (cq2Var7 = dq2Var2.f3862a) != null && (wr3Var7 = cq2Var7.f3207a) != null && (list10 = wr3Var7.f18515a) != null && (tr3Var10 = (tr3) h10.m4362D0(list10)) != null && (str12 = tr3Var10.f16463a) != null && he4Var != null && (ge4Var4 = he4Var.f6576a) != null && (strM4146a4 = ge4Var4.m4146a()) != null && gj2Var != null && (fj2Var3 = gj2Var.f5948a) != null && (list11 = fj2Var3.f5084a) != null) {
                Iterator it = list11.iterator();
                do {
                    if (!it.hasNext()) {
                        next3 = null;
                        break;
                    }
                    next3 = it.next();
                    vi2Var8 = ((aj2) next3).f388a;
                } while (!nz1.m7903b((vi2Var8 == null || (dq1Var6 = vi2Var8.f17719b) == null) ? null : dq1Var6.f3861a, "MUSIC_SHUFFLE"));
                aj2 aj2Var = (aj2) next3;
                if (aj2Var != null && (vi2Var5 = aj2Var.f388a) != null && (xr2Var7 = vi2Var5.f17720c) != null && (fu4Var7 = xr2Var7.f19136b) != null) {
                    Iterator it2 = fj2Var3.f5084a.iterator();
                    do {
                        if (!it2.hasNext()) {
                            next4 = null;
                            break;
                        }
                        next4 = it2.next();
                        vi2Var7 = ((aj2) next4).f388a;
                    } while (!nz1.m7903b((vi2Var7 == null || (dq1Var5 = vi2Var7.f17719b) == null) ? null : dq1Var5.f3861a, "MIX"));
                    aj2 aj2Var2 = (aj2) next4;
                    if (aj2Var2 != null && (vi2Var6 = aj2Var2.f388a) != null && (xr2Var8 = vi2Var6.f17720c) != null && (fu4Var8 = xr2Var8.f19136b) != null) {
                        return new C2700qe(str11, str12, strM4146a4, (String) null, fu4Var7, fu4Var8, 24);
                    }
                }
            }
        } else if (!oq2Var.m8557b()) {
            if (nz1.m7903b((xr2Var9 == null || (c3012xq5 = xr2Var9.f19137c) == null || (c2970wq = c3012xq5.f19117d) == null || (c2928vq = c2970wq.f18503a) == null) ? null : c2928vq.f17817a, "MUSIC_PAGE_TYPE_PLAYLIST") && xr2Var9 != null && (c3012xq3 = xr2Var9.f19137c) != null && (str4 = c3012xq3.f19115b) != null) {
                String strM7995p1 = o74.m7995p1(str4, "VL");
                dq2 dq2Var6 = (dq2) h10.m4362D0(list13);
                if (dq2Var6 != null && (cq2Var4 = dq2Var6.f3862a) != null && (wr3Var4 = cq2Var4.f3207a) != null && (list4 = wr3Var4.f18515a) != null && (tr3Var5 = (tr3) h10.m4362D0(list4)) != null && (str5 = tr3Var5.f16463a) != null && (list5 = (List) h10.m4362D0(arrayListM11381d)) != null && (tr3Var6 = (tr3) h10.m4362D0(list5)) != null) {
                    String str17 = tr3Var6.f16463a;
                    xr2 xr2Var13 = tr3Var6.f16464b;
                    C2657pe c2657pe = new C2657pe(str17, (xr2Var13 == null || (c3012xq4 = xr2Var13.f19137c) == null) ? null : c3012xq4.f19115b);
                    dq2 dq2Var7 = (dq2) h10.m4364F0(1, list13);
                    if (dq2Var7 != null && (cq2Var5 = dq2Var7.f3862a) != null && (wr3Var5 = cq2Var5.f3207a) != null && (list6 = wr3Var5.f18515a) != null && (tr3Var7 = (tr3) h10.m4369K0(list6)) != null && (str6 = tr3Var7.f16463a) != null && he4Var != null && (ge4Var2 = he4Var.f6576a) != null && (strM4146a2 = ge4Var2.m4146a()) != null && lq2Var != null && (kq2Var2 = lq2Var.f10136a) != null && (jq2Var2 = kq2Var2.f9407a) != null && (iq2Var2 = jq2Var2.f8621a) != null && (xr2Var3 = iq2Var2.f7474a) != null && (fu4Var4 = xr2Var3.f19136b) != null && gj2Var != null && (fj2Var2 = gj2Var.f5948a) != null && (list7 = fj2Var2.f5084a) != null) {
                        Iterator it3 = list7.iterator();
                        do {
                            if (!it3.hasNext()) {
                                next = null;
                                break;
                            }
                            next = it3.next();
                            vi2Var4 = ((aj2) next).f388a;
                        } while (!nz1.m7903b((vi2Var4 == null || (dq1Var3 = vi2Var4.f17719b) == null) ? null : dq1Var3.f3861a, "MUSIC_SHUFFLE"));
                        aj2 aj2Var3 = (aj2) next;
                        if (aj2Var3 != null && (vi2Var = aj2Var3.f388a) != null && (xr2Var4 = vi2Var.f17720c) != null && (fu4Var5 = xr2Var4.f19136b) != null) {
                            Iterator it4 = fj2Var2.f5084a.iterator();
                            do {
                                if (!it4.hasNext()) {
                                    next2 = null;
                                    break;
                                }
                                next2 = it4.next();
                                vi2Var3 = ((aj2) next2).f388a;
                            } while (!nz1.m7903b((vi2Var3 == null || (dq1Var2 = vi2Var3.f17719b) == null) ? null : dq1Var2.f3861a, "MIX"));
                            aj2 aj2Var4 = (aj2) next2;
                            if (aj2Var4 != null && (vi2Var2 = aj2Var4.f388a) != null && (xr2Var5 = vi2Var2.f17720c) != null && (fu4Var6 = xr2Var5.f19136b) != null) {
                                return new od3(strM7995p1, str5, c2657pe, str6, strM4146a2, fu4Var4, fu4Var5, fu4Var6, false);
                            }
                        }
                    }
                }
            }
        } else if (xr2Var9 != null && (c3012xq6 = xr2Var9.f19137c) != null && (str7 = c3012xq6.f19115b) != null && lq2Var != null && (kq2Var3 = lq2Var.f10136a) != null && (jq2Var3 = kq2Var3.f9407a) != null && (iq2Var3 = jq2Var3.f8621a) != null && (xr2Var6 = iq2Var3.f7474a) != null) {
            fu4 fu4Var9 = xr2Var6.f19135a;
            if (fu4Var9 == null) {
                fu4Var9 = xr2Var6.f19136b;
            }
            if (fu4Var9 != null && (str8 = fu4Var9.f5411c) != null && (dq2Var = (dq2) h10.m4362D0(list13)) != null && (cq2Var6 = dq2Var.f3862a) != null && (wr3Var6 = cq2Var6.f3207a) != null && (list8 = wr3Var6.f18515a) != null && (tr3Var8 = (tr3) h10.m4362D0(list8)) != null && (str9 = tr3Var8.f16463a) != null && (list9 = (List) h10.m4364F0(1, arrayListM11381d)) != null) {
                ArrayList<tr3> arrayListM11380c2 = xr3.m11380c(list9);
                ArrayList arrayList2 = new ArrayList(j10.m6215t0(arrayListM11380c2, 10));
                for (tr3 tr3Var12 : arrayListM11380c2) {
                    String str18 = tr3Var12.f16463a;
                    xr2 xr2Var14 = tr3Var12.f16464b;
                    arrayList2.add(new C2657pe(str18, (xr2Var14 == null || (c3012xq7 = xr2Var14.f19137c) == null) ? null : c3012xq7.f19115b));
                }
                List list17 = (List) h10.m4364F0(2, arrayListM11381d);
                Integer numM10606T0 = (list17 == null || (tr3Var9 = (tr3) h10.m4362D0(list17)) == null || (str10 = tr3Var9.f16463a) == null) ? null : v74.m10606T0(str10);
                if (he4Var != null && (ge4Var3 = he4Var.f6576a) != null && (strM4146a3 = ge4Var3.m4146a()) != null) {
                    if (list12 != null) {
                        for (Object obj3 : list12) {
                            C2530mn c2530mn2 = ((C2570nn) obj3).f11273a;
                            if (nz1.m7903b((c2530mn2 == null || (dq1Var4 = c2530mn2.f10701a) == null) ? null : dq1Var4.f3861a, "MUSIC_EXPLICIT_BADGE")) {
                                obj = obj3;
                                break;
                            }
                        }
                        obj = (C2570nn) obj;
                    }
                    return new C2732r7(str7, str8, str9, arrayList2, numM10606T0, strM4146a3, obj != null);
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: s0 */
    public static boolean m3003s0(int i, Context context, String str) {
        y83 y83VarM2831a = cy4.m2831a(context);
        y83VarM2831a.getClass();
        try {
            AppOpsManager appOpsManager = (AppOpsManager) y83VarM2831a.f19476a.getSystemService("appops");
            if (appOpsManager == null) {
                throw new NullPointerException("context.getSystemService(Context.APP_OPS_SERVICE) is null");
            }
            appOpsManager.checkPackage(i, str);
            return true;
        } catch (SecurityException unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: t0 */
    public static int m3004t0(int i) {
        if (48 <= i && i <= 57) {
            return i - 48;
        }
        if (97 <= i && i <= 102) {
            return i - 87;
        }
        if (65 > i || i > 70) {
            return -1;
        }
        return i - 55;
    }

    /* JADX INFO: renamed from: u0 */
    public static BigInteger m3005u0(byte[] bArr) {
        return new BigInteger(1, bArr);
    }

    /* JADX INFO: renamed from: v0 */
    public static qg5 m3006v0(wa3 wa3Var) {
        if (TextUtils.isEmpty(wa3Var.f18185e)) {
            String str = wa3Var.f18181a;
            String str2 = wa3Var.f18182b;
            boolean z = wa3Var.f18184d;
            qg5 qg5Var = new qg5();
            lh0.m7225h(str);
            qg5Var.f14143c = str;
            lh0.m7225h(str2);
            qg5Var.f14144d = str2;
            qg5Var.f14142b = z;
            return qg5Var;
        }
        String str3 = wa3Var.f18183c;
        String str4 = wa3Var.f18185e;
        boolean z2 = wa3Var.f18184d;
        qg5 qg5Var2 = new qg5();
        lh0.m7225h(str3);
        qg5Var2.f14141a = str3;
        lh0.m7225h(str4);
        qg5Var2.f14145e = str4;
        qg5Var2.f14142b = z2;
        return qg5Var2;
    }

    /* JADX INFO: renamed from: x0 */
    public static xm5 m3007x0(zm5 zm5Var) throws GeneralSecurityException {
        if (zm5Var.equals(zm5.f20639w)) {
            return xm5.f19065c;
        }
        if (zm5Var == zm5.f20640x) {
            return xm5.f19068f;
        }
        if (zm5Var == zm5.f20641y) {
            return xm5.f19067e;
        }
        throw new GeneralSecurityException("Unable to serialize variant: ".concat(String.valueOf(zm5Var)));
    }

    /* JADX INFO: renamed from: y0 */
    public static zm5 m3008y0(xm5 xm5Var) throws GeneralSecurityException {
        zm5 zm5Var = zm5.f20640x;
        if (xm5Var == xm5.f19065c) {
            return zm5.f20639w;
        }
        if (xm5Var == xm5.f19068f || xm5Var == xm5.f19066d) {
            return zm5Var;
        }
        if (xm5Var == xm5.f19067e) {
            return zm5.f20641y;
        }
        throw new GeneralSecurityException("Unable to parse OutputPrefixType: ".concat(String.valueOf(xm5Var)));
    }

    /* JADX INFO: renamed from: z0 */
    public static byte[] m3009z0(BigInteger bigInteger) {
        if (bigInteger.signum() != -1) {
            return bigInteger.toByteArray();
        }
        C0522cg.m1952l("n must not be negative");
        return null;
    }

    @Override // p000.nh0
    /* JADX INFO: renamed from: A */
    public boolean mo3010A() {
        return true;
    }

    @Override // p000.p50
    /* JADX INFO: renamed from: B */
    public boolean mo3011B(ww3 ww3Var, int i) {
        ww3Var.getClass();
        return mo3032t();
    }

    /* JADX INFO: renamed from: B0 */
    public abstract Integer mo148B0();

    @Override // p000.nh0
    /* JADX INFO: renamed from: C */
    public abstract byte mo3012C();

    @Override // p000.p50
    /* JADX INFO: renamed from: D */
    public double mo3013D(ww3 ww3Var, int i) {
        ww3Var.getClass();
        return mo3030r();
    }

    /* JADX INFO: renamed from: O */
    public void m3014O() {
        throw new fx3(fm3.m3701a(getClass()) + " can't retrieve untyped values");
    }

    @Override // p000.p50
    /* JADX INFO: renamed from: b */
    public void mo3015b(ww3 ww3Var) {
        ww3Var.getClass();
    }

    @Override // p000.nh0
    /* JADX INFO: renamed from: c */
    public p50 mo3016c(ww3 ww3Var) {
        ww3Var.getClass();
        return this;
    }

    @Override // p000.p50
    /* JADX INFO: renamed from: d */
    public nh0 mo3017d(qf3 qf3Var, int i) {
        qf3Var.getClass();
        return mo3023k(qf3Var.mo355g(i));
    }

    @Override // p000.p50
    /* JADX INFO: renamed from: e */
    public char mo3018e(qf3 qf3Var, int i) {
        qf3Var.getClass();
        return mo3033u();
    }

    @Override // p000.p50
    /* JADX INFO: renamed from: f */
    public float mo3019f(qf3 qf3Var, int i) {
        qf3Var.getClass();
        return mo3028p();
    }

    @Override // p000.p50
    /* JADX INFO: renamed from: h */
    public byte mo3020h(qf3 qf3Var, int i) {
        qf3Var.getClass();
        return mo3012C();
    }

    @Override // p000.p50
    /* JADX INFO: renamed from: i */
    public String mo3021i(ww3 ww3Var, int i) {
        ww3Var.getClass();
        return mo3036y();
    }

    @Override // p000.nh0
    /* JADX INFO: renamed from: j */
    public abstract int mo3022j();

    @Override // p000.nh0
    /* JADX INFO: renamed from: k */
    public nh0 mo3023k(ww3 ww3Var) {
        ww3Var.getClass();
        return this;
    }

    @Override // p000.p50
    /* JADX INFO: renamed from: l */
    public int mo3024l(ww3 ww3Var, int i) {
        ww3Var.getClass();
        return mo3022j();
    }

    @Override // p000.nh0
    /* JADX INFO: renamed from: m */
    public abstract long mo3025m();

    @Override // p000.p50
    /* JADX INFO: renamed from: n */
    public Object mo3026n(ww3 ww3Var, int i, r42 r42Var, Object obj) {
        ww3Var.getClass();
        r42Var.getClass();
        if (r42Var.getDescriptor().mo350b() || mo3010A()) {
            return mo3031s(r42Var);
        }
        return null;
    }

    @Override // p000.nh0
    /* JADX INFO: renamed from: o */
    public abstract short mo3027o();

    @Override // p000.nh0
    /* JADX INFO: renamed from: p */
    public float mo3028p() {
        m3014O();
        throw null;
    }

    @Override // p000.p50
    /* JADX INFO: renamed from: q */
    public long mo3029q(ww3 ww3Var, int i) {
        ww3Var.getClass();
        return mo3025m();
    }

    @Override // p000.nh0
    /* JADX INFO: renamed from: r */
    public double mo3030r() {
        m3014O();
        throw null;
    }

    @Override // p000.nh0
    /* JADX INFO: renamed from: s */
    public Object mo3031s(r42 r42Var) {
        r42Var.getClass();
        return r42Var.deserialize(this);
    }

    @Override // p000.nh0
    /* JADX INFO: renamed from: t */
    public boolean mo3032t() {
        m3014O();
        throw null;
    }

    @Override // p000.nh0
    /* JADX INFO: renamed from: u */
    public char mo3033u() {
        m3014O();
        throw null;
    }

    @Override // p000.p50
    /* JADX INFO: renamed from: w */
    public short mo3034w(qf3 qf3Var, int i) {
        qf3Var.getClass();
        return mo3027o();
    }

    /* JADX INFO: renamed from: w0 */
    public abstract um5 mo150w0();

    @Override // p000.p50
    /* JADX INFO: renamed from: x */
    public Object mo3035x(ww3 ww3Var, int i, r42 r42Var, Object obj) {
        ww3Var.getClass();
        r42Var.getClass();
        return mo3031s(r42Var);
    }

    @Override // p000.nh0
    /* JADX INFO: renamed from: y */
    public String mo3036y() {
        m3014O();
        throw null;
    }

    @Override // p000.nh0
    /* JADX INFO: renamed from: z */
    public int mo3037z(ww3 ww3Var) {
        ww3Var.getClass();
        m3014O();
        throw null;
    }
}
