package p000;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import androidx.media3.exoplayer.upstream.CmcdData;
import java.io.File;
import java.math.RoundingMode;
import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;
import kotlin.AbstractC2425a;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class lh0 {

    /* JADX INFO: renamed from: a */
    public static final float[][] f9934a = {new float[]{0.401288f, 0.650173f, -0.051461f}, new float[]{-0.250268f, 1.204414f, 0.045854f}, new float[]{-0.002079f, 0.048952f, 0.953127f}};

    /* JADX INFO: renamed from: b */
    public static final float[][] f9935b = {new float[]{1.8620678f, -1.0112547f, 0.14918678f}, new float[]{0.38752654f, 0.62144744f, -0.00897398f}, new float[]{-0.0158415f, -0.03412294f, 1.0499644f}};

    /* JADX INFO: renamed from: c */
    public static final float[] f9936c = {95.047f, 100.0f, 108.883f};

    /* JADX INFO: renamed from: d */
    public static final float[][] f9937d = {new float[]{0.41233894f, 0.35762063f, 0.18051042f}, new float[]{0.2126f, 0.7152f, 0.0722f}, new float[]{0.01932141f, 0.11916382f, 0.9503448f}};

    /* JADX INFO: renamed from: e */
    public static final Object f9938e = new Object();

    /* JADX INFO: renamed from: f */
    public static final jg1 f9939f = new jg1(29);

    /* JADX INFO: renamed from: g */
    public static final k46 f9940g;

    /* JADX INFO: renamed from: h */
    public static final g46 f9941h;

    /* JADX INFO: renamed from: i */
    public static final u26 f9942i;

    /* JADX INFO: renamed from: j */
    public static final n26 f9943j;

    static {
        int i = 17;
        f9940g = new k46(mp5.class, new bp5(i));
        f9941h = new g46("type.googleapis.com/google.crypto.tink.AesGcmSivKey", new ep5(i));
        f9942i = new u26(hp5.class, new dp5(i));
        f9943j = new n26("type.googleapis.com/google.crypto.tink.AesGcmSivKey", new fp5(i));
    }

    /* JADX INFO: renamed from: A */
    public static final Class m7202A(d42 d42Var) {
        d42Var.getClass();
        Class clsMo1298c = ((InterfaceC0451az) d42Var).mo1298c();
        clsMo1298c.getClass();
        return clsMo1298c;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: B */
    public static final Class m7203B(d42 d42Var) {
        d42Var.getClass();
        Class clsMo1298c = ((InterfaceC0451az) d42Var).mo1298c();
        if (clsMo1298c.isPrimitive()) {
            String name = clsMo1298c.getName();
            switch (name.hashCode()) {
                case -1325958191:
                    if (name.equals("double")) {
                        return Double.class;
                    }
                    break;
                case 104431:
                    if (name.equals("int")) {
                        return Integer.class;
                    }
                    break;
                case 3039496:
                    if (name.equals("byte")) {
                        return Byte.class;
                    }
                    break;
                case 3052374:
                    if (name.equals("char")) {
                        return Character.class;
                    }
                    break;
                case 3327612:
                    if (name.equals("long")) {
                        return Long.class;
                    }
                    break;
                case 3625364:
                    if (name.equals("void")) {
                        return Void.class;
                    }
                    break;
                case 64711720:
                    if (name.equals("boolean")) {
                        return Boolean.class;
                    }
                    break;
                case 97526364:
                    if (name.equals("float")) {
                        return Float.class;
                    }
                    break;
                case 109413500:
                    if (name.equals("short")) {
                        return Short.class;
                    }
                    break;
            }
        }
        return clsMo1298c;
    }

    /* JADX INFO: renamed from: C */
    public static final int m7204C(xv3 xv3Var, byte b, int i, int i2) {
        if (i < 0 || i >= xv3Var.m11419b()) {
            C0522cg.m1951k(String.valueOf(i));
            return 0;
        }
        if (i > i2 || i2 > xv3Var.m11419b()) {
            C0522cg.m1951k(String.valueOf(i2));
            return 0;
        }
        int i3 = xv3Var.f19217b;
        byte[] bArr = xv3Var.f19216a;
        while (i < i2) {
            if (bArr[i3 + i] == b) {
                return i;
            }
            i++;
        }
        return -1;
    }

    /* JADX INFO: renamed from: D */
    public static int m7205D(float f) {
        if (f < 1.0f) {
            return -16777216;
        }
        if (f > 99.0f) {
            return -1;
        }
        float f2 = (f + 16.0f) / 116.0f;
        float f3 = f > 8.0f ? f2 * f2 * f2 : f / 903.2963f;
        float f4 = f2 * f2 * f2;
        boolean z = f4 > 0.008856452f;
        float f5 = z ? f4 : ((f2 * 116.0f) - 16.0f) / 903.2963f;
        if (!z) {
            f4 = ((f2 * 116.0f) - 16.0f) / 903.2963f;
        }
        float[] fArr = f9936c;
        return n10.m7608a(f5 * fArr[0], f3 * fArr[1], f4 * fArr[2]);
    }

    /* JADX INFO: renamed from: E */
    public static final boolean m7206E(xv3 xv3Var) {
        xv3Var.getClass();
        return xv3Var.m11419b() == 0;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: F */
    public static final Object m7207F(List list, z80 z80Var) {
        C2665pm c2665pm;
        Iterator it;
        int i;
        if (z80Var instanceof C2665pm) {
            c2665pm = (C2665pm) z80Var;
            int i2 = c2665pm.f13529d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c2665pm.f13529d = i2 - Integer.MIN_VALUE;
            } else {
                c2665pm = new C2665pm(z80Var);
            }
        } else {
            c2665pm = new C2665pm(z80Var);
        }
        Object obj = c2665pm.f13528c;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i3 = c2665pm.f13529d;
        if (i3 == 0) {
            AbstractC2425a.m6890b(obj);
            it = list.iterator();
            i = 0;
        } else {
            if (i3 != 1) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i = c2665pm.f13527b;
            it = c2665pm.f13526a;
            AbstractC2425a.m6890b(obj);
        }
        while (it.hasNext()) {
            f12 f12Var = (f12) it.next();
            c2665pm.f13526a = it;
            c2665pm.f13527b = i;
            c2665pm.f13529d = 1;
            if (f12Var.join(c2665pm) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0046  */
    /* JADX WARN: Code duplicated, block: B:18:0x0058 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0056 -> B:19:0x0059). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: G */
    public static final java.lang.Object m7208G(p000.f12[] r6, p000.z80 r7) {
        /*
            boolean r0 = r7 instanceof p000.C2619om
            if (r0 == 0) goto L13
            r0 = r7
            om r0 = (p000.C2619om) r0
            int r1 = r0.f12779f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f12779f = r1
            goto L18
        L13:
            om r0 = new om
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.f12778e
            java.lang.Object r1 = p000.vz1.getCOROUTINE_SUSPENDED()
            int r2 = r0.f12779f
            r3 = 1
            if (r2 == 0) goto L3b
            if (r2 != r3) goto L34
            int r6 = r0.f12777d
            int r2 = r0.f12776c
            int r4 = r0.f12775b
            java.lang.Object[] r5 = r0.f12774a
            f12[] r5 = (p000.f12[]) r5
            kotlin.AbstractC2425a.m6890b(r7)
            r7 = r5
            goto L59
        L34:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            p000.C0522cg.m1953m(r6)
            r6 = 0
            return r6
        L3b:
            kotlin.AbstractC2425a.m6890b(r7)
            int r7 = r6.length
            r2 = 0
            r4 = r7
            r7 = r6
            r6 = r4
            r4 = r2
        L44:
            if (r2 >= r6) goto L5b
            r5 = r7[r2]
            r0.f12774a = r7
            r0.f12775b = r4
            r0.f12776c = r2
            r0.f12777d = r6
            r0.f12779f = r3
            java.lang.Object r5 = r5.join(r0)
            if (r5 != r1) goto L59
            return r1
        L59:
            int r2 = r2 + r3
            goto L44
        L5b:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.lh0.m7208G(f12[], z80):java.lang.Object");
    }

    /* JADX INFO: renamed from: H */
    public static float m7209H(int i) {
        float f = i / 255.0f;
        return (f <= 0.04045f ? f / 12.92f : (float) Math.pow((f + 0.055f) / 1.055f, 2.4000000953674316d)) * 100.0f;
    }

    /* JADX INFO: renamed from: I */
    public static List m7210I(Object... objArr) {
        int length = objArr.length;
        if (length != 0) {
            return length != 1 ? Collections.unmodifiableList(Arrays.asList(objArr)) : Collections.singletonList(objArr[0]);
        }
        return Collections.EMPTY_LIST;
    }

    /* JADX INFO: renamed from: L */
    public static long m7211L(long j, long j2) {
        int iNumberOfLeadingZeros = Long.numberOfLeadingZeros(~j2) + Long.numberOfLeadingZeros(j2) + Long.numberOfLeadingZeros(~j) + Long.numberOfLeadingZeros(j);
        if (iNumberOfLeadingZeros > 65) {
            return j * j2;
        }
        long j3 = ((j ^ j2) >>> 63) + Long.MAX_VALUE;
        if (!((iNumberOfLeadingZeros < 64) | ((j2 == Long.MIN_VALUE) & (j < 0)))) {
            long j4 = j * j2;
            if (j == 0 || j4 / j == j2) {
                return j4;
            }
        }
        return j3;
    }

    /* JADX INFO: renamed from: M */
    public static final Object m7212M(au3 au3Var, boolean z, au3 au3Var2, ba1 ba1Var) throws Throwable {
        Object i40Var;
        try {
            if (ba1Var instanceof AbstractC2620on) {
                im4.m4988g(2, ba1Var);
                i40Var = ba1Var.invoke(au3Var2, au3Var);
            } else {
                i40Var = uz1.wrapWithContinuationImpl(ba1Var, au3Var2, au3Var);
            }
        } catch (zm0 e) {
            Throwable th = e.f20621a;
            au3Var.m1801z(new i40(th, false));
            throw th;
        } catch (Throwable th2) {
            i40Var = new i40(th2, false);
        }
        if (i40Var == vz1.getCOROUTINE_SUSPENDED()) {
            return vz1.getCOROUTINE_SUSPENDED();
        }
        Object objM1773A = au3Var.m1773A(i40Var);
        if (objM1773A == AbstractC3062yw.f20058h) {
            return vz1.getCOROUTINE_SUSPENDED();
        }
        au3Var.mo1238R();
        if (!(objM1773A instanceof i40)) {
            return AbstractC3062yw.m11767A(objM1773A);
        }
        if (!z) {
            Throwable th3 = ((i40) objM1773A).f6952a;
            if ((th3 instanceof af4) && ((af4) th3).f266a == au3Var) {
                if (i40Var instanceof i40) {
                    throw ((i40) i40Var).f6952a;
                }
                return i40Var;
            }
        }
        throw ((i40) objM1773A).f6952a;
    }

    /* JADX INFO: renamed from: N */
    public static final String m7213N(Continuation continuation) {
        Object objM1370i;
        if (continuation instanceof an0) {
            return ((an0) continuation).toString();
        }
        try {
            objM1370i = Result.m12273constructorimpl(continuation + '@' + m7241z(continuation));
        } catch (Throwable th) {
            objM1370i = ba0.m1370i(th);
        }
        if (Result.m12276exceptionOrNullimpl(objM1370i) != null) {
            objM1370i = continuation.getClass().getName() + '@' + m7241z(continuation);
        }
        return (String) objM1370i;
    }

    /* JADX INFO: renamed from: O */
    public static float m7214O() {
        return ((float) Math.pow(0.5689655172413793d, 3.0d)) * 100.0f;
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
    /* JADX INFO: renamed from: P */
    public static final Object m7215P(Continuation continuation) {
        Object coroutine_suspended;
        fa0 context = continuation.getContext();
        g36.m4019e(context);
        Continuation continuationIntercepted = uz1.intercepted(continuation);
        an0 an0Var = continuationIntercepted instanceof an0 ? (an0) continuationIntercepted : null;
        if (an0Var == null) {
            coroutine_suspended = Unit.INSTANCE;
        } else {
            ha0 ha0Var = an0Var.f438d;
            if (oq4.m8574N(ha0Var, context)) {
                an0Var.f440f = Unit.INSTANCE;
                an0Var.f2360c = 1;
                ha0Var.mo1984p(context, an0Var);
            } else {
                iy4 iy4Var = new iy4(iy4.f7637b);
                fa0 fa0VarPlus = context.plus(iy4Var);
                Unit unit = Unit.INSTANCE;
                an0Var.f440f = unit;
                an0Var.f2360c = 1;
                ha0Var.mo1984p(fa0VarPlus, an0Var);
                if (iy4Var.f7638a) {
                    ht0 ht0VarM1922a = cd4.m1922a();
                    C2869ud c2869ud = ht0VarM1922a.f6783d;
                    if (c2869ud != null ? c2869ud.isEmpty() : true) {
                        coroutine_suspended = Unit.INSTANCE;
                    } else {
                        if (ht0VarM1922a.f6781b >= 4294967296L) {
                            an0Var.f440f = unit;
                            an0Var.f2360c = 1;
                            ht0VarM1922a.m4555S(an0Var);
                            coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
                        } else {
                            ht0VarM1922a.m4556T(true);
                            try {
                                an0Var.run();
                                do {
                                } while (ht0VarM1922a.m4558V());
                            } catch (Throwable th) {
                                try {
                                    an0Var.m2018i(th);
                                } catch (Throwable th2) {
                                    ht0VarM1922a.m4554Q(true);
                                    throw th2;
                                }
                            }
                            ht0VarM1922a.m4554Q(true);
                            coroutine_suspended = Unit.INSTANCE;
                        }
                    }
                }
            }
            coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        }
        vz1.getCOROUTINE_SUSPENDED();
        return coroutine_suspended == vz1.getCOROUTINE_SUSPENDED() ? coroutine_suspended : Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: Q */
    public static int m7216Q(int i) {
        int[] iArr = {1, 2, 3};
        for (int i2 = 0; i2 < 3; i2++) {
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

    /* JADX INFO: renamed from: R */
    public static xm5 m7217R(po5 po5Var) throws GeneralSecurityException {
        if (po5Var.equals(po5.f13573f)) {
            return xm5.f19065c;
        }
        if (po5Var == po5.f13574v) {
            return xm5.f19068f;
        }
        if (po5Var == po5.f13575w) {
            return xm5.f19067e;
        }
        throw new GeneralSecurityException("Unable to serialize variant: ".concat(String.valueOf(po5Var)));
    }

    /* JADX INFO: renamed from: S */
    public static po5 m7218S(xm5 xm5Var) throws GeneralSecurityException {
        po5 po5Var = po5.f13574v;
        if (xm5Var == xm5.f19065c) {
            return po5.f13573f;
        }
        if (xm5Var == xm5.f19068f || xm5Var == xm5.f19066d) {
            return po5Var;
        }
        if (xm5Var == xm5.f19067e) {
            return po5.f13575w;
        }
        throw new GeneralSecurityException("Unable to parse OutputPrefixType: ".concat(String.valueOf(xm5Var)));
    }

    /* JADX INFO: renamed from: T */
    public static boolean m7219T(String str) {
        return str == null || str.isEmpty();
    }

    /* JADX INFO: renamed from: U */
    public static boolean m7220U(byte b) {
        return b > -65;
    }

    /* JADX INFO: renamed from: a */
    public static w94 m7221a() {
        return new w94(null);
    }

    /* JADX INFO: renamed from: e */
    public static void m7222e(String str, boolean z) {
        if (z) {
            return;
        }
        C0522cg.m1952l(str);
    }

    /* JADX INFO: renamed from: f */
    public static void m7223f(boolean z) {
        if (z) {
            return;
        }
        a73.m203n();
    }

    /* JADX INFO: renamed from: g */
    public static void m7224g(Handler handler) {
        Looper looperMyLooper = Looper.myLooper();
        if (looperMyLooper != handler.getLooper()) {
            String name = looperMyLooper != null ? looperMyLooper.getThread().getName() : "null current looper";
            String name2 = handler.getLooper().getThread().getName();
            StringBuilder sb = new StringBuilder(String.valueOf(name).length() + String.valueOf(name2).length() + 35 + 1);
            ba0.m1356B(sb, "Must be called on ", name2, " thread, but got ", name);
            sb.append(".");
            throw new IllegalStateException(sb.toString());
        }
    }

    /* JADX INFO: renamed from: h */
    public static void m7225h(String str) {
        if (TextUtils.isEmpty(str)) {
            C0522cg.m1952l("Given String is empty or null");
        }
    }

    /* JADX INFO: renamed from: i */
    public static void m7226i(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            C0522cg.m1952l(str2);
        }
    }

    /* JADX INFO: renamed from: j */
    public static void m7227j(String str) {
        if (Looper.getMainLooper() != Looper.myLooper()) {
            return;
        }
        C0522cg.m1953m(str);
    }

    /* JADX INFO: renamed from: k */
    public static void m7228k(Object obj) {
        if (obj != null) {
            return;
        }
        C0522cg.m1954n("null reference");
    }

    /* JADX INFO: renamed from: l */
    public static void m7229l(Object obj, String str) {
        if (obj != null) {
            return;
        }
        C0522cg.m1954n(str);
    }

    /* JADX INFO: renamed from: m */
    public static void m7230m(boolean z) {
        if (z) {
            return;
        }
        a73.m192c();
    }

    /* JADX INFO: renamed from: n */
    public static void m7231n(boolean z, String str) {
        if (z) {
            return;
        }
        C0522cg.m1953m(str);
    }

    /* JADX INFO: renamed from: o */
    public static long m7232o(long j, long j2) {
        long j3 = j + j2;
        i15.m4775f(((j ^ j2) < 0) | ((j ^ j3) >= 0), "checkedAdd", j, j2);
        return j3;
    }

    /* JADX INFO: renamed from: p */
    public static long m7233p(long j, long j2) {
        int iNumberOfLeadingZeros = Long.numberOfLeadingZeros(~j2) + Long.numberOfLeadingZeros(j2) + Long.numberOfLeadingZeros(~j) + Long.numberOfLeadingZeros(j);
        if (iNumberOfLeadingZeros > 65) {
            return j * j2;
        }
        i15.m4775f(iNumberOfLeadingZeros >= 64, "checkedMultiply", j, j2);
        i15.m4775f((j >= 0) | (j2 != Long.MIN_VALUE), "checkedMultiply", j, j2);
        long j3 = j * j2;
        i15.m4775f(j == 0 || j3 / j == j2, "checkedMultiply", j, j2);
        return j3;
    }

    /* JADX INFO: renamed from: q */
    public static long m7234q(long j, long j2) {
        long j3 = j - j2;
        i15.m4775f(((j ^ j2) >= 0) | ((j ^ j3) >= 0), "checkedSubtract", j, j2);
        return j3;
    }

    /* JADX INFO: renamed from: r */
    public static final File m7235r(Context context, String str) {
        return new File(context.getApplicationContext().getFilesDir(), "datastore/".concat(str));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX INFO: renamed from: s */
    public static long m7236s(long j, long j2, RoundingMode roundingMode) {
        roundingMode.getClass();
        long j3 = j / j2;
        long j4 = j - (j2 * j3);
        if (j4 == 0) {
            return j3;
        }
        int i = ((int) ((j ^ j2) >> 63)) | 1;
        switch (ne2.f11117a[roundingMode.ordinal()]) {
            case 1:
                i15.m4778i(j4 == 0);
                return j3;
            case 2:
                return j3;
            case 3:
                if (i >= 0) {
                    return j3;
                }
                return j3 + ((long) i);
            case 4:
                return j3 + ((long) i);
            case 5:
                if (i <= 0) {
                    return j3;
                }
                return j3 + ((long) i);
            case 6:
            case 7:
            case 8:
                long jAbs = Math.abs(j4);
                long jAbs2 = jAbs - (Math.abs(j2) - jAbs);
                if (jAbs2 == 0) {
                    if (roundingMode != RoundingMode.HALF_UP && (roundingMode != RoundingMode.HALF_EVEN || (1 & j3) == 0)) {
                        return j3;
                    }
                } else if (jAbs2 <= 0) {
                    return j3;
                }
                return j3 + ((long) i);
            default:
                a73.m199j();
                return 0L;
        }
    }

    /* JADX INFO: renamed from: u */
    public static final ha0 m7238u(Executor executor) {
        ha0 ha0Var;
        en0 en0Var = executor instanceof en0 ? (en0) executor : null;
        return (en0Var == null || (ha0Var = en0Var.f4482a) == null) ? new cu0(executor) : ha0Var;
    }

    /* JADX WARN: Code duplicated, block: B:55:0x00b4  */
    /* JADX INFO: renamed from: v */
    public static f44 m7239v(wd3 wd3Var) {
        List list;
        wr3 wr3Var;
        List list2;
        tr3 tr3Var;
        String str;
        List list3;
        C2692q7 c2692q7;
        List list4;
        tr3 tr3Var2;
        String str2;
        Integer numM4999r;
        String str3;
        dq1 dq1Var;
        tr3 tr3Var3;
        C3012xq c3012xq;
        C3012xq c3012xq2;
        fj2 fj2Var;
        wd3Var.getClass();
        wr3 wr3Var2 = wd3Var.f18246c;
        Object obj = null;
        if (wr3Var2 != null && (list = wr3Var2.f18515a) != null) {
            ArrayList arrayListM11381d = xr3.m11381d(list);
            Set set = b93.f1387a;
            gj2 gj2Var = wd3Var.f18254k;
            a93 a93VarM1347a = b93.m1347a((gj2Var == null || (fj2Var = gj2Var.f5948a) == null) ? null : fj2Var.f5084a);
            String str4 = wd3Var.f18249f;
            if (str4 != null && (wr3Var = wd3Var.f18244a) != null && (list2 = wr3Var.f18515a) != null && (tr3Var = (tr3) h10.m4362D0(list2)) != null && (str = tr3Var.f16463a) != null && (list3 = (List) h10.m4362D0(arrayListM11381d)) != null) {
                ArrayList<tr3> arrayListM11380c = xr3.m11380c(list3);
                ArrayList arrayList = new ArrayList(j10.m6215t0(arrayListM11380c, 10));
                for (tr3 tr3Var4 : arrayListM11380c) {
                    String str5 = tr3Var4.f16463a;
                    xr2 xr2Var = tr3Var4.f16464b;
                    arrayList.add(new C2657pe(str5, (xr2Var == null || (c3012xq2 = xr2Var.f19137c) == null) ? null : c3012xq2.f19115b));
                }
                List list5 = (List) h10.m4364F0(1, arrayListM11381d);
                if (list5 == null || (tr3Var3 = (tr3) h10.m4362D0(list5)) == null) {
                    c2692q7 = null;
                } else {
                    xr2 xr2Var2 = tr3Var3.f16464b;
                    if ((xr2Var2 != null ? xr2Var2.f19137c : null) == null) {
                        tr3Var3 = null;
                    }
                    if (tr3Var3 != null) {
                        String str6 = tr3Var3.f16463a;
                        xr2 xr2Var3 = tr3Var3.f16464b;
                        String str7 = (xr2Var3 == null || (c3012xq = xr2Var3.f19137c) == null) ? null : c3012xq.f19115b;
                        str7.getClass();
                        c2692q7 = new C2692q7(str6, str7);
                    } else {
                        c2692q7 = null;
                    }
                }
                wr3 wr3Var3 = wd3Var.f18245b;
                if (wr3Var3 != null && (list4 = wr3Var3.f18515a) != null && (tr3Var2 = (tr3) h10.m4362D0(list4)) != null && (str2 = tr3Var2.f16463a) != null && (numM4999r = im4.m4999r(str2)) != null) {
                    String strM11377a = wd3Var.f18255l.m11377a();
                    be4 be4Var = (be4) h10.m4369K0(wd3Var.f18252i.f8379a);
                    if (be4Var != null && (str3 = be4Var.f1488a) != null) {
                        List list6 = wd3Var.f18248e;
                        if (list6 != null) {
                            for (Object obj2 : list6) {
                                C2530mn c2530mn = ((C2570nn) obj2).f11273a;
                                if (nz1.m7903b((c2530mn == null || (dq1Var = c2530mn.f10701a) == null) ? null : dq1Var.f3861a, "MUSIC_EXPLICIT_BADGE")) {
                                    obj = obj2;
                                    break;
                                }
                            }
                            obj = (C2570nn) obj;
                        }
                        return new f44(str4, str, arrayList, c2692q7, numM4999r, strM11377a, str3, obj != null, null, null, a93VarM1347a.f163a, a93VarM1347a.f164b, 19648);
                    }
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: y */
    public static long m7240y(long j, long j2) {
        i15.m4776g(j, CmcdData.OBJECT_TYPE_AUDIO_ONLY);
        i15.m4776g(j2, "b");
        if (j == 0) {
            return j2;
        }
        if (j2 == 0) {
            return j;
        }
        int iNumberOfTrailingZeros = Long.numberOfTrailingZeros(j);
        long jNumberOfTrailingZeros = j >> iNumberOfTrailingZeros;
        int iNumberOfTrailingZeros2 = Long.numberOfTrailingZeros(j2);
        long j3 = j2 >> iNumberOfTrailingZeros2;
        while (jNumberOfTrailingZeros != j3) {
            long j4 = jNumberOfTrailingZeros - j3;
            long j5 = (j4 >> 63) & j4;
            long j6 = (j4 - j5) - j5;
            j3 += j5;
            jNumberOfTrailingZeros = j6 >> Long.numberOfTrailingZeros(j6);
        }
        return jNumberOfTrailingZeros << Math.min(iNumberOfTrailingZeros, iNumberOfTrailingZeros2);
    }

    /* JADX INFO: renamed from: z */
    public static final String m7241z(Object obj) {
        return Integer.toHexString(System.identityHashCode(obj));
    }

    /* JADX INFO: renamed from: J */
    public abstract void mo3495J(C2772s0 c2772s0, C2772s0 c2772s1);

    /* JADX INFO: renamed from: K */
    public abstract void mo3496K(C2772s0 c2772s0, Thread thread);

    /* JADX INFO: renamed from: b */
    public abstract boolean mo3497b(AbstractC2856u0 abstractC2856u0, C1293d0 c1293d0, C1293d0 c1293d1);

    /* JADX INFO: renamed from: c */
    public abstract boolean mo3498c(AbstractC2856u0 abstractC2856u0, Object obj, Object obj2);

    /* JADX INFO: renamed from: d */
    public abstract boolean mo3499d(AbstractC2856u0 abstractC2856u0, C2772s0 c2772s0, C2772s0 c2772s1);

    /* JADX INFO: renamed from: w */
    public abstract C1293d0 mo3500w(AbstractC2856u0 abstractC2856u0);

    /* JADX INFO: renamed from: x */
    public abstract C2772s0 mo3501x(AbstractC2856u0 abstractC2856u0);
}
