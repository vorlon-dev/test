package p000;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import com.onesignal.core.activities.PermissionsActivity;
import io.ktor.sse.ServerSentEventKt;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.Reader;
import java.io.StringWriter;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.SortedSet;
import java.util.TreeMap;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReference;
import java.util.logging.Level;
import kotlin.AbstractC2425a;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class oq4 {

    /* JADX INFO: renamed from: a */
    public static final po5 f12851a;

    /* JADX INFO: renamed from: b */
    public static final po5 f12852b;

    /* JADX INFO: renamed from: f */
    public static boolean f12856f;

    /* JADX INFO: renamed from: g */
    public static int f12857g;

    /* JADX INFO: renamed from: c */
    public static final byte[] f12853c = {112, 114, 111, 0};

    /* JADX INFO: renamed from: d */
    public static final byte[] f12854d = {112, 114, 109, 0};

    /* JADX INFO: renamed from: e */
    public static final Object f12855e = new Object();

    /* JADX INFO: renamed from: h */
    public static final String[] f12858h = {"firebase_last_notification", "first_open_time", "first_visit_time", "last_deep_link_referrer", "user_id", "last_advertising_id_reset", "first_open_after_install", "lifetime_user_engagement", "session_user_engagement", "non_personalized_ads", "ga_session_number", "ga_session_id", "last_gclid", "session_number", "session_id"};

    /* JADX INFO: renamed from: i */
    public static final String[] f12859i = {"_ln", "_fot", "_fvt", "_ldl", "_id", "_lair", "_fi", "_lte", "_se", "_npa", "_sno", "_sid", "_lgclid", "_sno", "_sid"};

    static {
        int i = 5;
        f12851a = new po5("UNDEFINED", i);
        f12852b = new po5("REUSABLE_CLAIMED", i);
    }

    /* JADX INFO: renamed from: A */
    public static void m8561A(String str) {
        if (str == null || str.length() == 0) {
            throw new pq4("String must not be empty");
        }
    }

    /* JADX INFO: renamed from: B */
    public static void m8562B(String str, String str2) {
        if (str.length() == 0) {
            throw new pq4(str2);
        }
    }

    /* JADX INFO: renamed from: C */
    public static void m8563C(Object obj) {
        if (obj == null) {
            throw new pq4("Object must not be null");
        }
    }

    /* JADX INFO: renamed from: D */
    public static int[] m8564D(ByteArrayInputStream byteArrayInputStream, int i) {
        int[] iArr = new int[i];
        int iM10256N = 0;
        for (int i2 = 0; i2 < i; i2++) {
            iM10256N += (int) u30.m10256N(byteArrayInputStream, 2);
            iArr[i2] = iM10256N;
        }
        return iArr;
    }

    /* JADX INFO: renamed from: E */
    public static lm0[] m8565E(FileInputStream fileInputStream, byte[] bArr, byte[] bArr2, lm0[] lm0VarArr) throws IOException {
        byte[] bArr3 = i15.f6916i;
        if (!Arrays.equals(bArr, bArr3)) {
            if (!Arrays.equals(bArr, i15.f6917j)) {
                C0522cg.m1953m("Unsupported meta version");
                return null;
            }
            int iM10256N = (int) u30.m10256N(fileInputStream, 2);
            byte[] bArrM10255M = u30.m10255M(fileInputStream, (int) u30.m10256N(fileInputStream, 4), (int) u30.m10256N(fileInputStream, 4));
            if (fileInputStream.read() > 0) {
                C0522cg.m1953m("Content found after the end of file");
                return null;
            }
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArrM10255M);
            try {
                lm0[] lm0VarArrM8567G = m8567G(byteArrayInputStream, bArr2, iM10256N, lm0VarArr);
                byteArrayInputStream.close();
                return lm0VarArrM8567G;
            } catch (Throwable th) {
                try {
                    byteArrayInputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
        if (Arrays.equals(i15.f6911d, bArr2)) {
            C0522cg.m1953m("Requires new Baseline Profile Metadata. Please rebuild the APK with Android Gradle Plugin 7.2 Canary 7 or higher");
            return null;
        }
        if (!Arrays.equals(bArr, bArr3)) {
            C0522cg.m1953m("Unsupported meta version");
            return null;
        }
        int iM10256N2 = (int) u30.m10256N(fileInputStream, 1);
        byte[] bArrM10255M2 = u30.m10255M(fileInputStream, (int) u30.m10256N(fileInputStream, 4), (int) u30.m10256N(fileInputStream, 4));
        if (fileInputStream.read() > 0) {
            C0522cg.m1953m("Content found after the end of file");
            return null;
        }
        ByteArrayInputStream byteArrayInputStream2 = new ByteArrayInputStream(bArrM10255M2);
        try {
            lm0[] lm0VarArrM8566F = m8566F(byteArrayInputStream2, iM10256N2, lm0VarArr);
            byteArrayInputStream2.close();
            return lm0VarArrM8566F;
        } catch (Throwable th3) {
            try {
                byteArrayInputStream2.close();
            } catch (Throwable th4) {
                th3.addSuppressed(th4);
            }
            throw th3;
        }
    }

    /* JADX INFO: renamed from: F */
    public static lm0[] m8566F(ByteArrayInputStream byteArrayInputStream, int i, lm0[] lm0VarArr) {
        if (byteArrayInputStream.available() == 0) {
            return new lm0[0];
        }
        if (i != lm0VarArr.length) {
            C0522cg.m1953m("Mismatched number of dex files found in metadata");
            return null;
        }
        String[] strArr = new String[i];
        int[] iArr = new int[i];
        for (int i2 = 0; i2 < i; i2++) {
            int iM10256N = (int) u30.m10256N(byteArrayInputStream, 2);
            iArr[i2] = (int) u30.m10256N(byteArrayInputStream, 2);
            strArr[i2] = new String(u30.m10254L(byteArrayInputStream, iM10256N), StandardCharsets.UTF_8);
        }
        for (int i3 = 0; i3 < i; i3++) {
            lm0 lm0Var = lm0VarArr[i3];
            if (!lm0Var.f10071b.equals(strArr[i3])) {
                C0522cg.m1953m("Order of dexfiles in metadata did not match baseline");
                return null;
            }
            int i4 = iArr[i3];
            lm0Var.f10074e = i4;
            lm0Var.f10077h = m8564D(byteArrayInputStream, i4);
        }
        return lm0VarArr;
    }

    /* JADX INFO: renamed from: G */
    public static lm0[] m8567G(ByteArrayInputStream byteArrayInputStream, byte[] bArr, int i, lm0[] lm0VarArr) throws IOException {
        lm0 lm0Var;
        if (byteArrayInputStream.available() == 0) {
            return new lm0[0];
        }
        if (i != lm0VarArr.length) {
            C0522cg.m1953m("Mismatched number of dex files found in metadata");
            return null;
        }
        for (int i2 = 0; i2 < i; i2++) {
            u30.m10256N(byteArrayInputStream, 2);
            String str = new String(u30.m10254L(byteArrayInputStream, (int) u30.m10256N(byteArrayInputStream, 2)), StandardCharsets.UTF_8);
            long jM10256N = u30.m10256N(byteArrayInputStream, 4);
            int iM10256N = (int) u30.m10256N(byteArrayInputStream, 2);
            if (lm0VarArr.length <= 0) {
                lm0Var = null;
                break;
            }
            int iIndexOf = str.indexOf("!");
            if (iIndexOf < 0) {
                iIndexOf = str.indexOf(ServerSentEventKt.COLON);
            }
            String strSubstring = iIndexOf > 0 ? str.substring(iIndexOf + 1) : str;
            int i3 = 0;
            while (true) {
                if (i3 >= lm0VarArr.length) {
                    lm0Var = null;
                    break;
                }
                if (lm0VarArr[i3].f10071b.equals(strSubstring)) {
                    lm0Var = lm0VarArr[i3];
                    break;
                }
                i3++;
            }
            if (lm0Var == null) {
                C0522cg.m1953m("Missing profile key: ".concat(str));
                return null;
            }
            lm0Var.f10073d = jM10256N;
            int[] iArrM8564D = m8564D(byteArrayInputStream, iM10256N);
            if (Arrays.equals(bArr, i15.f6915h)) {
                lm0Var.f10074e = iM10256N;
                lm0Var.f10077h = iArrM8564D;
            }
        }
        return lm0VarArr;
    }

    /* JADX INFO: renamed from: H */
    public static lm0[] m8568H(FileInputStream fileInputStream, byte[] bArr, String str) throws IOException {
        if (!Arrays.equals(bArr, i15.f6912e)) {
            C0522cg.m1953m("Unsupported version");
            return null;
        }
        int iM10256N = (int) u30.m10256N(fileInputStream, 1);
        byte[] bArrM10255M = u30.m10255M(fileInputStream, (int) u30.m10256N(fileInputStream, 4), (int) u30.m10256N(fileInputStream, 4));
        if (fileInputStream.read() > 0) {
            C0522cg.m1953m("Content found after the end of file");
            return null;
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArrM10255M);
        try {
            lm0[] lm0VarArrM8570J = m8570J(byteArrayInputStream, str, iM10256N);
            byteArrayInputStream.close();
            return lm0VarArrM8570J;
        } catch (Throwable th) {
            try {
                byteArrayInputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: I */
    public static final String m8569I(Reader reader) throws IOException {
        StringWriter stringWriter = new StringWriter();
        char[] cArr = new char[8192];
        int i = reader.read(cArr);
        while (i >= 0) {
            stringWriter.write(cArr, 0, i);
            i = reader.read(cArr);
        }
        String string = stringWriter.toString();
        string.getClass();
        return string;
    }

    /* JADX INFO: renamed from: J */
    public static lm0[] m8570J(ByteArrayInputStream byteArrayInputStream, String str, int i) throws IOException {
        int i2 = 0;
        if (byteArrayInputStream.available() == 0) {
            return new lm0[0];
        }
        lm0[] lm0VarArr = new lm0[i];
        for (int i3 = 0; i3 < i; i3++) {
            int iM10256N = (int) u30.m10256N(byteArrayInputStream, 2);
            int iM10256N2 = (int) u30.m10256N(byteArrayInputStream, 2);
            lm0VarArr[i3] = new lm0(str, new String(u30.m10254L(byteArrayInputStream, iM10256N), StandardCharsets.UTF_8), u30.m10256N(byteArrayInputStream, 4), iM10256N2, (int) u30.m10256N(byteArrayInputStream, 4), (int) u30.m10256N(byteArrayInputStream, 4), new int[iM10256N2], new TreeMap());
        }
        int i4 = 0;
        while (i4 < i) {
            lm0 lm0Var = lm0VarArr[i4];
            int iAvailable = byteArrayInputStream.available();
            int i5 = lm0Var.f10075f;
            int i6 = lm0Var.f10076g;
            TreeMap treeMap = lm0Var.f10078i;
            int i7 = iAvailable - i5;
            int iM10256N3 = i2;
            while (byteArrayInputStream.available() > i7) {
                iM10256N3 += (int) u30.m10256N(byteArrayInputStream, 2);
                treeMap.put(Integer.valueOf(iM10256N3), 1);
                int iM10256N4 = (int) u30.m10256N(byteArrayInputStream, 2);
                while (iM10256N4 > 0) {
                    u30.m10256N(byteArrayInputStream, 2);
                    int iM10256N5 = (int) u30.m10256N(byteArrayInputStream, 1);
                    if (iM10256N5 != 6 && iM10256N5 != 7) {
                        while (iM10256N5 > 0) {
                            u30.m10256N(byteArrayInputStream, 1);
                            int i8 = i2;
                            int i9 = i4;
                            for (int iM10256N6 = (int) u30.m10256N(byteArrayInputStream, 1); iM10256N6 > 0; iM10256N6--) {
                                u30.m10256N(byteArrayInputStream, 2);
                            }
                            iM10256N5--;
                            i2 = i8;
                            i4 = i9;
                        }
                    }
                    iM10256N4--;
                    i2 = i2;
                    i4 = i4;
                }
            }
            int i10 = i2;
            int i11 = i4;
            if (byteArrayInputStream.available() != i7) {
                C0522cg.m1953m("Read too much data during profile line parse");
                return null;
            }
            lm0Var.f10077h = m8564D(byteArrayInputStream, lm0Var.f10074e);
            BitSet bitSetValueOf = BitSet.valueOf(u30.m10254L(byteArrayInputStream, (((i6 * 2) + 7) & (-8)) / 8));
            for (int i12 = i10; i12 < i6; i12++) {
                int i13 = bitSetValueOf.get(i12) ? 2 : i10;
                if (bitSetValueOf.get(i12 + i6)) {
                    i13 |= 4;
                }
                if (i13 != 0) {
                    Integer numValueOf = (Integer) treeMap.get(Integer.valueOf(i12));
                    if (numValueOf == null) {
                        numValueOf = Integer.valueOf(i10);
                    }
                    treeMap.put(Integer.valueOf(i12), Integer.valueOf(i13 | numValueOf.intValue()));
                }
            }
            i4 = i11 + 1;
            i2 = i10;
        }
        return lm0VarArr;
    }

    /* JADX INFO: renamed from: K */
    public static final void m8571K(Object obj, Continuation continuation) throws zm0 {
        if (!(continuation instanceof an0)) {
            continuation.resumeWith(obj);
            return;
        }
        an0 an0Var = (an0) continuation;
        ha0 ha0Var = an0Var.f438d;
        z80 z80Var = an0Var.f439e;
        Throwable thM12276exceptionOrNullimpl = Result.m12276exceptionOrNullimpl(obj);
        Object i40Var = thM12276exceptionOrNullimpl == null ? obj : new i40(thM12276exceptionOrNullimpl, false);
        if (m8574N(ha0Var, z80Var.getContext())) {
            an0Var.f440f = i40Var;
            an0Var.f2360c = 1;
            m8573M(ha0Var, z80Var.getContext(), an0Var);
            return;
        }
        ht0 ht0VarM1922a = cd4.m1922a();
        if (ht0VarM1922a.f6781b >= 4294967296L) {
            an0Var.f440f = i40Var;
            an0Var.f2360c = 1;
            ht0VarM1922a.m4555S(an0Var);
            return;
        }
        ht0VarM1922a.m4556T(true);
        try {
            f12 f12Var = (f12) z80Var.getContext().get(xp0.f19105d);
            if (f12Var == null || f12Var.isActive()) {
                Object obj2 = an0Var.f441v;
                fa0 context = z80Var.getContext();
                Object objM8083f0 = AbstractC2606oe.m8083f0(context, obj2);
                do4 do4VarM10778s = objM8083f0 != AbstractC2606oe.f11763f ? vx5.m10778s(z80Var, context, objM8083f0) : null;
                try {
                    z80Var.resumeWith(obj);
                    Unit unit = Unit.INSTANCE;
                    if (do4VarM10778s == null || do4VarM10778s.m3140S()) {
                        AbstractC2606oe.m8067V(context, objM8083f0);
                    }
                } catch (Throwable th) {
                    if (do4VarM10778s == null || do4VarM10778s.m3140S()) {
                        AbstractC2606oe.m8067V(context, objM8083f0);
                    }
                    throw th;
                }
            } else {
                an0Var.resumeWith(Result.m12273constructorimpl(AbstractC2425a.m6889a(f12Var.getCancellationException())));
            }
            while (ht0VarM1922a.m4558V()) {
            }
        } catch (Throwable th2) {
            try {
                an0Var.m2018i(th2);
            } finally {
                ht0VarM1922a.m4554Q(true);
            }
        }
    }

    /* JADX INFO: renamed from: L */
    public static int m8572L(float f) {
        if (!Float.isNaN(f)) {
            return Math.round(f);
        }
        C0522cg.m1952l("Cannot round NaN value.");
        return 0;
    }

    /* JADX INFO: renamed from: M */
    public static final void m8573M(ha0 ha0Var, fa0 fa0Var, Runnable runnable) throws zm0 {
        try {
            ha0Var.mo1396o(fa0Var, runnable);
        } catch (Throwable th) {
            throw new zm0(th, ha0Var, fa0Var);
        }
    }

    /* JADX INFO: renamed from: N */
    public static final boolean m8574N(ha0 ha0Var, fa0 fa0Var) throws zm0 {
        try {
            return ha0Var.mo4456z(fa0Var);
        } catch (Throwable th) {
            throw new zm0(th, ha0Var, fa0Var);
        }
    }

    /* JADX INFO: renamed from: O */
    public static int m8575O(long j) {
        if (j > 2147483647L) {
            return Integer.MAX_VALUE;
        }
        if (j < -2147483648L) {
            return Integer.MIN_VALUE;
        }
        return (int) j;
    }

    /* JADX INFO: renamed from: P */
    public static int[] m8576P(Collection collection) {
        if (collection instanceof wz1) {
            wz1 wz1Var = (wz1) collection;
            return Arrays.copyOfRange(wz1Var.f18617a, wz1Var.f18618b, wz1Var.f18619c);
        }
        Object[] array = collection.toArray();
        int length = array.length;
        int[] iArr = new int[length];
        for (int i = 0; i < length; i++) {
            Object obj = array[i];
            obj.getClass();
            iArr[i] = ((Number) obj).intValue();
        }
        return iArr;
    }

    /* JADX INFO: renamed from: Q */
    public static boolean m8577Q(ByteArrayOutputStream byteArrayOutputStream, byte[] bArr, lm0[] lm0VarArr) throws IOException {
        int length;
        byte[] bArr2 = i15.f6915h;
        byte[] bArr3 = i15.f6914g;
        byte[] bArr4 = i15.f6911d;
        int i = 0;
        if (Arrays.equals(bArr, bArr4)) {
            ArrayList arrayList = new ArrayList(3);
            ArrayList arrayList2 = new ArrayList(3);
            ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
            try {
                u30.m10289l0(byteArrayOutputStream2, lm0VarArr.length);
                int i2 = 2;
                int i3 = 2;
                for (lm0 lm0Var : lm0VarArr) {
                    u30.m10287k0(byteArrayOutputStream2, lm0Var.f10072c, 4);
                    u30.m10287k0(byteArrayOutputStream2, lm0Var.f10073d, 4);
                    u30.m10287k0(byteArrayOutputStream2, lm0Var.f10076g, 4);
                    String strM8604n = m8604n(bArr4, lm0Var.f10070a, lm0Var.f10071b);
                    Charset charset = StandardCharsets.UTF_8;
                    int length2 = strM8604n.getBytes(charset).length;
                    u30.m10289l0(byteArrayOutputStream2, length2);
                    i3 = i3 + 14 + length2;
                    byteArrayOutputStream2.write(strM8604n.getBytes(charset));
                }
                byte[] byteArray = byteArrayOutputStream2.toByteArray();
                if (i3 != byteArray.length) {
                    throw new IllegalStateException("Expected size " + i3 + ", does not match actual size " + byteArray.length);
                }
                dy4 dy4Var = new dy4(byteArray, 1, false);
                byteArrayOutputStream2.close();
                arrayList.add(dy4Var);
                ByteArrayOutputStream byteArrayOutputStream3 = new ByteArrayOutputStream();
                int i4 = 0;
                int i5 = 0;
                while (i4 < lm0VarArr.length) {
                    try {
                        lm0 lm0Var2 = lm0VarArr[i4];
                        u30.m10289l0(byteArrayOutputStream3, i4);
                        u30.m10289l0(byteArrayOutputStream3, lm0Var2.f10074e);
                        i5 = i5 + 4 + (lm0Var2.f10074e * i2);
                        int[] iArr = lm0Var2.f10077h;
                        int length3 = iArr.length;
                        int i6 = i;
                        int i7 = i2;
                        int i8 = i6;
                        while (i8 < length3) {
                            int i9 = iArr[i8];
                            u30.m10289l0(byteArrayOutputStream3, i9 - i6);
                            i8++;
                            i6 = i9;
                        }
                        i4++;
                        i2 = i7;
                        i = 0;
                    } catch (Throwable th) {
                        try {
                            byteArrayOutputStream3.close();
                            throw th;
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                            throw th;
                        }
                    }
                }
                byte[] byteArray2 = byteArrayOutputStream3.toByteArray();
                if (i5 != byteArray2.length) {
                    throw new IllegalStateException("Expected size " + i5 + ", does not match actual size " + byteArray2.length);
                }
                dy4 dy4Var2 = new dy4(byteArray2, 3, true);
                byteArrayOutputStream3.close();
                arrayList.add(dy4Var2);
                ByteArrayOutputStream byteArrayOutputStream4 = new ByteArrayOutputStream();
                int i10 = 0;
                int i11 = 0;
                while (i10 < lm0VarArr.length) {
                    try {
                        lm0 lm0Var3 = lm0VarArr[i10];
                        Iterator it = lm0Var3.f10078i.entrySet().iterator();
                        int iIntValue = 0;
                        while (it.hasNext()) {
                            iIntValue |= ((Integer) ((Map.Entry) it.next()).getValue()).intValue();
                        }
                        ByteArrayOutputStream byteArrayOutputStream5 = new ByteArrayOutputStream();
                        try {
                            m8582V(byteArrayOutputStream5, iIntValue, lm0Var3);
                            byte[] byteArray3 = byteArrayOutputStream5.toByteArray();
                            byteArrayOutputStream5.close();
                            ByteArrayOutputStream byteArrayOutputStream6 = new ByteArrayOutputStream();
                            try {
                                m8583W(byteArrayOutputStream6, lm0Var3);
                                byte[] byteArray4 = byteArrayOutputStream6.toByteArray();
                                byteArrayOutputStream6.close();
                                u30.m10289l0(byteArrayOutputStream4, i10);
                                int length4 = byteArray3.length + 2 + byteArray4.length;
                                int i12 = i11 + 6;
                                int i13 = i10;
                                u30.m10287k0(byteArrayOutputStream4, length4, 4);
                                u30.m10289l0(byteArrayOutputStream4, iIntValue);
                                byteArrayOutputStream4.write(byteArray3);
                                byteArrayOutputStream4.write(byteArray4);
                                i11 = i12 + length4;
                                i10 = i13 + 1;
                            } catch (Throwable th3) {
                                try {
                                    byteArrayOutputStream6.close();
                                    throw th3;
                                } catch (Throwable th4) {
                                    th3.addSuppressed(th4);
                                    throw th3;
                                }
                            }
                        } catch (Throwable th5) {
                            try {
                                byteArrayOutputStream5.close();
                                throw th5;
                            } catch (Throwable th6) {
                                th5.addSuppressed(th6);
                                throw th5;
                            }
                        }
                    } catch (Throwable th7) {
                        try {
                            byteArrayOutputStream4.close();
                            throw th7;
                        } catch (Throwable th8) {
                            th7.addSuppressed(th8);
                            throw th7;
                        }
                    }
                }
                byte[] byteArray5 = byteArrayOutputStream4.toByteArray();
                if (i11 != byteArray5.length) {
                    throw new IllegalStateException("Expected size " + i11 + ", does not match actual size " + byteArray5.length);
                }
                dy4 dy4Var3 = new dy4(byteArray5, 4, true);
                byteArrayOutputStream4.close();
                arrayList.add(dy4Var3);
                long size = 12 + ((long) (arrayList.size() * 16));
                u30.m10287k0(byteArrayOutputStream, arrayList.size(), 4);
                for (int i14 = 0; i14 < arrayList.size(); i14++) {
                    dy4 dy4Var4 = (dy4) arrayList.get(i14);
                    int i15 = dy4Var4.f3975a;
                    byte[] bArr5 = dy4Var4.f3976b;
                    u30.m10287k0(byteArrayOutputStream, ba0.m1366e(i15), 4);
                    u30.m10287k0(byteArrayOutputStream, size, 4);
                    if (dy4Var4.f3977c) {
                        long length5 = bArr5.length;
                        byte[] bArrM10296p = u30.m10296p(bArr5);
                        arrayList2.add(bArrM10296p);
                        u30.m10287k0(byteArrayOutputStream, bArrM10296p.length, 4);
                        u30.m10287k0(byteArrayOutputStream, length5, 4);
                        length = bArrM10296p.length;
                    } else {
                        arrayList2.add(bArr5);
                        u30.m10287k0(byteArrayOutputStream, bArr5.length, 4);
                        u30.m10287k0(byteArrayOutputStream, 0L, 4);
                        length = bArr5.length;
                    }
                    size += (long) length;
                }
                for (int i16 = 0; i16 < arrayList2.size(); i16++) {
                    byteArrayOutputStream.write((byte[]) arrayList2.get(i16));
                }
            } catch (Throwable th9) {
                try {
                    byteArrayOutputStream2.close();
                    throw th9;
                } catch (Throwable th10) {
                    th9.addSuppressed(th10);
                    throw th9;
                }
            }
        } else {
            byte[] bArr6 = i15.f6912e;
            if (Arrays.equals(bArr, bArr6)) {
                byte[] bArrM8596f = m8596f(lm0VarArr, bArr6);
                u30.m10287k0(byteArrayOutputStream, lm0VarArr.length, 1);
                u30.m10287k0(byteArrayOutputStream, bArrM8596f.length, 4);
                byte[] bArrM10296p2 = u30.m10296p(bArrM8596f);
                u30.m10287k0(byteArrayOutputStream, bArrM10296p2.length, 4);
                byteArrayOutputStream.write(bArrM10296p2);
                return true;
            }
            if (Arrays.equals(bArr, bArr3)) {
                u30.m10287k0(byteArrayOutputStream, lm0VarArr.length, 1);
                for (lm0 lm0Var4 : lm0VarArr) {
                    int size2 = lm0Var4.f10078i.size() * 4;
                    String strM8604n2 = m8604n(bArr3, lm0Var4.f10070a, lm0Var4.f10071b);
                    Charset charset2 = StandardCharsets.UTF_8;
                    u30.m10289l0(byteArrayOutputStream, strM8604n2.getBytes(charset2).length);
                    u30.m10289l0(byteArrayOutputStream, lm0Var4.f10077h.length);
                    u30.m10287k0(byteArrayOutputStream, size2, 4);
                    u30.m10287k0(byteArrayOutputStream, lm0Var4.f10072c, 4);
                    byteArrayOutputStream.write(strM8604n2.getBytes(charset2));
                    Iterator it2 = lm0Var4.f10078i.keySet().iterator();
                    while (it2.hasNext()) {
                        u30.m10289l0(byteArrayOutputStream, ((Integer) it2.next()).intValue());
                        u30.m10289l0(byteArrayOutputStream, 0);
                    }
                    for (int i17 : lm0Var4.f10077h) {
                        u30.m10289l0(byteArrayOutputStream, i17);
                    }
                }
            } else {
                byte[] bArr7 = i15.f6913f;
                if (Arrays.equals(bArr, bArr7)) {
                    byte[] bArrM8596f2 = m8596f(lm0VarArr, bArr7);
                    u30.m10287k0(byteArrayOutputStream, lm0VarArr.length, 1);
                    u30.m10287k0(byteArrayOutputStream, bArrM8596f2.length, 4);
                    byte[] bArrM10296p3 = u30.m10296p(bArrM8596f2);
                    u30.m10287k0(byteArrayOutputStream, bArrM10296p3.length, 4);
                    byteArrayOutputStream.write(bArrM10296p3);
                    return true;
                }
                if (!Arrays.equals(bArr, bArr2)) {
                    return false;
                }
                u30.m10289l0(byteArrayOutputStream, lm0VarArr.length);
                for (lm0 lm0Var5 : lm0VarArr) {
                    String str = lm0Var5.f10070a;
                    TreeMap treeMap = lm0Var5.f10078i;
                    String strM8604n3 = m8604n(bArr2, str, lm0Var5.f10071b);
                    Charset charset3 = StandardCharsets.UTF_8;
                    u30.m10289l0(byteArrayOutputStream, strM8604n3.getBytes(charset3).length);
                    u30.m10289l0(byteArrayOutputStream, treeMap.size());
                    u30.m10289l0(byteArrayOutputStream, lm0Var5.f10077h.length);
                    u30.m10287k0(byteArrayOutputStream, lm0Var5.f10072c, 4);
                    byteArrayOutputStream.write(strM8604n3.getBytes(charset3));
                    Iterator it3 = treeMap.keySet().iterator();
                    while (it3.hasNext()) {
                        u30.m10289l0(byteArrayOutputStream, ((Integer) it3.next()).intValue());
                    }
                    for (int i18 : lm0Var5.f10077h) {
                        u30.m10289l0(byteArrayOutputStream, i18);
                    }
                }
            }
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:4:0x000a  */
    /* JADX INFO: renamed from: R */
    public static Integer m8578R(String str) {
        byte b;
        Long lValueOf;
        byte b2;
        str.getClass();
        if (!str.isEmpty()) {
            int i = str.charAt(0) == '-' ? 1 : 0;
            if (i != str.length()) {
                int i2 = i + 1;
                char cCharAt = str.charAt(i);
                if (cCharAt < 128) {
                    b = xe2.f18920a[cCharAt];
                } else {
                    byte[] bArr = xe2.f18920a;
                    b = -1;
                }
                if (b >= 0 && b < 10) {
                    long j = -b;
                    while (true) {
                        if (i2 >= str.length()) {
                            if (i == 0) {
                                if (j != Long.MIN_VALUE) {
                                    lValueOf = Long.valueOf(-j);
                                    break;
                                }
                                break;
                            }
                            lValueOf = Long.valueOf(j);
                            break;
                        }
                        int i3 = i2 + 1;
                        char cCharAt2 = str.charAt(i2);
                        if (cCharAt2 < 128) {
                            b2 = xe2.f18920a[cCharAt2];
                        } else {
                            byte[] bArr2 = xe2.f18920a;
                            b2 = -1;
                        }
                        if (b2 >= 0 && b2 < 10 && j >= -922337203685477580L) {
                            long j2 = j * 10;
                            long j3 = b2;
                            if (j2 >= Long.MIN_VALUE + j3) {
                                j = j2 - j3;
                                i2 = i3;
                            }
                        }
                        lValueOf = null;
                        break;
                    }
                }
                lValueOf = null;
                break;
            }
            lValueOf = null;
            break;
        }
        lValueOf = null;
        break;
        if (lValueOf == null || lValueOf.longValue() != lValueOf.intValue()) {
            return null;
        }
        return Integer.valueOf(lValueOf.intValue());
    }

    /* JADX INFO: renamed from: S */
    public static void m8579S(Object obj, String str, boolean z) {
        if (!z) {
            throw new j40(AbstractC3062yw.m11787p(str, obj), 10);
        }
    }

    /* JADX INFO: renamed from: T */
    public static void m8580T(ByteArrayOutputStream byteArrayOutputStream, lm0 lm0Var) throws IOException {
        m8583W(byteArrayOutputStream, lm0Var);
        int i = lm0Var.f10076g;
        int[] iArr = lm0Var.f10077h;
        int length = iArr.length;
        int i2 = 0;
        int i3 = 0;
        while (i2 < length) {
            int i4 = iArr[i2];
            u30.m10289l0(byteArrayOutputStream, i4 - i3);
            i2++;
            i3 = i4;
        }
        byte[] bArr = new byte[(((i * 2) + 7) & (-8)) / 8];
        for (Map.Entry entry : lm0Var.f10078i.entrySet()) {
            int iIntValue = ((Integer) entry.getKey()).intValue();
            int iIntValue2 = ((Integer) entry.getValue()).intValue();
            if ((iIntValue2 & 2) != 0) {
                int i5 = iIntValue / 8;
                bArr[i5] = (byte) (bArr[i5] | (1 << (iIntValue % 8)));
            }
            if ((iIntValue2 & 4) != 0) {
                int i6 = iIntValue + i;
                int i7 = i6 / 8;
                bArr[i7] = (byte) ((1 << (i6 % 8)) | bArr[i7]);
            }
        }
        byteArrayOutputStream.write(bArr);
    }

    /* JADX INFO: renamed from: U */
    public static void m8581U(ByteArrayOutputStream byteArrayOutputStream, lm0 lm0Var, String str) throws IOException {
        Charset charset = StandardCharsets.UTF_8;
        u30.m10289l0(byteArrayOutputStream, str.getBytes(charset).length);
        u30.m10289l0(byteArrayOutputStream, lm0Var.f10074e);
        u30.m10287k0(byteArrayOutputStream, lm0Var.f10075f, 4);
        u30.m10287k0(byteArrayOutputStream, lm0Var.f10072c, 4);
        u30.m10287k0(byteArrayOutputStream, lm0Var.f10076g, 4);
        byteArrayOutputStream.write(str.getBytes(charset));
    }

    /* JADX INFO: renamed from: V */
    public static void m8582V(ByteArrayOutputStream byteArrayOutputStream, int i, lm0 lm0Var) throws IOException {
        int i2 = lm0Var.f10076g;
        byte[] bArr = new byte[(((Integer.bitCount(i & (-2)) * i2) + 7) & (-8)) / 8];
        for (Map.Entry entry : lm0Var.f10078i.entrySet()) {
            int iIntValue = ((Integer) entry.getKey()).intValue();
            int iIntValue2 = ((Integer) entry.getValue()).intValue();
            int i3 = 0;
            for (int i4 = 1; i4 <= 4; i4 <<= 1) {
                if (i4 != 1 && (i4 & i) != 0) {
                    if ((i4 & iIntValue2) == i4) {
                        int i5 = (i3 * i2) + iIntValue;
                        int i6 = i5 / 8;
                        bArr[i6] = (byte) ((1 << (i5 % 8)) | bArr[i6]);
                    }
                    i3++;
                }
            }
        }
        byteArrayOutputStream.write(bArr);
    }

    /* JADX INFO: renamed from: W */
    public static void m8583W(ByteArrayOutputStream byteArrayOutputStream, lm0 lm0Var) throws IOException {
        int i = 0;
        for (Map.Entry entry : lm0Var.f10078i.entrySet()) {
            int iIntValue = ((Integer) entry.getKey()).intValue();
            if ((((Integer) entry.getValue()).intValue() & 1) != 0) {
                u30.m10289l0(byteArrayOutputStream, iIntValue - i);
                u30.m10289l0(byteArrayOutputStream, 0);
                i = iIntValue;
            }
        }
    }

    /* JADX INFO: renamed from: X */
    public static String m8584X(String str) {
        if (str.length() > 23) {
            int i = -1;
            for (int length = str.length() - 1; length >= 0; length--) {
                char cCharAt = str.charAt(length);
                if (cCharAt == '.' || cCharAt == '$') {
                    i = length;
                    break;
                }
            }
            str = str.substring(i + 1);
        }
        String strConcat = "".concat(str);
        return strConcat.substring(0, Math.min(strConcat.length(), 23));
    }

    /* JADX INFO: renamed from: Y */
    public static b75 m8585Y(bm0 bm0Var, a56 a56Var) throws GeneralSecurityException {
        e75 e75VarM149E0;
        List arrayList;
        if (!m56.m7387a(bm0Var)) {
            nl5.m7797e("keyset doesn't contain a valid primary key");
            return null;
        }
        HashMap map = new HashMap();
        for (int i = 0; i < ((List) bm0Var.f1636b).size(); i++) {
            em5 em5VarM1533I = bm0Var.m1533I(i);
            if (em5VarM1533I.f4475c.equals(ll5.f10055c)) {
                dc0 dc0VarM3424a = em5VarM1533I.m3424a();
                if (dc0VarM3424a instanceof co5) {
                    e75VarM149E0 = ((co5) dc0VarM3424a).mo2022D0();
                } else {
                    if (!(dc0VarM3424a instanceof a36)) {
                        throw new GeneralSecurityException(n32.m7634j("Cannot get output prefix for key of class ", dc0VarM3424a.getClass().getName(), " with parameters ", String.valueOf(dc0VarM3424a.mo150w0())));
                    }
                    e75VarM149E0 = ((a36) dc0VarM3424a).m149E0();
                }
                nu5 nu5Var = new nu5((yk5) a56Var.mo175e(em5VarM1533I), em5VarM1533I.f4476d);
                byte[] bArr = e75VarM149E0.f4142a;
                if (bArr.length != 0 && bArr.length != 5) {
                    nl5.m7797e("PrefixMap only supports 0 and 5 byte prefixes");
                    return null;
                }
                if (map.containsKey(e75VarM149E0)) {
                    arrayList = (List) map.get(e75VarM149E0);
                } else {
                    arrayList = new ArrayList();
                    map.put(e75VarM149E0, arrayList);
                }
                arrayList.add(nu5Var);
            }
        }
        bm0Var.m1536L();
        return new b75(new nu5((yk5) a56Var.mo175e(bm0Var.m1544U()), bm0Var.m1544U().f4476d), new o46(map));
    }

    /* JADX INFO: renamed from: Z */
    public static xh5 m8586Z(Object obj, Object obj2) {
        xh5 xh5VarM11312c = (xh5) obj;
        xh5 xh5Var = (xh5) obj2;
        if (!xh5Var.isEmpty()) {
            if (!xh5VarM11312c.f18987a) {
                xh5VarM11312c = xh5VarM11312c.m11312c();
            }
            xh5VarM11312c.m11313d();
            if (!xh5Var.isEmpty()) {
                xh5VarM11312c.putAll(xh5Var);
            }
        }
        return xh5VarM11312c;
    }

    /* JADX INFO: renamed from: a */
    public static List m8587a(int... iArr) {
        return iArr.length == 0 ? Collections.EMPTY_LIST : new wz1(0, iArr.length, iArr);
    }

    /* JADX INFO: renamed from: a0 */
    public static void m8588a0(int i, int i2) {
        String strM4200O;
        if (i < 0 || i >= i2) {
            if (i < 0) {
                strM4200O = gk5.m4200O("%s (%s) must not be negative", "index", Integer.valueOf(i));
            } else {
                if (i2 < 0) {
                    C0522cg.m1952l(n32.m7629e(i2, "negative size: "));
                    return;
                }
                strM4200O = gk5.m4200O("%s (%s) must be less than size (%s)", "index", Integer.valueOf(i), Integer.valueOf(i2));
            }
            throw new IndexOutOfBoundsException(strM4200O);
        }
    }

    /* JADX INFO: renamed from: b */
    public static x21 m8589b(x21 x21Var, int i) {
        EnumC2805ss enumC2805ss;
        if (i < 0 && i != -2 && i != -1) {
            C0522cg.m1951k(n32.m7629e(i, "Buffer size should be non-negative, BUFFERED, or CONFLATED, but was "));
            return null;
        }
        if (i == -1) {
            i = 0;
            enumC2805ss = EnumC2805ss.f15666b;
        } else {
            enumC2805ss = EnumC2805ss.f15665a;
        }
        return x21Var instanceof ra1 ? ra1.m9486a((ra1) x21Var, null, i, enumC2805ss, 1) : new C2850tw(x21Var, jr0.f8629a, i, enumC2805ss);
    }

    /* JADX INFO: renamed from: b0 */
    public static void m8590b0(int i, int i2, int i3) {
        String strM8594d0;
        if (i < 0 || i2 < i || i2 > i3) {
            if (i < 0 || i > i3) {
                strM8594d0 = m8594d0(i, i3, "start index");
            } else {
                strM8594d0 = (i2 < 0 || i2 > i3) ? m8594d0(i2, i3, "end index") : gk5.m4200O("end index (%s) must not be less than start index (%s)", Integer.valueOf(i2), Integer.valueOf(i));
            }
            throw new IndexOutOfBoundsException(strM8594d0);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: c */
    public static final Object m8591c(x21 x21Var, y21 y21Var, z80 z80Var) throws Throwable {
        h31 h31Var;
        bm3 bm3Var;
        f12 f12Var;
        CancellationException cancellationException;
        if (z80Var instanceof h31) {
            h31Var = (h31) z80Var;
            int i = h31Var.f6314c;
            if ((i & Integer.MIN_VALUE) != 0) {
                h31Var.f6314c = i - Integer.MIN_VALUE;
            } else {
                h31Var = new h31(z80Var);
            }
        } else {
            h31Var = new h31(z80Var);
        }
        Object obj = h31Var.f6313b;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = h31Var.f6314c;
        if (i2 == 0) {
            AbstractC2425a.m6890b(obj);
            bm3 bm3Var2 = new bm3();
            try {
                y21 j31Var = new j31(y21Var, bm3Var2, 0);
                h31Var.f6312a = bm3Var2;
                h31Var.f6314c = 1;
                if (x21Var.collect(j31Var, h31Var) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return null;
            } catch (Throwable th) {
                th = th;
                bm3Var = bm3Var2;
            }
        } else {
            if (i2 != 1) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            bm3Var = h31Var.f6312a;
            try {
                AbstractC2425a.m6890b(obj);
                return null;
            } catch (Throwable th2) {
                th = th2;
            }
        }
        Throwable th3 = (Throwable) bm3Var.f1638a;
        if ((th3 != null && th3.equals(th)) || ((f12Var = (f12) h31Var.getContext().get(xp0.f19105d)) != null && f12Var.isCancelled() && (cancellationException = f12Var.getCancellationException()) != null && cancellationException.equals(th))) {
            throw th;
        }
        if (th3 == null) {
            return th;
        }
        if (th instanceof CancellationException) {
            dc0.m2966G(th3, th);
            throw th3;
        }
        dc0.m2966G(th, th3);
        throw th;
    }

    /* JADX INFO: renamed from: c0 */
    public static int m8592c0(Level level) {
        int iIntValue = level.intValue();
        if (iIntValue >= Level.SEVERE.intValue()) {
            return 6;
        }
        if (iIntValue >= Level.WARNING.intValue()) {
            return 5;
        }
        if (iIntValue >= Level.INFO.intValue()) {
            return 4;
        }
        return iIntValue >= Level.FINE.intValue() ? 3 : 2;
    }

    /* JADX INFO: renamed from: d */
    public static int m8593d(long j) {
        int i = (int) j;
        jd1.m6435k(j, "Out of range: %s", ((long) i) == j);
        return i;
    }

    /* JADX INFO: renamed from: d0 */
    public static String m8594d0(int i, int i2, String str) {
        if (i < 0) {
            return gk5.m4200O("%s (%s) must not be negative", str, Integer.valueOf(i));
        }
        if (i2 >= 0) {
            return gk5.m4200O("%s (%s) must not be greater than size (%s)", str, Integer.valueOf(i), Integer.valueOf(i2));
        }
        C0522cg.m1952l(n32.m7629e(i2, "negative size: "));
        return null;
    }

    /* JADX INFO: renamed from: e0 */
    public static void m8595e0(int i, int i2) {
        if (i < 0 || i > i2) {
            C0522cg.m1949i(m8594d0(i, i2, "index"));
        }
    }

    /* JADX INFO: renamed from: f */
    public static byte[] m8596f(lm0[] lm0VarArr, byte[] bArr) throws IOException {
        int i = 0;
        int length = 0;
        for (lm0 lm0Var : lm0VarArr) {
            length += ((((lm0Var.f10076g * 2) + 7) & (-8)) / 8) + (lm0Var.f10074e * 2) + m8604n(bArr, lm0Var.f10070a, lm0Var.f10071b).getBytes(StandardCharsets.UTF_8).length + 16 + lm0Var.f10075f;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(length);
        if (Arrays.equals(bArr, i15.f6913f)) {
            int length2 = lm0VarArr.length;
            while (i < length2) {
                lm0 lm0Var2 = lm0VarArr[i];
                m8581U(byteArrayOutputStream, lm0Var2, m8604n(bArr, lm0Var2.f10070a, lm0Var2.f10071b));
                m8580T(byteArrayOutputStream, lm0Var2);
                i++;
            }
        } else {
            for (lm0 lm0Var3 : lm0VarArr) {
                m8581U(byteArrayOutputStream, lm0Var3, m8604n(bArr, lm0Var3.f10070a, lm0Var3.f10071b));
            }
            int length3 = lm0VarArr.length;
            while (i < length3) {
                m8580T(byteArrayOutputStream, lm0VarArr[i]);
                i++;
            }
        }
        if (byteArrayOutputStream.size() == length) {
            return byteArrayOutputStream.toByteArray();
        }
        throw new IllegalStateException("The bytes saved do not match expectation. actual=" + byteArrayOutputStream.size() + " expected=" + length);
    }

    /* JADX INFO: renamed from: f0 */
    public static void m8597f0(Object obj) {
    }

    /* JADX INFO: renamed from: h */
    public static boolean m8598h(Set set, Object obj) {
        if (set == obj) {
            return true;
        }
        if (!(obj instanceof Set)) {
            return false;
        }
        Set set2 = (Set) obj;
        try {
            return set.size() == set2.size() && set.containsAll(set2);
        } catch (ClassCastException | NullPointerException unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: i */
    public static xz3 m8599i(Set set, je3 je3Var) {
        if (set instanceof SortedSet) {
            Set set2 = (SortedSet) set;
            if (!(set2 instanceof xz3)) {
                return new yz3(set2, je3Var);
            }
            xz3 xz3Var = (xz3) set2;
            je3 je3Var2 = xz3Var.f19294b;
            je3Var2.getClass();
            return new yz3((SortedSet) xz3Var.f19293a, new ke3(Arrays.asList(je3Var2, je3Var)));
        }
        if (!(set instanceof xz3)) {
            set.getClass();
            return new xz3(set, je3Var);
        }
        xz3 xz3Var2 = (xz3) set;
        je3 je3Var3 = xz3Var2.f19294b;
        je3Var3.getClass();
        return new xz3(xz3Var2.f19293a, new ke3(Arrays.asList(je3Var3, je3Var)));
    }

    /* JADX WARN: Code duplicated, block: B:27:0x005f  */
    /* JADX WARN: Code duplicated, block: B:33:0x0073  */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX INFO: renamed from: j */
    public static final Object m8600j(x21 x21Var, z80 z80Var) {
        r31 r31Var;
        bm3 bm3Var;
        C1292d e;
        q31 q31Var;
        po5 po5Var = yk3.f19809c;
        if (z80Var instanceof r31) {
            r31Var = (r31) z80Var;
            int i = r31Var.f14547d;
            if ((i & Integer.MIN_VALUE) != 0) {
                r31Var.f14547d = i - Integer.MIN_VALUE;
            } else {
                r31Var = new r31(z80Var);
            }
        } else {
            r31Var = new r31(z80Var);
        }
        Object obj = r31Var.f14546c;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = r31Var.f14547d;
        if (i2 == 0) {
            AbstractC2425a.m6890b(obj);
            bm3 bm3Var2 = new bm3();
            bm3Var2.f1638a = po5Var;
            q31 q31Var2 = new q31(bm3Var2, 0);
            try {
                r31Var.f14544a = bm3Var2;
                r31Var.f14545b = q31Var2;
                r31Var.f14547d = 1;
                if (x21Var.collect(q31Var2, r31Var) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                bm3Var = bm3Var2;
            } catch (C1292d e2) {
                bm3Var = bm3Var2;
                e = e2;
                q31Var = q31Var2;
                if (e.f3339a == q31Var) {
                    throw e;
                }
                g36.m4019e(r31Var.getContext());
            }
        } else {
            if (i2 != 1) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            q31Var = r31Var.f14545b;
            bm3Var = r31Var.f14544a;
            try {
                AbstractC2425a.m6890b(obj);
            } catch (C1292d e3) {
                e = e3;
                if (e.f3339a == q31Var) {
                    throw e;
                }
                g36.m4019e(r31Var.getContext());
            }
        }
        Object obj2 = bm3Var.f1638a;
        if (obj2 != po5Var) {
            return obj2;
        }
        throw new NoSuchElementException("Expected at least one element");
    }

    /* JADX WARN: Code duplicated, block: B:27:0x005b  */
    /* JADX WARN: Code duplicated, block: B:30:0x0065  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: k */
    public static final Object m8601k(x21 x21Var, ba1 ba1Var, z80 z80Var) {
        u31 u31Var;
        bm3 bm3Var;
        C1292d e;
        j31 j31Var;
        if (z80Var instanceof u31) {
            u31Var = (u31) z80Var;
            int i = u31Var.f16741d;
            if ((i & Integer.MIN_VALUE) != 0) {
                u31Var.f16741d = i - Integer.MIN_VALUE;
            } else {
                u31Var = new u31(z80Var);
            }
        } else {
            u31Var = new u31(z80Var);
        }
        Object obj = u31Var.f16740c;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = u31Var.f16741d;
        if (i2 == 0) {
            AbstractC2425a.m6890b(obj);
            bm3 bm3Var2 = new bm3();
            j31 j31Var2 = new j31(ba1Var, bm3Var2, 2);
            try {
                u31Var.f16738a = bm3Var2;
                u31Var.f16739b = j31Var2;
                u31Var.f16741d = 1;
                if (x21Var.collect(j31Var2, u31Var) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                bm3Var = bm3Var2;
            } catch (C1292d e2) {
                bm3Var = bm3Var2;
                e = e2;
                j31Var = j31Var2;
                if (e.f3339a == j31Var) {
                    throw e;
                }
                g36.m4019e(u31Var.getContext());
            }
        } else {
            if (i2 != 1) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j31Var = u31Var.f16739b;
            bm3Var = u31Var.f16738a;
            try {
                AbstractC2425a.m6890b(obj);
            } catch (C1292d e3) {
                e = e3;
                if (e.f3339a == j31Var) {
                    throw e;
                }
                g36.m4019e(u31Var.getContext());
            }
        }
        return bm3Var.f1638a;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x005a  */
    /* JADX WARN: Code duplicated, block: B:30:0x0064  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: l */
    public static final Object m8602l(x21 x21Var, Continuation continuation) {
        t31 t31Var;
        bm3 bm3Var;
        C1292d e;
        q31 q31Var;
        if (continuation instanceof t31) {
            t31Var = (t31) continuation;
            int i = t31Var.f15828d;
            if ((i & Integer.MIN_VALUE) != 0) {
                t31Var.f15828d = i - Integer.MIN_VALUE;
            } else {
                t31Var = new t31(continuation);
            }
        } else {
            t31Var = new t31(continuation);
        }
        Object obj = t31Var.f15827c;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = t31Var.f15828d;
        int i3 = 1;
        if (i2 == 0) {
            AbstractC2425a.m6890b(obj);
            bm3 bm3Var2 = new bm3();
            q31 q31Var2 = new q31(bm3Var2, i3);
            try {
                t31Var.f15825a = bm3Var2;
                t31Var.f15826b = q31Var2;
                t31Var.f15828d = 1;
                if (x21Var.collect(q31Var2, t31Var) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                bm3Var = bm3Var2;
            } catch (C1292d e2) {
                bm3Var = bm3Var2;
                e = e2;
                q31Var = q31Var2;
                if (e.f3339a == q31Var) {
                    throw e;
                }
                g36.m4019e(t31Var.getContext());
            }
        } else {
            if (i2 != 1) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            q31Var = t31Var.f15826b;
            bm3Var = t31Var.f15825a;
            try {
                AbstractC2425a.m6890b(obj);
            } catch (C1292d e3) {
                e = e3;
                if (e.f3339a == q31Var) {
                    throw e;
                }
                g36.m4019e(t31Var.getContext());
            }
        }
        return bm3Var.f1638a;
    }

    /* JADX INFO: renamed from: m */
    public static int m8603m(byte b, byte b2, byte b3, byte b4) {
        return (b << 24) | ((b2 & 255) << 16) | ((b3 & 255) << 8) | (b4 & 255);
    }

    /* JADX INFO: renamed from: n */
    public static String m8604n(byte[] bArr, String str, String str2) {
        byte[] bArr2 = i15.f6914g;
        byte[] bArr3 = i15.f6915h;
        Object obj = (Arrays.equals(bArr, bArr3) || Arrays.equals(bArr, bArr2)) ? ServerSentEventKt.COLON : "!";
        if (str.length() <= 0) {
            if ("!".equals(obj)) {
                return str2.replace(ServerSentEventKt.COLON, "!");
            }
            if (ServerSentEventKt.COLON.equals(obj)) {
                return str2.replace("!", ServerSentEventKt.COLON);
            }
        } else {
            if (str2.equals("classes.dex")) {
                return str;
            }
            if (str2.contains("!") || str2.contains(ServerSentEventKt.COLON)) {
                if ("!".equals(obj)) {
                    return str2.replace(ServerSentEventKt.COLON, "!");
                }
                if (ServerSentEventKt.COLON.equals(obj)) {
                    return str2.replace("!", ServerSentEventKt.COLON);
                }
            } else if (!str2.endsWith(".apk")) {
                return vc4.m10665r(ba0.m1381t(str), (Arrays.equals(bArr, bArr3) || Arrays.equals(bArr, bArr2)) ? ServerSentEventKt.COLON : "!", str2);
            }
        }
        return str2;
    }

    /* JADX INFO: renamed from: o */
    public static final d42 m8605o(ww3 ww3Var) {
        ww3Var.getClass();
        if (ww3Var instanceof r80) {
            return ((r80) ww3Var).f14648b;
        }
        if (ww3Var instanceof xw3) {
            return m8605o(((xw3) ww3Var).f19245a);
        }
        return null;
    }

    /* JADX INFO: renamed from: p */
    public static final z62 m8606p(PermissionsActivity permissionsActivity) {
        w62 lifecycle = permissionsActivity.getLifecycle();
        lifecycle.getClass();
        kl5 kl5Var = lifecycle.f18081a;
        while (true) {
            z62 z62Var = (z62) ((AtomicReference) kl5Var.f9339b).get();
            if (z62Var != null) {
                return z62Var;
            }
            w94 w94VarM7221a = lh0.m7221a();
            kj0 kj0Var = in0.f7320a;
            z62 z62Var2 = new z62(lifecycle, rl5.m9600t(w94VarM7221a, mf2.f10544a.f13406d));
            AtomicReference atomicReference = (AtomicReference) kl5Var.f9339b;
            do {
                Continuation continuation = null;
                if (atomicReference.compareAndSet(null, z62Var2)) {
                    kj0 kj0Var2 = in0.f7320a;
                    ym4.m11704s(z62Var2, mf2.f10544a.f13406d, new eg0(z62Var2, continuation, 4), 2);
                    return z62Var2;
                }
            } while (atomicReference.get() == null);
        }
    }

    /* JADX INFO: renamed from: q */
    public static Object m8607q(Bundle bundle, String str, Class cls) {
        if (Build.VERSION.SDK_INT >= 34) {
            return AbstractC2985x2.m11161h(bundle, str, cls);
        }
        Parcelable parcelable = bundle.getParcelable(str);
        if (cls.isInstance(parcelable)) {
            return parcelable;
        }
        return null;
    }

    /* JADX INFO: renamed from: r */
    public static SharedPreferences m8608r(Context context) {
        Context applicationContext = context.getApplicationContext();
        if (applicationContext != null) {
            context = applicationContext;
        }
        return context.getSharedPreferences("com.google.firebase.messaging", 0);
    }

    /* JADX INFO: renamed from: s */
    public static long m8609s(double d) {
        jd1.m6443o(m8613w(d), "not a normal value");
        int exponent = Math.getExponent(d);
        long jDoubleToRawLongBits = Double.doubleToRawLongBits(d) & 4503599627370495L;
        return exponent == -1023 ? jDoubleToRawLongBits << 1 : jDoubleToRawLongBits | 4503599627370496L;
    }

    /* JADX INFO: renamed from: t */
    public static int m8610t(Set set) {
        Iterator it = set.iterator();
        int i = 0;
        while (it.hasNext()) {
            Object next = it.next();
            i = ~(~(i + (next != null ? next.hashCode() : 0)));
        }
        return i;
    }

    /* JADX INFO: renamed from: u */
    public static int m8611u(int[] iArr, int i, int i2, int i3) {
        while (i2 < i3) {
            if (iArr[i2] == i) {
                return i2;
            }
            i2++;
        }
        return -1;
    }

    /* JADX INFO: renamed from: v */
    public static wz3 m8612v(xr1 xr1Var, xr1 xr1Var2) {
        jd1.m6448t(xr1Var, "set1");
        jd1.m6448t(xr1Var2, "set2");
        return new wz3(xr1Var, xr1Var2);
    }

    /* JADX INFO: renamed from: w */
    public static boolean m8613w(double d) {
        return Math.getExponent(d) <= 1023;
    }

    /* JADX INFO: renamed from: x */
    public static void m8614x(String str, boolean z) {
        if (!z) {
            throw new pq4(str);
        }
    }

    /* JADX INFO: renamed from: y */
    public static void m8615y(boolean z) {
        if (!z) {
            throw new pq4("Must be true");
        }
    }

    /* JADX INFO: renamed from: z */
    public static double m8616z(double d, double d2) {
        if (d2 <= 0.0d || d2 == 1.0d) {
            return Double.NaN;
        }
        return Math.log(d) / Math.log(d2);
    }

    /* JADX INFO: renamed from: e */
    public abstract void mo4826e(q10 q10Var, Set set);

    /* JADX INFO: renamed from: g */
    public abstract int mo4827g(q10 q10Var);
}
