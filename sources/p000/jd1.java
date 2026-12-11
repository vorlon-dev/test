package p000;

import android.R;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import com.zen.music.zenmusic.C1261R;
import io.flutter.embedding.android.KeyboardMap;
import io.ktor.sse.ServerSentEventKt;
import java.io.IOException;
import java.io.Serializable;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Modifier;
import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Spliterators;
import java.util.stream.Stream;
import java.util.stream.StreamSupport;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class jd1 implements p63 {

    /* JADX INFO: renamed from: b */
    public static final po5 f8344b = new po5("RESUME_TOKEN", 5);

    /* JADX INFO: renamed from: c */
    public static final int[] f8345c = {R.attr.theme, C1261R.attr.theme};

    /* JADX INFO: renamed from: d */
    public static final int[] f8346d = {C1261R.attr.materialThemeOverlay};

    /* JADX INFO: renamed from: e */
    public static final Object f8347e = new Object();

    /* JADX INFO: renamed from: f */
    public static qt4 f8348f;

    /* JADX INFO: renamed from: v */
    public static final k46 f8349v;

    /* JADX INFO: renamed from: w */
    public static final g46 f8350w;

    /* JADX INFO: renamed from: x */
    public static final u26 f8351x;

    /* JADX INFO: renamed from: y */
    public static final n26 f8352y;

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f8353a;

    static {
        int i = 18;
        f8349v = new k46(pp5.class, new bp5(i));
        f8350w = new g46("type.googleapis.com/google.crypto.tink.ChaCha20Poly1305Key", new ep5(i));
        f8351x = new u26(np5.class, new dp5(i));
        f8352y = new n26("type.googleapis.com/google.crypto.tink.ChaCha20Poly1305Key", new fp5(i));
    }

    public /* synthetic */ jd1(int i) {
        this.f8353a = i;
    }

    /* JADX INFO: renamed from: A */
    public static void m6401A(boolean z, Object obj) {
        if (!z) {
            throw new IllegalStateException(String.valueOf(obj));
        }
    }

    /* JADX INFO: renamed from: B */
    public static void m6402B(Intent intent) {
        synchronized (f8347e) {
            try {
                if (f8348f != null && intent.getBooleanExtra("com.google.firebase.iid.WakeLockHolder.wakefulintent", false)) {
                    intent.putExtra("com.google.firebase.iid.WakeLockHolder.wakefulintent", false);
                    f8348f.m9404c();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: C */
    public static long[] m6403C(long[]... jArr) {
        long length = 0;
        for (long[] jArr2 : jArr) {
            length += (long) jArr2.length;
        }
        int i = (int) length;
        m6435k(length, "the total number of elements (%s) in the arrays must fit in an int", length == ((long) i));
        long[] jArr3 = new long[i];
        int length2 = 0;
        for (long[] jArr4 : jArr) {
            System.arraycopy(jArr4, 0, jArr3, length2, jArr4.length);
            length2 += jArr4.length;
        }
        return jArr3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: D */
    public static long[] m6404D(Serializable serializable) {
        if (!(serializable instanceof int[])) {
            if (serializable instanceof long[]) {
                return (long[]) serializable;
            }
            return null;
        }
        int[] iArr = (int[]) serializable;
        long[] jArr = new long[iArr.length];
        for (int i = 0; i < iArr.length; i++) {
            jArr[i] = iArr[i];
        }
        return jArr;
    }

    /* JADX INFO: renamed from: E */
    public static a82 m6405E() {
        return new a82(10);
    }

    /* JADX INFO: renamed from: F */
    public static hs4 m6406F(Class cls) throws InvocationTargetException {
        try {
            Constructor declaredConstructor = cls.getDeclaredConstructor(null);
            if (!Modifier.isPublic(declaredConstructor.getModifiers())) {
                throw new RuntimeException("Cannot create an instance of " + cls);
            }
            try {
                Object objNewInstance = declaredConstructor.newInstance(null);
                objNewInstance.getClass();
                return (hs4) objNewInstance;
            } catch (IllegalAccessException e) {
                qg1.m9202j("Cannot create an instance of ", cls, e);
                return null;
            } catch (InstantiationException e2) {
                qg1.m9202j("Cannot create an instance of ", cls, e2);
                return null;
            }
        } catch (NoSuchMethodException e3) {
            qg1.m9202j("Cannot create an instance of ", cls, e3);
            return null;
        }
    }

    /* JADX INFO: renamed from: H */
    public static final String m6407H(int i) {
        AbstractC2606oe.m8084g(16);
        String string = Integer.toString(i, 16);
        string.getClass();
        return "0x".concat(string);
    }

    /* JADX INFO: renamed from: L */
    public static final zv3 m6408L(Object obj) {
        if (obj != yk3.f19808b) {
            return (zv3) obj;
        }
        C0522cg.m1953m("Does not contain segment");
        return null;
    }

    /* JADX INFO: renamed from: N */
    public static String m6409N(String str, lo1 lo1Var) {
        return (String) ((jf3) lo1Var).m6470a("OneSignal", str, String.class, null);
    }

    /* JADX INFO: renamed from: P */
    public static int m6410P(long j) {
        return (int) (j ^ (j >>> 32));
    }

    /* JADX INFO: renamed from: Q */
    public static boolean m6411Q(int[][] iArr, int i) {
        if (i <= 255) {
            for (int[] iArr2 : iArr) {
                if (i <= iArr2[1]) {
                    int i2 = iArr2[0];
                    if (i >= i2 && (i - i2) % iArr2[2] == 0) {
                        return true;
                    }
                }
            }
            return false;
        }
        if (iArr.length > 0 && i >= iArr[0][0]) {
            int length = iArr.length;
            int i3 = 0;
            while (i3 < length) {
                int i4 = ((length - i3) / 2) + i3;
                int[] iArr3 = iArr[i4];
                int i5 = iArr3[0];
                if (i5 > i || i > iArr3[1]) {
                    if (i < i5) {
                        length = i4;
                    } else {
                        i3 = i4 + 1;
                    }
                } else if ((i - i5) % iArr3[2] == 0) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: R */
    public static final boolean m6412R(Object obj) {
        return obj == yk3.f19808b;
    }

    /* JADX INFO: renamed from: S */
    public static List m6413S(Object obj) {
        List listSingletonList = Collections.singletonList(obj);
        listSingletonList.getClass();
        return listSingletonList;
    }

    /* JADX INFO: renamed from: T */
    public static x94 m6414T(x94 x94Var) {
        if ((x94Var instanceof z94) || (x94Var instanceof y94)) {
            return x94Var;
        }
        return x94Var instanceof Serializable ? new y94(x94Var) : new z94(x94Var);
    }

    /* JADX INFO: renamed from: W */
    public static final c15 m6415W(final ll3 ll3Var) throws IOException {
        int iM7266i = ll3Var.m7266i();
        if (iM7266i != 33639248) {
            throw new IOException("bad zip: expected " + m6407H(33639248) + " but was " + m6407H(iM7266i));
        }
        ll3Var.skip(4L);
        short sM7268p = ll3Var.m7268p();
        int i = sM7268p & 65535;
        if ((sM7268p & 1) != 0) {
            gu0.m4318i("unsupported zip: general purpose bit flag=".concat(m6407H(i)));
            return null;
        }
        int iM7268p = ll3Var.m7268p() & 65535;
        int iM7268p2 = ll3Var.m7268p() & 65535;
        int iM7268p3 = ll3Var.m7268p() & 65535;
        long jM7266i = ((long) ll3Var.m7266i()) & KeyboardMap.kValueMask;
        final am3 am3Var = new am3();
        am3Var.f429a = ((long) ll3Var.m7266i()) & KeyboardMap.kValueMask;
        final am3 am3Var2 = new am3();
        am3Var2.f429a = ((long) ll3Var.m7266i()) & KeyboardMap.kValueMask;
        int iM7268p4 = ll3Var.m7268p() & 65535;
        int iM7268p5 = ll3Var.m7268p() & 65535;
        int iM7268p6 = ll3Var.m7268p() & 65535;
        ll3Var.skip(8L);
        final am3 am3Var3 = new am3();
        am3Var3.f429a = ((long) ll3Var.m7266i()) & KeyboardMap.kValueMask;
        String strM7269z = ll3Var.m7269z(iM7268p4);
        if (o74.m7976W0(strM7269z, (char) 0)) {
            gu0.m4318i("bad zip: filename contains 0x00");
            return null;
        }
        long j = am3Var2.f429a == KeyboardMap.kValueMask ? 8L : 0L;
        if (am3Var.f429a == KeyboardMap.kValueMask) {
            j += 8;
        }
        if (am3Var3.f429a == KeyboardMap.kValueMask) {
            j += 8;
        }
        final long j2 = j;
        final bm3 bm3Var = new bm3();
        final bm3 bm3Var2 = new bm3();
        final bm3 bm3Var3 = new bm3();
        final yl3 yl3Var = new yl3();
        m6416X(ll3Var, iM7268p5, new ba1() { // from class: g15
            @Override // p000.ba1
            public final Object invoke(Object obj, Object obj2) throws IOException {
                int iIntValue = ((Integer) obj).intValue();
                long jLongValue = ((Long) obj2).longValue();
                ll3 ll3Var2 = ll3Var;
                if (iIntValue == 1) {
                    yl3 yl3Var2 = yl3Var;
                    if (yl3Var2.f19827a) {
                        gu0.m4318i("bad zip: zip64 extra repeated");
                        return null;
                    }
                    yl3Var2.f19827a = true;
                    if (jLongValue < j2) {
                        gu0.m4318i("bad zip: zip64 extra too short");
                        return null;
                    }
                    am3 am3Var4 = am3Var2;
                    long jM7267o = am3Var4.f429a;
                    if (jM7267o == KeyboardMap.kValueMask) {
                        jM7267o = ll3Var2.m7267o();
                    }
                    am3Var4.f429a = jM7267o;
                    am3 am3Var5 = am3Var;
                    am3Var5.f429a = am3Var5.f429a == KeyboardMap.kValueMask ? ll3Var2.m7267o() : 0L;
                    am3 am3Var6 = am3Var3;
                    am3Var6.f429a = am3Var6.f429a == KeyboardMap.kValueMask ? ll3Var2.m7267o() : 0L;
                } else if (iIntValue == 10) {
                    if (jLongValue < 4) {
                        gu0.m4318i("bad zip: NTFS extra too short");
                        return null;
                    }
                    ll3Var2.skip(4L);
                    jd1.m6416X(ll3Var2, (int) (jLongValue - 4), new f15(bm3Var, ll3Var2, bm3Var2, bm3Var3));
                }
                return Unit.INSTANCE;
            }
        });
        if (j2 > 0 && !yl3Var.f19827a) {
            gu0.m4318i("bad zip: zip64 extra required but absent");
            return null;
        }
        String strM7269z2 = ll3Var.m7269z(iM7268p6);
        da3.Companion.getClass();
        return new c15(ca3.m1890a("/").m2946d(strM7269z), v74.m10598L0(strM7269z, "/", false), strM7269z2, jM7266i, am3Var.f429a, am3Var2.f429a, iM7268p, am3Var3.f429a, iM7268p3, iM7268p2, (Long) bm3Var.f1638a, (Long) bm3Var2.f1638a, (Long) bm3Var3.f1638a, 57344);
    }

    /* JADX INFO: renamed from: X */
    public static final void m6416X(ll3 ll3Var, int i, ba1 ba1Var) throws IOException {
        C2714qs c2714qs = ll3Var.f10045b;
        long j = i;
        while (j != 0) {
            if (j < 4) {
                gu0.m4318i("bad zip: truncated header in extra field");
                return;
            }
            int iM7268p = ll3Var.m7268p() & 65535;
            long jM7268p = ((long) ll3Var.m7268p()) & 65535;
            long j2 = j - 4;
            if (j2 < jM7268p) {
                gu0.m4318i("bad zip: truncated value in extra field");
                return;
            }
            ll3Var.mo1223d(jM7268p);
            long j3 = c2714qs.f14365b;
            ba1Var.invoke(Integer.valueOf(iM7268p), Long.valueOf(jM7268p));
            long j4 = (c2714qs.f14365b + jM7268p) - j3;
            if (j4 < 0) {
                gu0.m4318i(n32.m7629e(iM7268p, "unsupported zip: too many bytes processed for "));
                return;
            } else {
                if (j4 > 0) {
                    c2714qs.skip(j4);
                }
                j = j2 - jM7268p;
            }
        }
    }

    /* JADX INFO: renamed from: Y */
    public static final c15 m6417Y(ll3 ll3Var, c15 c15Var) throws IOException {
        int iM7266i = ll3Var.m7266i();
        if (iM7266i != 67324752) {
            throw new IOException("bad zip: expected " + m6407H(67324752) + " but was " + m6407H(iM7266i));
        }
        ll3Var.skip(2L);
        short sM7268p = ll3Var.m7268p();
        int i = sM7268p & 65535;
        if ((sM7268p & 1) != 0) {
            gu0.m4318i("unsupported zip: general purpose bit flag=".concat(m6407H(i)));
            return null;
        }
        ll3Var.skip(18L);
        long jM7268p = ((long) ll3Var.m7268p()) & 65535;
        int iM7268p = ll3Var.m7268p() & 65535;
        ll3Var.skip(jM7268p);
        if (c15Var == null) {
            ll3Var.skip(iM7268p);
            return null;
        }
        bm3 bm3Var = new bm3();
        bm3 bm3Var2 = new bm3();
        bm3 bm3Var3 = new bm3();
        m6416X(ll3Var, iM7268p, new f15(ll3Var, bm3Var, bm3Var2, bm3Var3));
        return new c15(c15Var.f1954a, c15Var.f1955b, c15Var.f1956c, c15Var.f1957d, c15Var.f1958e, c15Var.f1959f, c15Var.f1960g, c15Var.f1961h, c15Var.f1962i, c15Var.f1963j, c15Var.f1964k, c15Var.f1965l, c15Var.f1966m, (Integer) bm3Var.f1638a, (Integer) bm3Var2.f1638a, (Integer) bm3Var3.f1638a);
    }

    /* JADX INFO: renamed from: Z */
    public static int m6418Z(int i) {
        char c;
        char[] cArr = fo4.f5224a;
        if (i < cArr.length && (c = cArr[i]) != 0) {
            return c;
        }
        int lowerCase = Character.toLowerCase(i);
        return lowerCase != i ? lowerCase : Character.toUpperCase(i);
    }

    /* JADX INFO: renamed from: a0 */
    public static ComponentName m6419a0(Context context, Intent intent) {
        synchronized (f8347e) {
            try {
                m6431i(context);
                boolean booleanExtra = intent.getBooleanExtra("com.google.firebase.iid.WakeLockHolder.wakefulintent", false);
                intent.putExtra("com.google.firebase.iid.WakeLockHolder.wakefulintent", true);
                ComponentName componentNameStartService = context.startService(intent);
                if (componentNameStartService == null) {
                    return null;
                }
                if (!booleanExtra) {
                    f8348f.m9402a();
                }
                return componentNameStartService;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static String m6420b(int i, int i2, String str) {
        if (i < 0) {
            return AbstractC3062yw.m11787p("%s (%s) must not be negative", str, Integer.valueOf(i));
        }
        if (i2 >= 0) {
            return AbstractC3062yw.m11787p("%s (%s) must not be greater than size (%s)", str, Integer.valueOf(i), Integer.valueOf(i2));
        }
        C0522cg.m1952l(n32.m7629e(i2, "negative size: "));
        return null;
    }

    /* JADX INFO: renamed from: b0 */
    public static boolean m6421b0(byte[] bArr, byte[] bArr2) {
        if (bArr2 != null && bArr.length >= bArr2.length) {
            for (int i = 0; i < bArr2.length; i++) {
                if (bArr[i] == bArr2[i]) {
                }
            }
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: c */
    public static a82 m6422c(a82 a82Var) {
        a82Var.m217f();
        a82Var.f149c = true;
        return a82Var.f148b > 0 ? a82Var : a82.f146d;
    }

    /* JADX INFO: renamed from: c0 */
    public static Stream m6423c0(yt2 yt2Var, Class cls) {
        return StreamSupport.stream(Spliterators.spliteratorUnknownSize(new du2(yt2Var, cls), 273), false);
    }

    /* JADX INFO: renamed from: d */
    public static final LinkedHashMap m6424d(ArrayList arrayList) {
        da3.Companion.getClass();
        da3 da3VarM1890a = ca3.m1890a("/");
        LinkedHashMap linkedHashMapM6507M = jh2.m6507M(new c93(da3VarM1890a, new c15(da3VarM1890a, true, null, 0L, 0L, 0L, 0, 0L, 0, 0, null, null, null, 65532)));
        for (c15 c15Var : h10.m4381W0(arrayList, new h15(0))) {
            if (((c15) linkedHashMapM6507M.put(c15Var.f1954a, c15Var)) == null) {
                while (true) {
                    da3 da3Var = c15Var.f1954a;
                    da3 da3VarM2944b = da3Var.m2944b();
                    if (da3VarM2944b == null) {
                        break;
                    }
                    c15 c15Var2 = (c15) linkedHashMapM6507M.get(da3VarM2944b);
                    if (c15Var2 != null) {
                        c15Var2.f1970q.add(da3Var);
                        break;
                    }
                    c15 c15Var3 = new c15(da3VarM2944b, true, null, 0L, 0L, 0L, 0, 0L, 0, 0, null, null, null, 65532);
                    linkedHashMapM6507M.put(da3VarM2944b, c15Var3);
                    c15Var3.f1970q.add(da3Var);
                    c15Var = c15Var3;
                }
            }
        }
        return linkedHashMapM6507M;
    }

    /* JADX INFO: renamed from: d0 */
    public static Context m6425d0(Context context, AttributeSet attributeSet, int i, int i2) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f8346d, i, i2);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        typedArrayObtainStyledAttributes.recycle();
        boolean z = (context instanceof t80) && ((t80) context).f15940a == resourceId;
        if (resourceId == 0 || z) {
            return context;
        }
        t80 t80Var = new t80(context, resourceId);
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, f8345c);
        int resourceId2 = typedArrayObtainStyledAttributes2.getResourceId(0, 0);
        int resourceId3 = typedArrayObtainStyledAttributes2.getResourceId(1, 0);
        typedArrayObtainStyledAttributes2.recycle();
        if (resourceId2 == 0) {
            resourceId2 = resourceId3;
        }
        if (resourceId2 != 0) {
            t80Var.getTheme().applyStyle(resourceId2, true);
        }
        return t80Var;
    }

    /* JADX INFO: renamed from: e */
    public static void m6426e(Object obj, StringBuilder sb) {
        int iLastIndexOf;
        if (obj == null) {
            sb.append("null");
            return;
        }
        String simpleName = obj.getClass().getSimpleName();
        if (simpleName.length() <= 0 && (iLastIndexOf = (simpleName = obj.getClass().getName()).lastIndexOf(46)) > 0) {
            simpleName = simpleName.substring(iLastIndexOf + 1);
        }
        sb.append(simpleName);
        sb.append('{');
        sb.append(Integer.toHexString(System.identityHashCode(obj)));
    }

    /* JADX INFO: renamed from: e0 */
    public static int m6427e0(xm5 xm5Var) throws GeneralSecurityException {
        if (xm5Var.equals(xm5.f19064b)) {
            return 1;
        }
        if (xm5Var == xm5.f19065c) {
            return 2;
        }
        if (xm5Var == xm5.f19066d) {
            return 3;
        }
        if (xm5Var == xm5.f19067e) {
            return 4;
        }
        if (xm5Var == xm5.f19068f) {
            return 5;
        }
        if (xm5Var == xm5.f19069g) {
            return 6;
        }
        throw new GeneralSecurityException("Unknown OutputPrefixType: ".concat(String.valueOf(xm5Var)));
    }

    /* JADX INFO: renamed from: f0 */
    public static int m6428f0(zm5 zm5Var) throws GeneralSecurityException {
        if (zm5Var == zm5.f20634c) {
            return 1;
        }
        if (zm5Var == zm5.f20635d) {
            return 2;
        }
        if (zm5Var == zm5.f20636e) {
            return 3;
        }
        if (zm5Var == zm5.f20637f) {
            return 4;
        }
        if (zm5Var == zm5.f20638v) {
            return 5;
        }
        throw new GeneralSecurityException("Unknown KeyMaterialType: ".concat(String.valueOf(zm5Var)));
    }

    /* JADX INFO: renamed from: g0 */
    public static String m6429g0(String str) {
        try {
            Object objInvoke = Class.forName("android.os.SystemProperties").getDeclaredMethod("get", String.class).invoke(null, str);
            if (objInvoke instanceof String) {
                return (String) objInvoke;
            }
        } catch (Exception unused) {
        }
        return null;
    }

    /* JADX INFO: renamed from: h0 */
    public static e75 m6430h0(xm5 xm5Var, Integer num) throws GeneralSecurityException {
        if (xm5Var == xm5.f19067e) {
            if (num == null) {
                return c46.f2050a;
            }
            nl5.m7797e("RAW output prefix type cannot have an id requirement");
            return null;
        }
        if (num == null) {
            throw new GeneralSecurityException(n32.m7633i("idRequirement must be non-null for ", String.valueOf(xm5Var), " type"));
        }
        if (xm5Var == xm5.f19065c) {
            return c46.m1836b(num.intValue());
        }
        if (xm5Var == xm5.f19066d || xm5Var == xm5.f19068f) {
            return c46.m1835a(num.intValue());
        }
        throw new GeneralSecurityException("Unknown OutputPrefixType: ".concat(String.valueOf(xm5Var)));
    }

    /* JADX INFO: renamed from: i */
    public static void m6431i(Context context) {
        if (f8348f == null) {
            qt4 qt4Var = new qt4(context);
            f8348f = qt4Var;
            synchronized (qt4Var.f14388a) {
                qt4Var.f14394g = true;
            }
        }
    }

    /* JADX INFO: renamed from: i0 */
    public static um5 m6432i0(byte[] bArr) throws GeneralSecurityException {
        try {
            od6 od6VarM8038v = od6.m8038v(bArr, hh5.f6619a);
            y36 y36Var = y36.f19368b;
            jf4 jf4VarM6475o = jf4.m6475o(od6VarM8038v.m8045C(), m6434j0(od6VarM8038v.m8043A()), od6VarM8038v.m8044B());
            return !((i56) y36Var.f19369a.get()).f6979d.containsKey((String) jf4VarM6475o.f8404c) ? new h36(jf4VarM6475o) : y36Var.m11481b(jf4VarM6475o);
        } catch (IOException e) {
            throw new GeneralSecurityException("Failed to parse proto", e);
        }
    }

    /* JADX INFO: renamed from: j */
    public static void m6433j(int i, String str, boolean z) {
        if (z) {
            return;
        }
        C0522cg.m1952l(AbstractC3062yw.m11787p(str, Integer.valueOf(i)));
    }

    /* JADX INFO: renamed from: j0 */
    public static xm5 m6434j0(int i) throws GeneralSecurityException {
        switch (d56.f3464b[ba0.m1357C(i)]) {
            case 1:
                return xm5.f19064b;
            case 2:
                return xm5.f19065c;
            case 3:
                return xm5.f19066d;
            case 4:
                return xm5.f19067e;
            case 5:
                return xm5.f19068f;
            case 6:
                return xm5.f19069g;
            case 7:
                throw new GeneralSecurityException("Unknown OutputPrefixType: ".concat(vc4.m10647C(i)));
            default:
                throw new GeneralSecurityException("Unknown OutputPrefixType: ".concat(vc4.m10647C(i)));
        }
    }

    /* JADX INFO: renamed from: k */
    public static void m6435k(long j, String str, boolean z) {
        if (z) {
            return;
        }
        C0522cg.m1952l(AbstractC3062yw.m11787p(str, Long.valueOf(j)));
    }

    /* JADX INFO: renamed from: k0 */
    public static xm5 m6436k0(qo5 qo5Var) throws GeneralSecurityException {
        if (qo5Var == qo5.f14295w) {
            return xm5.f19065c;
        }
        if (qo5Var == qo5.f14296x) {
            return xm5.f19068f;
        }
        if (qo5Var == qo5.f14297y) {
            return xm5.f19067e;
        }
        throw new GeneralSecurityException("Unable to serialize variant: ".concat(String.valueOf(qo5Var)));
    }

    /* JADX INFO: renamed from: l */
    public static void m6437l(Object obj, String str, boolean z) {
        if (z) {
            return;
        }
        C0522cg.m1952l(AbstractC3062yw.m11787p(str, obj));
    }

    /* JADX INFO: renamed from: l0 */
    public static zm5 m6438l0(int i) throws GeneralSecurityException {
        switch (d56.f3463a[ba0.m1357C(i)]) {
            case 1:
                return zm5.f20634c;
            case 2:
                return zm5.f20635d;
            case 3:
                return zm5.f20636e;
            case 4:
                return zm5.f20637f;
            case 5:
                return zm5.f20638v;
            case 6:
                throw new GeneralSecurityException("Unknown KeyMaterialType: ".concat(vc4.m10646B(i)));
            default:
                throw new GeneralSecurityException("Unknown KeyMaterialType: ".concat(vc4.m10646B(i)));
        }
    }

    /* JADX INFO: renamed from: m */
    public static void m6439m(String str, int i, int i2, boolean z) {
        if (z) {
            return;
        }
        C0522cg.m1952l(AbstractC3062yw.m11787p(str, Integer.valueOf(i), Integer.valueOf(i2)));
    }

    /* JADX INFO: renamed from: m0 */
    public static qo5 m6440m0(xm5 xm5Var) throws GeneralSecurityException {
        qo5 qo5Var = qo5.f14296x;
        if (xm5Var == xm5.f19065c) {
            return qo5.f14295w;
        }
        if (xm5Var == xm5.f19068f || xm5Var == xm5.f19066d) {
            return qo5Var;
        }
        if (xm5Var == xm5.f19067e) {
            return qo5.f14297y;
        }
        throw new GeneralSecurityException("Unable to parse OutputPrefixType: ".concat(String.valueOf(xm5Var)));
    }

    /* JADX INFO: renamed from: n */
    public static void m6441n(boolean z) {
        if (z) {
            return;
        }
        a73.m203n();
    }

    /* JADX INFO: renamed from: n0 */
    public static byte[] m6442n0(um5 um5Var) {
        jf4 jf4VarM11480a = um5Var instanceof h36 ? ((h36) um5Var).f6337a : y36.f19368b.m11480a(um5Var);
        md6 md6VarM8036t = od6.m8036t();
        md6VarM8036t.m7469g((String) jf4VarM11480a.f8404c);
        md6VarM8036t.m7470h((xg5) jf4VarM11480a.f8403b);
        md6VarM8036t.m7471i(m6427e0((xm5) jf4VarM11480a.f8405d));
        return ((od6) md6VarM8036t.m6825d()).m9843c();
    }

    /* JADX INFO: renamed from: o */
    public static void m6443o(boolean z, Object obj) {
        if (!z) {
            throw new IllegalArgumentException(String.valueOf(obj));
        }
    }

    /* JADX INFO: renamed from: p */
    public static void m6444p(boolean z, String str, long j, long j2) {
        if (z) {
            return;
        }
        C0522cg.m1952l(AbstractC3062yw.m11787p(str, Long.valueOf(j), Long.valueOf(j2)));
    }

    /* JADX INFO: renamed from: q */
    public static void m6445q(boolean z, String str, Object obj, Object obj2) {
        if (z) {
            return;
        }
        C0522cg.m1952l(AbstractC3062yw.m11787p(str, obj, obj2));
    }

    /* JADX INFO: renamed from: r */
    public static void m6446r(int i, int i2) {
        String strM11787p;
        if (i < 0 || i >= i2) {
            if (i < 0) {
                strM11787p = AbstractC3062yw.m11787p("%s (%s) must not be negative", "index", Integer.valueOf(i));
            } else {
                if (i2 < 0) {
                    C0522cg.m1952l(n32.m7629e(i2, "negative size: "));
                    return;
                }
                strM11787p = AbstractC3062yw.m11787p("%s (%s) must be less than size (%s)", "index", Integer.valueOf(i), Integer.valueOf(i2));
            }
            throw new IndexOutOfBoundsException(strM11787p);
        }
    }

    /* JADX INFO: renamed from: s */
    public static void m6447s(Object obj) {
        obj.getClass();
    }

    /* JADX INFO: renamed from: t */
    public static void m6448t(Object obj, Object obj2) {
        if (obj == null) {
            throw new NullPointerException(String.valueOf(obj2));
        }
    }

    /* JADX INFO: renamed from: u */
    public static void m6449u(Object obj, Object obj2, String str) {
        if (obj != null) {
            return;
        }
        C0522cg.m1954n(AbstractC3062yw.m11787p(str, obj2));
    }

    /* JADX INFO: renamed from: v */
    public static void m6450v(int i, int i2) {
        if (i < 0 || i > i2) {
            C0522cg.m1949i(m6420b(i, i2, "index"));
        }
    }

    /* JADX INFO: renamed from: w */
    public static void m6451w(int i, int i2, int i3) {
        String strM6420b;
        if (i < 0 || i2 < i || i2 > i3) {
            if (i < 0 || i > i3) {
                strM6420b = m6420b(i, i3, "start index");
            } else {
                strM6420b = (i2 < 0 || i2 > i3) ? m6420b(i2, i3, "end index") : AbstractC3062yw.m11787p("end index (%s) must not be less than start index (%s)", Integer.valueOf(i2), Integer.valueOf(i));
            }
            throw new IndexOutOfBoundsException(strM6420b);
        }
    }

    /* JADX INFO: renamed from: x */
    public static void m6452x(int i, String str, boolean z) {
        if (z) {
            return;
        }
        C0522cg.m1953m(AbstractC3062yw.m11787p(str, Integer.valueOf(i)));
    }

    /* JADX INFO: renamed from: y */
    public static void m6453y(Object obj, String str, boolean z) {
        if (z) {
            return;
        }
        C0522cg.m1953m(AbstractC3062yw.m11787p(str, obj));
    }

    /* JADX INFO: renamed from: z */
    public static void m6454z(boolean z) {
        if (z) {
            return;
        }
        a73.m192c();
    }

    /* JADX INFO: renamed from: G */
    public abstract Object mo6455G(String str);

    /* JADX INFO: renamed from: I */
    public abstract String mo6456I();

    /* JADX INFO: renamed from: J */
    public boolean mo6457J() {
        return Boolean.TRUE.equals(mo6455G("noResult"));
    }

    /* JADX INFO: renamed from: K */
    public abstract p63 mo6458K();

    /* JADX INFO: renamed from: M */
    public h54 m6459M() {
        return new h54((String) mo6455G("sql"), (List) mo6455G("arguments"));
    }

    /* JADX INFO: renamed from: O */
    public abstract boolean mo6460O();

    /* JADX INFO: renamed from: U */
    public abstract void mo3988U(C2816t0 c2816t0, C2816t0 c2816t1);

    /* JADX INFO: renamed from: V */
    public abstract void mo3989V(C2816t0 c2816t0, Thread thread);

    @Override // p000.p63
    /* JADX INFO: renamed from: a */
    public void mo6461a(Object obj, String str) {
        mo6458K().mo6461a(obj, str);
    }

    /* JADX INFO: renamed from: f */
    public abstract boolean mo3990f(AbstractC2898v0 abstractC2898v0, C1339e0 c1339e0, C1339e0 c1339e1);

    /* JADX INFO: renamed from: g */
    public abstract boolean mo3991g(AbstractC2898v0 abstractC2898v0, Object obj, Object obj2);

    /* JADX INFO: renamed from: h */
    public abstract boolean mo3992h(AbstractC2898v0 abstractC2898v0, C2816t0 c2816t0, C2816t0 c2816t1);

    @Override // p000.p63
    public void success(Object obj) {
        mo6458K().success(obj);
    }

    public String toString() {
        switch (this.f8353a) {
            case 6:
                return mo6456I() + ServerSentEventKt.SPACE + ((String) mo6455G("sql")) + ServerSentEventKt.SPACE + ((List) mo6455G("arguments"));
            default:
                return super.toString();
        }
    }
}
