package p000;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Trace;
import android.text.TextUtils;
import android.util.Log;
import androidx.media3.common.C0104C;
import androidx.media3.extractor.metadata.icy.IcyHeaders;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.C0618a;
import com.google.firebase.messaging.FirebaseMessaging;
import com.google.firebase.messaging.FirebaseMessagingService;
import io.ktor.sse.ServerSentEventKt;
import java.security.GeneralSecurityException;
import java.security.InvalidKeyException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.AbstractC2425a;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class q65 implements vr0, ys4 {

    /* JADX INFO: renamed from: a */
    public static final jg1 f13903a = new jg1(15);

    /* JADX INFO: renamed from: b */
    public static final l22 f13904b = new l22(2);

    /* JADX INFO: renamed from: c */
    public static final /* synthetic */ int[] f13905c = {1, 2, 3, 4, 5, 6, 7};

    /* JADX INFO: renamed from: d */
    public static final byte[] f13906d = new byte[0];

    public q65(gk5 gk5Var) {
        new Rect();
    }

    /* JADX INFO: renamed from: A */
    public static final long m9061A(int i, dp0 dp0Var) {
        if (dp0Var.compareTo(dp0.SECONDS) > 0) {
            return m9062B(i, dp0Var);
        }
        return m9084l(TimeUnit.NANOSECONDS.convert(i, dp0Var.f3836a));
    }

    /* JADX INFO: renamed from: B */
    public static final long m9062B(long j, dp0 dp0Var) {
        TimeUnit timeUnit = dp0Var.f3836a;
        TimeUnit timeUnit2 = TimeUnit.NANOSECONDS;
        long jConvert = timeUnit.convert(4611686018426999999L, timeUnit2);
        if ((-jConvert) <= j && j <= jConvert) {
            return m9084l(timeUnit2.convert(j, timeUnit));
        }
        if (dp0Var.compareTo(dp0.MILLISECONDS) < 0) {
            return m9083k(w95.m10944g(TimeUnit.MILLISECONDS.convert(j, timeUnit), -4611686018427387903L, 4611686018427387903L));
        }
        long jSignum = Long.signum(j);
        if (j < C0104C.TIME_UNSET) {
            j = -9223372036854775807L;
        }
        return m9083k(w95.m10948i(Math.abs(j), dp0Var) * jSignum);
    }

    /* JADX INFO: renamed from: C */
    public static final Object m9063C(long j, ba1 ba1Var, z80 z80Var) {
        if (j <= 0) {
            throw new af4("Timed out immediately", null);
        }
        Object objM9093u = m9093u(new bf4(j, z80Var), ba1Var);
        vz1.getCOROUTINE_SUSPENDED();
        return objM9093u;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: D */
    public static final Object m9064D(long j, ba1 ba1Var, z80 z80Var) {
        cf4 cf4Var;
        bm3 bm3Var;
        if (z80Var instanceof cf4) {
            cf4Var = (cf4) z80Var;
            int i = cf4Var.f2228c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cf4Var.f2228c = i - Integer.MIN_VALUE;
            } else {
                cf4Var = new cf4(z80Var);
            }
        } else {
            cf4Var = new cf4(z80Var);
        }
        Object obj = cf4Var.f2227b;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = cf4Var.f2228c;
        if (i2 == 0) {
            AbstractC2425a.m6890b(obj);
            if (j > 0) {
                bm3 bm3Var2 = new bm3();
                try {
                    cf4Var.f2226a = bm3Var2;
                    cf4Var.f2228c = 1;
                    bf4 bf4Var = new bf4(j, cf4Var);
                    bm3Var2.f1638a = bf4Var;
                    Object objM9093u = m9093u(bf4Var, ba1Var);
                    vz1.getCOROUTINE_SUSPENDED();
                    return objM9093u == coroutine_suspended ? coroutine_suspended : objM9093u;
                } catch (af4 e) {
                    e = e;
                    bm3Var = bm3Var2;
                }
            }
            return null;
        }
        if (i2 != 1) {
            C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        bm3Var = cf4Var.f2226a;
        try {
            AbstractC2425a.m6890b(obj);
            return obj;
        } catch (af4 e2) {
            e = e2;
        }
        if (e.f266a != bm3Var.f1638a) {
            throw e;
        }
        return null;
    }

    /* JADX INFO: renamed from: E */
    public static py5 m9065E(xw5 xw5Var) throws GeneralSecurityException {
        um5 um5Var = xw5Var.f19255e;
        if (um5Var instanceof gp5) {
            return new xc2((gp5) um5Var);
        }
        if (um5Var instanceof ro5) {
            return new C2990x7((ro5) um5Var);
        }
        if (um5Var instanceof yv5) {
            return new C2990x7((yv5) um5Var);
        }
        throw new GeneralSecurityException("Unsupported DEM parameters: ".concat(String.valueOf(um5Var)));
    }

    /* JADX INFO: renamed from: F */
    public static void m9066F() {
        try {
            if (jv5.m6603a()) {
                throw new GeneralSecurityException("Cannot use non-FIPS-compliant AeadConfigurationV1 in FIPS mode");
            }
        } catch (GeneralSecurityException e) {
            a34.m140m(e);
        }
    }

    /* JADX INFO: renamed from: G */
    public static boolean m9067G(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    /* JADX INFO: renamed from: H */
    public static byte[] m9068H() {
        byte[] bArrM4056a = g56.m4056a(32);
        bArrM4056a[0] = (byte) (bArrM4056a[0] | 7);
        byte b = (byte) (bArrM4056a[31] & 63);
        bArrM4056a[31] = b;
        bArrM4056a[31] = (byte) (b | 128);
        return bArrM4056a;
    }

    /* JADX INFO: renamed from: I */
    public static byte[] m9069I(byte[] bArr) throws InvalidKeyException {
        if (bArr.length != 32) {
            throw new InvalidKeyException("Private key must have 32 bytes.");
        }
        byte[] bArr2 = new byte[32];
        bArr2[0] = 9;
        return m9070J(bArr, bArr2);
    }

    /* JADX INFO: renamed from: J */
    public static byte[] m9070J(byte[] bArr, byte[] bArr2) throws InvalidKeyException {
        int i = 32;
        if (bArr.length != 32) {
            throw new InvalidKeyException("Private key must have 32 bytes.");
        }
        long[] jArr = new long[11];
        byte[] bArrCopyOf = Arrays.copyOf(bArr, 32);
        int i2 = 0;
        bArrCopyOf[0] = (byte) (bArrCopyOf[0] & 248);
        byte b = (byte) (bArrCopyOf[31] & 127);
        bArrCopyOf[31] = b;
        bArrCopyOf[31] = (byte) (b | 64);
        if (bArr2.length != 32) {
            throw new InvalidKeyException("Public key length is not 32-byte");
        }
        byte[] bArrCopyOf2 = Arrays.copyOf(bArr2, bArr2.length);
        bArrCopyOf2[31] = (byte) (bArrCopyOf2[31] & 127);
        int i3 = 0;
        while (true) {
            byte[][] bArr3 = rl5.f14871d;
            if (i3 >= 7) {
                int i4 = 10;
                long[] jArr2 = new long[10];
                for (int i5 = 0; i5 < 10; i5++) {
                    int i6 = vx5.f17950j[i5];
                    jArr2[i5] = (((((long) (bArrCopyOf2[i6 + 3] & 255)) << 24) | ((((long) (bArrCopyOf2[i6] & 255)) | (((long) (bArrCopyOf2[i6 + 1] & 255)) << 8)) | (((long) (bArrCopyOf2[i6 + 2] & 255)) << 16))) >> vx5.f17951k[i5]) & ((long) vx5.f17952l[i5 & 1]);
                }
                long[] jArr3 = new long[19];
                long[] jArr4 = new long[19];
                jArr4[0] = 1;
                long[] jArr5 = new long[19];
                jArr5[0] = 1;
                long[] jArr6 = new long[19];
                long[] jArr7 = new long[19];
                long[] jArr8 = new long[19];
                jArr8[0] = 1;
                long[] jArr9 = new long[19];
                long[] jArr10 = new long[19];
                jArr10[0] = 1;
                System.arraycopy(jArr2, 0, jArr3, 0, 10);
                while (i2 < i) {
                    int i7 = bArrCopyOf[31 - i2] & 255;
                    int i8 = 0;
                    while (i8 < 8) {
                        int i9 = (i7 >> (7 - i8)) & 1;
                        rl5.m9569F(jArr5, jArr3, i9);
                        rl5.m9569F(jArr6, jArr4, i9);
                        byte[] bArr4 = bArrCopyOf;
                        long[] jArrCopyOf = Arrays.copyOf(jArr5, 10);
                        int i10 = i7;
                        long[] jArr11 = new long[19];
                        int i11 = i2;
                        long[] jArr12 = new long[19];
                        int i12 = i8;
                        long[] jArr13 = new long[19];
                        long[] jArr14 = jArr;
                        long[] jArr15 = new long[19];
                        long[] jArr16 = new long[19];
                        long[] jArr17 = jArr10;
                        long[] jArr18 = new long[19];
                        long[] jArr19 = new long[19];
                        vx5.m10761K(jArr5, jArr5, jArr6);
                        vx5.m10759I(jArr6, jArrCopyOf, jArr6);
                        long[] jArrCopyOf2 = Arrays.copyOf(jArr3, 10);
                        vx5.m10761K(jArr3, jArr3, jArr4);
                        vx5.m10759I(jArr4, jArrCopyOf2, jArr4);
                        vx5.m10757G(jArr15, jArr3, jArr6);
                        vx5.m10757G(jArr16, jArr5, jArr4);
                        vx5.m10755E(jArr15);
                        vx5.m10785z(jArr15);
                        vx5.m10755E(jArr16);
                        vx5.m10785z(jArr16);
                        long[] jArr20 = jArr3;
                        System.arraycopy(jArr15, 0, jArrCopyOf2, 0, 10);
                        vx5.m10761K(jArr15, jArr15, jArr16);
                        vx5.m10759I(jArr16, jArrCopyOf2, jArr16);
                        vx5.m10756F(jArr19, jArr15);
                        vx5.m10756F(jArr18, jArr16);
                        vx5.m10757G(jArr16, jArr18, jArr2);
                        vx5.m10755E(jArr16);
                        vx5.m10785z(jArr16);
                        System.arraycopy(jArr19, 0, jArr7, 0, 10);
                        System.arraycopy(jArr16, 0, jArr8, 0, 10);
                        vx5.m10756F(jArr12, jArr5);
                        vx5.m10756F(jArr13, jArr6);
                        vx5.m10757G(jArr9, jArr12, jArr13);
                        vx5.m10755E(jArr9);
                        vx5.m10785z(jArr9);
                        vx5.m10759I(jArr13, jArr12, jArr13);
                        Arrays.fill(jArr11, 10, 18, 0L);
                        int i13 = 0;
                        for (int i14 = 10; i13 < i14; i14 = 10) {
                            jArr11[i13] = jArr13[i13] * 121665;
                            i13++;
                        }
                        vx5.m10785z(jArr11);
                        vx5.m10761K(jArr11, jArr11, jArr12);
                        vx5.m10757G(jArr17, jArr13, jArr11);
                        vx5.m10755E(jArr17);
                        vx5.m10785z(jArr17);
                        rl5.m9569F(jArr9, jArr7, i9);
                        rl5.m9569F(jArr17, jArr8, i9);
                        i8 = i12 + 1;
                        long[] jArr21 = jArr5;
                        jArr5 = jArr9;
                        jArr9 = jArr21;
                        long[] jArr22 = jArr6;
                        jArr6 = jArr17;
                        jArr10 = jArr22;
                        long[] jArr23 = jArr8;
                        jArr8 = jArr4;
                        jArr4 = jArr23;
                        i7 = i10;
                        jArr3 = jArr7;
                        bArrCopyOf = bArr4;
                        i2 = i11;
                        jArr = jArr14;
                        jArr7 = jArr20;
                    }
                    i2++;
                    i = 32;
                    i4 = 10;
                }
                long[] jArr24 = jArr;
                int i15 = i4;
                long[] jArr25 = new long[i15];
                long[] jArr26 = new long[i15];
                long[] jArr27 = new long[i15];
                long[] jArr28 = new long[i15];
                long[] jArr29 = new long[i15];
                long[] jArr30 = new long[i15];
                long[] jArr31 = new long[i15];
                long[] jArr32 = new long[i15];
                long[] jArr33 = new long[i15];
                long[] jArr34 = new long[i15];
                long[] jArr35 = jArr3;
                long[] jArr36 = new long[i15];
                vx5.m10756F(jArr26, jArr6);
                vx5.m10756F(jArr36, jArr26);
                vx5.m10756F(jArr34, jArr36);
                vx5.m10751A(jArr27, jArr34, jArr6);
                vx5.m10751A(jArr28, jArr27, jArr26);
                vx5.m10756F(jArr34, jArr28);
                vx5.m10751A(jArr29, jArr34, jArr27);
                vx5.m10756F(jArr34, jArr29);
                vx5.m10756F(jArr36, jArr34);
                vx5.m10756F(jArr34, jArr36);
                vx5.m10756F(jArr36, jArr34);
                vx5.m10756F(jArr34, jArr36);
                vx5.m10751A(jArr30, jArr34, jArr29);
                vx5.m10756F(jArr34, jArr30);
                vx5.m10756F(jArr36, jArr34);
                for (int i16 = 2; i16 < 10; i16 += 2) {
                    vx5.m10756F(jArr34, jArr36);
                    vx5.m10756F(jArr36, jArr34);
                }
                vx5.m10751A(jArr31, jArr36, jArr30);
                vx5.m10756F(jArr34, jArr31);
                vx5.m10756F(jArr36, jArr34);
                for (int i17 = 2; i17 < 20; i17 += 2) {
                    vx5.m10756F(jArr34, jArr36);
                    vx5.m10756F(jArr36, jArr34);
                }
                vx5.m10751A(jArr34, jArr36, jArr31);
                vx5.m10756F(jArr36, jArr34);
                vx5.m10756F(jArr34, jArr36);
                for (int i18 = 2; i18 < 10; i18 += 2) {
                    vx5.m10756F(jArr36, jArr34);
                    vx5.m10756F(jArr34, jArr36);
                }
                vx5.m10751A(jArr32, jArr34, jArr30);
                vx5.m10756F(jArr34, jArr32);
                vx5.m10756F(jArr36, jArr34);
                for (int i19 = 2; i19 < 50; i19 += 2) {
                    vx5.m10756F(jArr34, jArr36);
                    vx5.m10756F(jArr36, jArr34);
                }
                vx5.m10751A(jArr33, jArr36, jArr32);
                vx5.m10756F(jArr36, jArr33);
                vx5.m10756F(jArr34, jArr36);
                for (int i20 = 2; i20 < 100; i20 += 2) {
                    vx5.m10756F(jArr36, jArr34);
                    vx5.m10756F(jArr34, jArr36);
                }
                vx5.m10751A(jArr36, jArr34, jArr33);
                vx5.m10756F(jArr34, jArr36);
                vx5.m10756F(jArr36, jArr34);
                for (int i21 = 2; i21 < 50; i21 += 2) {
                    vx5.m10756F(jArr34, jArr36);
                    vx5.m10756F(jArr36, jArr34);
                }
                vx5.m10751A(jArr34, jArr36, jArr32);
                vx5.m10756F(jArr36, jArr34);
                vx5.m10756F(jArr34, jArr36);
                vx5.m10756F(jArr36, jArr34);
                vx5.m10756F(jArr34, jArr36);
                vx5.m10756F(jArr36, jArr34);
                vx5.m10751A(jArr25, jArr36, jArr28);
                vx5.m10751A(jArr24, jArr5, jArr25);
                long[] jArr37 = new long[10];
                long[] jArr38 = new long[10];
                long[] jArr39 = new long[11];
                long[] jArr40 = new long[11];
                long[] jArr41 = new long[11];
                vx5.m10751A(jArr37, jArr2, jArr24);
                vx5.m10761K(jArr38, jArr2, jArr24);
                long[] jArr42 = new long[10];
                jArr42[0] = 486662;
                vx5.m10761K(jArr40, jArr38, jArr42);
                vx5.m10751A(jArr40, jArr40, jArr4);
                vx5.m10761K(jArr40, jArr40, jArr35);
                vx5.m10751A(jArr40, jArr40, jArr37);
                vx5.m10751A(jArr40, jArr40, jArr35);
                for (int i22 = 0; i22 < 10; i22++) {
                    jArr39[i22] = jArr40[i22] * 4;
                }
                vx5.m10785z(jArr39);
                vx5.m10751A(jArr40, jArr37, jArr4);
                vx5.m10759I(jArr40, jArr40, jArr4);
                vx5.m10751A(jArr41, jArr38, jArr35);
                vx5.m10761K(jArr40, jArr40, jArr41);
                vx5.m10756F(jArr40, jArr40);
                if (MessageDigest.isEqual(vx5.m10760J(jArr39), vx5.m10760J(jArr40))) {
                    return vx5.m10760J(jArr24);
                }
                C0522cg.m1953m("Arithmetic error in curve multiplication with the public key: ".concat(im4.m4972B(bArr2)));
                return null;
            }
            if (MessageDigest.isEqual(bArr3[i3], bArrCopyOf2)) {
                throw new InvalidKeyException("Banned public key: ".concat(im4.m4972B(bArr3[i3])));
            }
            i3++;
        }
    }

    /* JADX INFO: renamed from: K */
    public static int[] m9071K() {
        return (int[]) f13905c.clone();
    }

    /* JADX INFO: renamed from: L */
    public static void m9072L(nc6 nc6Var) {
        if (m9074N(nc6Var) || ((pa6) nc6Var).f13291a == null) {
            Trace.beginSection(((pa6) nc6Var).f13293c);
            m9075O(nc6Var);
        } else {
            m9072L(((pa6) nc6Var).f13291a);
            m9075O(nc6Var);
        }
    }

    /* JADX INFO: renamed from: M */
    public static void m9073M(nc6 nc6Var) {
        if (m9074N(nc6Var) || ((pa6) nc6Var).f13291a == null) {
            Trace.endSection();
            Trace.endSection();
        } else {
            Trace.endSection();
            m9073M(((pa6) nc6Var).f13291a);
        }
    }

    /* JADX INFO: renamed from: N */
    public static boolean m9074N(nc6 nc6Var) {
        return ((pa6) nc6Var).f13295e != Thread.currentThread();
    }

    /* JADX INFO: renamed from: O */
    public static void m9075O(nc6 nc6Var) {
        String strSubstring = ((pa6) nc6Var).f13294d;
        AtomicReference atomicReference = fb6.f4933a;
        if (strSubstring.length() > 127) {
            strSubstring = strSubstring.substring(0, 127);
        }
        Trace.beginSection(strSubstring);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: d */
    public static final Object m9076d(zd4 zd4Var, da1 da1Var, Throwable th, z80 z80Var) {
        b31 b31Var;
        if (z80Var instanceof b31) {
            b31Var = (b31) z80Var;
            int i = b31Var.f1279c;
            if ((i & Integer.MIN_VALUE) != 0) {
                b31Var.f1279c = i - Integer.MIN_VALUE;
            } else {
                b31Var = new b31(z80Var);
            }
        } else {
            b31Var = new b31(z80Var);
        }
        Object obj = b31Var.f1278b;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = b31Var.f1279c;
        try {
            if (i2 == 0) {
                AbstractC2425a.m6890b(obj);
                b31Var.f1277a = th;
                b31Var.f1279c = 1;
                if (da1Var.invoke(zd4Var, th, b31Var) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                th = b31Var.f1277a;
                AbstractC2425a.m6890b(obj);
            }
            return Unit.INSTANCE;
        } catch (Throwable th2) {
            if (th != null && th != th2) {
                dc0.m2966G(th2, th);
            }
            throw th2;
        }
    }

    /* JADX INFO: renamed from: e */
    public static final String m9077e(Object[] objArr, int i, int i2, AbstractC2941w1 abstractC2941w1) {
        StringBuilder sb = new StringBuilder((i2 * 3) + 2);
        sb.append("[");
        for (int i3 = 0; i3 < i2; i3++) {
            if (i3 > 0) {
                sb.append(", ");
            }
            Object obj = objArr[i + i3];
            if (obj == abstractC2941w1) {
                sb.append("(this Collection)");
            } else {
                sb.append(obj);
            }
        }
        sb.append("]");
        return sb.toString();
    }

    /* JADX INFO: renamed from: f */
    public static final long m9078f(long j, long j2) {
        if (j != 4611686018427387903L && j != -4611686018427387903L) {
            return (j2 == 4611686018427387903L || j2 == -4611686018427387903L) ? j2 : w95.m10944g(j + j2, -4611686018427387903L, 4611686018427387903L);
        }
        if ((-4611686018427387903L >= j2 || j2 >= 4611686018427387903L) && (j2 ^ j) < 0) {
            return 9223372036854759646L;
        }
        return j;
    }

    /* JADX INFO: renamed from: g */
    public static final String m9079g(Number number, Number number2) {
        return "Random range is empty: [" + number + ", " + number2 + ").";
    }

    /* JADX INFO: renamed from: h */
    public static byte[] m9080h(ArrayDeque arrayDeque, int i) {
        if (arrayDeque.isEmpty()) {
            return new byte[0];
        }
        byte[] bArr = (byte[]) arrayDeque.remove();
        if (bArr.length == i) {
            return bArr;
        }
        int length = i - bArr.length;
        byte[] bArrCopyOf = Arrays.copyOf(bArr, i);
        while (length > 0) {
            byte[] bArr2 = (byte[]) arrayDeque.remove();
            int iMin = Math.min(length, bArr2.length);
            System.arraycopy(bArr2, 0, bArrCopyOf, i - length, iMin);
            length -= iMin;
        }
        return bArrCopyOf;
    }

    /* JADX INFO: renamed from: i */
    public static q65 m9081i(gk5 gk5Var, int i) {
        if (i == 0) {
            return new z63(gk5Var);
        }
        if (i == 1) {
            return new z63(gk5Var);
        }
        C0522cg.m1952l("invalid orientation");
        return null;
    }

    /* JADX INFO: renamed from: j */
    public static boolean m9082j() {
        ApplicationInfo applicationInfo;
        Bundle bundle;
        try {
            C0618a.m2196e();
            C0618a c0618aM2196e = C0618a.m2196e();
            c0618aM2196e.m2200a();
            Context context = c0618aM2196e.f2641a;
            SharedPreferences sharedPreferences = context.getSharedPreferences("com.google.firebase.messaging", 0);
            if (sharedPreferences.contains("export_to_big_query")) {
                return sharedPreferences.getBoolean("export_to_big_query", false);
            }
            try {
                PackageManager packageManager = context.getPackageManager();
                if (packageManager != null && (applicationInfo = packageManager.getApplicationInfo(context.getPackageName(), 128)) != null && (bundle = applicationInfo.metaData) != null && bundle.containsKey("delivery_metrics_exported_to_big_query_enabled")) {
                    return applicationInfo.metaData.getBoolean("delivery_metrics_exported_to_big_query_enabled", false);
                }
            } catch (PackageManager.NameNotFoundException unused) {
            }
            return false;
        } catch (IllegalStateException unused2) {
            Log.i("FirebaseMessaging", "FirebaseApp has not being initialized. Device might be in direct boot mode. Skip exporting delivery metrics to Big Query");
            return false;
        }
    }

    /* JADX INFO: renamed from: k */
    public static final long m9083k(long j) {
        long j2 = (j << 1) + 1;
        ap0.Companion.getClass();
        int i = bp0.f1657a;
        return j2;
    }

    /* JADX INFO: renamed from: l */
    public static final long m9084l(long j) {
        long j2 = j << 1;
        ap0.Companion.getClass();
        int i = bp0.f1657a;
        return j2;
    }

    /* JADX INFO: renamed from: m */
    public static Object m9085m(String str, Collection collection) {
        Iterator it = collection.iterator();
        return it.hasNext() ? it.next() : str;
    }

    /* JADX INFO: renamed from: n */
    public static Object m9086n(Iterable iterable) {
        Object next;
        if (!(iterable instanceof List)) {
            Iterator it = iterable.iterator();
            do {
                next = it.next();
            } while (it.hasNext());
            return next;
        }
        List list = (List) iterable;
        if (!list.isEmpty()) {
            return list.get(list.size() - 1);
        }
        qg1.m9207o();
        return null;
    }

    /* JADX INFO: renamed from: o */
    public static Object m9087o(Iterable iterable) {
        Object next;
        if (iterable instanceof Collection) {
            if (((Collection) iterable).isEmpty()) {
                return null;
            }
            if (iterable instanceof List) {
                List list = (List) iterable;
                return list.get(list.size() - 1);
            }
        }
        Iterator it = iterable.iterator();
        if (!it.hasNext()) {
            return null;
        }
        do {
            next = it.next();
        } while (it.hasNext());
        return next;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0027  */
    /* JADX INFO: renamed from: p */
    public static byte[] m9088p(Context context, String str) {
        MessageDigest messageDigest;
        PackageInfo packageInfoM11532b = cy4.m2831a(context).m11532b(64, str);
        Signature[] signatureArr = packageInfoM11532b.signatures;
        if (signatureArr != null && signatureArr.length == 1) {
            for (int i = 0; i < 2; i++) {
                try {
                    messageDigest = MessageDigest.getInstance("SHA1");
                    if (messageDigest != null) {
                        if (messageDigest != null) {
                            return messageDigest.digest(packageInfoM11532b.signatures[0].toByteArray());
                        }
                    }
                } catch (NoSuchAlgorithmException unused) {
                }
            }
            messageDigest = null;
            if (messageDigest != null) {
                return messageDigest.digest(packageInfoM11532b.signatures[0].toByteArray());
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0176  */
    /* JADX WARN: Code duplicated, block: B:106:0x018f  */
    /* JADX WARN: Code duplicated, block: B:108:0x0198  */
    /* JADX WARN: Code duplicated, block: B:109:0x019b  */
    /* JADX WARN: Code duplicated, block: B:118:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:119:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:132:0x014f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:134:0x0088 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:138:0x016b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:140:0x01a4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:142:0x0185 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:40:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:42:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:45:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:47:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:48:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:49:0x00d5 A[PHI: r6
  0x00d5: PHI (r6v21 java.lang.String) = (r6v20 java.lang.String), (r6v33 java.lang.String) binds: [B:44:0x00bd, B:48:0x00cf] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:51:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:52:0x00df  */
    /* JADX WARN: Code duplicated, block: B:55:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:57:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:59:0x00ee A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:60:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:63:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:66:0x0105  */
    /* JADX WARN: Code duplicated, block: B:67:0x0107  */
    /* JADX WARN: Code duplicated, block: B:74:0x011b  */
    /* JADX WARN: Code duplicated, block: B:75:0x011e  */
    /* JADX WARN: Code duplicated, block: B:78:0x0128  */
    /* JADX WARN: Code duplicated, block: B:79:0x012a  */
    /* JADX WARN: Code duplicated, block: B:82:0x0133  */
    /* JADX WARN: Code duplicated, block: B:83:0x0136  */
    /* JADX WARN: Code duplicated, block: B:86:0x0140  */
    /* JADX WARN: Code duplicated, block: B:87:0x0143  */
    /* JADX WARN: Code duplicated, block: B:94:0x015e  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: q */
    public static void m9089q(Intent intent) {
        int iIntValue;
        int i;
        String string;
        uk2 uk2Var;
        String string2;
        Object[] objArr;
        String string3;
        String str;
        String string4;
        String str2;
        String string5;
        String str3;
        String string6;
        String str4;
        String string7;
        String str5;
        long j;
        long j2;
        C0618a c0618aM2196e;
        x11 x11Var;
        String str6;
        String str7;
        String[] strArrSplit;
        String str8;
        if (m9094v(intent)) {
            m9090r(intent.getExtras(), "_nr");
        }
        int i2 = 0;
        if ((intent == null || FirebaseMessagingService.ACTION_DIRECT_BOOT_REMOTE_INTENT.equals(intent.getAction())) ? false : m9082j()) {
            yk4 yk4Var = (yk4) FirebaseMessaging.f2889m.get();
            if (yk4Var == null) {
                Log.e("FirebaseMessaging", "TransportFactory is null. Skip exporting message delivery metrics to Big Query");
                return;
            }
            wk2 wk2Var = null;
            str = null;
            String str9 = null;
            if (intent != null) {
                Bundle extras = intent.getExtras();
                if (extras == null) {
                    extras = Bundle.EMPTY;
                }
                Object obj = extras.get("google.ttl");
                if (obj instanceof Integer) {
                    iIntValue = ((Integer) obj).intValue();
                } else {
                    if (obj instanceof String) {
                        try {
                            iIntValue = Integer.parseInt((String) obj);
                        } catch (NumberFormatException unused) {
                            Log.w("FirebaseMessaging", "Invalid TTL: " + obj);
                            i = 0;
                        }
                    }
                    i = 0;
                    string = extras.getString("google.to");
                    if (TextUtils.isEmpty(string)) {
                        try {
                            string = (String) Tasks.await(l11.m7025d(C0618a.m2196e()).m7028c());
                        } catch (InterruptedException | ExecutionException e) {
                            qg1.m9205m(e);
                            return;
                        }
                    }
                    String str10 = string;
                    C0618a c0618aM2196e2 = C0618a.m2196e();
                    c0618aM2196e2.m2200a();
                    String packageName = c0618aM2196e2.f2641a.getPackageName();
                    if (kd1.m6733t(extras)) {
                        uk2Var = uk2.DISPLAY_NOTIFICATION;
                    } else {
                        uk2Var = uk2.DATA_MESSAGE;
                    }
                    uk2 uk2Var2 = uk2Var;
                    string2 = extras.getString("google.delivered_priority");
                    if (string2 != null) {
                        if ("high".equals(string2)) {
                            objArr = 1;
                        } else if ("normal".equals(string2)) {
                            objArr = 2;
                        } else {
                            objArr = 0;
                        }
                    } else if (IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE.equals(extras.getString("google.priority_reduced"))) {
                        objArr = 2;
                    } else {
                        string2 = extras.getString("google.priority");
                        if ("high".equals(string2)) {
                            objArr = 1;
                        } else if ("normal".equals(string2)) {
                            objArr = 2;
                        } else {
                            objArr = 0;
                        }
                    }
                    if (objArr == 2) {
                        i2 = 5;
                    } else if (objArr == 1) {
                        i2 = 10;
                    }
                    int i3 = i2;
                    string3 = extras.getString("google.message_id");
                    if (string3 == null) {
                        string3 = extras.getString("message_id");
                    }
                    if (string3 != null) {
                        str = string3;
                    } else {
                        str = "";
                    }
                    string4 = extras.getString("from");
                    if (string4 != null && string4.startsWith("/topics/")) {
                        str9 = string4;
                    }
                    if (str9 != null) {
                        str2 = str9;
                    } else {
                        str2 = "";
                    }
                    string5 = extras.getString("collapse_key");
                    if (string5 != null) {
                        str3 = string5;
                    } else {
                        str3 = "";
                    }
                    string6 = extras.getString("google.c.a.m_l");
                    if (string6 != null) {
                        str4 = string6;
                    } else {
                        str4 = "";
                    }
                    string7 = extras.getString("google.c.a.c_l");
                    if (string7 != null) {
                        str5 = string7;
                    } else {
                        str5 = "";
                    }
                    if (extras.containsKey("google.c.sender.id")) {
                        try {
                            j = Long.parseLong(extras.getString("google.c.sender.id"));
                        } catch (NumberFormatException e2) {
                            Log.w("FirebaseMessaging", "error parsing project number", e2);
                            c0618aM2196e = C0618a.m2196e();
                            x11Var = c0618aM2196e.f2643c;
                            c0618aM2196e.m2200a();
                            str6 = x11Var.f18664e;
                            if (str6 != null) {
                                try {
                                    j = Long.parseLong(str6);
                                } catch (NumberFormatException e3) {
                                    Log.w("FirebaseMessaging", "error parsing sender ID", e3);
                                    c0618aM2196e.m2200a();
                                    str7 = x11Var.f18661b;
                                    if (str7.startsWith("1:")) {
                                        strArrSplit = str7.split(ServerSentEventKt.COLON);
                                        if (strArrSplit.length < 2) {
                                            j = 0;
                                        } else {
                                            str8 = strArrSplit[1];
                                            if (str8.isEmpty()) {
                                                j = 0;
                                            } else {
                                                try {
                                                    j = Long.parseLong(str8);
                                                } catch (NumberFormatException e4) {
                                                    Log.w("FirebaseMessaging", "error parsing app ID", e4);
                                                    j = 0;
                                                }
                                            }
                                        }
                                    } else {
                                        try {
                                            j = Long.parseLong(str7);
                                        } catch (NumberFormatException e5) {
                                            Log.w("FirebaseMessaging", "error parsing app ID", e5);
                                            j = 0;
                                        }
                                    }
                                }
                            } else {
                                c0618aM2196e.m2200a();
                                str7 = x11Var.f18661b;
                                if (str7.startsWith("1:")) {
                                    j = Long.parseLong(str7);
                                } else {
                                    strArrSplit = str7.split(ServerSentEventKt.COLON);
                                    if (strArrSplit.length < 2) {
                                        j = 0;
                                    } else {
                                        str8 = strArrSplit[1];
                                        if (str8.isEmpty()) {
                                            j = 0;
                                        } else {
                                            j = Long.parseLong(str8);
                                        }
                                    }
                                }
                            }
                        }
                    } else {
                        c0618aM2196e = C0618a.m2196e();
                        x11Var = c0618aM2196e.f2643c;
                        c0618aM2196e.m2200a();
                        str6 = x11Var.f18664e;
                        if (str6 != null) {
                            j = Long.parseLong(str6);
                        } else {
                            c0618aM2196e.m2200a();
                            str7 = x11Var.f18661b;
                            if (str7.startsWith("1:")) {
                                j = Long.parseLong(str7);
                            } else {
                                strArrSplit = str7.split(ServerSentEventKt.COLON);
                                if (strArrSplit.length < 2) {
                                    j = 0;
                                } else {
                                    str8 = strArrSplit[1];
                                    if (str8.isEmpty()) {
                                        j = 0;
                                    } else {
                                        j = Long.parseLong(str8);
                                    }
                                }
                            }
                        }
                    }
                    if (j > 0) {
                        j2 = j;
                    } else {
                        j2 = 0;
                    }
                    wk2Var = new wk2(j2, str, str10, uk2Var2, packageName, str3, i3, i, str2, str4, str5);
                }
                i = iIntValue;
                string = extras.getString("google.to");
                if (TextUtils.isEmpty(string)) {
                    string = (String) Tasks.await(l11.m7025d(C0618a.m2196e()).m7028c());
                }
                String str11 = string;
                C0618a c0618aM2196e3 = C0618a.m2196e();
                c0618aM2196e3.m2200a();
                String packageName2 = c0618aM2196e3.f2641a.getPackageName();
                if (kd1.m6733t(extras)) {
                    uk2Var = uk2.DISPLAY_NOTIFICATION;
                } else {
                    uk2Var = uk2.DATA_MESSAGE;
                }
                uk2 uk2Var3 = uk2Var;
                string2 = extras.getString("google.delivered_priority");
                if (string2 != null) {
                    if ("high".equals(string2)) {
                        objArr = 1;
                    } else if ("normal".equals(string2)) {
                        objArr = 2;
                    } else {
                        objArr = 0;
                    }
                } else if (IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE.equals(extras.getString("google.priority_reduced"))) {
                    objArr = 2;
                } else {
                    string2 = extras.getString("google.priority");
                    if ("high".equals(string2)) {
                        objArr = 1;
                    } else if ("normal".equals(string2)) {
                        objArr = 2;
                    } else {
                        objArr = 0;
                    }
                }
                if (objArr == 2) {
                    i2 = 5;
                } else if (objArr == 1) {
                    i2 = 10;
                }
                int i4 = i2;
                string3 = extras.getString("google.message_id");
                if (string3 == null) {
                    string3 = extras.getString("message_id");
                }
                if (string3 != null) {
                    str = string3;
                } else {
                    str = "";
                }
                string4 = extras.getString("from");
                if (string4 != null) {
                    str9 = string4;
                }
                if (str9 != null) {
                    str2 = str9;
                } else {
                    str2 = "";
                }
                string5 = extras.getString("collapse_key");
                if (string5 != null) {
                    str3 = string5;
                } else {
                    str3 = "";
                }
                string6 = extras.getString("google.c.a.m_l");
                if (string6 != null) {
                    str4 = string6;
                } else {
                    str4 = "";
                }
                string7 = extras.getString("google.c.a.c_l");
                if (string7 != null) {
                    str5 = string7;
                } else {
                    str5 = "";
                }
                if (extras.containsKey("google.c.sender.id")) {
                    j = Long.parseLong(extras.getString("google.c.sender.id"));
                } else {
                    c0618aM2196e = C0618a.m2196e();
                    x11Var = c0618aM2196e.f2643c;
                    c0618aM2196e.m2200a();
                    str6 = x11Var.f18664e;
                    if (str6 != null) {
                        j = Long.parseLong(str6);
                    } else {
                        c0618aM2196e.m2200a();
                        str7 = x11Var.f18661b;
                        if (str7.startsWith("1:")) {
                            j = Long.parseLong(str7);
                        } else {
                            strArrSplit = str7.split(ServerSentEventKt.COLON);
                            if (strArrSplit.length < 2) {
                                j = 0;
                            } else {
                                str8 = strArrSplit[1];
                                if (str8.isEmpty()) {
                                    j = 0;
                                } else {
                                    j = Long.parseLong(str8);
                                }
                            }
                        }
                    }
                }
                if (j > 0) {
                    j2 = j;
                } else {
                    j2 = 0;
                }
                wk2Var = new wk2(j2, str, str11, uk2Var3, packageName2, str3, i4, i, str2, str4, str5);
            }
            if (wk2Var == null) {
                return;
            }
            try {
                ((zk4) yk4Var).m12010a("FCM_CLIENT_EVENT_LOGGING", new wr0("proto"), new xh2(15)).m10902f(new C0038al(new xk2(wk2Var), wf3.f18290a, new C2877ul(Integer.valueOf(intent.getIntExtra("google.product_id", 111881503)))), new a34(3));
            } catch (RuntimeException e6) {
                Log.w("FirebaseMessaging", "Failed to send big query analytics payload.", e6);
            }
        }
    }

    /* JADX INFO: renamed from: r */
    public static void m9090r(Bundle bundle, String str) {
        try {
            C0618a.m2196e();
            if (bundle == null) {
                bundle = new Bundle();
            }
            Bundle bundle2 = new Bundle();
            String string = bundle.getString("google.c.a.c_id");
            if (string != null) {
                bundle2.putString("_nmid", string);
            }
            String string2 = bundle.getString("google.c.a.c_l");
            if (string2 != null) {
                bundle2.putString("_nmn", string2);
            }
            String string3 = bundle.getString("google.c.a.m_l");
            if (!TextUtils.isEmpty(string3)) {
                bundle2.putString("label", string3);
            }
            String string4 = bundle.getString("google.c.a.m_c");
            if (!TextUtils.isEmpty(string4)) {
                bundle2.putString("message_channel", string4);
            }
            String string5 = bundle.getString("from");
            if (string5 == null || !string5.startsWith("/topics/")) {
                string5 = null;
            }
            if (string5 != null) {
                bundle2.putString("_nt", string5);
            }
            String string6 = bundle.getString("google.c.a.ts");
            if (string6 != null) {
                try {
                    bundle2.putInt("_nmt", Integer.parseInt(string6));
                } catch (NumberFormatException e) {
                    Log.w("FirebaseMessaging", "Error while parsing timestamp in GCM event", e);
                }
            }
            String string7 = bundle.containsKey("google.c.a.udt") ? bundle.getString("google.c.a.udt") : null;
            if (string7 != null) {
                try {
                    bundle2.putInt("_ndt", Integer.parseInt(string7));
                } catch (NumberFormatException e2) {
                    Log.w("FirebaseMessaging", "Error while parsing use_device_time in GCM event", e2);
                }
            }
            String str2 = kd1.m6733t(bundle) ? "display" : "data";
            if ("_nr".equals(str) || "_nf".equals(str)) {
                bundle2.putString("_nmc", str2);
            }
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                Log.d("FirebaseMessaging", "Logging to scion event=" + str + " scionPayload=" + bundle2);
            }
            InterfaceC1430f8 interfaceC1430f8 = (InterfaceC1430f8) C0618a.m2196e().m2202c(InterfaceC1430f8.class);
            if (interfaceC1430f8 != null) {
                ((C1470g8) interfaceC1430f8).m4070a("fcm", str, bundle2);
            } else {
                Log.w("FirebaseMessaging", "Unable to log event: analytics library is missing");
            }
        } catch (IllegalStateException unused) {
            Log.e("FirebaseMessaging", "Default FirebaseApp has not been initialized. Skip logging event to GA.");
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0183  */
    /* JADX WARN: Code duplicated, block: B:107:0x019e A[LOOP:7: B:106:0x019c->B:107:0x019e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:111:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:117:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:134:0x0217  */
    /* JADX WARN: Code duplicated, block: B:135:0x021c  */
    /* JADX WARN: Code duplicated, block: B:141:0x0233  */
    /* JADX WARN: Code duplicated, block: B:143:0x0237  */
    /* JADX WARN: Code duplicated, block: B:145:0x023b  */
    /* JADX WARN: Code duplicated, block: B:147:0x023f  */
    /* JADX WARN: Code duplicated, block: B:148:0x0241  */
    /* JADX WARN: Code duplicated, block: B:149:0x0244  */
    /* JADX WARN: Code duplicated, block: B:150:0x0247  */
    /* JADX WARN: Code duplicated, block: B:152:0x024a  */
    /* JADX WARN: Code duplicated, block: B:153:0x024c  */
    /* JADX WARN: Code duplicated, block: B:159:0x025b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:160:0x025d  */
    /* JADX WARN: Code duplicated, block: B:163:0x0269 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:164:0x026b  */
    /* JADX WARN: Code duplicated, block: B:166:0x027e  */
    /* JADX WARN: Code duplicated, block: B:199:0x02ac A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:200:0x02ac A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:201:0x0225 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:204:0x0294 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:206:0x0265 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:207:0x0290 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:208:0x028c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:216:0x010d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:226:0x015a A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:229:0x0195 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:230:0x0197 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:43:0x0096  */
    /* JADX WARN: Code duplicated, block: B:77:0x0117  */
    /* JADX WARN: Code duplicated, block: B:81:0x0121  */
    /* JADX WARN: Code duplicated, block: B:87:0x0132  */
    /* JADX WARN: Code duplicated, block: B:89:0x0142  */
    /* JADX WARN: Code duplicated, block: B:91:0x014a  */
    /* JADX WARN: Code duplicated, block: B:96:0x0161 A[LOOP:5: B:95:0x015f->B:96:0x0161, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:99:0x0177  */
    /* JADX WARN: Failed to find 'out' block for switch in B:122:0x01db. Please report as an issue. */
    /* JADX INFO: renamed from: s */
    public static long m9091s(String str) {
        int i;
        int i2;
        int i3;
        int i4;
        long j;
        int i5;
        int i6;
        int i7;
        long j2;
        char cCharAt;
        dp0 dp0Var;
        char cCharAt2;
        dp0 dp0Var2;
        long jM9078f;
        int i8;
        int iMin;
        int i9;
        int i10;
        int i11;
        int iMin2;
        int i12;
        int i13;
        int i14;
        int i15;
        double d;
        double d2;
        long jRound;
        char cCharAt3;
        int i16;
        char cCharAt4;
        char cCharAt5;
        char cCharAt6;
        int i17;
        int i18;
        char cCharAt7;
        if (str.length() == 0) {
            C0522cg.m1952l("The string is empty");
            return 0L;
        }
        char cCharAt8 = str.charAt(0);
        int i19 = 1;
        char c = '-';
        char c2 = '+';
        if (cCharAt8 != '+') {
            i2 = cCharAt8 != '-' ? 0 : 1;
            i = i2;
        } else {
            i = 0;
            i2 = 1;
        }
        if (str.length() <= i2) {
            C0522cg.m1952l("No components");
            return 0L;
        }
        if (str.charAt(i2) != 'P') {
            C0522cg.m1952l("");
            return 0L;
        }
        int i20 = i2 + 1;
        if (i20 == str.length()) {
            C0522cg.m1952l("");
            return 0L;
        }
        int i21 = 0;
        dp0 dp0Var3 = null;
        long jM10948i = 0;
        long j3 = 0;
        while (i20 < str.length()) {
            char cCharAt9 = str.charAt(i20);
            if (cCharAt9 != 'T') {
                pe2.Companion.getClass();
                pe2 pe2Var = pe2.f13385c;
                int i22 = i19;
                char cCharAt10 = str.charAt(i20);
                if (cCharAt10 != c2) {
                    if (cCharAt10 != c) {
                        i3 = i20;
                    } else {
                        i3 = i20 + 1;
                        i4 = -1;
                    }
                    while (i3 < str.length() && str.charAt(i3) == '0') {
                        i3++;
                    }
                    j = 0;
                    while (true) {
                        if (i3 < str.length()) {
                            cCharAt6 = str.charAt(i3);
                            i5 = i20;
                            if ('0' > cCharAt6 && cCharAt6 < ':') {
                                i17 = cCharAt6 - '0';
                                i18 = i;
                                long j4 = pe2Var.f13386a;
                                if (j > j4 || (j == j4 && i17 > pe2Var.f13387b)) {
                                    i6 = i18;
                                    while (i3 < str.length() && '0' <= (cCharAt7 = str.charAt(i3)) && cCharAt7 < ':') {
                                        i3++;
                                    }
                                    if (i3 != str.length()) {
                                        if (i3 != i5 + ((cCharAt9 == '+' || cCharAt9 == '-') ? i22 : 0)) {
                                            j = 4611686018427387903L;
                                        }
                                    }
                                    C0522cg.m1952l("");
                                    return 0L;
                                }
                                j = (j << 3) + (j << i22) + ((long) i17);
                                i3++;
                                i20 = i5;
                                pe2Var = pe2Var;
                                i = i18;
                            }
                            j2 = j;
                            cCharAt = str.charAt(i3);
                            dp0Var = dp0.SECONDS;
                            if (cCharAt == '.') {
                                i8 = i3 + 1;
                                iMin = Math.min(i3 + 7, str.length());
                                i10 = 0;
                                for (i9 = i8; i9 < iMin; i9++) {
                                    cCharAt5 = str.charAt(i9);
                                    if ('0' <= cCharAt5 || cCharAt5 >= ':') {
                                        for (i11 = 0; i11 < 6 - (i9 - i8); i11++) {
                                            i10 = (i10 << 1) + (i10 << 3);
                                        }
                                        iMin2 = Math.min(i9 + 9, str.length());
                                        i12 = i9;
                                        i13 = 0;
                                        while (true) {
                                            if (i12 < iMin2) {
                                                i16 = iMin2;
                                                cCharAt4 = str.charAt(i12);
                                                i14 = i12;
                                                if ('0' > cCharAt4 && cCharAt4 < ':') {
                                                    i13 = (cCharAt4 - '0') + (i13 << 3) + (i13 << 1);
                                                    i12 = i14 + 1;
                                                    iMin2 = i16;
                                                }
                                            } else {
                                                i14 = i12;
                                            }
                                        }
                                        for (i15 = 0; i15 < 9 - (i14 - i9); i15++) {
                                            i13 = (i13 << 1) + (i13 << 3);
                                        }
                                        i3 = i14;
                                        while (i3 < str.length() && '0' <= (cCharAt3 = str.charAt(i3)) && cCharAt3 < ':') {
                                            i3++;
                                        }
                                        if (i3 != i8 || i3 == str.length() || str.charAt(i3) != 'S') {
                                            C0522cg.m1952l("");
                                            return 0L;
                                        }
                                        long j5 = (((long) i10) * C0104C.NANOS_PER_SECOND) + ((long) i13);
                                        long j6 = i4;
                                        double d3 = j5;
                                        switch (dp0Var.ordinal()) {
                                            case 0:
                                                d = 1.0E-15d;
                                                d2 = d3 * d;
                                                if (Double.isNaN(d2)) {
                                                    C0522cg.m1952l("Cannot round NaN value.");
                                                    jRound = 0;
                                                } else {
                                                    jRound = Math.round(d2);
                                                }
                                                break;
                                            case 1:
                                                d = 1.0E-12d;
                                                d2 = d3 * d;
                                                if (Double.isNaN(d2)) {
                                                    jRound = Math.round(d2);
                                                } else {
                                                    C0522cg.m1952l("Cannot round NaN value.");
                                                    jRound = 0;
                                                }
                                                break;
                                            case 2:
                                                d = 1.0E-9d;
                                                d2 = d3 * d;
                                                if (Double.isNaN(d2)) {
                                                    jRound = Math.round(d2);
                                                } else {
                                                    C0522cg.m1952l("Cannot round NaN value.");
                                                    jRound = 0;
                                                }
                                                break;
                                            case 3:
                                                d = 1.0E-6d;
                                                d2 = d3 * d;
                                                if (Double.isNaN(d2)) {
                                                    jRound = Math.round(d2);
                                                } else {
                                                    C0522cg.m1952l("Cannot round NaN value.");
                                                    jRound = 0;
                                                }
                                                break;
                                            case 4:
                                                d = 6.0E-5d;
                                                d2 = d3 * d;
                                                if (Double.isNaN(d2)) {
                                                    jRound = Math.round(d2);
                                                } else {
                                                    C0522cg.m1952l("Cannot round NaN value.");
                                                    jRound = 0;
                                                }
                                                break;
                                            case 5:
                                                d = 0.0036d;
                                                d2 = d3 * d;
                                                if (Double.isNaN(d2)) {
                                                    jRound = Math.round(d2);
                                                } else {
                                                    C0522cg.m1952l("Cannot round NaN value.");
                                                    jRound = 0;
                                                }
                                                break;
                                            case 6:
                                                d = 0.0864d;
                                                d2 = d3 * d;
                                                if (Double.isNaN(d2)) {
                                                    jRound = Math.round(d2);
                                                } else {
                                                    C0522cg.m1952l("Cannot round NaN value.");
                                                    jRound = 0;
                                                }
                                                break;
                                            default:
                                                ff0.m3611f(dp0Var, "Unknown unit: ");
                                                jRound = 0;
                                                break;
                                        }
                                        j3 = jRound * j6;
                                    } else {
                                        i10 = (cCharAt5 - '0') + (i10 << 3) + (i10 << 1);
                                    }
                                }
                                while (i11 < 6 - (i9 - i8)) {
                                    i10 = (i10 << 1) + (i10 << 3);
                                }
                                iMin2 = Math.min(i9 + 9, str.length());
                                i12 = i9;
                                i13 = 0;
                                while (true) {
                                    if (i12 < iMin2) {
                                        i16 = iMin2;
                                        cCharAt4 = str.charAt(i12);
                                        i14 = i12;
                                        if ('0' > cCharAt4) {
                                        }
                                    } else {
                                        i14 = i12;
                                    }
                                    i13 = (cCharAt4 - '0') + (i13 << 3) + (i13 << 1);
                                    i12 = i14 + 1;
                                    iMin2 = i16;
                                }
                                while (i15 < 9 - (i14 - i9)) {
                                    i13 = (i13 << 1) + (i13 << 3);
                                }
                                i3 = i14;
                                while (i3 < str.length()) {
                                    i3++;
                                }
                                if (i3 != i8) {
                                }
                                C0522cg.m1952l("");
                                return 0L;
                            }
                            cCharAt2 = str.charAt(i3);
                            dp0Var2 = dp0.DAYS;
                            if (cCharAt2 == 'D') {
                                dp0Var = dp0Var2;
                            } else if (cCharAt2 == 'H') {
                                dp0Var = dp0.HOURS;
                            } else if (cCharAt2 == 'M') {
                                dp0Var = dp0.MINUTES;
                            } else if (cCharAt2 != 'S') {
                                dp0Var = null;
                            }
                            if (dp0Var == null) {
                                throw new IllegalArgumentException("Unknown duration unit short name: " + str.charAt(i3));
                            }
                            if (dp0Var3 == null && dp0Var3.compareTo(dp0Var) <= 0) {
                                C0522cg.m1952l("Unexpected order of duration components");
                                return 0L;
                            }
                            if (dp0Var == dp0Var2) {
                                if (i21 != 0) {
                                    C0522cg.m1952l("");
                                    return 0L;
                                }
                                jM10948i = w95.m10948i(j2, dp0Var) * ((long) i4);
                            } else {
                                if (i21 == 0) {
                                    C0522cg.m1952l("");
                                    return 0L;
                                }
                                jM9078f = m9078f(jM10948i, w95.m10948i(j2, dp0Var) * ((long) i4));
                                if (jM9078f == 9223372036854759646L) {
                                    C0522cg.m1952l("");
                                    return 0L;
                                }
                                jM10948i = jM9078f;
                            }
                            i20 = i3 + 1;
                            dp0Var3 = dp0Var;
                            i19 = i22;
                            i = i6;
                            c = '-';
                            c2 = '+';
                        } else {
                            i5 = i20;
                        }
                        i6 = i;
                        if (i3 == str.length()) {
                            if (cCharAt9 != '+' || cCharAt9 == '-') {
                                i7 = i22;
                            } else {
                                i7 = 0;
                            }
                            if (i3 == i5 + i7) {
                            }
                            j2 = j;
                            cCharAt = str.charAt(i3);
                            dp0Var = dp0.SECONDS;
                            if (cCharAt == '.') {
                                i8 = i3 + 1;
                                iMin = Math.min(i3 + 7, str.length());
                                i10 = 0;
                                while (i9 < iMin) {
                                    cCharAt5 = str.charAt(i9);
                                    if ('0' <= cCharAt5) {
                                    }
                                    while (i11 < 6 - (i9 - i8)) {
                                        i10 = (i10 << 1) + (i10 << 3);
                                    }
                                    iMin2 = Math.min(i9 + 9, str.length());
                                    i12 = i9;
                                    i13 = 0;
                                    while (true) {
                                        if (i12 < iMin2) {
                                            i16 = iMin2;
                                            cCharAt4 = str.charAt(i12);
                                            i14 = i12;
                                            if ('0' > cCharAt4) {
                                            }
                                        } else {
                                            i14 = i12;
                                        }
                                        i13 = (cCharAt4 - '0') + (i13 << 3) + (i13 << 1);
                                        i12 = i14 + 1;
                                        iMin2 = i16;
                                    }
                                    while (i15 < 9 - (i14 - i9)) {
                                        i13 = (i13 << 1) + (i13 << 3);
                                    }
                                    i3 = i14;
                                    while (i3 < str.length()) {
                                        i3++;
                                    }
                                    if (i3 != i8) {
                                    }
                                    C0522cg.m1952l("");
                                    return 0L;
                                }
                                while (i11 < 6 - (i9 - i8)) {
                                    i10 = (i10 << 1) + (i10 << 3);
                                }
                                iMin2 = Math.min(i9 + 9, str.length());
                                i12 = i9;
                                i13 = 0;
                                while (true) {
                                    if (i12 < iMin2) {
                                        i16 = iMin2;
                                        cCharAt4 = str.charAt(i12);
                                        i14 = i12;
                                        if ('0' > cCharAt4) {
                                        }
                                    } else {
                                        i14 = i12;
                                    }
                                    i13 = (cCharAt4 - '0') + (i13 << 3) + (i13 << 1);
                                    i12 = i14 + 1;
                                    iMin2 = i16;
                                }
                                while (i15 < 9 - (i14 - i9)) {
                                    i13 = (i13 << 1) + (i13 << 3);
                                }
                                i3 = i14;
                                while (i3 < str.length()) {
                                    i3++;
                                }
                                if (i3 != i8) {
                                }
                                C0522cg.m1952l("");
                                return 0L;
                            }
                            cCharAt2 = str.charAt(i3);
                            dp0Var2 = dp0.DAYS;
                            if (cCharAt2 == 'D') {
                                dp0Var = dp0Var2;
                            } else if (cCharAt2 == 'H') {
                                dp0Var = dp0.HOURS;
                            } else if (cCharAt2 == 'M') {
                                dp0Var = dp0.MINUTES;
                            } else if (cCharAt2 != 'S') {
                                dp0Var = null;
                            }
                            if (dp0Var == null) {
                                throw new IllegalArgumentException("Unknown duration unit short name: " + str.charAt(i3));
                            }
                            if (dp0Var3 == null) {
                            }
                            if (dp0Var == dp0Var2) {
                                if (i21 != 0) {
                                    C0522cg.m1952l("");
                                    return 0L;
                                }
                                jM10948i = w95.m10948i(j2, dp0Var) * ((long) i4);
                            } else {
                                if (i21 == 0) {
                                    C0522cg.m1952l("");
                                    return 0L;
                                }
                                jM9078f = m9078f(jM10948i, w95.m10948i(j2, dp0Var) * ((long) i4));
                                if (jM9078f == 9223372036854759646L) {
                                    C0522cg.m1952l("");
                                    return 0L;
                                }
                                jM10948i = jM9078f;
                            }
                            i20 = i3 + 1;
                            dp0Var3 = dp0Var;
                            i19 = i22;
                            i = i6;
                            c = '-';
                            c2 = '+';
                        }
                        C0522cg.m1952l("");
                        return 0L;
                    }
                }
                i3 = i20 + 1;
                i4 = i22;
                while (i3 < str.length()) {
                    i3++;
                }
                j = 0;
                while (true) {
                    if (i3 < str.length()) {
                        cCharAt6 = str.charAt(i3);
                        i5 = i20;
                        if ('0' > cCharAt6) {
                        }
                    } else {
                        i5 = i20;
                    }
                    i6 = i;
                    if (i3 == str.length()) {
                        if (cCharAt9 != '+') {
                            i7 = i22;
                        } else {
                            i7 = i22;
                        }
                        if (i3 == i5 + i7) {
                        }
                        j2 = j;
                        cCharAt = str.charAt(i3);
                        dp0Var = dp0.SECONDS;
                        if (cCharAt == '.') {
                            i8 = i3 + 1;
                            iMin = Math.min(i3 + 7, str.length());
                            i10 = 0;
                            while (i9 < iMin) {
                                cCharAt5 = str.charAt(i9);
                                if ('0' <= cCharAt5) {
                                }
                                while (i11 < 6 - (i9 - i8)) {
                                    i10 = (i10 << 1) + (i10 << 3);
                                }
                                iMin2 = Math.min(i9 + 9, str.length());
                                i12 = i9;
                                i13 = 0;
                                while (true) {
                                    if (i12 < iMin2) {
                                        i16 = iMin2;
                                        cCharAt4 = str.charAt(i12);
                                        i14 = i12;
                                        if ('0' > cCharAt4) {
                                        }
                                    } else {
                                        i14 = i12;
                                    }
                                    i13 = (cCharAt4 - '0') + (i13 << 3) + (i13 << 1);
                                    i12 = i14 + 1;
                                    iMin2 = i16;
                                }
                                while (i15 < 9 - (i14 - i9)) {
                                    i13 = (i13 << 1) + (i13 << 3);
                                }
                                i3 = i14;
                                while (i3 < str.length()) {
                                    i3++;
                                }
                                if (i3 != i8) {
                                }
                                C0522cg.m1952l("");
                                return 0L;
                            }
                            while (i11 < 6 - (i9 - i8)) {
                                i10 = (i10 << 1) + (i10 << 3);
                            }
                            iMin2 = Math.min(i9 + 9, str.length());
                            i12 = i9;
                            i13 = 0;
                            while (true) {
                                if (i12 < iMin2) {
                                    i16 = iMin2;
                                    cCharAt4 = str.charAt(i12);
                                    i14 = i12;
                                    if ('0' > cCharAt4) {
                                    }
                                } else {
                                    i14 = i12;
                                }
                                i13 = (cCharAt4 - '0') + (i13 << 3) + (i13 << 1);
                                i12 = i14 + 1;
                                iMin2 = i16;
                            }
                            while (i15 < 9 - (i14 - i9)) {
                                i13 = (i13 << 1) + (i13 << 3);
                            }
                            i3 = i14;
                            while (i3 < str.length()) {
                                i3++;
                            }
                            if (i3 != i8) {
                            }
                            C0522cg.m1952l("");
                            return 0L;
                        }
                        cCharAt2 = str.charAt(i3);
                        dp0Var2 = dp0.DAYS;
                        if (cCharAt2 == 'D') {
                            dp0Var = dp0Var2;
                        } else if (cCharAt2 == 'H') {
                            dp0Var = dp0.HOURS;
                        } else if (cCharAt2 == 'M') {
                            dp0Var = dp0.MINUTES;
                        } else if (cCharAt2 != 'S') {
                            dp0Var = null;
                        }
                        if (dp0Var == null) {
                            throw new IllegalArgumentException("Unknown duration unit short name: " + str.charAt(i3));
                        }
                        if (dp0Var3 == null) {
                        }
                        if (dp0Var == dp0Var2) {
                            if (i21 != 0) {
                                C0522cg.m1952l("");
                                return 0L;
                            }
                            jM10948i = w95.m10948i(j2, dp0Var) * ((long) i4);
                        } else {
                            if (i21 == 0) {
                                C0522cg.m1952l("");
                                return 0L;
                            }
                            jM9078f = m9078f(jM10948i, w95.m10948i(j2, dp0Var) * ((long) i4));
                            if (jM9078f == 9223372036854759646L) {
                                C0522cg.m1952l("");
                                return 0L;
                            }
                            jM10948i = jM9078f;
                        }
                        i20 = i3 + 1;
                        dp0Var3 = dp0Var;
                        i19 = i22;
                        i = i6;
                        c = '-';
                        c2 = '+';
                    }
                    C0522cg.m1952l("");
                    return 0L;
                    j = (j << 3) + (j << i22) + ((long) i17);
                    i3++;
                    i20 = i5;
                    pe2Var = pe2Var;
                    i = i18;
                }
            } else {
                if (i21 != 0 || (i20 = i20 + 1) == str.length()) {
                    C0522cg.m1952l("");
                    return 0L;
                }
                i21 = i19;
            }
        }
        int i23 = i19;
        int i24 = i;
        long jM1204g = ap0.m1204g(m9062B(jM10948i, dp0.MILLISECONDS), m9062B(j3, dp0.NANOSECONDS));
        if (i24 == 0) {
            return jM1204g;
        }
        zo0 zo0Var = ap0.Companion;
        zo0Var.getClass();
        if (jM1204g == ap0.f1042d) {
            return jM1204g;
        }
        long j7 = ((-(jM1204g >> i23)) << i23) + ((long) (((int) jM1204g) & 1));
        zo0Var.getClass();
        int i25 = bp0.f1657a;
        return j7;
    }

    /* JADX INFO: renamed from: t */
    public static final void m9092t(Object[] objArr, int i, int i2) {
        objArr.getClass();
        while (i < i2) {
            objArr[i] = null;
            i++;
        }
    }

    /* JADX INFO: renamed from: u */
    public static final Object m9093u(bf4 bf4Var, ba1 ba1Var) {
        g36.m4025k(bf4Var, true, new pn0(t93.m9979n(bf4Var.f1101d.getContext()).mo2795i(bf4Var.f1499e, bf4Var, bf4Var.f17379c), 0));
        return lh0.m7212M(bf4Var, false, bf4Var, ba1Var);
    }

    /* JADX INFO: renamed from: v */
    public static boolean m9094v(Intent intent) {
        Bundle extras;
        if (intent == null || FirebaseMessagingService.ACTION_DIRECT_BOOT_REMOTE_INTENT.equals(intent.getAction()) || (extras = intent.getExtras()) == null) {
            return false;
        }
        return IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE.equals(extras.getString("google.c.a.e"));
    }

    /* JADX INFO: renamed from: w */
    public static sm3 m9095w(sm3 sm3Var) {
        ArrayList arrayList;
        if (sm3Var == null) {
            return null;
        }
        int i = 0;
        switch (ba0.m1357C(sm3Var.f15585a)) {
            case 12:
            case 17:
            case 18:
                sm3 sm3Var2 = sm3Var;
                int i2 = 0;
                while (true) {
                    sm3[] sm3VarArr = sm3Var.f15587c;
                    if (i2 >= sm3VarArr.length) {
                        return sm3Var2;
                    }
                    sm3 sm3Var3 = sm3VarArr[i2];
                    sm3 sm3VarM9095w = m9095w(sm3Var3);
                    if (sm3Var2 == sm3Var && sm3VarM9095w != sm3Var3) {
                        sm3Var2 = new sm3();
                        sm3Var2.f15585a = sm3Var.f15585a;
                        sm3Var2.f15586b = sm3Var.f15586b;
                        sm3Var2.f15587c = sm3Var.f15587c;
                        sm3Var2.f15589e = sm3Var.f15589e;
                        sm3Var2.f15590f = sm3Var.f15590f;
                        sm3Var2.f15591g = sm3Var.f15591g;
                        sm3Var2.f15592h = sm3Var.f15592h;
                        sm3Var2.f15593i = sm3Var.f15593i;
                        sm3Var2.f15588d = null;
                        sm3[] sm3VarArr2 = sm3Var.f15587c;
                        sm3Var2.f15587c = x93.m11202v(sm3VarArr2, 0, sm3VarArr2.length);
                    }
                    if (sm3Var2 != sm3Var) {
                        sm3Var2.f15587c[i2] = sm3VarM9095w;
                    }
                    i2++;
                }
                break;
            case 13:
            case 14:
            case 15:
                return m9096x(sm3Var.f15585a, sm3Var.f15586b, m9095w(sm3Var.f15587c[0]), sm3Var);
            case 16:
                if (sm3Var.f15589e == 0 && sm3Var.f15590f == 0) {
                    return new sm3(2);
                }
                sm3 sm3VarM9095w2 = m9095w(sm3Var.f15587c[0]);
                int i3 = sm3Var.f15590f;
                int i4 = sm3Var.f15589e;
                if (i3 == -1) {
                    if (i4 == 0) {
                        return m9096x(14, sm3Var.f15586b, sm3VarM9095w2, null);
                    }
                    if (i4 == 1) {
                        return m9096x(15, sm3Var.f15586b, sm3VarM9095w2, null);
                    }
                    sm3 sm3Var4 = new sm3(18);
                    ArrayList arrayList2 = new ArrayList();
                    while (i < sm3Var.f15589e - 1) {
                        arrayList2.add(sm3VarM9095w2);
                        i++;
                    }
                    arrayList2.add(m9096x(15, sm3Var.f15586b, sm3VarM9095w2, null));
                    sm3Var4.f15587c = (sm3[]) arrayList2.toArray(new sm3[arrayList2.size()]);
                    return sm3Var4;
                }
                if (i4 == 1 && i3 == 1) {
                    return sm3VarM9095w2;
                }
                if (i4 > 0) {
                    arrayList = new ArrayList();
                    while (i < sm3Var.f15589e) {
                        arrayList.add(sm3VarM9095w2);
                        i++;
                    }
                } else {
                    arrayList = null;
                }
                if (sm3Var.f15590f > sm3Var.f15589e) {
                    sm3 sm3VarM9096x = m9096x(16, sm3Var.f15586b, sm3VarM9095w2, null);
                    for (int i5 = sm3Var.f15589e + 1; i5 < sm3Var.f15590f; i5++) {
                        sm3 sm3Var5 = new sm3(18);
                        sm3Var5.f15587c = new sm3[]{sm3VarM9095w2, sm3VarM9096x};
                        sm3VarM9096x = m9096x(16, sm3Var.f15586b, sm3Var5, null);
                    }
                    if (arrayList == null) {
                        return sm3VarM9096x;
                    }
                    arrayList.add(sm3VarM9096x);
                }
                if (arrayList == null) {
                    return new sm3(1);
                }
                sm3 sm3Var6 = new sm3(18);
                sm3Var6.f15587c = (sm3[]) arrayList.toArray(new sm3[arrayList.size()]);
                return sm3Var6;
            default:
                return sm3Var;
        }
    }

    /* JADX INFO: renamed from: x */
    public static sm3 m9096x(int i, int i2, sm3 sm3Var, sm3 sm3Var2) {
        int i3 = sm3Var.f15585a;
        if (i3 == 2 || (i == i3 && (i2 & 32) == (sm3Var.f15586b & 32))) {
            return sm3Var;
        }
        if (sm3Var2 != null && sm3Var2.f15585a == i && (sm3Var2.f15586b & 32) == (i2 & 32) && sm3Var == sm3Var2.f15587c[0]) {
            return sm3Var2;
        }
        sm3 sm3Var3 = new sm3(i);
        sm3Var3.f15586b = i2;
        sm3Var3.f15587c = new sm3[]{sm3Var};
        return sm3Var3;
    }

    /* JADX INFO: renamed from: y */
    public static void m9097y(List list, je3 je3Var, int i, int i2) {
        for (int size = list.size() - 1; size > i2; size--) {
            if (je3Var.apply(list.get(size))) {
                list.remove(size);
            }
        }
        for (int i3 = i2 - 1; i3 >= i; i3--) {
            list.remove(i3);
        }
    }

    /* JADX INFO: renamed from: z */
    public static byte[] m9098z(C3107zt c3107zt) {
        ArrayDeque arrayDeque = new ArrayDeque(20);
        int iMin = Math.min(8192, Math.max(128, Integer.highestOneBit(0) * 2));
        int i = 0;
        while (i < 2147483639) {
            int iMin2 = Math.min(iMin, 2147483639 - i);
            byte[] bArr = new byte[iMin2];
            arrayDeque.add(bArr);
            int i2 = 0;
            while (i2 < iMin2) {
                int i3 = c3107zt.read(bArr, i2, iMin2 - i2);
                if (i3 == -1) {
                    return m9080h(arrayDeque, i);
                }
                i2 += i3;
                i += i3;
            }
            long j = ((long) iMin) * ((long) (iMin < 4096 ? 4 : 2));
            if (j > 2147483647L) {
                iMin = Integer.MAX_VALUE;
            } else {
                iMin = j < -2147483648L ? Integer.MIN_VALUE : (int) j;
            }
        }
        if (c3107zt.read() == -1) {
            return m9080h(arrayDeque, 2147483639);
        }
        throw new OutOfMemoryError("input is too large to fit in a byte array");
    }

    /* JADX INFO: renamed from: a */
    public void mo3258a() {
    }

    /* JADX INFO: renamed from: b */
    public void mo3259b() {
    }
}
