package p000;

import android.content.Context;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import android.util.Base64;
import android.util.TypedValue;
import com.pichillilorenzo.flutter_inappwebview_android.plugin_scripts_js.JavaScriptBridgeJS;
import io.flutter.plugins.firebase.crashlytics.Constants;
import java.io.File;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class yk3 {

    /* JADX INFO: renamed from: b */
    public static final po5 f19808b;

    /* JADX INFO: renamed from: c */
    public static final po5 f19809c;

    /* JADX INFO: renamed from: d */
    public static final sw0 f19810d;

    /* JADX INFO: renamed from: e */
    public static final sw0 f19811e;

    /* JADX INFO: renamed from: f */
    public static final sw0[] f19812f;

    /* JADX INFO: renamed from: g */
    public static final k46 f19813g;

    /* JADX INFO: renamed from: h */
    public static final g46 f19814h;

    /* JADX INFO: renamed from: i */
    public static final u26 f19815i;

    /* JADX INFO: renamed from: j */
    public static final n26 f19816j;

    /* JADX INFO: renamed from: k */
    public static Boolean f19817k;

    /* JADX INFO: renamed from: l */
    public static Boolean f19818l;

    /* JADX INFO: renamed from: m */
    public static Boolean f19819m;

    /* JADX INFO: renamed from: n */
    public static Boolean f19820n;

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f19821a;

    static {
        int i = 5;
        f19808b = new po5("CLOSED", i);
        f19809c = new po5("NULL", i);
        sw0 sw0Var = new sw0("CLIENT_TELEMETRY", 1L);
        f19810d = sw0Var;
        sw0 sw0Var2 = new sw0("CLIENT_NOTIFICATION_TELEMETRY", 1L);
        f19811e = sw0Var2;
        f19812f = new sw0[]{sw0Var, sw0Var2};
        f19813g = new k46(wr5.class, new dp5(20));
        f19814h = new g46("type.googleapis.com/google.crypto.tink.XChaCha20Poly1305Key", new bp5(20));
        f19815i = new u26(qr5.class, new fp5(20));
        f19816j = new n26("type.googleapis.com/google.crypto.tink.XChaCha20Poly1305Key", new ep5(20));
    }

    public /* synthetic */ yk3(int i) {
        this.f19821a = i;
    }

    /* JADX INFO: renamed from: A */
    public static int m11635A(double d) {
        if (Double.isNaN(d) || Double.isInfinite(d) || d == 0.0d) {
            return 0;
        }
        return (int) ((((double) (d > 0.0d ? 1 : -1)) * Math.floor(Math.abs(d))) % 4.294967296E9d);
    }

    /* JADX INFO: renamed from: B */
    public static double m11636B(double d) {
        if (Double.isNaN(d)) {
            return 0.0d;
        }
        if (Double.isInfinite(d) || d == 0.0d || d == 0.0d) {
            return d;
        }
        return ((double) (d > 0.0d ? 1 : -1)) * Math.floor(Math.abs(d));
    }

    /* JADX INFO: renamed from: C */
    public static Object m11637C(mi5 mi5Var) {
        if (mi5.f10627o.equals(mi5Var)) {
            return null;
        }
        if (mi5.f10626n.equals(mi5Var)) {
            return "";
        }
        if (mi5Var instanceof eh5) {
            return m11638D((eh5) mi5Var);
        }
        if (!(mi5Var instanceof ga5)) {
            return !mi5Var.zzd().isNaN() ? mi5Var.zzd() : mi5Var.zzc();
        }
        ArrayList arrayList = new ArrayList();
        ga5 ga5Var = (ga5) mi5Var;
        int i = 0;
        while (i < ga5Var.m4090i()) {
            if (i >= ga5Var.m4090i()) {
                throw new NoSuchElementException(vc4.m10663p(i, "Out of bounds index: ", new StringBuilder(String.valueOf(i).length() + 21)));
            }
            int i2 = i + 1;
            Object objM11637C = m11637C(ga5Var.m4091j(i));
            if (objM11637C != null) {
                arrayList.add(objM11637C);
            }
            i = i2;
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: D */
    public static HashMap m11638D(eh5 eh5Var) {
        HashMap map = new HashMap();
        for (String str : new ArrayList(eh5Var.f4410a.keySet())) {
            Object objM11637C = m11637C(eh5Var.mo3408a(str));
            if (objM11637C != null) {
                map.put(str, objM11637C);
            }
        }
        return map;
    }

    /* JADX INFO: renamed from: E */
    public static void m11639E(lb4 lb4Var) {
        int iM11635A = m11635A(lb4Var.m7120A("runtime.counter").zzd().doubleValue() + 1.0d);
        if (iM11635A <= 1000000) {
            lb4Var.m7139y("runtime.counter", new jd5(Double.valueOf(iM11635A)));
        } else {
            C0522cg.m1953m("Instructions allowed exceeded");
        }
    }

    /* JADX INFO: renamed from: a */
    public static final vw1 m11640a(r42 r42Var, String str) {
        r42Var.getClass();
        return new vw1(str, new ww1(r42Var));
    }

    /* JADX INFO: renamed from: b */
    public static String m11641b(String str, StringBuilder sb) {
        sb.append(JavaScriptBridgeJS.get_JAVASCRIPT_BRIDGE_NAME());
        sb.append(str);
        return sb.toString();
    }

    /* JADX INFO: renamed from: c */
    public static final void m11642c(StringBuilder sb, Class cls) {
        while (cls.isArray()) {
            sb.append("[");
            cls = cls.getComponentType();
            cls.getClass();
        }
        if (cls.equals(Void.TYPE)) {
            sb.append("V");
            return;
        }
        if (cls.equals(Integer.TYPE)) {
            sb.append("I");
            return;
        }
        if (cls.equals(Long.TYPE)) {
            sb.append("J");
            return;
        }
        if (cls.equals(Short.TYPE)) {
            sb.append("S");
            return;
        }
        if (cls.equals(Byte.TYPE)) {
            sb.append("B");
            return;
        }
        if (cls.equals(Boolean.TYPE)) {
            sb.append("Z");
            return;
        }
        if (cls.equals(Character.TYPE)) {
            sb.append("C");
            return;
        }
        if (cls.equals(Float.TYPE)) {
            sb.append("F");
            return;
        }
        if (cls.equals(Double.TYPE)) {
            sb.append("D");
            return;
        }
        sb.append("L");
        String strReplace = cls.getName().replace('.', '/');
        strReplace.getClass();
        sb.append((CharSequence) strReplace);
        sb.append(";");
    }

    /* JADX INFO: renamed from: d */
    public static IOException m11643d(File file, IOException iOException) {
        StringBuilder sb = new StringBuilder("Inoperable file:");
        try {
            sb.append(" canonical[" + file.getCanonicalPath() + "] freeSpace[" + file.getFreeSpace() + ']');
        } catch (IOException unused) {
            sb.append(" failed to attach additional metadata");
        }
        return new IOException(sb.toString(), iOException);
    }

    /* JADX INFO: renamed from: e */
    public static IOException m11644e(File file, IOException iOException) {
        File parentFile = file.getParentFile();
        if (parentFile == null) {
            return m11643d(file, iOException);
        }
        if (!parentFile.exists()) {
            return m11643d(file, iOException);
        }
        if (parentFile.isFile()) {
            if (parentFile.canRead()) {
                return parentFile.canWrite() ? m11643d(file, iOException) : m11643d(file, iOException);
            }
            return parentFile.canWrite() ? m11643d(file, iOException) : m11643d(file, iOException);
        }
        if (parentFile.canRead()) {
            return parentFile.canWrite() ? m11643d(file, iOException) : m11643d(file, iOException);
        }
        return parentFile.canWrite() ? m11643d(file, iOException) : m11643d(file, iOException);
    }

    /* JADX INFO: renamed from: f */
    public static final void m11645f(int i) {
        new Integer(i);
    }

    /* JADX INFO: renamed from: g */
    public static void m11646g(int i, Object[] objArr) {
        for (int i2 = 0; i2 < i; i2++) {
            if (objArr[i2] == null) {
                C0522cg.m1954n(n32.m7629e(i2, "at index "));
                return;
            }
        }
    }

    /* JADX INFO: renamed from: h */
    public static int m11647h(Comparable comparable, Comparable comparable2) {
        if (comparable == null) {
            return comparable2 == null ? 0 : -1;
        }
        if (comparable2 == null) {
            return 1;
        }
        return comparable.compareTo(comparable2);
    }

    /* JADX INFO: renamed from: k */
    public static final Object m11648k(zv3 zv3Var, long j, ba1 ba1Var) {
        while (true) {
            if (zv3Var.f20778c >= j && !zv3Var.mo1842d()) {
                return zv3Var;
            }
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = c60.f2062a;
            Object obj = atomicReferenceFieldUpdater.get(zv3Var);
            po5 po5Var = f19808b;
            if (obj == po5Var) {
                return po5Var;
            }
            zv3 zv3Var2 = (zv3) ((c60) obj);
            if (zv3Var2 == null) {
                zv3Var2 = (zv3) ba1Var.invoke(Long.valueOf(zv3Var.f20778c + 1), zv3Var);
                do {
                    if (atomicReferenceFieldUpdater.compareAndSet(zv3Var, null, zv3Var2)) {
                        if (zv3Var.mo1842d()) {
                            zv3Var.m1843e();
                        }
                    }
                } while (atomicReferenceFieldUpdater.get(zv3Var) == null);
            }
            zv3Var = zv3Var2;
        }
    }

    /* JADX INFO: renamed from: l */
    public static boolean m11649l(Context context) {
        PackageManager packageManager = context.getPackageManager();
        if (f19817k == null) {
            f19817k = Boolean.valueOf(packageManager.hasSystemFeature("android.hardware.type.watch"));
        }
        f19817k.booleanValue();
        if (f19818l == null) {
            f19818l = Boolean.valueOf(context.getPackageManager().hasSystemFeature("cn.google"));
        }
        if (f19818l.booleanValue()) {
            return !pd6.m8834A() || Build.VERSION.SDK_INT >= 30;
        }
        return false;
    }

    /* JADX INFO: renamed from: m */
    public static ve3 m11650m(String str, kl5 kl5Var, a12 a12Var, int i) {
        if ((i & 2) != 0) {
            kl5Var = null;
        }
        n91 rd2Var = a12Var;
        if ((i & 4) != 0) {
            rd2Var = new rd2(9);
        }
        kj0 kj0Var = in0.f7320a;
        return new ve3(str, kl5Var, rd2Var, u30.m10266a(cj0.f2297b.plus(lh0.m7221a())));
    }

    /* JADX INFO: renamed from: n */
    public static TypedValue m11651n(Context context, int i) {
        TypedValue typedValue = new TypedValue();
        if (context.getTheme().resolveAttribute(i, typedValue, true)) {
            return typedValue;
        }
        return null;
    }

    /* JADX INFO: renamed from: o */
    public static boolean m11652o(Context context, int i, boolean z) {
        TypedValue typedValueM11651n = m11651n(context, i);
        if (typedValueM11651n == null || typedValueM11651n.type != 18) {
            return z;
        }
        return typedValueM11651n.data != 0;
    }

    /* JADX INFO: renamed from: p */
    public static final void m11653p(String str, d42 d42Var) {
        String string;
        d42Var.getClass();
        StringBuilder sb = new StringBuilder("in the polymorphic scope of '");
        C1337dz c1337dz = (C1337dz) d42Var;
        sb.append(c1337dz.m3239f());
        sb.append('\'');
        String string2 = sb.toString();
        if (str == null) {
            string = ba0.m1371j('.', "Class discriminator was missing and no default serializers were registered ", string2);
        } else {
            StringBuilder sbM10666s = vc4.m10666s("Serializer for subclass '", str, "' is not found ", string2, ".\nCheck if class with serial name '");
            ba0.m1356B(sbM10666s, str, "' exists and serializer is registered in a corresponding SerializersModule.\nTo be registered automatically, class '", str, "' has to be '@Serializable', and the base class '");
            sbM10666s.append(c1337dz.m3239f());
            sbM10666s.append("' has to be sealed and '@Serializable'.");
            string = sbM10666s.toString();
        }
        throw new fx3(string);
    }

    /* JADX INFO: renamed from: q */
    public static long m11654q(String str) {
        lh0.m7225h(str);
        List listM3553d = f55.m3550f('.').m3553d(str);
        if (listM3553d.size() < 2) {
            gu0.m4315f("Invalid idToken ".concat(str));
            return 0L;
        }
        String str2 = (String) listM3553d.get(1);
        try {
            kx4 kx4VarM6980z = kx4.m6980z(new String(str2 == null ? null : Base64.decode(str2, 11), StandardCharsets.UTF_8));
            return ((Long) kx4VarM6980z.f9528b).longValue() - ((Long) kx4VarM6980z.f9527a).longValue();
        } catch (UnsupportedEncodingException e) {
            xh2.m11308n("Unable to decode token", e);
            return 0L;
        }
    }

    /* JADX INFO: renamed from: r */
    public static final File m11655r(Uri uri) throws b10 {
        if (!uri.getScheme().equals(Constants.FILE)) {
            throw new b10("Scheme must be 'file'");
        }
        if (!TextUtils.isEmpty(uri.getQuery())) {
            throw new b10("Did not expect uri to have query");
        }
        if (TextUtils.isEmpty(uri.getAuthority())) {
            return new File(uri.getPath());
        }
        throw new b10("Did not expect uri to have authority");
    }

    /* JADX INFO: renamed from: s */
    public static ll5 m11656s(xm5 xm5Var) throws GeneralSecurityException {
        ll5 ll5Var = ll5.f10049A;
        if (xm5Var == xm5.f19065c) {
            return ll5.f10063z;
        }
        if (xm5Var == xm5.f19068f || xm5Var == xm5.f19066d) {
            return ll5Var;
        }
        if (xm5Var == xm5.f19067e) {
            return ll5.f10050B;
        }
        throw new GeneralSecurityException("Unable to parse OutputPrefixType: ".concat(String.valueOf(xm5Var)));
    }

    /* JADX INFO: renamed from: t */
    public static xm5 m11657t(ll5 ll5Var) throws GeneralSecurityException {
        if (ll5Var == ll5.f10063z) {
            return xm5.f19065c;
        }
        if (ll5Var == ll5.f10049A) {
            return xm5.f19068f;
        }
        if (ll5Var == ll5.f10050B) {
            return xm5.f19067e;
        }
        throw new GeneralSecurityException("Unable to serialize variant: ".concat(String.valueOf(ll5Var)));
    }

    /* JADX INFO: renamed from: u */
    public static void m11658u(String str, int i, List list) {
        if (list.size() == i) {
            return;
        }
        nl5.m7796d(str, i, list.size(), " operation requires ");
    }

    /* JADX INFO: renamed from: v */
    public static void m11659v(String str, int i, List list) {
        if (list.size() >= i) {
            return;
        }
        nl5.m7796d(str, i, list.size(), " operation requires at least ");
    }

    /* JADX INFO: renamed from: w */
    public static void m11660w(String str, int i, ArrayList arrayList) {
        if (arrayList.size() <= i) {
            return;
        }
        nl5.m7796d(str, i, arrayList.size(), " operation requires at most ");
    }

    /* JADX INFO: renamed from: x */
    public static boolean m11661x(mi5 mi5Var) {
        if (mi5Var == null) {
            return false;
        }
        Double dZzd = mi5Var.zzd();
        return !dZzd.isNaN() && dZzd.doubleValue() >= 0.0d && dZzd.equals(Double.valueOf(Math.floor(dZzd.doubleValue())));
    }

    /* JADX INFO: renamed from: y */
    public static tk5 m11662y(String str) {
        tk5 tk5Var;
        if (str == null || str.isEmpty()) {
            tk5Var = null;
        } else {
            tk5Var = (tk5) tk5.f16176A0.get(Integer.valueOf(Integer.parseInt(str)));
        }
        if (tk5Var != null) {
            return tk5Var;
        }
        C0522cg.m1952l(n32.m7632h("Unsupported commandId ", str));
        return null;
    }

    /* JADX INFO: renamed from: z */
    public static boolean m11663z(mi5 mi5Var, mi5 mi5Var2) {
        if (!mi5Var.getClass().equals(mi5Var2.getClass())) {
            return false;
        }
        if ((mi5Var instanceof hj5) || (mi5Var instanceof rh5)) {
            return true;
        }
        if (mi5Var instanceof jd5) {
            if (Double.isNaN(mi5Var.zzd().doubleValue()) || Double.isNaN(mi5Var2.zzd().doubleValue())) {
                return false;
            }
            return mi5Var.zzd().equals(mi5Var2.zzd());
        }
        if (mi5Var instanceof ej5) {
            return mi5Var.zzc().equals(mi5Var2.zzc());
        }
        if (mi5Var instanceof fb5) {
            return mi5Var.zze().equals(mi5Var2.zze());
        }
        return mi5Var == mi5Var2;
    }

    public int hashCode() {
        switch (this.f19821a) {
            case 15:
                return toString().hashCode();
            default:
                return super.hashCode();
        }
    }

    /* JADX INFO: renamed from: i */
    public abstract String mo1207i(byte[] bArr, int i, int i2);

    /* JADX INFO: renamed from: j */
    public abstract int mo1208j(String str, byte[] bArr, int i, int i2);

    public String toString() {
        switch (this.f19821a) {
            case 15:
                String strM3239f = fm3.m3701a(getClass()).m3239f();
                strM3239f.getClass();
                return strM3239f;
            default:
                return super.toString();
        }
    }
}
