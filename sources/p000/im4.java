package p000;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import com.google.android.gms.tasks.Task;
import io.ktor.sse.ServerSentEventKt;
import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.AbstractC2425a;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class im4 {

    /* JADX INFO: renamed from: a */
    public static final int[] f7310a = new int[0];

    /* JADX INFO: renamed from: b */
    public static final Object[] f7311b = new Object[0];

    /* JADX INFO: renamed from: c */
    public static final r42[] f7312c = new r42[0];

    /* JADX INFO: renamed from: d */
    public static final sw0 f7313d = new sw0("is_user_verifying_platform_authenticator_available_for_credential", 1);

    /* JADX INFO: renamed from: e */
    public static final sw0 f7314e = new sw0("is_user_verifying_platform_authenticator_available", 1);

    /* JADX INFO: renamed from: f */
    public static final sw0 f7315f;

    /* JADX INFO: renamed from: g */
    public static final sw0 f7316g;

    /* JADX INFO: renamed from: h */
    public static final sw0 f7317h;

    /* JADX INFO: renamed from: i */
    public static final sw0[] f7318i;

    static {
        sw0 sw0Var = new sw0("commit_to_configuration_v2_api", -1, 1L, true);
        f7315f = sw0Var;
        sw0 sw0Var2 = new sw0("get_serving_version_api", -1, 1L, true);
        sw0 sw0Var3 = new sw0("get_experiment_tokens_api", -1, 1L, true);
        sw0 sw0Var4 = new sw0("register_flag_update_listener_api", -1, 2L, true);
        f7316g = sw0Var4;
        sw0 sw0Var5 = new sw0("sync_after_api", -1, 1L, true);
        sw0 sw0Var6 = new sw0("sync_after_for_application_api", -1, 1L, true);
        sw0 sw0Var7 = new sw0("set_app_wide_properties_api", -1, 1L, true);
        sw0 sw0Var8 = new sw0("set_runtime_properties_api", -1, 1L, true);
        sw0 sw0Var9 = new sw0("get_storage_info_api", -1, 1L, true);
        f7317h = sw0Var9;
        f7318i = new sw0[]{sw0Var, sw0Var2, sw0Var3, sw0Var4, sw0Var5, sw0Var6, sw0Var7, sw0Var8, sw0Var9};
    }

    /* JADX INFO: renamed from: A */
    public static int m4971A(byte[] bArr, int i, r85 r85Var) throws th5 {
        int iM4979I = m4979I(bArr, i, r85Var);
        int i2 = r85Var.f14653a;
        if (i2 < 0) {
            throw th5.m10044e();
        }
        if (i2 > bArr.length - iM4979I) {
            throw th5.m10046g();
        }
        if (i2 == 0) {
            r85Var.f14655c = xg5.f18961b;
            return iM4979I;
        }
        r85Var.f14655c = xg5.m11293e(bArr, iM4979I, i2);
        return iM4979I + i2;
    }

    /* JADX INFO: renamed from: B */
    public static String m4972B(byte[] bArr) {
        StringBuilder sb = new StringBuilder(bArr.length * 2);
        for (byte b : bArr) {
            int i = b & 255;
            sb.append("0123456789abcdef".charAt(i / 16));
            sb.append("0123456789abcdef".charAt(i % 16));
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: C */
    public static mi5 m4973C(Object obj) {
        if (obj == null) {
            return mi5.f10627o;
        }
        if (obj instanceof String) {
            return new ej5((String) obj);
        }
        if (obj instanceof Double) {
            return new jd5((Double) obj);
        }
        if (obj instanceof Long) {
            return new jd5(Double.valueOf(((Long) obj).doubleValue()));
        }
        if (obj instanceof Integer) {
            return new jd5(Double.valueOf(((Integer) obj).doubleValue()));
        }
        if (obj instanceof Boolean) {
            return new fb5((Boolean) obj);
        }
        if (!(obj instanceof Map)) {
            if (!(obj instanceof List)) {
                C0522cg.m1952l("Invalid value type");
                return null;
            }
            ga5 ga5Var = new ga5();
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                ga5Var.m4092k(ga5Var.m4090i(), m4973C(it.next()));
            }
            return ga5Var;
        }
        eh5 eh5Var = new eh5();
        Map map = (Map) obj;
        for (Object string : map.keySet()) {
            mi5 mi5VarM4973C = m4973C(map.get(string));
            if (string != null) {
                if (!(string instanceof String)) {
                    string = string.toString();
                }
                eh5Var.mo3410c((String) string, mi5VarM4973C);
            }
        }
        return eh5Var;
    }

    /* JADX INFO: renamed from: D */
    public static void m4974D(boolean z, String str, Object... objArr) {
        if (!z) {
            throw new IllegalArgumentException(String.format(str, objArr));
        }
    }

    /* JADX INFO: renamed from: E */
    public static byte[] m4975E(String str) {
        if (str.length() % 2 != 0) {
            C0522cg.m1952l("Expected a string of even length");
            return null;
        }
        int length = str.length() / 2;
        byte[] bArr = new byte[length];
        for (int i = 0; i < length; i++) {
            int i2 = i * 2;
            int iDigit = Character.digit(str.charAt(i2), 16);
            int iDigit2 = Character.digit(str.charAt(i2 + 1), 16);
            if (iDigit == -1 || iDigit2 == -1) {
                C0522cg.m1952l("input is not hexadecimal");
                return null;
            }
            bArr[i] = (byte) ((iDigit << 4) + iDigit2);
        }
        return bArr;
    }

    /* JADX INFO: renamed from: F */
    public static int m4976F(gi5 gi5Var, int i, byte[] bArr, int i2, int i3, ph5 ph5Var, r85 r85Var) throws th5 {
        mh5 mh5VarZza = gi5Var.zza();
        gi5 gi5Var2 = gi5Var;
        byte[] bArr2 = bArr;
        int i4 = i3;
        r85 r85Var2 = r85Var;
        int iM5007z = m5007z(mh5VarZza, gi5Var2, bArr2, i2, i4, r85Var2);
        gi5Var2.mo1976c(mh5VarZza);
        r85Var2.f14655c = mh5VarZza;
        ei5 ei5Var = (ei5) ph5Var;
        ei5Var.add(mh5VarZza);
        while (iM5007z < i4) {
            r85 r85Var3 = r85Var2;
            int i5 = i4;
            int iM4979I = m4979I(bArr2, iM5007z, r85Var3);
            if (i != r85Var3.f14653a) {
                break;
            }
            byte[] bArr3 = bArr2;
            gi5 gi5Var3 = gi5Var2;
            mh5 mh5VarZza2 = gi5Var3.zza();
            iM5007z = m5007z(mh5VarZza2, gi5Var3, bArr3, iM4979I, i5, r85Var3);
            gi5Var2 = gi5Var3;
            bArr2 = bArr3;
            i4 = i5;
            r85Var2 = r85Var3;
            gi5Var2.mo1976c(mh5VarZza2);
            r85Var2.f14655c = mh5VarZza2;
            ei5Var.add(mh5VarZza2);
        }
        return iM5007z;
    }

    /* JADX INFO: renamed from: G */
    public static mi5 m4977G(kv5 kv5Var) {
        if (kv5Var == null) {
            return mi5.f10626n;
        }
        int iM6930B = kv5Var.m6930B() - 1;
        if (iM6930B == 1) {
            return kv5Var.m6933v() ? new ej5(kv5Var.m6934w()) : mi5.f10633u;
        }
        if (iM6930B == 2) {
            return kv5Var.m6937z() ? new jd5(Double.valueOf(kv5Var.m6929A())) : new jd5(null);
        }
        if (iM6930B == 3) {
            return kv5Var.m6935x() ? new fb5(Boolean.valueOf(kv5Var.m6936y())) : new fb5(null);
        }
        if (iM6930B != 4) {
            C0522cg.m1952l("Unknown type found. Cannot convert entity");
            return null;
        }
        List listM6931t = kv5Var.m6931t();
        ArrayList arrayList = new ArrayList();
        Iterator it = listM6931t.iterator();
        while (it.hasNext()) {
            arrayList.add(m4977G((kv5) it.next()));
        }
        return new xi5(kv5Var.m6932u(), arrayList);
    }

    /* JADX INFO: renamed from: H */
    public static int m4978H(int i, byte[] bArr) {
        return ((bArr[i + 3] & 255) << 24) | (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16);
    }

    /* JADX INFO: renamed from: I */
    public static int m4979I(byte[] bArr, int i, r85 r85Var) {
        int i2 = i + 1;
        byte b = bArr[i];
        if (b < 0) {
            return m5005x(b, bArr, i2, r85Var);
        }
        r85Var.f14653a = b;
        return i2;
    }

    /* JADX INFO: renamed from: J */
    public static int m4980J(byte[] bArr, int i, r85 r85Var) {
        int i2 = i + 1;
        long j = bArr[i];
        if (j >= 0) {
            r85Var.f14654b = j;
            return i2;
        }
        int i3 = i + 2;
        byte b = bArr[i2];
        long j2 = (j & 127) | (((long) (b & 127)) << 7);
        int i4 = 7;
        while (b < 0) {
            int i5 = i3 + 1;
            byte b2 = bArr[i3];
            i4 += 7;
            j2 |= ((long) (b2 & 127)) << i4;
            b = b2;
            i3 = i5;
        }
        r85Var.f14654b = j2;
        return i3;
    }

    /* JADX INFO: renamed from: K */
    public static long m4981K(int i, byte[] bArr) {
        return ((((long) bArr[i + 7]) & 255) << 56) | (((long) bArr[i]) & 255) | ((((long) bArr[i + 1]) & 255) << 8) | ((((long) bArr[i + 2]) & 255) << 16) | ((((long) bArr[i + 3]) & 255) << 24) | ((((long) bArr[i + 4]) & 255) << 32) | ((((long) bArr[i + 5]) & 255) << 40) | ((((long) bArr[i + 6]) & 255) << 48);
    }

    /* JADX INFO: renamed from: a */
    public static Collection m4982a(Collection collection) {
        if (!(collection instanceof h42) || (collection instanceof i42)) {
            return collection;
        }
        m5002u(collection, "kotlin.collections.MutableCollection");
        throw null;
    }

    /* JADX INFO: renamed from: b */
    public static List m4983b(List list) {
        if (!(list instanceof h42) || (list instanceof AbstractC2941w1)) {
            return list;
        }
        m5002u(list, "kotlin.collections.MutableList");
        throw null;
    }

    /* JADX INFO: renamed from: c */
    public static void m4984c(sl2 sl2Var, w64 w64Var) {
        jd1.m6448t(sl2Var, "methodDescriptor");
        jd1.m6448t(w64Var, "responseObserver");
        w64Var.mo6392o(j64.f8225m.m6334h("Method " + sl2Var.f15523b + " is unimplemented").m6330a());
    }

    /* JADX INFO: renamed from: d */
    public static final void m4985d(hs4 hs4Var, kt3 kt3Var, w62 w62Var) {
        kt3Var.getClass();
        w62Var.getClass();
        et3 et3Var = (et3) hs4Var.m4552c("androidx.lifecycle.savedstate.vm.tag");
        if (et3Var == null || et3Var.f4579c) {
            return;
        }
        et3Var.m3447S(w62Var, kt3Var);
        v62 v62Var = ((i72) w62Var).f7024d;
        if (v62Var == v62.f17490b || v62Var.compareTo(v62.f17492d) >= 0) {
            kt3Var.m6924d();
        } else {
            w62Var.mo4828a(new fj0(w62Var, kt3Var));
        }
    }

    /* JADX INFO: renamed from: e */
    public static final Object m4986e(Task task, mx1 mx1Var) throws Exception {
        if (!task.isComplete()) {
            C2891uv c2891uv = new C2891uv(1, uz1.intercepted(mx1Var));
            c2891uv.m10478r();
            task.addOnCompleteListener(wm0.f18453b, new gr3(c2891uv, 23));
            Object objM10477q = c2891uv.m10477q();
            vz1.getCOROUTINE_SUSPENDED();
            return objM10477q;
        }
        Exception exception = task.getException();
        if (exception != null) {
            throw exception;
        }
        if (!task.isCanceled()) {
            return task.getResult();
        }
        throw new CancellationException("Task " + task + " was cancelled normally.");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: f */
    public static final Object m4987f(pg3 pg3Var, l91 l91Var, z80 z80Var) {
        mg3 mg3Var;
        if (z80Var instanceof mg3) {
            mg3Var = (mg3) z80Var;
            int i = mg3Var.f10574c;
            if ((i & Integer.MIN_VALUE) != 0) {
                mg3Var.f10574c = i - Integer.MIN_VALUE;
            } else {
                mg3Var = new mg3(z80Var);
            }
        } else {
            mg3Var = new mg3(z80Var);
        }
        Object obj = mg3Var.f10573b;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = mg3Var.f10574c;
        try {
            if (i2 == 0) {
                AbstractC2425a.m6890b(obj);
                if (mg3Var.getContext().get(xp0.f19105d) != pg3Var) {
                    C0522cg.m1953m("awaitClose() can only be invoked from the producer context");
                    return null;
                }
                mg3Var.f10572a = l91Var;
                mg3Var.f10574c = 1;
                C2891uv c2891uv = new C2891uv(1, uz1.intercepted(mg3Var));
                c2891uv.m10478r();
                ((AbstractC2580nw) pg3Var).invokeOnClose(new ng3(c2891uv));
                Object objM10477q = c2891uv.m10477q();
                vz1.getCOROUTINE_SUSPENDED();
                if (objM10477q == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                l91Var = mg3Var.f10572a;
                AbstractC2425a.m6890b(obj);
            }
            l91Var.invoke();
            return Unit.INSTANCE;
        } catch (Throwable th) {
            l91Var.invoke();
            throw th;
        }
    }

    /* JADX INFO: renamed from: g */
    public static void m4988g(int i, Object obj) {
        if (obj == null || m4996o(i, obj)) {
            return;
        }
        m5002u(obj, "kotlin.jvm.functions.Function" + i);
        throw null;
    }

    /* JADX INFO: renamed from: h */
    public static final int m4989h(int i, int i2, int[] iArr) {
        iArr.getClass();
        int i3 = i - 1;
        int i4 = 0;
        while (i4 <= i3) {
            int i5 = (i4 + i3) >>> 1;
            int i6 = iArr[i5];
            if (i6 < i2) {
                i4 = i5 + 1;
            } else {
                if (i6 <= i2) {
                    return i5;
                }
                i3 = i5 - 1;
            }
        }
        return ~i4;
    }

    /* JADX INFO: renamed from: i */
    public static final int m4990i(long[] jArr, int i, long j) {
        jArr.getClass();
        int i2 = i - 1;
        int i3 = 0;
        while (i3 <= i2) {
            int i4 = (i3 + i2) >>> 1;
            long j2 = jArr[i4];
            if (j2 < j) {
                i3 = i4 + 1;
            } else {
                if (j2 <= j) {
                    return i4;
                }
                i2 = i4 - 1;
            }
        }
        return ~i3;
    }

    /* JADX INFO: renamed from: j */
    public static void m4991j(File file) throws IOException {
        File parentFile = file.getCanonicalFile().getParentFile();
        if (parentFile == null) {
            return;
        }
        parentFile.mkdirs();
        if (parentFile.isDirectory()) {
            return;
        }
        a34.m137j(file, "Unable to create parent directories of ");
    }

    /* JADX INFO: renamed from: k */
    public static boolean m4992k(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    /* JADX INFO: renamed from: l */
    public static ColorStateList m4993l(Context context, TypedArray typedArray, int i) {
        int resourceId;
        ColorStateList colorStateListM10764c;
        return (!typedArray.hasValue(i) || (resourceId = typedArray.getResourceId(i, 0)) == 0 || (colorStateListM10764c = vx5.m10764c(context, resourceId)) == null) ? typedArray.getColorStateList(i) : colorStateListM10764c;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x005f  */
    /* JADX INFO: renamed from: m */
    public static final boolean m4994m(String str, Map map, boolean z) {
        boolean z2;
        boolean zM4997p;
        map.getClass();
        if (!map.isEmpty()) {
            for (Map.Entry entry : map.entrySet()) {
                String str2 = (String) entry.getKey();
                String str3 = (String) entry.getValue();
                if (m4997p(str2, str.concat(": key"))) {
                    z2 = true;
                } else {
                    String strConcat = str.concat(": value");
                    if (z) {
                        if (str3 == null) {
                            String strConcat2 = strConcat.concat(" is required");
                            qd2 qd2Var = qd2.f14085a;
                            qd2.m9188c(gc2.ERROR, strConcat2, null);
                        }
                        zM4997p = str3 == null;
                    } else {
                        zM4997p = m4997p(str3, strConcat);
                    }
                    if (zM4997p) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                }
                if (z2) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: n */
    public static final boolean m4995n(String str) {
        return str != null && o74.m7976W0(str, (char) 0);
    }

    /* JADX INFO: renamed from: o */
    public static boolean m4996o(int i, Object obj) {
        int arity;
        if (obj instanceof ca1) {
            if (obj instanceof ma1) {
                arity = ((ma1) obj).getArity();
            } else if (obj instanceof l91) {
                arity = 0;
            } else if (obj instanceof n91) {
                arity = 1;
            } else if (obj instanceof ba1) {
                arity = 2;
            } else if (obj instanceof da1) {
                arity = 3;
            } else if (obj instanceof ea1) {
                arity = 4;
            } else {
                arity = obj instanceof fa1 ? 5 : -1;
            }
            if (arity == i) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: p */
    public static final boolean m4997p(String str, String str2) {
        String strConcat;
        if (m4995n(str)) {
            strConcat = str2.concat(" contains a null byte");
        } else {
            strConcat = (str == null || str.length() == 0) ? str2.concat(" is required") : null;
        }
        if (strConcat != null) {
            qd2 qd2Var = qd2.f14085a;
            qd2.m9188c(gc2.ERROR, strConcat, null);
        }
        return strConcat != null;
    }

    /* JADX INFO: renamed from: q */
    public static final boolean m4998q(String str, Collection collection) {
        collection.getClass();
        if (collection.isEmpty()) {
            return false;
        }
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (m4997p((String) it.next(), str)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: r */
    public static final Integer m4999r(String str) {
        str.getClass();
        try {
            List listM8001v1 = o74.m8001v1(str, new String[]{ServerSentEventKt.COLON}, 0, 6);
            ArrayList arrayList = new ArrayList(j10.m6215t0(listM8001v1, 10));
            Iterator it = listM8001v1.iterator();
            while (it.hasNext()) {
                arrayList.add(Integer.valueOf(Integer.parseInt((String) it.next())));
            }
            if (arrayList.size() == 2) {
                return Integer.valueOf((((Number) arrayList.get(0)).intValue() * 60) + ((Number) arrayList.get(1)).intValue());
            }
            if (arrayList.size() != 3) {
                return null;
            }
            return Integer.valueOf((((Number) arrayList.get(1)).intValue() * 60) + (((Number) arrayList.get(0)).intValue() * 3600) + ((Number) arrayList.get(2)).intValue());
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: s */
    public static final Object m5000s(Object obj) {
        return obj instanceof i40 ? Result.m12273constructorimpl(AbstractC2425a.m6889a(((i40) obj).f6952a)) : Result.m12273constructorimpl(obj);
    }

    /* JADX INFO: renamed from: t */
    public static final void m5001t(C2891uv c2891uv, Continuation continuation, boolean z) {
        Object obj = C2891uv.f17262v.get(c2891uv);
        Throwable thMo2016g = c2891uv.mo2016g(obj);
        Object objM1370i = thMo2016g != null ? ba0.m1370i(thMo2016g) : Result.m12273constructorimpl(c2891uv.mo2017h(obj));
        if (!z) {
            continuation.resumeWith(objM1370i);
            return;
        }
        continuation.getClass();
        an0 an0Var = (an0) continuation;
        z80 z80Var = an0Var.f439e;
        Object obj2 = an0Var.f441v;
        fa0 context = z80Var.getContext();
        Object objM8083f0 = AbstractC2606oe.m8083f0(context, obj2);
        do4 do4VarM10778s = objM8083f0 != AbstractC2606oe.f11763f ? vx5.m10778s(z80Var, context, objM8083f0) : null;
        try {
            z80Var.resumeWith(objM1370i);
            Unit unit = Unit.INSTANCE;
        } finally {
            if (do4VarM10778s == null || do4VarM10778s.m3140S()) {
                AbstractC2606oe.m8067V(context, objM8083f0);
            }
        }
    }

    /* JADX INFO: renamed from: u */
    public static void m5002u(Object obj, String str) {
        ClassCastException classCastException = new ClassCastException(ba0.m1375n(obj == null ? "null" : obj.getClass().getName(), " cannot be cast to ", str));
        nz1.m7892F(classCastException, im4.class.getName());
        throw classCastException;
    }

    /* JADX INFO: renamed from: v */
    public static final void m5003v(C2757rs c2757rs, ByteBuffer byteBuffer) {
        c2757rs.getClass();
        int iRemaining = byteBuffer.remaining();
        while (iRemaining > 0) {
            xv3 xv3VarM9637L = c2757rs.m9637L(1);
            byte[] bArr = xv3VarM9637L.f19216a;
            int i = xv3VarM9637L.f19218c;
            int iMin = Math.min(iRemaining, bArr.length - i);
            byteBuffer.get(bArr, i, iMin);
            iRemaining -= iMin;
            if (iMin == 1) {
                xv3VarM9637L.f19218c += iMin;
                c2757rs.f14975c += (long) iMin;
            } else if (iMin < 0 || iMin > xv3VarM9637L.m11418a()) {
                a34.m134g(xv3VarM9637L.m11418a(), n32.m7639o(iMin, "Invalid number of bytes written: ", ". Should be in 0.."));
                return;
            } else if (iMin != 0) {
                xv3VarM9637L.f19218c += iMin;
                c2757rs.f14975c += (long) iMin;
            } else if (lh0.m7206E(xv3VarM9637L)) {
                c2757rs.m9641p();
            }
        }
    }

    /* JADX INFO: renamed from: w */
    public static int m5004w(int i, byte[] bArr, int i2, int i3, qi5 qi5Var, r85 r85Var) throws th5 {
        if ((i >>> 3) == 0) {
            throw th5.m10041b();
        }
        int i4 = i & 7;
        if (i4 == 0) {
            int iM4980J = m4980J(bArr, i2, r85Var);
            qi5Var.m9224c(i, Long.valueOf(r85Var.f14654b));
            return iM4980J;
        }
        if (i4 == 1) {
            qi5Var.m9224c(i, Long.valueOf(m4981K(i2, bArr)));
            return i2 + 8;
        }
        if (i4 == 2) {
            int iM4979I = m4979I(bArr, i2, r85Var);
            int i5 = r85Var.f14653a;
            if (i5 < 0) {
                throw th5.m10044e();
            }
            if (i5 > bArr.length - iM4979I) {
                throw th5.m10046g();
            }
            if (i5 == 0) {
                qi5Var.m9224c(i, xg5.f18961b);
            } else {
                qi5Var.m9224c(i, xg5.m11293e(bArr, iM4979I, i5));
            }
            return iM4979I + i5;
        }
        if (i4 != 3) {
            if (i4 != 5) {
                throw th5.m10041b();
            }
            qi5Var.m9224c(i, Integer.valueOf(m4978H(i2, bArr)));
            return i2 + 4;
        }
        qi5 qi5VarM9221e = qi5.m9221e();
        int i6 = (i & (-8)) | 4;
        int i7 = r85Var.f14656d + 1;
        r85Var.f14656d = i7;
        if (i7 >= 100) {
            throw new th5("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        int i8 = 0;
        while (i2 < i3) {
            int iM4979I2 = m4979I(bArr, i2, r85Var);
            i8 = r85Var.f14653a;
            if (i8 == i6) {
                i2 = iM4979I2;
                break;
            }
            i2 = m5004w(i8, bArr, iM4979I2, i3, qi5VarM9221e, r85Var);
        }
        r85Var.f14656d--;
        if (i2 > i3 || i8 != i6) {
            throw th5.m10045f();
        }
        qi5Var.m9224c(i, qi5VarM9221e);
        return i2;
    }

    /* JADX INFO: renamed from: x */
    public static int m5005x(int i, byte[] bArr, int i2, r85 r85Var) {
        int i3 = i & 127;
        int i4 = i2 + 1;
        byte b = bArr[i2];
        if (b >= 0) {
            r85Var.f14653a = i3 | (b << 7);
            return i4;
        }
        int i5 = i3 | ((b & 127) << 7);
        int i6 = i2 + 2;
        byte b2 = bArr[i4];
        if (b2 >= 0) {
            r85Var.f14653a = i5 | (b2 << 14);
            return i6;
        }
        int i7 = i5 | ((b2 & 127) << 14);
        int i8 = i2 + 3;
        byte b3 = bArr[i6];
        if (b3 >= 0) {
            r85Var.f14653a = i7 | (b3 << 21);
            return i8;
        }
        int i9 = i7 | ((b3 & 127) << 21);
        int i10 = i2 + 4;
        byte b4 = bArr[i8];
        if (b4 >= 0) {
            r85Var.f14653a = i9 | (b4 << 28);
            return i10;
        }
        int i11 = i9 | ((b4 & 127) << 28);
        while (true) {
            int i12 = i10 + 1;
            if (bArr[i10] >= 0) {
                r85Var.f14653a = i11;
                return i12;
            }
            i10 = i12;
        }
    }

    /* JADX INFO: renamed from: y */
    public static int m5006y(Object obj, gi5 gi5Var, byte[] bArr, int i, int i2, int i3, r85 r85Var) throws th5 {
        yh5 yh5Var = (yh5) gi5Var;
        int i4 = r85Var.f14656d + 1;
        r85Var.f14656d = i4;
        if (i4 >= 100) {
            throw new th5("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        int iM11616l = yh5Var.m11616l(obj, bArr, i, i2, i3, r85Var);
        r85Var.f14656d--;
        r85Var.f14655c = obj;
        return iM11616l;
    }

    /* JADX INFO: renamed from: z */
    public static int m5007z(Object obj, gi5 gi5Var, byte[] bArr, int i, int i2, r85 r85Var) throws th5 {
        int iM5005x = i + 1;
        int i3 = bArr[i];
        if (i3 < 0) {
            iM5005x = m5005x(i3, bArr, iM5005x, r85Var);
            i3 = r85Var.f14653a;
        }
        int i4 = iM5005x;
        if (i3 < 0 || i3 > i2 - i4) {
            throw th5.m10046g();
        }
        int i5 = r85Var.f14656d + 1;
        r85Var.f14656d = i5;
        if (i5 >= 100) {
            throw new th5("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        int i6 = i4 + i3;
        gi5Var.mo1979f(obj, bArr, i4, i6, r85Var);
        r85Var.f14656d--;
        r85Var.f14655c = obj;
        return i6;
    }
}
