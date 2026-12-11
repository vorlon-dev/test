package p000;

import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.PorterDuff;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Xml;
import android.view.View;
import io.flutter.embedding.android.KeyboardMap;
import io.ktor.http.ContentType;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.MappedByteBuffer;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;
import java.util.ServiceConfigurationError;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class w95 {

    /* JADX INFO: renamed from: a */
    public static final sn5 f18170a;

    /* JADX INFO: renamed from: b */
    public static volatile sn5 f18171b;

    /* JADX INFO: renamed from: c */
    public static final Object f18172c;

    /* JADX INFO: renamed from: d */
    public static Method f18173d;

    /* JADX INFO: renamed from: e */
    public static boolean f18174e;

    /* JADX INFO: renamed from: f */
    public static final Object f18175f;

    /* JADX INFO: renamed from: g */
    public static volatile ow3 f18176g;

    /* JADX INFO: renamed from: h */
    public static volatile ow3 f18177h;

    static {
        sn5 sn5Var = new sn5(15);
        f18170a = sn5Var;
        f18171b = sn5Var;
        f18172c = new Object();
        f18175f = new Object();
    }

    /* JADX INFO: renamed from: A */
    public static final void m10906A(y34 y34Var, ByteBuffer byteBuffer) {
        y34Var.getClass();
        long j = y34Var.mo7528a().f14975c;
        im4.m5003v(y34Var.mo7528a(), byteBuffer);
        long j2 = y34Var.mo7528a().f14975c;
        y34Var.mo7529q();
    }

    /* JADX INFO: renamed from: B */
    public static int m10907B(int i, sg5 sg5Var, gi5 gi5Var) {
        return sg5Var.mo7490b(gi5Var) + (xj0.m11316H(i << 3) << 1);
    }

    /* JADX INFO: renamed from: C */
    public static String m10908C(String str, Object... objArr) {
        int length;
        int iIndexOf;
        StringBuilder sb = new StringBuilder(str.length() + (objArr.length * 16));
        int i = 0;
        int i2 = 0;
        while (true) {
            length = objArr.length;
            if (i >= length || (iIndexOf = str.indexOf("%s", i2)) == -1) {
                break;
            }
            sb.append((CharSequence) str, i2, iIndexOf);
            sb.append(m10917L(objArr[i]));
            i2 = iIndexOf + 2;
            i++;
        }
        sb.append((CharSequence) str, i2, str.length());
        if (i < length) {
            String str2 = " [";
            while (i < objArr.length) {
                sb.append(str2);
                sb.append(m10917L(objArr[i]));
                i++;
                str2 = ", ";
            }
            sb.append(']');
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: D */
    public static void m10909D(int i, List list, m75 m75Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        xj0 xj0Var = (xj0) m75Var.f10401b;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                xj0Var.mo3100r(i, ((Boolean) list.get(i2)).booleanValue());
                i2++;
            }
            return;
        }
        xj0Var.mo3091E(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Boolean) list.get(i4)).getClass();
            i3++;
        }
        xj0Var.mo3090D(i3);
        while (i2 < list.size()) {
            xj0Var.mo3094l(((Boolean) list.get(i2)).booleanValue() ? (byte) 1 : (byte) 0);
            i2++;
        }
    }

    /* JADX INFO: renamed from: E */
    public static void m10910E(Bundle bundle, Object obj) {
        if (obj instanceof Double) {
            bundle.putDouble("value", ((Double) obj).doubleValue());
        } else if (obj instanceof Long) {
            bundle.putLong("value", ((Long) obj).longValue());
        } else {
            bundle.putString("value", obj.toString());
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: F */
    public static void m10911F(Object obj, Object obj2) {
        mh5 mh5Var = (mh5) obj;
        qi5 qi5Var = mh5Var.zzb;
        qi5 qi5Var2 = ((mh5) obj2).zzb;
        qi5 qi5Var3 = qi5.f14179f;
        if (!qi5Var3.equals(qi5Var2)) {
            if (qi5Var3.equals(qi5Var)) {
                int i = qi5Var.f14180a + qi5Var2.f14180a;
                int[] iArrCopyOf = Arrays.copyOf(qi5Var.f14181b, i);
                System.arraycopy(qi5Var2.f14181b, 0, iArrCopyOf, qi5Var.f14180a, qi5Var2.f14180a);
                Object[] objArrCopyOf = Arrays.copyOf(qi5Var.f14182c, i);
                System.arraycopy(qi5Var2.f14182c, 0, objArrCopyOf, qi5Var.f14180a, qi5Var2.f14180a);
                qi5Var = new qi5(i, iArrCopyOf, objArrCopyOf, true);
            } else {
                qi5Var.getClass();
                if (!qi5Var2.equals(qi5Var3)) {
                    if (!qi5Var.f14184e) {
                        qg1.m9196d();
                        return;
                    }
                    int i2 = qi5Var.f14180a + qi5Var2.f14180a;
                    qi5Var.m9223b(i2);
                    System.arraycopy(qi5Var2.f14181b, 0, qi5Var.f14181b, qi5Var.f14180a, qi5Var2.f14180a);
                    System.arraycopy(qi5Var2.f14182c, 0, qi5Var.f14182c, qi5Var.f14180a, qi5Var2.f14180a);
                    qi5Var.f14180a = i2;
                }
            }
        }
        mh5Var.zzb = qi5Var;
    }

    /* JADX INFO: renamed from: G */
    public static void m10912G(Object obj, String str) {
        if (obj != null) {
            return;
        }
        C0522cg.m1954n(str.concat(" must not be null"));
    }

    /* JADX INFO: renamed from: H */
    public static boolean m10913H(byte b) {
        return b > -65;
    }

    /* JADX INFO: renamed from: I */
    public static boolean m10914I(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    /* JADX INFO: renamed from: J */
    public static int m10915J(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iM11315C = 0;
        for (int i = 0; i < size; i++) {
            iM11315C += xj0.m11315C(((Integer) list.get(i)).intValue());
        }
        return iM11315C;
    }

    /* JADX INFO: renamed from: K */
    public static Object m10916K(Bundle bundle, String str, Class cls, Object obj) {
        Object obj2 = bundle.get(str);
        if (obj2 == null) {
            return obj;
        }
        if (cls.isAssignableFrom(obj2.getClass())) {
            return obj2;
        }
        String canonicalName = cls.getCanonicalName();
        C0522cg.m1953m(vc4.m10665r(vc4.m10666s("Invalid conditional user property field type. '", str, "' expected [", canonicalName, "] but was ["), obj2.getClass().getCanonicalName(), "]"));
        return null;
    }

    /* JADX INFO: renamed from: L */
    public static String m10917L(Object obj) {
        if (obj == null) {
            return "null";
        }
        try {
            return obj.toString();
        } catch (Exception e) {
            String name = obj.getClass().getName();
            String hexString = Integer.toHexString(System.identityHashCode(obj));
            String strM7636l = n32.m7636l(new StringBuilder(name.length() + 1 + String.valueOf(hexString).length()), name, "@", hexString);
            Logger.getLogger("com.google.common.base.Strings").logp(Level.WARNING, "com.google.common.base.Strings", "lenientToString", "Exception during lenientFormat for ".concat(strM7636l), (Throwable) e);
            String name2 = e.getClass().getName();
            StringBuilder sb = new StringBuilder(strM7636l.length() + 8 + name2.length() + 1);
            ba0.m1356B(sb, "<", strM7636l, " threw ", name2);
            sb.append(">");
            return sb.toString();
        }
    }

    /* JADX INFO: renamed from: M */
    public static o95 m10918M() {
        ClassLoader classLoader = w95.class.getClassLoader();
        if (o95.class.equals(o95.class)) {
            try {
                try {
                    if (Class.forName("com.google.protobuf.BlazeGeneratedExtensionRegistryLiteLoader", true, classLoader).getConstructor(null).newInstance(null) == null) {
                        throw null;
                    }
                    throw new ClassCastException();
                } catch (ReflectiveOperationException e) {
                    throw new IllegalStateException(e);
                }
            } catch (ClassNotFoundException unused) {
            }
        }
        try {
            Iterator it = Arrays.asList(new w95[0]).iterator();
            ArrayList arrayList = new ArrayList();
            while (it.hasNext()) {
                try {
                    if (it.next() == null) {
                        throw null;
                    }
                    throw new ClassCastException();
                } catch (ServiceConfigurationError e2) {
                    Logger.getLogger(j95.class.getName()).logp(Level.SEVERE, "com.google.protobuf.GeneratedExtensionRegistryLoader", "load", "Unable to load ".concat(o95.class.getSimpleName()), (Throwable) e2);
                }
            }
            if (arrayList.size() == 1) {
                return (o95) arrayList.get(0);
            }
            if (arrayList.size() == 0) {
                return null;
            }
            try {
                return (o95) o95.class.getMethod("combine", Collection.class).invoke(null, arrayList);
            } catch (ReflectiveOperationException e3) {
                a34.m140m(e3);
                return null;
            }
        } catch (Throwable th) {
            throw new ServiceConfigurationError(th.getMessage(), th);
        }
    }

    /* JADX INFO: renamed from: N */
    public static void m10919N(int i, List list, m75 m75Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        xj0 xj0Var = (xj0) m75Var.f10401b;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                double dDoubleValue = ((Double) list.get(i2)).doubleValue();
                xj0Var.getClass();
                xj0Var.mo3097o(i, Double.doubleToRawLongBits(dDoubleValue));
                i2++;
            }
            return;
        }
        xj0Var.mo3091E(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Double) list.get(i4)).getClass();
            i3 += 8;
        }
        xj0Var.mo3090D(i3);
        while (i2 < list.size()) {
            xj0Var.mo3101s(Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
            i2++;
        }
    }

    /* JADX INFO: renamed from: O */
    public static int m10920O(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (xj0.m11316H(i << 3) + 4) * size;
    }

    /* JADX INFO: renamed from: P */
    public static void m10921P(int i, List list, m75 m75Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        xj0 xj0Var = (xj0) m75Var.f10401b;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                xj0Var.mo3104x(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        xj0Var.mo3091E(i, 2);
        int iM11315C = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iM11315C += xj0.m11315C(((Integer) list.get(i3)).intValue());
        }
        xj0Var.mo3090D(iM11315C);
        while (i2 < list.size()) {
            xj0Var.mo3103w(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    /* JADX INFO: renamed from: Q */
    public static int m10922Q(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (xj0.m11316H(i << 3) + 8) * size;
    }

    /* JADX INFO: renamed from: R */
    public static void m10923R(int i, List list, m75 m75Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        xj0 xj0Var = (xj0) m75Var.f10401b;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                xj0Var.mo3096n(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        xj0Var.mo3091E(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Integer) list.get(i4)).getClass();
            i3 += 4;
        }
        xj0Var.mo3090D(i3);
        while (i2 < list.size()) {
            xj0Var.mo3095m(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    /* JADX INFO: renamed from: S */
    public static int m10924S(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iM11315C = 0;
        for (int i = 0; i < size; i++) {
            iM11315C += xj0.m11315C(((Integer) list.get(i)).intValue());
        }
        return iM11315C;
    }

    /* JADX INFO: renamed from: T */
    public static void m10925T(int i, List list, m75 m75Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        xj0 xj0Var = (xj0) m75Var.f10401b;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                xj0Var.mo3097o(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        xj0Var.mo3091E(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Long) list.get(i4)).getClass();
            i3 += 8;
        }
        xj0Var.mo3090D(i3);
        while (i2 < list.size()) {
            xj0Var.mo3101s(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    /* JADX INFO: renamed from: U */
    public static int m10926U(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iM11315C = 0;
        for (int i = 0; i < size; i++) {
            iM11315C += xj0.m11315C(((Long) list.get(i)).longValue());
        }
        return iM11315C;
    }

    /* JADX INFO: renamed from: V */
    public static void m10927V(int i, List list, m75 m75Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        xj0 xj0Var = (xj0) m75Var.f10401b;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                float fFloatValue = ((Float) list.get(i2)).floatValue();
                xj0Var.getClass();
                xj0Var.mo3096n(i, Float.floatToRawIntBits(fFloatValue));
                i2++;
            }
            return;
        }
        xj0Var.mo3091E(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Float) list.get(i4)).getClass();
            i3 += 4;
        }
        xj0Var.mo3090D(i3);
        while (i2 < list.size()) {
            xj0Var.mo3095m(Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
            i2++;
        }
    }

    /* JADX INFO: renamed from: W */
    public static int m10928W(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iM11316H = 0;
        for (int i = 0; i < size; i++) {
            iM11316H += xj0.m11316H(xj0.m11318K(((Integer) list.get(i)).intValue()));
        }
        return iM11316H;
    }

    /* JADX INFO: renamed from: X */
    public static void m10929X(int i, List list, m75 m75Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        xj0 xj0Var = (xj0) m75Var.f10401b;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                xj0Var.mo3104x(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        xj0Var.mo3091E(i, 2);
        int iM11315C = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iM11315C += xj0.m11315C(((Integer) list.get(i3)).intValue());
        }
        xj0Var.mo3090D(iM11315C);
        while (i2 < list.size()) {
            xj0Var.mo3103w(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    /* JADX INFO: renamed from: Y */
    public static int m10930Y(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iM11315C = 0;
        for (int i = 0; i < size; i++) {
            iM11315C += xj0.m11315C(xj0.m11317I(((Long) list.get(i)).longValue()));
        }
        return iM11315C;
    }

    /* JADX INFO: renamed from: Z */
    public static void m10931Z(int i, List list, m75 m75Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        xj0 xj0Var = (xj0) m75Var.f10401b;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                xj0Var.mo3105y(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        xj0Var.mo3091E(i, 2);
        int iM11315C = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iM11315C += xj0.m11315C(((Long) list.get(i3)).longValue());
        }
        xj0Var.mo3090D(iM11315C);
        while (i2 < list.size()) {
            xj0Var.mo3106z(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final xa0 m10932a(String str, StackTraceElement[] stackTraceElementArr, long j, String str2) {
        StringBuilder sbM7640p = n32.m7640p(j, "Application Not Responding: Main thread blocked for ", "ms");
        String strConcat = str2 != null ? " | ".concat(str2) : null;
        if (strConcat == null) {
            strConcat = "";
        }
        sbM7640p.append(strConcat);
        String string = sbM7640p.toString();
        return new xa0(str, "ApplicationNotRespondingException", string, m10950k("ApplicationNotRespondingException", string, stackTraceElementArr));
    }

    /* JADX INFO: renamed from: a0 */
    public static int m10933a0(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iM11316H = 0;
        for (int i = 0; i < size; i++) {
            iM11316H += xj0.m11316H(((Integer) list.get(i)).intValue());
        }
        return iM11316H;
    }

    /* JADX INFO: renamed from: b */
    public static final xa0 m10934b(String str, StackTraceElement[] stackTraceElementArr, long j, String str2) {
        String string;
        StackTraceElement stackTraceElement;
        String string2;
        StringBuilder sbM7640p = n32.m7640p(j, "Background main-thread block for ", "ms | ");
        StackTraceElement stackTraceElement2 = (StackTraceElement) AbstractC2606oe.m8110z(stackTraceElementArr);
        if (stackTraceElement2 == null || (string = stackTraceElement2.toString()) == null) {
            string = "unknown";
        }
        int length = stackTraceElementArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                stackTraceElement = null;
                break;
            }
            stackTraceElement = stackTraceElementArr[i];
            String className = stackTraceElement.getClassName();
            className.getClass();
            if (v74.m10604R0(className, "com.onesignal", false)) {
                break;
            }
            i++;
        }
        if (stackTraceElement == null || (string2 = stackTraceElement.toString()) == null) {
            string2 = "none";
        }
        sbM7640p.append("top=" + string + "|onesignal=" + string2);
        String strConcat = str2 != null ? " | ".concat(str2) : null;
        if (strConcat == null) {
            strConcat = "";
        }
        sbM7640p.append(strConcat);
        String string3 = sbM7640p.toString();
        return new xa0(str, "BackgroundMainThreadBlockException", string3, m10950k("BackgroundMainThreadBlockException", string3, stackTraceElementArr));
    }

    /* JADX INFO: renamed from: b0 */
    public static void m10935b0(int i, List list, m75 m75Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        xj0 xj0Var = (xj0) m75Var.f10401b;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                xj0Var.mo3096n(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        xj0Var.mo3091E(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Integer) list.get(i4)).getClass();
            i3 += 4;
        }
        xj0Var.mo3090D(i3);
        while (i2 < list.size()) {
            xj0Var.mo3095m(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m10936c(Iterator it) {
        it.getClass();
        while (it.hasNext()) {
            it.next();
            it.remove();
        }
    }

    /* JADX INFO: renamed from: c0 */
    public static int m10937c0(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iM11315C = 0;
        for (int i = 0; i < size; i++) {
            iM11315C += xj0.m11315C(((Long) list.get(i)).longValue());
        }
        return iM11315C;
    }

    /* JADX INFO: renamed from: d */
    public static double m10938d(double d, double d2, double d3) {
        if (d2 <= d3) {
            if (d < d2) {
                return d2;
            }
            return d > d3 ? d3 : d;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + d3 + " is less than minimum " + d2 + '.');
    }

    /* JADX INFO: renamed from: d0 */
    public static void m10939d0(int i, List list, m75 m75Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        xj0 xj0Var = (xj0) m75Var.f10401b;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                xj0Var.mo3097o(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        xj0Var.mo3091E(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Long) list.get(i4)).getClass();
            i3 += 8;
        }
        xj0Var.mo3090D(i3);
        while (i2 < list.size()) {
            xj0Var.mo3101s(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    /* JADX INFO: renamed from: e */
    public static float m10940e(float f, float f2, float f3) {
        if (f2 <= f3) {
            if (f < f2) {
                return f2;
            }
            return f > f3 ? f3 : f;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + f3 + " is less than minimum " + f2 + '.');
    }

    /* JADX INFO: renamed from: e0 */
    public static void m10941e0(int i, List list, m75 m75Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        xj0 xj0Var = (xj0) m75Var.f10401b;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                xj0Var.mo3092J(i, xj0.m11318K(((Integer) list.get(i2)).intValue()));
                i2++;
            }
            return;
        }
        xj0Var.mo3091E(i, 2);
        int iM11316H = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iM11316H += xj0.m11316H(xj0.m11318K(((Integer) list.get(i3)).intValue()));
        }
        xj0Var.mo3090D(iM11316H);
        while (i2 < list.size()) {
            xj0Var.mo3090D(xj0.m11318K(((Integer) list.get(i2)).intValue()));
            i2++;
        }
    }

    /* JADX INFO: renamed from: f */
    public static int m10942f(int i, int i2, int i3) {
        if (i2 <= i3) {
            if (i < i2) {
                return i2;
            }
            return i > i3 ? i3 : i;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + i3 + " is less than minimum " + i2 + '.');
    }

    /* JADX INFO: renamed from: f0 */
    public static void m10943f0(int i, List list, m75 m75Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        xj0 xj0Var = (xj0) m75Var.f10401b;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                xj0Var.mo3105y(i, xj0.m11317I(((Long) list.get(i2)).longValue()));
                i2++;
            }
            return;
        }
        xj0Var.mo3091E(i, 2);
        int iM11315C = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iM11315C += xj0.m11315C(xj0.m11317I(((Long) list.get(i3)).longValue()));
        }
        xj0Var.mo3090D(iM11315C);
        while (i2 < list.size()) {
            xj0Var.mo3106z(xj0.m11317I(((Long) list.get(i2)).longValue()));
            i2++;
        }
    }

    /* JADX INFO: renamed from: g */
    public static long m10944g(long j, long j2, long j3) {
        if (j2 <= j3) {
            if (j < j2) {
                return j2;
            }
            return j > j3 ? j3 : j;
        }
        StringBuilder sbM7640p = n32.m7640p(j3, "Cannot coerce value to an empty range: maximum ", " is less than minimum ");
        sbM7640p.append(j2);
        sbM7640p.append('.');
        throw new IllegalArgumentException(sbM7640p.toString());
    }

    /* JADX INFO: renamed from: g0 */
    public static void m10945g0(int i, List list, m75 m75Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        xj0 xj0Var = (xj0) m75Var.f10401b;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                xj0Var.mo3092J(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        xj0Var.mo3091E(i, 2);
        int iM11316H = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iM11316H += xj0.m11316H(((Integer) list.get(i3)).intValue());
        }
        xj0Var.mo3090D(iM11316H);
        while (i2 < list.size()) {
            xj0Var.mo3090D(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    /* JADX INFO: renamed from: h */
    public static boolean m10946h(gk4 gk4Var, Object obj) {
        Iterator it = gk4Var.f5974a;
        if (obj == null) {
            while (it.hasNext()) {
                if (gk4Var.next() == null) {
                    return true;
                }
            }
            return false;
        }
        while (it.hasNext()) {
            if (obj.equals(gk4Var.next())) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: h0 */
    public static void m10947h0(int i, List list, m75 m75Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        xj0 xj0Var = (xj0) m75Var.f10401b;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                xj0Var.mo3105y(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        xj0Var.mo3091E(i, 2);
        int iM11315C = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iM11315C += xj0.m11315C(((Long) list.get(i3)).longValue());
        }
        xj0Var.mo3090D(iM11315C);
        while (i2 < list.size()) {
            xj0Var.mo3106z(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    /* JADX INFO: renamed from: i */
    public static final long m10948i(long j, dp0 dp0Var) {
        long j2;
        int iOrdinal = dp0Var.ordinal();
        if (iOrdinal == 2) {
            j2 = 1;
        } else if (iOrdinal == 3) {
            j2 = 1000;
        } else if (iOrdinal == 4) {
            j2 = 60000;
        } else if (iOrdinal == 5) {
            j2 = 3600000;
        } else {
            if (iOrdinal != 6) {
                ff0.m3611f(dp0Var, "Wrong unit for millisMultiplier: ");
                return 0L;
            }
            j2 = 86400000;
        }
        if (j == 0) {
            return 0L;
        }
        if (j == 1) {
            if (j2 <= 4611686018427387903L) {
                return j2;
            }
        } else if (j2 != 1) {
            int iNumberOfLeadingZeros = (128 - Long.numberOfLeadingZeros(j)) - Long.numberOfLeadingZeros(j2);
            if (iNumberOfLeadingZeros < 63) {
                return j * j2;
            }
            if (iNumberOfLeadingZeros <= 63) {
                long j3 = j * j2;
                if (j3 <= 4611686018427387903L) {
                    return j3;
                }
            }
        } else if (j <= 4611686018427387903L) {
            return j;
        }
        return 4611686018427387903L;
    }

    /* JADX INFO: renamed from: j */
    public static final long m10949j(InputStream inputStream, OutputStream outputStream, int i) throws IOException {
        inputStream.getClass();
        byte[] bArr = new byte[i];
        int i2 = inputStream.read(bArr);
        long j = 0;
        while (i2 >= 0) {
            outputStream.write(bArr, 0, i2);
            j += (long) i2;
            i2 = inputStream.read(bArr);
        }
        return j;
    }

    /* JADX INFO: renamed from: k */
    public static final String m10950k(String str, String str2, StackTraceElement[] stackTraceElementArr) {
        String strLineSeparator = System.lineSeparator();
        StringBuilder sbM1381t = ba0.m1381t(str);
        if (str2.length() > 0) {
            sbM1381t.append(": ");
            sbM1381t.append(str2);
        }
        sbM1381t.append(strLineSeparator);
        for (StackTraceElement stackTraceElement : stackTraceElementArr) {
            sbM1381t.append("\tat ");
            sbM1381t.append(stackTraceElement);
            sbM1381t.append(strLineSeparator);
        }
        return sbM1381t.toString();
    }

    /* JADX INFO: renamed from: m */
    public static String m10951m(String str, Pattern pattern) throws w93 {
        Matcher matcher = pattern.matcher(str);
        if (matcher.find()) {
            return matcher.group(1);
        }
        String strM7633i = n32.m7633i("Failed to find pattern \"", pattern.pattern(), "\"");
        if (str.length() <= 1024) {
            strM7633i = strM7633i + " inside of \"" + str + "\"";
        }
        throw new w93(strM7633i);
    }

    /* JADX INFO: renamed from: n */
    public static Matcher m10952n(Pattern[] patternArr, String str) throws w93 {
        w93 w93Var = null;
        for (Pattern pattern : patternArr) {
            Matcher matcher = pattern.matcher(str);
            if (matcher.find()) {
                return matcher;
            }
            if (w93Var == null) {
                w93Var = new w93(n32.m7634j("Failed to find pattern \"", pattern.pattern(), "\"", str.length() <= 1000 ? n32.m7633i("inside of \"", str, "\"") : ""));
            }
        }
        if (w93Var != null) {
            throw w93Var;
        }
        throw new w93("Empty patterns array passed to matchMultiplePatterns");
    }

    /* JADX INFO: renamed from: o */
    public static ArrayList m10953o(Object... objArr) {
        int length = objArr.length;
        dc0.m2970K(length, "arraySize");
        ArrayList arrayList = new ArrayList(oq4.m8575O(((long) length) + 5 + ((long) (length / 10))));
        Collections.addAll(arrayList, objArr);
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:155:0x0118 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:195:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:68:0x011c A[Catch: all -> 0x0156, TryCatch #2 {all -> 0x0156, blocks: (B:66:0x0118, B:68:0x011c, B:70:0x0120, B:72:0x0129, B:74:0x012f, B:77:0x0135, B:82:0x0143, B:80:0x013c, B:83:0x014b, B:84:0x014f), top: B:155:0x0118, inners: #5 }] */
    /* JADX WARN: Code duplicated, block: B:70:0x0120 A[Catch: all -> 0x0156, TryCatch #2 {all -> 0x0156, blocks: (B:66:0x0118, B:68:0x011c, B:70:0x0120, B:72:0x0129, B:74:0x012f, B:77:0x0135, B:82:0x0143, B:80:0x013c, B:83:0x014b, B:84:0x014f), top: B:155:0x0118, inners: #5 }] */
    /* JADX WARN: Code duplicated, block: B:83:0x014b A[Catch: all -> 0x0156, TryCatch #2 {all -> 0x0156, blocks: (B:66:0x0118, B:68:0x011c, B:70:0x0120, B:72:0x0129, B:74:0x012f, B:77:0x0135, B:82:0x0143, B:80:0x013c, B:83:0x014b, B:84:0x014f), top: B:155:0x0118, inners: #5 }] */
    /* JADX WARN: Code duplicated, block: B:84:0x014f A[Catch: all -> 0x0156, TRY_LEAVE, TryCatch #2 {all -> 0x0156, blocks: (B:66:0x0118, B:68:0x011c, B:70:0x0120, B:72:0x0129, B:74:0x012f, B:77:0x0135, B:82:0x0143, B:80:0x013c, B:83:0x014b, B:84:0x014f), top: B:155:0x0118, inners: #5 }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v19 */
    /* JADX WARN: Type inference failed for: r4v20 */
    /* JADX WARN: Type inference failed for: r4v21 */
    /* JADX WARN: Type inference failed for: r4v22, types: [android.content.res.TypedArray] */
    /* JADX WARN: Type inference failed for: r4v23 */
    /* JADX WARN: Type inference failed for: r4v24 */
    /* JADX WARN: Type inference failed for: r4v26 */
    /* JADX WARN: Type inference failed for: r4v27, types: [android.content.res.TypedArray] */
    /* JADX WARN: Type inference failed for: r4v29 */
    /* JADX WARN: Type inference failed for: r4v30 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX INFO: renamed from: p */
    public static m51 m10954p(XmlResourceParser xmlResourceParser, Resources resources) {
        int next;
        int i;
        int i2;
        ?? r4;
        long j;
        Throwable th;
        ?? r5;
        ExecutorService executorService;
        boolean zIsTerminated;
        boolean zIsTerminated2;
        TimeUnit timeUnit = TimeUnit.DAYS;
        do {
            next = xmlResourceParser.next();
            i = 2;
            if (next == 2) {
                break;
            }
        } while (next != 1);
        if (next != 2) {
            throw new XmlPullParserException("No start tag found");
        }
        xmlResourceParser.require(2, null, "font-family");
        if (!xmlResourceParser.getName().equals("font-family")) {
            m10961w(xmlResourceParser);
            return null;
        }
        TypedArray typedArrayObtainAttributes = resources.obtainAttributes(Xml.asAttributeSet(xmlResourceParser), bk3.f1600b);
        int i3 = 0;
        String string = typedArrayObtainAttributes.getString(0);
        String string2 = typedArrayObtainAttributes.getString(5);
        String string3 = typedArrayObtainAttributes.getString(6);
        String string4 = typedArrayObtainAttributes.getString(2);
        int resourceId = typedArrayObtainAttributes.getResourceId(1, 0);
        int i4 = 3;
        int integer = typedArrayObtainAttributes.getInteger(3, 1);
        int integer2 = typedArrayObtainAttributes.getInteger(4, 500);
        String string5 = typedArrayObtainAttributes.getString(7);
        typedArrayObtainAttributes.recycle();
        if (string == null || string2 == null) {
            ArrayList arrayList = new ArrayList();
            while (xmlResourceParser.next() != 3) {
                if (xmlResourceParser.getEventType() == 2) {
                    if (xmlResourceParser.getName().equals(ContentType.Font.TYPE)) {
                        TypedArray typedArrayObtainAttributes2 = resources.obtainAttributes(Xml.asAttributeSet(xmlResourceParser), bk3.f1601c);
                        int i5 = typedArrayObtainAttributes2.getInt(typedArrayObtainAttributes2.hasValue(8) ? 8 : 1, 400);
                        boolean z = 1 == typedArrayObtainAttributes2.getInt(typedArrayObtainAttributes2.hasValue(6) ? 6 : 2, 0);
                        int i6 = typedArrayObtainAttributes2.hasValue(9) ? 9 : 3;
                        String string6 = typedArrayObtainAttributes2.getString(typedArrayObtainAttributes2.hasValue(7) ? 7 : 4);
                        int i7 = typedArrayObtainAttributes2.getInt(i6, 0);
                        int i8 = typedArrayObtainAttributes2.hasValue(5) ? 5 : 0;
                        int resourceId2 = typedArrayObtainAttributes2.getResourceId(i8, 0);
                        String string7 = typedArrayObtainAttributes2.getString(i8);
                        typedArrayObtainAttributes2.recycle();
                        while (xmlResourceParser.next() != 3) {
                            m10961w(xmlResourceParser);
                        }
                        arrayList.add(new o51(i5, i7, resourceId2, string7, string6, z));
                    } else {
                        m10961w(xmlResourceParser);
                    }
                }
            }
            if (arrayList.isEmpty()) {
                return null;
            }
            return new n51((o51[]) arrayList.toArray(new o51[0]));
        }
        List listM10958t = m10958t(resources, resourceId);
        ArrayList arrayList2 = new ArrayList();
        while (xmlResourceParser.next() != i4) {
            if (xmlResourceParser.getEventType() == i) {
                if (xmlResourceParser.getName().equals("fallback")) {
                    TypedArray typedArrayObtainAttributes3 = resources.obtainAttributes(Xml.asAttributeSet(xmlResourceParser), bk3.f1602d);
                    int i9 = integer;
                    try {
                        String string8 = typedArrayObtainAttributes3.getString(i3);
                        String string9 = typedArrayObtainAttributes3.getString(1);
                        String string10 = typedArrayObtainAttributes3.getString(i);
                        if (string8 == null) {
                            r4 = typedArrayObtainAttributes3;
                            j = 1;
                            throw new XmlPullParserException("query attribute must be set in fallback element");
                        }
                        while (xmlResourceParser.next() != 3) {
                            try {
                                m10961w(xmlResourceParser);
                            } catch (Throwable th2) {
                                th = th2;
                                r5 = typedArrayObtainAttributes3;
                                j = 1;
                            }
                        }
                        try {
                            r4 = typedArrayObtainAttributes3;
                            i2 = i9;
                            j = 1;
                            try {
                                f51 f51Var = new f51(string, string2, string8, listM10958t, string9, string10);
                                if (r4 instanceof AutoCloseable) {
                                    ((AutoCloseable) r4).close();
                                } else if (r4 instanceof ExecutorService) {
                                    ExecutorService executorService2 = (ExecutorService) r4;
                                    if (executorService2 != ForkJoinPool.commonPool() && !(zIsTerminated2 = executorService2.isTerminated())) {
                                        executorService2.shutdown();
                                        boolean z2 = false;
                                        while (!zIsTerminated2) {
                                            try {
                                                zIsTerminated2 = executorService2.awaitTermination(1L, timeUnit);
                                            } catch (InterruptedException unused) {
                                                if (!z2) {
                                                    executorService2.shutdownNow();
                                                    z2 = true;
                                                }
                                            }
                                        }
                                        if (z2) {
                                            Thread.currentThread().interrupt();
                                        }
                                    }
                                } else {
                                    r4.recycle();
                                }
                                arrayList2.add(f51Var);
                            } catch (Throwable th3) {
                                th = th3;
                            }
                        } catch (Throwable th4) {
                            th = th4;
                            r4 = typedArrayObtainAttributes3;
                            j = 1;
                            th = th;
                            r5 = r4;
                            if (r5 != 0) {
                                throw th;
                            }
                            try {
                                if (!(r5 instanceof AutoCloseable)) {
                                    ((AutoCloseable) r5).close();
                                    throw th;
                                }
                                if (r5 instanceof ExecutorService) {
                                    r5.recycle();
                                    throw th;
                                }
                                executorService = (ExecutorService) r5;
                                if (executorService != ForkJoinPool.commonPool()) {
                                    throw th;
                                }
                                throw th;
                            } catch (Throwable th5) {
                                th.addSuppressed(th5);
                                throw th;
                            }
                        }
                        th = th3;
                    } catch (Throwable th6) {
                        th = th6;
                        r4 = typedArrayObtainAttributes3;
                    }
                    th = th;
                    r5 = r4;
                    if (r5 != 0) {
                        throw th;
                    }
                    if (!(r5 instanceof AutoCloseable)) {
                        ((AutoCloseable) r5).close();
                        throw th;
                    }
                    if (r5 instanceof ExecutorService) {
                        r5.recycle();
                        throw th;
                    }
                    executorService = (ExecutorService) r5;
                    if (executorService != ForkJoinPool.commonPool() || (zIsTerminated = executorService.isTerminated())) {
                        throw th;
                    }
                    executorService.shutdown();
                    boolean z3 = false;
                    while (!zIsTerminated) {
                        try {
                            zIsTerminated = executorService.awaitTermination(j, timeUnit);
                        } catch (InterruptedException unused2) {
                            if (!z3) {
                                executorService.shutdownNow();
                                z3 = true;
                            }
                        }
                    }
                    if (!z3) {
                        throw th;
                    }
                    Thread.currentThread().interrupt();
                    throw th;
                }
                i2 = integer;
                m10961w(xmlResourceParser);
                integer = i2;
                integer2 = integer2;
                string5 = string5;
                i = 2;
                i3 = 0;
                i4 = 3;
            }
        }
        int i10 = integer2;
        String str = string5;
        int i11 = integer;
        if (!arrayList2.isEmpty()) {
            return new p51(arrayList2, i11, i10, str);
        }
        if (string3 == null) {
            C0522cg.m1952l("The provider font XML requires query attribute or fallback children.");
            return null;
        }
        arrayList2.add(new f51(string, string2, string3, listM10958t, null, null));
        if (string4 != null) {
            arrayList2.add(new f51(string, string2, string4, listM10958t, null, null));
        }
        return new p51(arrayList2, i11, i10, str);
    }

    /* JADX INFO: renamed from: q */
    public static PorterDuff.Mode m10955q(int i) {
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        if (i == 3) {
            return PorterDuff.Mode.SRC_OVER;
        }
        if (i != 5) {
            if (i == 9) {
                return PorterDuff.Mode.SRC_ATOP;
            }
            switch (i) {
                case 14:
                    return PorterDuff.Mode.MULTIPLY;
                case 15:
                    return PorterDuff.Mode.SCREEN;
                case 16:
                    return PorterDuff.Mode.ADD;
            }
        }
        return mode;
    }

    /* JADX INFO: renamed from: r */
    public static jl2 m10956r(MappedByteBuffer mappedByteBuffer) throws IOException {
        long j;
        ByteBuffer byteBufferDuplicate = mappedByteBuffer.duplicate();
        byteBufferDuplicate.order(ByteOrder.BIG_ENDIAN);
        byteBufferDuplicate.position(byteBufferDuplicate.position() + 4);
        int i = byteBufferDuplicate.getShort() & 65535;
        if (i > 100) {
            gu0.m4318i("Cannot read metadata.");
            return null;
        }
        byteBufferDuplicate.position(byteBufferDuplicate.position() + 6);
        int i2 = 0;
        while (true) {
            if (i2 >= i) {
                j = -1;
                break;
            }
            int i3 = byteBufferDuplicate.getInt();
            byteBufferDuplicate.position(byteBufferDuplicate.position() + 4);
            j = ((long) byteBufferDuplicate.getInt()) & KeyboardMap.kValueMask;
            byteBufferDuplicate.position(byteBufferDuplicate.position() + 4);
            if (1835365473 == i3) {
                break;
            }
            i2++;
        }
        if (j != -1) {
            byteBufferDuplicate.position(byteBufferDuplicate.position() + ((int) (j - ((long) byteBufferDuplicate.position()))));
            byteBufferDuplicate.position(byteBufferDuplicate.position() + 12);
            long j2 = ((long) byteBufferDuplicate.getInt()) & KeyboardMap.kValueMask;
            for (int i4 = 0; i4 < j2; i4++) {
                int i5 = byteBufferDuplicate.getInt();
                long j3 = ((long) byteBufferDuplicate.getInt()) & KeyboardMap.kValueMask;
                byteBufferDuplicate.getInt();
                if (1164798569 == i5 || 1701669481 == i5) {
                    byteBufferDuplicate.position((int) (j3 + j));
                    jl2 jl2Var = new jl2();
                    byteBufferDuplicate.order(ByteOrder.LITTLE_ENDIAN);
                    int iPosition = byteBufferDuplicate.position() + byteBufferDuplicate.getInt(byteBufferDuplicate.position());
                    jl2Var.f15436d = byteBufferDuplicate;
                    jl2Var.f15433a = iPosition;
                    int i6 = iPosition - byteBufferDuplicate.getInt(iPosition);
                    jl2Var.f15434b = i6;
                    jl2Var.f15435c = ((ByteBuffer) jl2Var.f15436d).getShort(i6);
                    return jl2Var;
                }
            }
        }
        gu0.m4318i("Cannot read metadata.");
        return null;
    }

    /* JADX INFO: renamed from: s */
    public static final byte[] m10957s(InputStream inputStream) throws IOException {
        inputStream.getClass();
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(Math.max(8192, inputStream.available()));
        m10949j(inputStream, byteArrayOutputStream, 8192);
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        byteArray.getClass();
        return byteArray;
    }

    /* JADX INFO: renamed from: t */
    public static List m10958t(Resources resources, int i) {
        if (i == 0) {
            return Collections.EMPTY_LIST;
        }
        TypedArray typedArrayObtainTypedArray = resources.obtainTypedArray(i);
        try {
            if (typedArrayObtainTypedArray.length() == 0) {
                return Collections.EMPTY_LIST;
            }
            ArrayList arrayList = new ArrayList();
            if (typedArrayObtainTypedArray.getType(0) == 1) {
                for (int i2 = 0; i2 < typedArrayObtainTypedArray.length(); i2++) {
                    int resourceId = typedArrayObtainTypedArray.getResourceId(i2, 0);
                    if (resourceId != 0) {
                        String[] stringArray = resources.getStringArray(resourceId);
                        ArrayList arrayList2 = new ArrayList();
                        for (String str : stringArray) {
                            arrayList2.add(Base64.decode(str, 0));
                        }
                        arrayList.add(arrayList2);
                    }
                }
            } else {
                String[] stringArray2 = resources.getStringArray(i);
                ArrayList arrayList3 = new ArrayList();
                for (String str2 : stringArray2) {
                    arrayList3.add(Base64.decode(str2, 0));
                }
                arrayList.add(arrayList3);
            }
            return arrayList;
        } finally {
            typedArrayObtainTypedArray.recycle();
        }
    }

    /* JADX INFO: renamed from: u */
    public static List m10959u(List list) {
        if (list instanceof ir1) {
            return ((ir1) list).mo4270s();
        }
        if (list instanceof b92) {
            return ((b92) list).f1386a;
        }
        return list instanceof RandomAccess ? new z82(list) : new b92(list);
    }

    /* JADX INFO: renamed from: v */
    public static void m10960v(View view, CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 26) {
            jj4.m6524a(view, charSequence);
            return;
        }
        lj4 lj4Var = lj4.f9987z;
        if (lj4Var != null && lj4Var.f9988a == view) {
            lj4.m7256b(null);
        }
        if (!TextUtils.isEmpty(charSequence)) {
            new lj4(view, charSequence);
            return;
        }
        lj4 lj4Var2 = lj4.f9986A;
        if (lj4Var2 != null && lj4Var2.f9988a == view) {
            lj4Var2.m7257a();
        }
        view.setOnLongClickListener(null);
        view.setLongClickable(false);
        view.setOnHoverListener(null);
    }

    /* JADX INFO: renamed from: w */
    public static void m10961w(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        int i = 1;
        while (i > 0) {
            int next = xmlPullParser.next();
            if (next == 2) {
                i++;
            } else if (next == 3) {
                i--;
            }
        }
    }

    /* JADX INFO: renamed from: x */
    public static cy1 m10962x(ey1 ey1Var, int i) {
        ey1Var.getClass();
        boolean z = i > 0;
        Integer numValueOf = Integer.valueOf(i);
        if (!z) {
            throw new IllegalArgumentException("Step must be positive, was: " + numValueOf + '.');
        }
        by1 by1Var = cy1.Companion;
        int i2 = ey1Var.f3315a;
        int i3 = ey1Var.f3316b;
        if (ey1Var.f3317c <= 0) {
            i = -i;
        }
        by1Var.getClass();
        return new cy1(i2, i3, i);
    }

    /* JADX INFO: renamed from: y */
    public static AbstractList m10963y(List list, x91 x91Var) {
        return list instanceof RandomAccess ? new d92(list, x91Var) : new e92(list, x91Var);
    }

    /* JADX INFO: renamed from: z */
    public static ey1 m10964z(int i, int i2) {
        if (i2 > Integer.MIN_VALUE) {
            return new ey1(i, i2 - 1, 1);
        }
        ey1.Companion.getClass();
        return ey1.f4665d;
    }

    /* JADX INFO: renamed from: l */
    public abstract void mo8932l(w04 w04Var, float f, float f2);
}
