package p000;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.google.android.gms.common.api.Status;
import com.onesignal.common.AndroidUtils;
import io.ktor.sse.ServerSentEventKt;
import java.io.EOFException;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.security.GeneralSecurityException;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.logging.Level;
import kotlin.AbstractC2425a;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class g36 {

    /* JADX INFO: renamed from: a */
    public static final C2956wf f5581a = new C2956wf("io.grpc.internal.GrpcAttributes.securityLevel");

    /* JADX INFO: renamed from: b */
    public static final C2956wf f5582b = new C2956wf("io.grpc.internal.GrpcAttributes.clientEagAttrs");

    /* JADX INFO: renamed from: c */
    public static final Object f5583c = new Object();

    /* JADX INFO: renamed from: d */
    public static final k46 f5584d = new k46(mq5.class, new bp5(11));

    /* JADX INFO: renamed from: e */
    public static final g46 f5585e = new g46("type.googleapis.com/google.crypto.tink.KmsEnvelopeAeadKey", new dp5(12));

    /* JADX INFO: renamed from: f */
    public static final u26 f5586f = new u26(nq5.class, new fp5(11));

    /* JADX INFO: renamed from: g */
    public static final n26 f5587g = new n26("type.googleapis.com/google.crypto.tink.KmsEnvelopeAeadKey", new bp5(13));

    /* JADX INFO: renamed from: h */
    public static final Object f5588h = new Object();

    /* JADX INFO: renamed from: i */
    public static Thread f5589i;

    /* JADX INFO: renamed from: j */
    public static volatile Handler f5590j;

    /* JADX INFO: renamed from: k */
    public static Field f5591k;

    /* JADX INFO: renamed from: l */
    public static boolean f5592l;

    /* JADX INFO: renamed from: m */
    public static Class f5593m;

    /* JADX INFO: renamed from: n */
    public static boolean f5594n;

    /* JADX INFO: renamed from: o */
    public static Field f5595o;

    /* JADX INFO: renamed from: p */
    public static boolean f5596p;

    /* JADX INFO: renamed from: q */
    public static Field f5597q;

    /* JADX INFO: renamed from: r */
    public static boolean f5598r;

    /* JADX INFO: renamed from: s */
    public static Boolean f5599s;

    /* JADX INFO: renamed from: A */
    public static Handler m4012A() {
        if (f5590j == null) {
            synchronized (f5588h) {
                try {
                    if (f5590j == null) {
                        f5590j = new Handler(Looper.getMainLooper());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f5590j;
    }

    /* JADX INFO: renamed from: B */
    public static bf6 m4013B(mq5 mq5Var) throws GeneralSecurityException {
        try {
            od6 od6VarM8038v = od6.m8038v(jd1.m6442n0(mq5Var.f10745d), hh5.f6619a);
            af6 af6VarM1448x = bf6.m1448x();
            String str = mq5Var.f10743b;
            af6VarM1448x.m6826e();
            bf6.m1446v((bf6) af6VarM1448x.f9243b, str);
            af6VarM1448x.m6826e();
            bf6.m1447w((bf6) af6VarM1448x.f9243b, od6VarM8038v);
            return (bf6) af6VarM1448x.m6825d();
        } catch (th5 e) {
            throw new GeneralSecurityException("Parsing KmsEnvelopeAeadKeyFormat failed: ", e);
        }
    }

    /* JADX INFO: renamed from: E */
    public static final void m4014E(Level level, Executor executor, Exception exc, String str, Object... objArr) {
        RunnableC2679q runnableC2679q = new RunnableC2679q(level, exc, str, objArr, 10, false);
        int i = ad6.f221a;
        executor.execute(new uk0(new bm3(), fb6.m3591a(), runnableC2679q, 24, false));
    }

    /* JADX INFO: renamed from: a */
    public static h12 m4015a() {
        return new h12(null);
    }

    /* JADX INFO: renamed from: b */
    public static final lb2 m4016b(nm1 nm1Var, gm1 gm1Var, lm1 lm1Var) {
        cd2.f2184a.getClass();
        nm1Var.getClass();
        gm1Var.getClass();
        nc2 nc2Var = new nc2(gm1Var, new dc2(nm1Var), new bc2(nm1Var));
        lm1Var.getClass();
        return new lb2(nc2Var, lm1Var);
    }

    /* JADX INFO: renamed from: c */
    public static void m4017c(fa0 fa0Var) {
        f12 f12Var = (f12) fa0Var.get(xp0.f19105d);
        if (f12Var != null) {
            f12Var.cancel(null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00af  */
    /* JADX INFO: renamed from: d */
    public static final r42 m4018d(Class cls, r42... r42VarArr) throws IllegalAccessException, InvocationTargetException {
        Object obj;
        r42 r42Var;
        Class<?> cls2;
        Object obj2;
        r42 r42VarM4026l;
        Field field;
        dx3 dx3Var;
        if (cls.isEnum() && cls.getAnnotation(dx3.class) == null && cls.getAnnotation(zd3.class) == null) {
            Object[] enumConstants = cls.getEnumConstants();
            String canonicalName = cls.getCanonicalName();
            canonicalName.getClass();
            enumConstants.getClass();
            return new js0(canonicalName, (Enum[]) enumConstants);
        }
        r42[] r42VarArr2 = (r42[]) Arrays.copyOf(r42VarArr, r42VarArr.length);
        try {
            Field declaredField = cls.getDeclaredField("Companion");
            declaredField.setAccessible(true);
            obj = declaredField.get(null);
        } catch (Throwable unused) {
            obj = null;
        }
        r42 r42VarM4026l2 = obj == null ? null : m4026l(obj, (r42[]) Arrays.copyOf(r42VarArr2, r42VarArr2.length));
        if (r42VarM4026l2 != null) {
            return r42VarM4026l2;
        }
        String canonicalName2 = cls.getCanonicalName();
        if (canonicalName2 == null || v74.m10604R0(canonicalName2, "java.", false) || v74.m10604R0(canonicalName2, "kotlin.", false)) {
            r42Var = null;
        } else {
            Field[] declaredFields = cls.getDeclaredFields();
            declaredFields.getClass();
            int length = declaredFields.length;
            Field field2 = null;
            int i = 0;
            boolean z = false;
            while (true) {
                if (i >= length) {
                    if (!z) {
                        break;
                    }
                    break;
                }
                Field field3 = declaredFields[i];
                if (nz1.m7903b(field3.getName(), "INSTANCE") && nz1.m7903b(field3.getType(), cls) && Modifier.isStatic(field3.getModifiers())) {
                    if (!z) {
                        z = true;
                        field2 = field3;
                    }
                }
                i++;
                field2 = null;
                break;
            }
            if (field2 == null) {
                r42Var = null;
            } else {
                Object obj3 = field2.get(null);
                Method[] methods = cls.getMethods();
                methods.getClass();
                int length2 = methods.length;
                Method method = null;
                int i2 = 0;
                boolean z2 = false;
                while (true) {
                    if (i2 >= length2) {
                        if (!z2) {
                            break;
                        }
                        break;
                    }
                    Method method2 = methods[i2];
                    if (nz1.m7903b(method2.getName(), "serializer")) {
                        Class<?>[] parameterTypes = method2.getParameterTypes();
                        parameterTypes.getClass();
                        if (parameterTypes.length == 0 && nz1.m7903b(method2.getReturnType(), r42.class)) {
                            if (!z2) {
                                z2 = true;
                                method = method2;
                            }
                        }
                    }
                    i2++;
                    method = null;
                    break;
                }
                if (method == null) {
                    r42Var = null;
                } else {
                    Object objInvoke = method.invoke(obj3, null);
                    if (objInvoke instanceof r42) {
                        r42Var = (r42) objInvoke;
                    } else {
                        r42Var = null;
                    }
                }
            }
        }
        if (r42Var != null) {
            return r42Var;
        }
        r42[] r42VarArr3 = (r42[]) Arrays.copyOf(r42VarArr, r42VarArr.length);
        Class<?>[] declaredClasses = cls.getDeclaredClasses();
        declaredClasses.getClass();
        int length3 = declaredClasses.length;
        int i3 = 0;
        while (true) {
            if (i3 >= length3) {
                cls2 = null;
                break;
            }
            cls2 = declaredClasses[i3];
            if (cls2.getAnnotation(nr2.class) != null) {
                break;
            }
            i3++;
        }
        if (cls2 == null) {
            obj2 = null;
        } else {
            try {
                Field declaredField2 = cls.getDeclaredField(cls2.getSimpleName());
                declaredField2.setAccessible(true);
                obj2 = declaredField2.get(null);
            } catch (Throwable unused2) {
                obj2 = null;
            }
        }
        if (obj2 == null || (r42VarM4026l = m4026l(obj2, (r42[]) Arrays.copyOf(r42VarArr3, r42VarArr3.length))) == null) {
            try {
                Class<?>[] declaredClasses2 = cls.getDeclaredClasses();
                declaredClasses2.getClass();
                int length4 = declaredClasses2.length;
                Class<?> cls3 = null;
                int i4 = 0;
                boolean z3 = false;
                while (true) {
                    if (i4 < length4) {
                        Class<?> cls4 = declaredClasses2[i4];
                        if (cls4.getSimpleName().equals("$serializer")) {
                            if (!z3) {
                                z3 = true;
                                cls3 = cls4;
                            }
                        }
                        i4++;
                    } else if (!z3) {
                    }
                    cls3 = null;
                    break;
                }
                Object obj4 = (cls3 == null || (field = cls3.getField("INSTANCE")) == null) ? null : field.get(null);
                r42VarM4026l = obj4 instanceof r42 ? (r42) obj4 : null;
            } catch (NoSuchFieldException unused3) {
            }
        }
        if (r42VarM4026l != null) {
            return r42VarM4026l;
        }
        if (cls.getAnnotation(zd3.class) == null && ((dx3Var = (dx3) cls.getAnnotation(dx3.class)) == null || !fm3.m3701a(dx3Var.with()).equals(fm3.m3701a(be3.class)))) {
            return null;
        }
        return new be3(fm3.m3701a(cls));
    }

    /* JADX INFO: renamed from: e */
    public static final void m4019e(fa0 fa0Var) {
        f12 f12Var = (f12) fa0Var.get(xp0.f19105d);
        if (f12Var != null && !f12Var.isActive()) {
            throw f12Var.getCancellationException();
        }
    }

    /* JADX INFO: renamed from: f */
    public static void m4020f(Bundle bundle, String str) {
        if (bundle.containsKey(str)) {
            return;
        }
        C0522cg.m1952l("Bundle must contain ".concat(str));
    }

    /* JADX INFO: renamed from: g */
    public static Set m4021g() {
        try {
            Object objInvoke = Class.forName("android.text.EmojiConsistency").getMethod("getEmojiConsistencySet", null).invoke(null, null);
            if (objInvoke == null) {
                return Collections.EMPTY_SET;
            }
            Set set = (Set) objInvoke;
            Iterator it = set.iterator();
            while (it.hasNext()) {
                if (!(it.next() instanceof int[])) {
                    return Collections.EMPTY_SET;
                }
            }
            return set;
        } catch (Throwable unused) {
            return Collections.EMPTY_SET;
        }
    }

    /* JADX INFO: renamed from: h */
    public static final f12 m4022h(fa0 fa0Var) {
        f12 f12Var = (f12) fa0Var.get(xp0.f19105d);
        if (f12Var != null) {
            return f12Var;
        }
        ff0.m3611f(fa0Var, "Current context doesn't contain Job in it: ");
        return null;
    }

    /* JADX INFO: renamed from: i */
    public static final void m4023i(fa0 fa0Var, Throwable th) {
        Throwable runtimeException;
        Iterator it = ka0.f9042a.iterator();
        while (it.hasNext()) {
            try {
                ((ja0) it.next()).handleException(fa0Var, th);
            } catch (Throwable th2) {
                if (th == th2) {
                    runtimeException = th;
                } else {
                    runtimeException = new RuntimeException("Exception while trying to handle coroutine exception", th2);
                    dc0.m2966G(runtimeException, th);
                }
                Thread threadCurrentThread = Thread.currentThread();
                threadCurrentThread.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread, runtimeException);
            }
        }
        try {
            dc0.m2966G(th, new mm0(fa0Var));
        } catch (Throwable unused) {
        }
        Thread threadCurrentThread2 = Thread.currentThread();
        try {
            threadCurrentThread2.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread2, th);
        } catch (Throwable unused2) {
        }
    }

    /* JADX INFO: renamed from: j */
    public static int m4024j(int i) {
        if (i == 1) {
            return 0;
        }
        if (i == 2) {
            return 1;
        }
        if (i == 4) {
            return 2;
        }
        if (i == 8) {
            return 3;
        }
        if (i == 16) {
            return 4;
        }
        if (i == 32) {
            return 5;
        }
        if (i == 64) {
            return 6;
        }
        if (i == 128) {
            return 7;
        }
        if (i == 256) {
            return 8;
        }
        if (i == 512) {
            return 9;
        }
        C0522cg.m1952l(n32.m7629e(i, "type needs to be >= FIRST and <= LAST, type="));
        return 0;
    }

    /* JADX INFO: renamed from: k */
    public static final on0 m4025k(f12 f12Var, boolean z, t12 t12Var) {
        return f12Var instanceof c22 ? ((c22) f12Var).m1800x(z, t12Var) : f12Var.invokeOnCompletion(t12Var.mo3502i(), z, new r12(1, t12Var, t12.class, "invoke", "invoke(Ljava/lang/Throwable;)V", 0));
    }

    /* JADX INFO: renamed from: l */
    public static final r42 m4026l(Object obj, r42... r42VarArr) throws IllegalAccessException, InvocationTargetException {
        Class[] clsArr;
        try {
            if (r42VarArr.length == 0) {
                clsArr = new Class[0];
            } else {
                int length = r42VarArr.length;
                Class[] clsArr2 = new Class[length];
                for (int i = 0; i < length; i++) {
                    clsArr2[i] = r42.class;
                }
                clsArr = clsArr2;
            }
            Object objInvoke = obj.getClass().getDeclaredMethod("serializer", (Class[]) Arrays.copyOf(clsArr, clsArr.length)).invoke(obj, Arrays.copyOf(r42VarArr, r42VarArr.length));
            if (objInvoke instanceof r42) {
                return (r42) objInvoke;
            }
            return null;
        } catch (NoSuchMethodException unused) {
            return null;
        } catch (InvocationTargetException e) {
            Throwable cause = e.getCause();
            if (cause == null) {
                throw e;
            }
            String message = cause.getMessage();
            if (message == null) {
                message = e.getMessage();
            }
            throw new InvocationTargetException(cause, message);
        }
    }

    /* JADX INFO: renamed from: m */
    public static final boolean m4027m(fa0 fa0Var) {
        f12 f12Var = (f12) fa0Var.get(xp0.f19105d);
        if (f12Var != null) {
            return f12Var.isActive();
        }
        return true;
    }

    /* JADX INFO: renamed from: n */
    public static final byte[] m4028n(i44 i44Var) {
        i44Var.getClass();
        return m4030p(i44Var, -1);
    }

    /* JADX INFO: renamed from: o */
    public static final byte[] m4029o(i44 i44Var, int i) {
        i44Var.getClass();
        long j = i;
        if (j >= 0) {
            return m4030p(i44Var, i);
        }
        C0522cg.m1951k(n32.m7631g(j, "byteCount (", ") < 0"));
        return null;
    }

    /* JADX INFO: renamed from: p */
    public static final byte[] m4030p(i44 i44Var, int i) throws EOFException {
        if (i == -1) {
            for (long j = 2147483647L; i44Var.mo4808a().f14975c < 2147483647L && i44Var.request(j); j *= 2) {
            }
            if (i44Var.mo4808a().f14975c >= 2147483647L) {
                throw new IllegalStateException(("Can't create an array of size " + i44Var.mo4808a().f14975c).toString());
            }
            i = (int) i44Var.mo4808a().f14975c;
        } else {
            i44Var.mo4809d(i);
        }
        byte[] bArr = new byte[i];
        m4031q(i44Var.mo4808a(), bArr, 0, i);
        return bArr;
    }

    /* JADX INFO: renamed from: q */
    public static final void m4031q(i44 i44Var, byte[] bArr, int i, int i2) throws EOFException {
        i44Var.getClass();
        bArr.getClass();
        nz1.m7906e(bArr.length, i, i2);
        int i3 = i;
        while (i3 < i2) {
            int iMo4806D = i44Var.mo4806D(bArr, i3, i2);
            if (iMo4806D == -1) {
                throw new EOFException("Source exhausted before reading " + (i2 - i) + " bytes. Only " + iMo4806D + " bytes were read.");
            }
            i3 += iMo4806D;
        }
    }

    /* JADX INFO: renamed from: r */
    public static final C2953wc m4032r(String str, e60 e60Var, lo1 lo1Var) {
        e60Var.getClass();
        lo1Var.getClass();
        String str2 = (str == null || im4.m4997p(str, "initialize: appId")) ? null : str;
        Map map = e60Var.f5136c;
        boolean z = true;
        if (str2 != null) {
            if (map.containsKey("appId") && nz1.m7903b(e60Var.getAppId(), str2)) {
                z = false;
            }
            return new C2953wc(str2, z, false);
        }
        if (map.containsKey("appId")) {
            return new C2953wc(e60Var.getAppId(), false, false);
        }
        String strM6409N = jd1.m6409N("GT_APP_ID", lo1Var);
        if (strM6409N != null) {
            return new C2953wc(strM6409N, true, false);
        }
        return str != null ? new C2953wc(str, true, false) : new C2953wc(null, false, true);
    }

    /* JADX INFO: renamed from: s */
    public static final void m4033s(l91 l91Var) {
        AndroidUtils.f3031a.getClass();
        if (AndroidUtils.m2597g()) {
            l91Var.invoke();
        } else {
            new Handler(Looper.getMainLooper()).post(new gh1(l91Var, 0));
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: u */
    public static final Object m4035u(fa0 fa0Var, Object obj, Object obj2, ba1 ba1Var, Continuation continuation) throws Throwable {
        C2767rw c2767rw;
        Object objM8083f0;
        Object objInvoke;
        if (continuation instanceof C2767rw) {
            c2767rw = (C2767rw) continuation;
            int i = c2767rw.f15048e;
            if ((i & Integer.MIN_VALUE) != 0) {
                c2767rw.f15048e = i - Integer.MIN_VALUE;
            } else {
                c2767rw = new C2767rw(continuation);
            }
        } else {
            c2767rw = new C2767rw(continuation);
        }
        Object obj3 = c2767rw.f15047d;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = c2767rw.f15048e;
        if (i2 != 0) {
            if (i2 != 1) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            Object obj4 = c2767rw.f15046c;
            fa0 fa0Var2 = c2767rw.f15045b;
            try {
                AbstractC2425a.m6890b(obj3);
                objM8083f0 = obj4;
                fa0Var = fa0Var2;
                AbstractC2606oe.m8067V(fa0Var, objM8083f0);
                return obj3;
            } catch (Throwable th) {
                objM8083f0 = obj4;
                fa0Var = fa0Var2;
                th = th;
                AbstractC2606oe.m8067V(fa0Var, objM8083f0);
                throw th;
            }
        }
        AbstractC2425a.m6890b(obj3);
        objM8083f0 = AbstractC2606oe.m8083f0(fa0Var, obj2);
        try {
            c2767rw.f15044a = obj;
            c2767rw.f15045b = fa0Var;
            c2767rw.f15046c = objM8083f0;
            c2767rw.f15048e = 1;
            i54 i54Var = new i54(c2767rw, fa0Var);
            if (ba1Var == null) {
                objInvoke = uz1.wrapWithContinuationImpl(ba1Var, obj, i54Var);
            } else {
                im4.m4988g(2, ba1Var);
                objInvoke = ba1Var.invoke(obj, i54Var);
            }
            obj3 = objInvoke;
            vz1.getCOROUTINE_SUSPENDED();
            if (obj3 == coroutine_suspended) {
                return coroutine_suspended;
            }
            AbstractC2606oe.m8067V(fa0Var, objM8083f0);
            return obj3;
        } catch (Throwable th2) {
            th = th2;
            AbstractC2606oe.m8067V(fa0Var, objM8083f0);
            throw th;
        }
    }

    /* JADX INFO: renamed from: w */
    public static Status m4036w(String str) {
        String str2;
        if (TextUtils.isEmpty(str)) {
            return new Status(17499, null, null, null);
        }
        String[] strArrSplit = str.split(ServerSentEventKt.COLON, 2);
        strArrSplit[0] = strArrSplit[0].trim();
        if (strArrSplit.length > 1 && (str2 = strArrSplit[1]) != null) {
            strArrSplit[1] = str2.trim();
        }
        List listAsList = Arrays.asList(strArrSplit);
        return listAsList.size() > 1 ? m4037x((String) listAsList.get(0), (String) listAsList.get(1)) : m4037x((String) listAsList.get(0), null);
    }

    /* JADX INFO: renamed from: x */
    public static Status m4037x(String str, String str2) {
        int i;
        str.getClass();
        switch (str) {
            case "USER_CANCELLED":
                i = 18001;
                break;
            case "INVALID_RECIPIENT_EMAIL":
                i = 17033;
                break;
            case "WEB_CONTEXT_ALREADY_PRESENTED":
                i = 17057;
                break;
            case "INTERNAL_SUCCESS_SIGN_OUT":
                i = 17091;
                break;
            case "INVALID_IDP_RESPONSE":
            case "INVALID_LOGIN_CREDENTIALS":
            case "INVALID_PENDING_TOKEN":
                i = 17004;
                break;
            case "DYNAMIC_LINK_NOT_ACTIVATED":
                i = 17068;
                break;
            case "QUOTA_EXCEEDED":
                i = 17052;
                break;
            case "WEB_NETWORK_REQUEST_FAILED":
                i = 17061;
                break;
            case "INVALID_RECAPTCHA_VERSION":
                i = 17206;
                break;
            case "RECAPTCHA_NOT_ENABLED":
                i = 17200;
                break;
            case "EXPIRED_OOB_CODE":
                i = 17029;
                break;
            case "UNAUTHORIZED_DOMAIN":
                i = 17038;
                break;
            case "INVALID_OOB_CODE":
                i = 17030;
                break;
            case "MISSING_EMAIL":
                i = 17034;
                break;
            case "INVALID_CODE":
                i = 17044;
                break;
            case "INVALID_HOSTING_LINK_DOMAIN":
                i = 17214;
                break;
            case "TOKEN_EXPIRED":
                i = 17021;
                break;
            case "INVALID_TENANT_ID":
                i = 17079;
                break;
            case "ALTERNATE_CLIENT_IDENTIFIER_REQUIRED":
                i = 18002;
                break;
            case "INVALID_SESSION_INFO":
                i = 17046;
                break;
            case "SECOND_FACTOR_EXISTS":
                i = 17087;
                break;
            case "INVALID_EMAIL":
            case "INVALID_IDENTIFIER":
                i = 17008;
                break;
            case "ADMIN_ONLY_OPERATION":
                i = 17085;
                break;
            case "MISSING_OR_INVALID_NONCE":
                i = 17094;
                break;
            case "INVALID_CERT_HASH":
                i = 17064;
                break;
            case "NO_SUCH_PROVIDER":
                i = 17016;
                break;
            case "MFA_ENROLLMENT_NOT_FOUND":
                i = 17084;
                break;
            case "MISSING_PASSWORD":
                i = 17035;
                break;
            case "CREDENTIAL_TOO_OLD_LOGIN_AGAIN":
                i = 17014;
                break;
            case "TIMEOUT":
            case "<<Network Error>>":
                i = 17020;
                break;
            case "INVALID_REQ_TYPE":
                i = 17207;
                break;
            case "INVALID_RECAPTCHA_ACTION":
                i = 17203;
                break;
            case "OPERATION_NOT_ALLOWED":
            case "PASSWORD_LOGIN_DISABLED":
                i = 17006;
                break;
            case "WEB_INTERNAL_ERROR":
                i = 17062;
                break;
            case "SECOND_FACTOR_LIMIT_EXCEEDED":
                i = 17088;
                break;
            case "MISSING_MFA_ENROLLMENT_ID":
                i = 17082;
                break;
            case "USER_NOT_FOUND":
            case "EMAIL_NOT_FOUND":
                i = 17011;
                break;
            case "CAPTCHA_CHECK_FAILED":
                i = 17056;
                break;
            case "WEAK_PASSWORD":
                i = 17026;
                break;
            case "UNSUPPORTED_FIRST_FACTOR":
                i = 17089;
                break;
            case "INVALID_SENDER":
                i = 17032;
                break;
            case "MISSING_PHONE_NUMBER":
                i = 17041;
                break;
            case "INVALID_DYNAMIC_LINK_DOMAIN":
                i = 17074;
                break;
            case "MISSING_MFA_PENDING_CREDENTIAL":
                i = 17081;
                break;
            case "UNSUPPORTED_PASSTHROUGH_OPERATION":
                i = 17095;
                break;
            case "EMAIL_EXISTS":
                i = 17007;
                break;
            case "INVALID_ID_TOKEN":
                i = 17017;
                break;
            case "WEB_STORAGE_UNSUPPORTED":
                i = 17065;
                break;
            case "MISSING_CLIENT_TYPE":
                i = 17204;
                break;
            case "MISSING_RECAPTCHA_VERSION":
                i = 17205;
                break;
            case "UNVERIFIED_EMAIL":
                i = 17086;
                break;
            case "REJECTED_CREDENTIAL":
                i = 17075;
                break;
            case "INVALID_MFA_PENDING_CREDENTIAL":
                i = 17083;
                break;
            case "INVALID_VERIFICATION_PROOF":
                i = 17049;
                break;
            case "INVALID_PROVIDER_ID":
                i = 17071;
                break;
            case "CREDENTIAL_MISMATCH":
                i = 17002;
                break;
            case "WEB_CONTEXT_CANCELED":
                i = 17058;
                break;
            case "REQUIRES_SECOND_FACTOR_AUTH":
                i = 17078;
                break;
            case "MISSING_CLIENT_IDENTIFIER":
                i = 17093;
                break;
            case "INVALID_MESSAGE_PAYLOAD":
                i = 17031;
                break;
            case "RESET_PASSWORD_EXCEED_LIMIT":
            case "TOO_MANY_ATTEMPTS_TRY_LATER":
                i = 17010;
                break;
            case "INVALID_CUSTOM_TOKEN":
                i = 17000;
                break;
            case "INVALID_PASSWORD":
                i = 17009;
                break;
            case "INVALID_RECAPTCHA_TOKEN":
                i = 17202;
                break;
            case "SESSION_EXPIRED":
                i = 17051;
                break;
            case "MISSING_CODE":
                i = 17043;
                break;
            case "FEDERATED_USER_ID_ALREADY_LINKED":
                i = 17025;
                break;
            case "MISSING_RECAPTCHA_TOKEN":
                i = 17201;
                break;
            case "USER_DISABLED":
                i = 17005;
                break;
            case "INVALID_PHONE_NUMBER":
                i = 17042;
                break;
            case "INVALID_APP_CREDENTIAL":
                i = 17028;
                break;
            case "MISSING_CONTINUE_URI":
                i = 17040;
                break;
            case "MISSING_SESSION_INFO":
                i = 17045;
                break;
            case "EMAIL_CHANGE_NEEDS_VERIFICATION":
                i = 17090;
                break;
            case "UNSUPPORTED_TENANT_OPERATION":
                i = 17073;
                break;
            default:
                i = 17499;
                break;
        }
        if (i == 17499) {
            return str2 != null ? new Status(i, ba0.m1375n(str, ServerSentEventKt.COLON, str2), null, null) : new Status(i, str, null, null);
        }
        return new Status(i, str2, null, null);
    }

    /* JADX INFO: renamed from: y */
    public static mq5 m4038y(bf6 bf6Var, xm5 xm5Var) throws GeneralSecurityException {
        zm5 zm5Var;
        po5 po5Var = po5.f13577y;
        zm5 zm5Var2 = zm5.f20630E;
        zm5 zm5Var3 = zm5.f20629D;
        zm5 zm5Var4 = zm5.f20628C;
        zm5 zm5Var5 = zm5.f20626A;
        zm5 zm5Var6 = zm5.f20627B;
        zm5 zm5Var7 = zm5.f20642z;
        md6 md6VarM8036t = od6.m8036t();
        md6VarM8036t.m7469g(bf6Var.m1450t().m8045C());
        md6VarM8036t.m7470h(bf6Var.m1450t().m8044B());
        md6VarM8036t.m7471i(4);
        um5 um5VarM6432i0 = jd1.m6432i0(((od6) md6VarM8036t.m6825d()).m9843c());
        if (um5VarM6432i0 instanceof gp5) {
            zm5Var = zm5Var7;
        } else if (um5VarM6432i0 instanceof pp5) {
            zm5Var = zm5Var6;
        } else if (um5VarM6432i0 instanceof wr5) {
            zm5Var = zm5Var5;
        } else if (um5VarM6432i0 instanceof ro5) {
            zm5Var = zm5Var4;
        } else if (um5VarM6432i0 instanceof yo5) {
            zm5Var = zm5Var3;
        } else {
            if (!(um5VarM6432i0 instanceof mp5)) {
                throw new GeneralSecurityException("Unsupported DEK parameters when parsing ".concat(String.valueOf(um5VarM6432i0)));
            }
            zm5Var = zm5Var2;
        }
        if (xm5Var.equals(xm5.f19065c)) {
            po5Var = po5.f13576x;
        } else if (xm5Var != xm5.f19067e) {
            throw new GeneralSecurityException("Unable to parse OutputPrefixType: ".concat(String.valueOf(xm5Var)));
        }
        String strM1451z = bf6Var.m1451z();
        go5 go5Var = (go5) um5VarM6432i0;
        if (strM1451z == null) {
            nl5.m7797e("kekUri must be set");
            return null;
        }
        if (go5Var.mo2830a()) {
            nl5.m7797e("dekParametersForNewKeys must not have ID Requirements");
            return null;
        }
        if ((zm5Var == zm5Var7 && (go5Var instanceof gp5)) || ((zm5Var == zm5Var6 && (go5Var instanceof pp5)) || ((zm5Var == zm5Var5 && (go5Var instanceof wr5)) || ((zm5Var == zm5Var4 && (go5Var instanceof ro5)) || ((zm5Var == zm5Var3 && (go5Var instanceof yo5)) || (zm5Var == zm5Var2 && (go5Var instanceof mp5))))))) {
            return new mq5(po5Var, strM1451z, zm5Var, go5Var);
        }
        throw new GeneralSecurityException(vc4.m10664q("Cannot use parsing strategy ", zm5Var.f20644b, " when new keys are picked according to ", String.valueOf(go5Var), "."));
    }

    /* JADX INFO: renamed from: z */
    public static boolean m4039z(Thread thread) {
        if (f5589i == null) {
            f5589i = Looper.getMainLooper().getThread();
        }
        return thread == f5589i;
    }

    /* JADX INFO: renamed from: C */
    public abstract if6 mo4040C(int i);

    /* JADX INFO: renamed from: D */
    public abstract Object mo4041D(int i);

    /* JADX INFO: renamed from: F */
    public abstract Object mo4042F(if6 if6Var);

    /* JADX INFO: renamed from: v */
    public abstract int mo4043v();
}
