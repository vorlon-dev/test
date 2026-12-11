package p000;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.StrictMode;
import android.support.v4.media.session.PlaybackStateCompat;
import android.text.TextUtils;
import android.util.Log;
import android.util.SparseArray;
import android.util.TypedValue;
import android.view.View;
import android.view.Window;
import androidx.media3.container.MdtaMetadataEntry;
import androidx.media3.container.NalUnitUtil;
import androidx.media3.extractor.flac.FlacConstants;
import androidx.media3.extractor.p003ts.TsExtractor;
import com.google.firebase.firestore.index.FirestoreIndexValueWriter;
import com.google.protobuf.DescriptorProtos;
import com.ryanheise.audioservice.AudioService;
import io.ktor.sse.ServerSentEventKt;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Stack;
import java.util.WeakHashMap;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.regex.Matcher;
import kotlin.coroutines.Continuation;
import kotlinx.serialization.json.C2428c;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class vx5 {

    /* JADX INFO: renamed from: a */
    public static volatile t63 f17941a;

    /* JADX INFO: renamed from: f */
    public static final k46 f17946f;

    /* JADX INFO: renamed from: i */
    public static final n26 f17949i;

    /* JADX INFO: renamed from: b */
    public static final C2956wf f17942b = new C2956wf("io.grpc.Grpc.TRANSPORT_ATTR_REMOTE_ADDR");

    /* JADX INFO: renamed from: c */
    public static final C2956wf f17943c = new C2956wf("io.grpc.Grpc.TRANSPORT_ATTR_LOCAL_ADDR");

    /* JADX INFO: renamed from: d */
    public static final C2956wf f17944d = new C2956wf("io.grpc.Grpc.TRANSPORT_ATTR_SSL_SESSION");

    /* JADX INFO: renamed from: e */
    public static final String[] f17945e = {"input", "keygen", "object", "select", "textarea"};

    /* JADX INFO: renamed from: g */
    public static final g46 f17947g = new g46("type.googleapis.com/google.crypto.tink.KmsAeadKey", new ep5(8));

    /* JADX INFO: renamed from: h */
    public static final u26 f17948h = new u26(iq5.class, new bp5(10));

    /* JADX INFO: renamed from: j */
    public static final int[] f17950j = {0, 3, 6, 9, 12, 16, 19, 22, 25, 28};

    /* JADX INFO: renamed from: k */
    public static final int[] f17951k = {0, 2, 3, 5, 6, 0, 1, 3, 4, 6};

    /* JADX INFO: renamed from: l */
    public static final int[] f17952l = {67108863, 33554431};

    /* JADX INFO: renamed from: m */
    public static final int[] f17953m = {26, 25};

    static {
        int i = 9;
        f17946f = new k46(gq5.class, new bp5(i));
        f17949i = new n26("type.googleapis.com/google.crypto.tink.KmsAeadKey", new ep5(i));
    }

    /* JADX INFO: renamed from: A */
    public static void m10751A(long[] jArr, long[] jArr2, long[] jArr3) {
        long[] jArr4 = new long[19];
        m10757G(jArr4, jArr2, jArr3);
        m10755E(jArr4);
        m10785z(jArr4);
        System.arraycopy(jArr4, 0, jArr, 0, 10);
    }

    /* JADX INFO: renamed from: B */
    public static final byte[] m10752B(byte[] bArr, int i, int i2, byte[] bArr2) {
        if (i2 < 0 || bArr.length - i2 < i || bArr2.length - i2 < 0) {
            C0522cg.m1952l("That combination of buffers, offsets and length to xor result in out-of-bond accesses.");
            return null;
        }
        byte[] bArr3 = new byte[i2];
        for (int i3 = 0; i3 < i2; i3++) {
            bArr3[i3] = (byte) (bArr[i3 + i] ^ bArr2[i3]);
        }
        return bArr3;
    }

    /* JADX INFO: renamed from: C */
    public static final byte[] m10753C(byte[] bArr, byte[] bArr2) {
        if (bArr.length == bArr2.length) {
            return m10752B(bArr, 0, bArr.length, bArr2);
        }
        C0522cg.m1952l("The lengths of x and y should match.");
        return null;
    }

    /* JADX INFO: renamed from: D */
    public static byte[] m10754D(byte[]... bArr) {
        int length = 0;
        for (byte[] bArr2 : bArr) {
            if (length > Integer.MAX_VALUE - bArr2.length) {
                nl5.m7797e("exceeded size limit");
                return null;
            }
            length += bArr2.length;
        }
        byte[] bArr3 = new byte[length];
        int length2 = 0;
        for (byte[] bArr4 : bArr) {
            System.arraycopy(bArr4, 0, bArr3, length2, bArr4.length);
            length2 += bArr4.length;
        }
        return bArr3;
    }

    /* JADX INFO: renamed from: E */
    public static void m10755E(long[] jArr) {
        long j = jArr[8];
        long j2 = jArr[18];
        long j3 = j + (j2 << 4);
        jArr[8] = j3;
        long j4 = j3 + (j2 << 1);
        jArr[8] = j4;
        jArr[8] = j4 + j2;
        long j5 = jArr[7];
        long j6 = jArr[17];
        long j7 = j5 + (j6 << 4);
        jArr[7] = j7;
        long j8 = j7 + (j6 << 1);
        jArr[7] = j8;
        jArr[7] = j8 + j6;
        long j9 = jArr[6];
        long j10 = jArr[16];
        long j11 = j9 + (j10 << 4);
        jArr[6] = j11;
        long j12 = j11 + (j10 << 1);
        jArr[6] = j12;
        jArr[6] = j12 + j10;
        long j13 = jArr[5];
        long j14 = jArr[15];
        long j15 = j13 + (j14 << 4);
        jArr[5] = j15;
        long j16 = j15 + (j14 << 1);
        jArr[5] = j16;
        jArr[5] = j16 + j14;
        long j17 = jArr[4];
        long j18 = jArr[14];
        long j19 = j17 + (j18 << 4);
        jArr[4] = j19;
        long j20 = j19 + (j18 << 1);
        jArr[4] = j20;
        jArr[4] = j20 + j18;
        long j21 = jArr[3];
        long j22 = jArr[13];
        long j23 = j21 + (j22 << 4);
        jArr[3] = j23;
        long j24 = j23 + (j22 << 1);
        jArr[3] = j24;
        jArr[3] = j24 + j22;
        long j25 = jArr[2];
        long j26 = jArr[12];
        long j27 = j25 + (j26 << 4);
        jArr[2] = j27;
        long j28 = j27 + (j26 << 1);
        jArr[2] = j28;
        jArr[2] = j28 + j26;
        long j29 = jArr[1];
        long j30 = jArr[11];
        long j31 = j29 + (j30 << 4);
        jArr[1] = j31;
        long j32 = j31 + (j30 << 1);
        jArr[1] = j32;
        jArr[1] = j32 + j30;
        long j33 = jArr[0];
        long j34 = jArr[10];
        long j35 = j33 + (j34 << 4);
        jArr[0] = j35;
        long j36 = j35 + (j34 << 1);
        jArr[0] = j36;
        jArr[0] = j36 + j34;
    }

    /* JADX INFO: renamed from: F */
    public static void m10756F(long[] jArr, long[] jArr2) {
        long j = jArr2[0];
        long j2 = j * 2;
        long j3 = jArr2[1];
        long j4 = jArr2[2];
        long j5 = jArr2[3];
        long j6 = jArr2[4];
        long j7 = jArr2[5];
        long j8 = jArr2[6];
        long j9 = jArr2[7];
        long j10 = jArr2[8];
        long j11 = jArr2[9];
        long[] jArr3 = {j * j, j2 * j3, ((j * j4) + (j3 * j3)) * 2, ((j * j5) + (j3 * j4)) * 2, (j2 * j6) + (j3 * 4 * j5) + (j4 * j4), ((j * j7) + (j3 * j6) + (j4 * j5)) * 2, ((j3 * 2 * j7) + (j * j8) + (j4 * j6) + (j5 * j5)) * 2, ((j * j9) + (j3 * j8) + (j4 * j7) + (j5 * j6)) * 2, (((((j5 * j7) + (j3 * j9)) * 2) + (j * j10) + (j4 * j8)) * 2) + (j6 * j6), ((j * j11) + (j3 * j10) + (j4 * j9) + (j5 * j8) + (j6 * j7)) * 2, ((((j3 * j11) + (j5 * j9)) * 2) + (j4 * j10) + (j6 * j8) + (j7 * j7)) * 2, ((j4 * j11) + (j5 * j10) + (j6 * j9) + (j7 * j8)) * 2, (((((j5 * j11) + (j7 * j9)) * 2) + (j6 * j10)) * 2) + (j8 * j8), ((j6 * j11) + (j7 * j10) + (j8 * j9)) * 2, ((j7 * 2 * j11) + (j8 * j10) + (j9 * j9)) * 2, ((j8 * j11) + (j9 * j10)) * 2, (j9 * 4 * j11) + (j10 * j10), j10 * 2 * j11, 2 * j11 * j11};
        m10755E(jArr3);
        m10785z(jArr3);
        System.arraycopy(jArr3, 0, jArr, 0, 10);
    }

    /* JADX INFO: renamed from: G */
    public static void m10757G(long[] jArr, long[] jArr2, long[] jArr3) {
        jArr[0] = jArr2[0] * jArr3[0];
        long j = jArr2[0];
        long j2 = jArr3[1] * j;
        long j3 = jArr2[1];
        long j4 = jArr3[0];
        jArr[1] = (j3 * j4) + j2;
        long j5 = jArr2[1];
        long j6 = jArr3[1];
        jArr[2] = (jArr2[2] * j4) + (jArr3[2] * j) + (j5 * 2 * j6);
        long j7 = jArr3[2];
        long j8 = jArr2[2];
        jArr[3] = (jArr2[3] * j4) + (jArr3[3] * j) + (j8 * j6) + (j5 * j7);
        long j9 = jArr3[3];
        long j10 = jArr2[3];
        jArr[4] = (jArr2[4] * j4) + (jArr3[4] * j) + (((j10 * j6) + (j5 * j9)) * 2) + (j8 * j7);
        long j11 = jArr3[4];
        long j12 = (j5 * j11) + (j10 * j7) + (j8 * j9);
        long j13 = jArr2[4];
        jArr[5] = (jArr2[5] * j4) + (jArr3[5] * j) + (j13 * j6) + j12;
        long j14 = jArr3[5];
        long j15 = jArr2[5];
        jArr[6] = (jArr2[6] * j4) + (jArr3[6] * j) + (j13 * j7) + (j8 * j11) + (((j15 * j6) + (j5 * j14) + (j10 * j9)) * 2);
        long j16 = (j15 * j7) + (j8 * j14) + (j13 * j9) + (j10 * j11);
        long j17 = jArr3[6];
        long j18 = (j5 * j17) + j16;
        long j19 = jArr2[6];
        jArr[7] = (jArr2[7] * j4) + (jArr3[7] * j) + (j19 * j6) + j18;
        long j20 = jArr3[7];
        long j21 = (j5 * j20) + (j15 * j9) + (j10 * j14);
        long j22 = jArr2[7];
        long j23 = (((j22 * j6) + j21) * 2) + (j13 * j11);
        jArr[8] = (jArr2[8] * j4) + (jArr3[8] * j) + (j19 * j7) + (j8 * j17) + j23;
        long j24 = (j22 * j7) + (j8 * j20) + (j19 * j9) + (j10 * j17) + (j15 * j11) + (j13 * j14);
        long j25 = jArr3[8];
        long j26 = (j5 * j25) + j24;
        long j27 = jArr2[8];
        jArr[9] = (jArr2[9] * j4) + (j * jArr3[9]) + (j27 * j6) + j26;
        long j28 = (j22 * j9) + (j10 * j20) + (j15 * j14);
        long j29 = jArr3[9];
        long j30 = jArr2[9];
        long j31 = j13 * j17;
        jArr[10] = (j27 * j7) + (j8 * j25) + (j19 * j11) + j31 + (((j6 * j30) + (j5 * j29) + j28) * 2);
        long j32 = j8 * j29;
        long j33 = j7 * j30;
        jArr[11] = j33 + j32 + (j27 * j9) + (j10 * j25) + (j22 * j11) + (j13 * j20) + (j19 * j14) + (j15 * j17);
        long j34 = j10 * j29;
        long j35 = j9 * j30;
        long j36 = j27 * j11;
        jArr[12] = j36 + (j13 * j25) + ((j35 + j34 + (j22 * j14) + (j15 * j20)) * 2) + (j19 * j17);
        long j37 = j13 * j29;
        long j38 = j11 * j30;
        jArr[13] = j38 + j37 + (j27 * j14) + (j15 * j25) + (j22 * j17) + (j19 * j20);
        long j39 = j14 * j30;
        long j40 = j27 * j17;
        jArr[14] = j40 + (j19 * j25) + ((j39 + (j15 * j29) + (j22 * j20)) * 2);
        long j41 = j19 * j29;
        long j42 = j17 * j30;
        jArr[15] = j42 + j41 + (j27 * j20) + (j22 * j25);
        jArr[16] = (((j20 * j30) + (j22 * j29)) * 2) + (j27 * j25);
        jArr[17] = (j25 * j30) + (j27 * j29);
        jArr[18] = j30 * 2 * j29;
    }

    /* JADX INFO: renamed from: H */
    public static String m10758H(String str, String[] strArr, String[] strArr2) {
        int iMin = Math.min(strArr.length, strArr2.length);
        for (int i = 0; i < iMin; i++) {
            String str2 = strArr[i];
            if ((str == null && str2 == null) || (str != null && str.equals(str2))) {
                return strArr2[i];
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: I */
    public static void m10759I(long[] jArr, long[] jArr2, long[] jArr3) {
        for (int i = 0; i < 10; i++) {
            jArr[i] = jArr2[i] - jArr3[i];
        }
    }

    /* JADX INFO: renamed from: J */
    public static byte[] m10760J(long[] jArr) {
        long j;
        int[] iArr;
        int i;
        int[] iArr2;
        long[] jArrCopyOf = Arrays.copyOf(jArr, 10);
        int i2 = 0;
        int i3 = 0;
        while (true) {
            j = 19;
            iArr = f17953m;
            if (i3 >= 2) {
                break;
            }
            int i4 = 0;
            while (i4 < 9) {
                long j2 = jArrCopyOf[i4];
                int i5 = iArr[i4 & 1];
                int i6 = -((int) (((j2 >> 31) & j2) >> i5));
                jArrCopyOf[i4] = j2 + ((long) (i6 << i5));
                i4++;
                jArrCopyOf[i4] = jArrCopyOf[i4] - ((long) i6);
            }
            long j3 = jArrCopyOf[9];
            int i7 = -((int) (((j3 >> 31) & j3) >> 25));
            jArrCopyOf[9] = j3 + ((long) (i7 << 25));
            jArrCopyOf[0] = jArrCopyOf[0] - (((long) i7) * 19);
            i3++;
        }
        long j4 = jArrCopyOf[0];
        int i8 = -((int) (((j4 >> 31) & j4) >> 26));
        jArrCopyOf[0] = j4 + ((long) (i8 << 26));
        jArrCopyOf[1] = jArrCopyOf[1] - ((long) i8);
        int i9 = 0;
        while (true) {
            iArr2 = f17952l;
            if (i9 >= 2) {
                break;
            }
            int i10 = i2;
            while (i10 < 9) {
                long j5 = jArrCopyOf[i10];
                int i11 = i10 & 1;
                int i12 = i2;
                int i13 = i9;
                int i14 = (int) (j5 >> iArr[i11]);
                jArrCopyOf[i10] = j5 & ((long) iArr2[i11]);
                i10++;
                jArrCopyOf[i10] = jArrCopyOf[i10] + ((long) i14);
                i2 = i12;
                j = j;
                i9 = i13;
            }
            i9++;
        }
        int i15 = i2;
        long j6 = jArrCopyOf[9];
        jArrCopyOf[9] = j6 & 33554431;
        long j7 = (((long) ((int) (j6 >> 25))) * j) + jArrCopyOf[i15];
        jArrCopyOf[i15] = j7;
        int i16 = ~((((int) j7) - 67108845) >> 31);
        for (int i17 = 1; i17 < 10; i17++) {
            int i18 = ~(((int) jArrCopyOf[i17]) ^ iArr2[i17 & 1]);
            int i19 = i18 & (i18 << 16);
            int i20 = i19 & (i19 << 8);
            int i21 = i20 & (i20 << 4);
            int i22 = i21 & (i21 << 2);
            i16 &= (i22 & (i22 << 1)) >> 31;
        }
        jArrCopyOf[i15] = jArrCopyOf[i15] - ((long) (67108845 & i16));
        long j8 = 33554431 & i16;
        jArrCopyOf[1] = jArrCopyOf[1] - j8;
        for (i = 2; i < 10; i += 2) {
            jArrCopyOf[i] = jArrCopyOf[i] - ((long) (67108863 & i16));
            int i23 = i + 1;
            jArrCopyOf[i23] = jArrCopyOf[i23] - j8;
        }
        for (int i24 = i15; i24 < 10; i24++) {
            jArrCopyOf[i24] = jArrCopyOf[i24] << f17951k[i24];
        }
        byte[] bArr = new byte[32];
        for (int i25 = i15; i25 < 10; i25++) {
            int i26 = f17950j[i25];
            long j9 = bArr[i26];
            long j10 = jArrCopyOf[i25];
            bArr[i26] = (byte) (j9 | (j10 & 255));
            int i27 = i26 + 1;
            bArr[i27] = (byte) (((long) bArr[i27]) | ((j10 >> 8) & 255));
            int i28 = i26 + 2;
            bArr[i28] = (byte) (((long) bArr[i28]) | ((j10 >> 16) & 255));
            int i29 = i26 + 3;
            bArr[i29] = (byte) (((long) bArr[i29]) | ((j10 >> 24) & 255));
        }
        return bArr;
    }

    /* JADX INFO: renamed from: K */
    public static void m10761K(long[] jArr, long[] jArr2, long[] jArr3) {
        for (int i = 0; i < 10; i++) {
            jArr[i] = jArr2[i] + jArr3[i];
        }
    }

    /* JADX INFO: renamed from: a */
    public static final ph2 m10762a(Matcher matcher, int i, CharSequence charSequence) {
        if (matcher.find(i)) {
            return new ph2(matcher, charSequence);
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static final fa0 m10763b(fa0 fa0Var, fa0 fa0Var2, boolean z) {
        Boolean bool = Boolean.FALSE;
        int i = 11;
        boolean zBooleanValue = ((Boolean) fa0Var.fold(bool, new C2996xd(i))).booleanValue();
        boolean zBooleanValue2 = ((Boolean) fa0Var2.fold(bool, new C2996xd(i))).booleanValue();
        if (!zBooleanValue && !zBooleanValue2) {
            return fa0Var.plus(fa0Var2);
        }
        C2996xd c2996xd = new C2996xd(12);
        jr0 jr0Var = jr0.f8629a;
        fa0 fa0Var3 = (fa0) fa0Var.fold(jr0Var, c2996xd);
        Object objFold = fa0Var2;
        if (zBooleanValue2) {
            objFold = fa0Var2.fold(jr0Var, new C2996xd(13));
        }
        return fa0Var3.plus((fa0) objFold);
    }

    /* JADX INFO: renamed from: c */
    public static ColorStateList m10764c(Context context, int i) {
        ColorStateList colorStateListM7363a;
        ColorStateList colorStateList;
        zo3 zo3Var;
        Resources resources = context.getResources();
        Resources.Theme theme = context.getTheme();
        ap3 ap3Var = new ap3(resources, theme);
        synchronized (bp3.f1660c) {
            try {
                SparseArray sparseArray = (SparseArray) bp3.f1659b.get(ap3Var);
                colorStateListM7363a = null;
                if (sparseArray == null || sparseArray.size() <= 0 || (zo3Var = (zo3) sparseArray.get(i)) == null) {
                    colorStateList = null;
                } else {
                    if (zo3Var.f20655b.equals(resources.getConfiguration())) {
                        if (theme != null || zo3Var.f20656c != 0) {
                            if (theme == null || zo3Var.f20656c != theme.hashCode()) {
                            }
                        }
                        colorStateList = zo3Var.f20654a;
                    }
                    sparseArray.remove(i);
                    colorStateList = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (colorStateList != null) {
            return colorStateList;
        }
        ThreadLocal threadLocal = bp3.f1658a;
        TypedValue typedValue = (TypedValue) threadLocal.get();
        if (typedValue == null) {
            typedValue = new TypedValue();
            threadLocal.set(typedValue);
        }
        resources.getValue(i, typedValue, true);
        int i2 = typedValue.type;
        if (i2 < 28 || i2 > 31) {
            try {
                colorStateListM7363a = m10.m7363a(resources, resources.getXml(i), theme);
            } catch (Exception e) {
                Log.w("ResourcesCompat", "Failed to inflate ColorStateList, leaving it to the framework", e);
            }
        }
        if (colorStateListM7363a == null) {
            return resources.getColorStateList(i, theme);
        }
        synchronized (bp3.f1660c) {
            try {
                WeakHashMap weakHashMap = bp3.f1659b;
                SparseArray sparseArray2 = (SparseArray) weakHashMap.get(ap3Var);
                if (sparseArray2 == null) {
                    sparseArray2 = new SparseArray();
                    weakHashMap.put(ap3Var, sparseArray2);
                }
                sparseArray2.append(i, new zo3(colorStateListM7363a, ap3Var.f1048a.getConfiguration(), theme));
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return colorStateListM7363a;
    }

    /* JADX INFO: renamed from: d */
    public static final String m10765d(List list) {
        Object next;
        l90 l90Var;
        j90 j90Var;
        h90 h90Var;
        list.getClass();
        Iterator it = list.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((rq2) next).f14946b == null);
        rq2 rq2Var = (rq2) next;
        if (rq2Var == null || (l90Var = rq2Var.f14946b) == null || (j90Var = l90Var.f9739a) == null || (h90Var = j90Var.f8278a) == null) {
            return null;
        }
        return h90Var.f6431a;
    }

    /* JADX INFO: renamed from: e */
    public static Drawable m10766e(Context context, int i) {
        return yo3.m11724c().m11728d(context, i);
    }

    /* JADX INFO: renamed from: f */
    public static final ArrayList m10767f(List list) {
        list.getClass();
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            oq2 oq2Var = ((rq2) it.next()).f14945a;
            if (oq2Var != null) {
                arrayList.add(oq2Var);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: g */
    public static boolean m10768g(int i) {
        return i >= 2;
    }

    /* JADX WARN: Code duplicated, block: B:120:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:151:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:175:0x0259  */
    /* JADX WARN: Code duplicated, block: B:181:0x026e  */
    /* JADX WARN: Code duplicated, block: B:195:0x0292  */
    /* JADX WARN: Code duplicated, block: B:203:0x02c5  */
    /* JADX WARN: Code duplicated, block: B:205:0x02cb  */
    /* JADX WARN: Code duplicated, block: B:208:0x02d4  */
    /* JADX WARN: Code duplicated, block: B:221:0x0141 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:222:0x0133 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:232:0x02c3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:233:0x02bf A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:234:0x02d7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:235:0x02e1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:237:0x002d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:25:0x0066  */
    /* JADX WARN: Code duplicated, block: B:44:0x009a  */
    /* JADX WARN: Code duplicated, block: B:46:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:47:0x00aa A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:48:0x00ac  */
    /* JADX INFO: renamed from: h */
    public static String m10769h(String str, String str2) throws aa3 {
        boolean z;
        boolean z2;
        boolean z3;
        int iM10703b;
        int iM10703b2;
        boolean z4;
        int i;
        boolean z5;
        int i2;
        boolean z6;
        boolean z7;
        tj3 tj3Var;
        p62 p62Var;
        tj3 tj3Var2;
        tj3 tj3Var3;
        boolean z8;
        boolean z9;
        int iIndexOf = str.indexOf(str2);
        if (iIndexOf < 0) {
            throw new aa3("Start not found");
        }
        String strSubstring = str.substring(str2.length() + iIndexOf);
        vp0 vp0Var = new vp0(strSubstring);
        r55 r55Var = new r55(17);
        tj3[] tj3VarArr = (tj3[]) r55Var.f14600b;
        Stack stack = new Stack();
        Stack stack2 = new Stack();
        boolean z10 = false;
        while (true) {
            int iM10704c = vp0Var.m10704c();
            while (true) {
                if (iM10704c == 3 || iM10704c == 94) {
                    iM10704c = vp0Var.m10704c();
                } else {
                    if (iM10704c == 20 || iM10704c == 62) {
                        tj3 tj3Var4 = tj3VarArr[0];
                        if (tj3Var4 != null) {
                            z = true;
                            int i3 = tj3Var4.f16147b;
                            switch (i3) {
                                case 1:
                                case 2:
                                case 3:
                                case 5:
                                case 6:
                                case 7:
                                case 8:
                                case 9:
                                case 10:
                                case 11:
                                case 12:
                                case 13:
                                case 14:
                                case 15:
                                case 16:
                                case 17:
                                case 18:
                                case 19:
                                case 20:
                                case 21:
                                case 22:
                                case 23:
                                case 27:
                                case 28:
                                case 29:
                                case 34:
                                case 35:
                                case 36:
                                case DescriptorProtos.FileOptions.PHP_NAMESPACE_FIELD_NUMBER /* 41 */:
                                case 42:
                                case DescriptorProtos.FileOptions.PHP_METADATA_NAMESPACE_FIELD_NUMBER /* 44 */:
                                case 45:
                                case 46:
                                case 47:
                                case NalUnitUtil.H265_NAL_UNIT_TYPE_UNSPECIFIED /* 48 */:
                                case 49:
                                case 50:
                                case 51:
                                case 52:
                                case FirestoreIndexValueWriter.INDEX_TYPE_VECTOR /* 53 */:
                                case 54:
                                case FirestoreIndexValueWriter.INDEX_TYPE_MAP /* 55 */:
                                case 56:
                                case 57:
                                case 58:
                                case 59:
                                case FirestoreIndexValueWriter.INDEX_TYPE_REFERENCE_SEGMENT /* 60 */:
                                case 61:
                                case 62:
                                case 63:
                                case 64:
                                case 65:
                                case 66:
                                case MdtaMetadataEntry.TYPE_INDICATOR_INT32 /* 67 */:
                                case 68:
                                case 69:
                                case 70:
                                case TsExtractor.TS_SYNC_BYTE /* 71 */:
                                case 94:
                                case 95:
                                case 97:
                                    z4 = false;
                                    break;
                                case 4:
                                case 24:
                                case 25:
                                case 26:
                                case 30:
                                case 31:
                                case 32:
                                case 33:
                                case 37:
                                case FlacConstants.STREAM_INFO_BLOCK_SIZE /* 38 */:
                                case 39:
                                case 40:
                                case 43:
                                case 72:
                                case 73:
                                case 74:
                                case MdtaMetadataEntry.TYPE_INDICATOR_8_BIT_UNSIGNED_INT /* 75 */:
                                case 76:
                                case 77:
                                case MdtaMetadataEntry.TYPE_INDICATOR_UNSIGNED_INT64 /* 78 */:
                                case 79:
                                case 80:
                                case 81:
                                case 82:
                                case 83:
                                case 84:
                                case 85:
                                case 86:
                                case 87:
                                case 88:
                                case TsExtractor.TS_STREAM_TYPE_DVBSUBS /* 89 */:
                                case 90:
                                case AudioService.KEYCODE_BYPASS_PLAY /* 91 */:
                                case 92:
                                case 93:
                                case 96:
                                    z4 = true;
                                    break;
                                default:
                                    throw null;
                            }
                            if (z4) {
                                if (i3 == 31) {
                                    z2 = false;
                                }
                            } else if (i3 == 50 && (tj3Var4 instanceof q62)) {
                                z2 = ((q62) tj3Var4).f13897e.f13186b;
                            } else if (i3 == 48 && (tj3Var4 instanceof o62)) {
                                n62 n62Var = ((o62) tj3Var4).f11638e;
                                if (n62Var.f10993a) {
                                    p62 p62Var2 = n62Var.f10994b;
                                    if (p62Var2 != null) {
                                        z2 = !p62Var2.f13185a;
                                    }
                                } else {
                                    z2 = false;
                                }
                            } else if (!vc4.m10657j(i3) || i3 == 46) {
                                z2 = false;
                            }
                            if (z2) {
                                int i4 = vp0Var.f17804k;
                                vp0Var.f17796c = 0;
                                if (iM10704c == 62) {
                                    vp0Var.m10702a(61);
                                    z3 = z;
                                } else {
                                    if (iM10704c == 20) {
                                        t93.m9974i();
                                        throw null;
                                    }
                                    z3 = z;
                                    iM10703b = vp0Var.m10703b(z3, false);
                                    vp0Var.m10708i(iM10703b);
                                    if (iM10703b == 42) {
                                        vp0Var.f17805l = vp0Var.f17803j - 1;
                                        throw new aa3("msg.unterminated.re.lit");
                                    }
                                }
                                boolean z11 = false;
                                while (true) {
                                    iM10703b2 = vp0Var.m10703b(z3, false);
                                    if (iM10703b2 == 47 || z11) {
                                        if (iM10703b2 != 10 || iM10703b2 == -1) {
                                            throw new aa3("msg.unterminated.re.lit");
                                        }
                                        if (iM10703b2 == 92) {
                                            vp0Var.m10702a(iM10703b2);
                                            iM10703b2 = vp0Var.m10703b(true, false);
                                            if (iM10703b2 == 10 || iM10703b2 == -1) {
                                                throw new aa3("msg.unterminated.re.lit");
                                            }
                                        } else if (iM10703b2 == 91) {
                                            z11 = true;
                                        } else if (iM10703b2 == 93) {
                                            z11 = false;
                                        }
                                        vp0Var.m10702a(iM10703b2);
                                        z3 = true;
                                    } else {
                                        while (true) {
                                            int iM10703b3 = vp0Var.m10703b(z3, z3);
                                            if ("gimysu".indexOf(iM10703b3) != -1) {
                                                vp0Var.m10702a(iM10703b3);
                                                z3 = true;
                                            } else if (iM10703b3 <= 90) {
                                                if (65 <= iM10703b3) {
                                                    throw new aa3("msg.invalid.re.flag");
                                                }
                                                vp0Var.m10709j(iM10703b3);
                                                vp0Var.f17805l = i4 + vp0Var.f17796c + 2;
                                                iM10704c = 36;
                                            } else {
                                                if (97 <= iM10703b3 && iM10703b3 <= 122) {
                                                    throw new aa3("msg.invalid.re.flag");
                                                }
                                                vp0Var.m10709j(iM10703b3);
                                                vp0Var.f17805l = i4 + vp0Var.f17796c + 2;
                                                iM10704c = 36;
                                            }
                                        }
                                    }
                                }
                            }
                        } else {
                            z = true;
                        }
                        z2 = z;
                        if (z2) {
                            int i5 = vp0Var.f17804k;
                            vp0Var.f17796c = 0;
                            if (iM10704c == 62) {
                                vp0Var.m10702a(61);
                                z3 = z;
                            } else {
                                if (iM10704c == 20) {
                                    t93.m9974i();
                                    throw null;
                                }
                                z3 = z;
                                iM10703b = vp0Var.m10703b(z3, false);
                                vp0Var.m10708i(iM10703b);
                                if (iM10703b == 42) {
                                    vp0Var.f17805l = vp0Var.f17803j - 1;
                                    throw new aa3("msg.unterminated.re.lit");
                                }
                            }
                            boolean z12 = false;
                            while (true) {
                                iM10703b2 = vp0Var.m10703b(z3, false);
                                if (iM10703b2 == 47) {
                                }
                                if (iM10703b2 != 10) {
                                }
                                throw new aa3("msg.unterminated.re.lit");
                                vp0Var.m10702a(iM10703b2);
                                z3 = true;
                            }
                        }
                    }
                    int i6 = vp0Var.f17804k;
                    int i7 = vp0Var.f17805l;
                    if (vc4.m10657j(iM10704c)) {
                        switch (ba0.m1357C(iM10704c)) {
                            case 46:
                                tj3 tj3Var5 = tj3VarArr[0];
                                if (tj3Var5 != null) {
                                    int iM1357C = ba0.m1357C(tj3Var5.f16147b);
                                    if (iM1357C == 3 || iM1357C == 39) {
                                        z5 = true;
                                        tj3Var2 = tj3VarArr[1];
                                        if (tj3Var2 != null || tj3Var2.f16148c == vp0Var.f17800g) {
                                            z7 = false;
                                        }
                                    } else {
                                        if (iM1357C == 46 || iM1357C == 48) {
                                            z7 = false;
                                        } else if (iM1357C != 65) {
                                            if (iM1357C == 77) {
                                                z7 = false;
                                            } else if (iM1357C != 95) {
                                                z7 = !vc4.m10656i(tj3VarArr[0].f16147b);
                                            } else {
                                                z5 = true;
                                                tj3Var2 = tj3VarArr[1];
                                                if (tj3Var2 != null) {
                                                }
                                                z7 = false;
                                            }
                                        } else if (stack.isEmpty() || !((n62) stack.lastElement()).f10993a) {
                                            z7 = false;
                                        } else {
                                            z7 = true;
                                        }
                                        z5 = true;
                                    }
                                    tj3Var = tj3VarArr[0];
                                    if ((tj3Var instanceof q62) || tj3Var.f16147b != 50) {
                                        p62Var = null;
                                    } else {
                                        p62Var = ((q62) tj3Var).f13897e;
                                    }
                                    n62 n62Var2 = new n62(z7, p62Var);
                                    stack.push(n62Var2);
                                    i = 47;
                                    r55Var.m9460j(new o62(47, vp0Var.f17800g, n62Var2));
                                    if (iM10704c == i) {
                                        z10 = z5;
                                    } else {
                                        if (z10) {
                                            if (stack.isEmpty() || !stack2.isEmpty()) {
                                                z6 = false;
                                            } else {
                                                z6 = z5;
                                            }
                                            if (z6) {
                                                return strSubstring.substring(0, i7);
                                            }
                                        }
                                        if (iM10704c != 2) {
                                            throw new aa3("Could not find matching braces");
                                        }
                                    }
                                } else {
                                    z5 = true;
                                }
                                z7 = z5;
                                tj3Var = tj3VarArr[0];
                                if (tj3Var instanceof q62) {
                                    p62Var = null;
                                } else {
                                    p62Var = null;
                                }
                                n62 n62Var3 = new n62(z7, p62Var);
                                stack.push(n62Var3);
                                i = 47;
                                r55Var.m9460j(new o62(47, vp0Var.f17800g, n62Var3));
                                if (iM10704c == i) {
                                    z10 = z5;
                                } else {
                                    if (z10) {
                                        if (stack.isEmpty()) {
                                            z6 = false;
                                        } else {
                                            z6 = false;
                                        }
                                        if (z6) {
                                            return strSubstring.substring(0, i7);
                                        }
                                    }
                                    if (iM10704c != 2) {
                                        throw new aa3("Could not find matching braces");
                                    }
                                }
                                break;
                            case 47:
                                if (stack.isEmpty()) {
                                    throw new aa3(n32.m7629e(i6, "unmatched closing brace at "));
                                }
                                r55Var.m9460j(new o62(48, vp0Var.f17800g, (n62) stack.pop()));
                                i = 47;
                                z5 = true;
                                if (iM10704c == i) {
                                    z10 = z5;
                                } else {
                                    if (z10) {
                                        if (stack.isEmpty()) {
                                            z6 = false;
                                        } else {
                                            z6 = false;
                                        }
                                        if (z6) {
                                            return strSubstring.substring(0, i7);
                                        }
                                    }
                                    if (iM10704c != 2) {
                                        throw new aa3("Could not find matching braces");
                                    }
                                }
                                break;
                            case NalUnitUtil.H265_NAL_UNIT_TYPE_UNSPECIFIED /* 48 */:
                                tj3 tj3Var6 = tj3VarArr[0];
                                if (tj3Var6 == null || tj3Var6.f16147b != 72) {
                                    tj3 tj3Var7 = tj3VarArr[1];
                                    if (tj3Var7 != null && tj3Var7.f16147b == 72 && (tj3Var3 = tj3VarArr[2]) != null) {
                                        int i8 = tj3Var3.f16147b;
                                        z8 = vc4.m10656i(i8) || i8 == 4 || i8 == 78;
                                    }
                                } else {
                                    tj3 tj3Var8 = tj3VarArr[1];
                                    if (tj3Var8 != null) {
                                        int i9 = tj3Var8.f16147b;
                                        if (vc4.m10656i(i9) || i9 == 4 || i9 == 78) {
                                        }
                                    }
                                }
                                tj3 tj3Var9 = tj3VarArr[0];
                                if (tj3Var9 == null) {
                                    z9 = false;
                                } else {
                                    int i10 = tj3Var9.f16147b;
                                    if (i10 == 0) {
                                        throw null;
                                    }
                                    if (i10 == 75 || i10 == 82 || i10 == 80 || i10 == 86) {
                                        z9 = true;
                                    } else {
                                        z9 = false;
                                    }
                                }
                                p62 p62Var3 = new p62(z8, z9);
                                stack2.push(p62Var3);
                                r55Var.m9460j(new q62(49, vp0Var.f17800g, p62Var3));
                                i = 47;
                                z5 = true;
                                if (iM10704c == i) {
                                    z10 = z5;
                                } else {
                                    if (z10) {
                                        if (stack.isEmpty()) {
                                            z6 = false;
                                        } else {
                                            z6 = false;
                                        }
                                        if (z6) {
                                            return strSubstring.substring(0, i7);
                                        }
                                    }
                                    if (iM10704c != 2) {
                                        throw new aa3("Could not find matching braces");
                                    }
                                }
                                break;
                            case 49:
                                if (stack2.isEmpty()) {
                                    throw new aa3(n32.m7629e(i6, "unmatched closing paren at "));
                                }
                                r55Var.m9460j(new q62(50, vp0Var.f17800g, (p62) stack2.pop()));
                                i = 47;
                                z5 = true;
                                if (iM10704c == i) {
                                    z10 = z5;
                                } else {
                                    if (z10) {
                                        if (stack.isEmpty()) {
                                            z6 = false;
                                        } else {
                                            z6 = false;
                                        }
                                        if (z6) {
                                            return strSubstring.substring(0, i7);
                                        }
                                    }
                                    if (iM10704c != 2) {
                                        throw new aa3("Could not find matching braces");
                                    }
                                }
                                break;
                            default:
                                i2 = 94;
                                i = 47;
                                z5 = true;
                                break;
                        }
                    } else {
                        i = 47;
                        z5 = true;
                        i2 = 94;
                    }
                    if (iM10704c != i2) {
                        r55Var.m9460j(new tj3(iM10704c, vp0Var.f17800g, 2));
                    }
                    if (iM10704c == i) {
                        z10 = z5;
                    } else {
                        if (z10) {
                            if (stack.isEmpty()) {
                                z6 = false;
                            } else {
                                z6 = false;
                            }
                            if (z6) {
                                return strSubstring.substring(0, i7);
                            }
                        }
                        if (iM10704c != 2) {
                            throw new aa3("Could not find matching braces");
                        }
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: i */
    public static final fa0 m10770i(qa0 qa0Var, fa0 fa0Var) {
        fa0 fa0VarM10763b = m10763b(qa0Var.getCoroutineContext(), fa0Var, true);
        kj0 kj0Var = in0.f7320a;
        return (fa0VarM10763b == kj0Var || fa0VarM10763b.get(jg1.f8423b) != null) ? fa0VarM10763b : fa0VarM10763b.plus(kj0Var);
    }

    /* JADX INFO: renamed from: l */
    public static final int m10771l(i44 i44Var, ByteBuffer byteBuffer) {
        i44Var.getClass();
        byteBuffer.getClass();
        if (i44Var.mo4808a().f14975c == 0) {
            i44Var.request(PlaybackStateCompat.ACTION_PLAY_FROM_URI);
            if (i44Var.mo4808a().f14975c == 0) {
                return -1;
            }
        }
        C2757rs c2757rsMo4808a = i44Var.mo4808a();
        c2757rsMo4808a.getClass();
        if (c2757rsMo4808a.mo4810e()) {
            return -1;
        }
        if (c2757rsMo4808a.mo4810e()) {
            C0522cg.m1952l("Buffer is empty");
            return 0;
        }
        xv3 xv3Var = c2757rsMo4808a.f14973a;
        xv3Var.getClass();
        byte[] bArr = xv3Var.f19216a;
        int i = xv3Var.f19217b;
        int iMin = Math.min(byteBuffer.remaining(), xv3Var.f19218c - i);
        byteBuffer.put(bArr, i, iMin);
        if (iMin == 0) {
            return iMin;
        }
        if (iMin < 0) {
            C0522cg.m1953m("Returned negative read bytes count");
            return 0;
        }
        if (iMin <= xv3Var.m11419b()) {
            c2757rsMo4808a.skip(iMin);
            return iMin;
        }
        C0522cg.m1953m("Returned too many bytes");
        return 0;
    }

    /* JADX INFO: renamed from: m */
    public static final Object m10772m(f22 f22Var, String str, C2428c c2428c, r42 r42Var) {
        f22Var.getClass();
        str.getClass();
        return new o32(f22Var, c2428c, str, r42Var.getDescriptor()).mo3031s(r42Var);
    }

    /* JADX INFO: renamed from: n */
    public static void m10773n(Window window, boolean z) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 35) {
            AbstractC2942w2.m10823f(window, z);
        } else {
            if (i >= 30) {
                AbstractC2942w2.m10822e(window, z);
                return;
            }
            View decorView = window.getDecorView();
            int systemUiVisibility = decorView.getSystemUiVisibility();
            decorView.setSystemUiVisibility(z ? systemUiVisibility & (-1793) : systemUiVisibility | 1792);
        }
    }

    /* JADX INFO: renamed from: o */
    public static void m10774o(kx4 kx4Var, float f) {
        float f2;
        float f3;
        jr3 jr3Var = (jr3) kx4Var.f9527a;
        C3017xv c3017xv = (C3017xv) kx4Var.f9528b;
        boolean useCompatPadding = c3017xv.getUseCompatPadding();
        boolean preventCornerOverlap = c3017xv.getPreventCornerOverlap();
        if (f != jr3Var.f8637e || jr3Var.f8638f != useCompatPadding || jr3Var.f8639g != preventCornerOverlap) {
            jr3Var.f8637e = f;
            jr3Var.f8638f = useCompatPadding;
            jr3Var.f8639g = preventCornerOverlap;
            jr3Var.m6576b(null);
            jr3Var.invalidateSelf();
        }
        if (!c3017xv.getUseCompatPadding()) {
            kx4Var.m7001v(0, 0, 0, 0);
            return;
        }
        jr3 jr3Var2 = (jr3) kx4Var.f9527a;
        float f4 = jr3Var2.f8637e;
        float f5 = jr3Var2.f8633a;
        if (c3017xv.getPreventCornerOverlap()) {
            f2 = (float) (((1.0d - kr3.f9419a) * ((double) f5)) + ((double) f4));
        } else {
            int i = kr3.f9420b;
            f2 = f4;
        }
        int iCeil = (int) Math.ceil(f2);
        if (c3017xv.getPreventCornerOverlap()) {
            f3 = (float) (((1.0d - kr3.f9419a) * ((double) f5)) + ((double) (f4 * 1.5f)));
        } else {
            f3 = f4 * 1.5f;
        }
        int iCeil2 = (int) Math.ceil(f3);
        kx4Var.m7001v(iCeil, iCeil2, iCeil, iCeil2);
    }

    /* JADX INFO: renamed from: p */
    public static int m10775p(int i) {
        return (int) (((long) Integer.rotateLeft((int) (((long) i) * (-862048943)), 15)) * 461845907);
    }

    /* JADX INFO: renamed from: q */
    public static int m10776q(Object obj) {
        return m10775p(obj == null ? 0 : obj.hashCode());
    }

    /* JADX INFO: renamed from: r */
    public static boolean m10777r(String str) {
        return str == null || str.isEmpty();
    }

    /* JADX INFO: renamed from: s */
    public static final do4 m10778s(Continuation continuation, fa0 fa0Var, Object obj) {
        do4 do4Var = null;
        if ((continuation instanceof ra0) && fa0Var.get(eo4.f4500a) != null) {
            ra0 callerFrame = (ra0) continuation;
            while (!(callerFrame instanceof bn0) && (callerFrame = callerFrame.getCallerFrame()) != null) {
                if (callerFrame instanceof do4) {
                    do4Var = (do4) callerFrame;
                    break;
                }
            }
            if (do4Var != null) {
                do4Var.m3142U(fa0Var, obj);
            }
        }
        return do4Var;
    }

    /* JADX INFO: renamed from: t */
    public static int m10779t(int i) {
        return (int) (((long) Integer.rotateLeft((int) (((long) i) * (-862048943)), 15)) * 461845907);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0036 A[Catch: all -> 0x0022, TryCatch #0 {all -> 0x0022, blocks: (B:6:0x0007, B:8:0x000b, B:10:0x0019, B:20:0x0036, B:75:0x0177, B:15:0x0025, B:17:0x002d, B:21:0x003a, B:23:0x0040, B:25:0x0048, B:74:0x0173, B:76:0x017a, B:77:0x017d, B:78:0x017e, B:26:0x004c, B:28:0x0050, B:29:0x005d, B:31:0x0063, B:37:0x0079, B:39:0x007f, B:40:0x008b, B:61:0x0157, B:62:0x015a, B:70:0x016a, B:69:0x0167, B:71:0x016b, B:72:0x0170, B:73:0x0171, B:32:0x0069, B:36:0x0070), top: B:83:0x0007, inners: #4 }] */
    /* JADX INFO: renamed from: u */
    public static t63 m10780u(Context context) {
        t63 t63Var;
        t63 of3Var;
        t63 of3Var2;
        char c;
        t63 t63Var2 = f17941a;
        if (t63Var2 != null) {
            return t63Var2;
        }
        synchronized (vx5.class) {
            try {
                t63Var = f17941a;
                if (t63Var == null) {
                    String str = Build.TYPE;
                    String str2 = Build.TAGS;
                    C1478ge c1478ge = wx5.f18597a;
                    if (!str.equals("eng") && !str.equals("userdebug")) {
                        t63Var = C1551i.f6878a;
                    } else if (str2.contains("dev-keys") || str2.contains("test-keys")) {
                        Context contextCreateDeviceProtectedStorageContext = !context.isDeviceProtectedStorage() ? context.createDeviceProtectedStorageContext() : context;
                        StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
                        try {
                            StrictMode.allowThreadDiskWrites();
                            char c2 = 0;
                            try {
                                File file = new File(contextCreateDeviceProtectedStorageContext.getDir("phenotype_hermetic", 0), "overrides.txt");
                                of3Var = file.exists() ? new of3(file) : C1551i.f6878a;
                            } catch (RuntimeException e) {
                                Log.e("HermeticFileOverrides", "no data dir", e);
                                of3Var = C1551i.f6878a;
                            }
                            if (of3Var.mo4754b()) {
                                File file2 = (File) of3Var.mo4753a();
                                try {
                                    BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(file2)));
                                    try {
                                        w24 w24Var = new w24(0);
                                        HashMap map = new HashMap();
                                        while (true) {
                                            String line = bufferedReader.readLine();
                                            if (line == null) {
                                                break;
                                            }
                                            String[] strArrSplit = line.split(ServerSentEventKt.SPACE, 3);
                                            if (strArrSplit.length != 3) {
                                                StringBuilder sb = new StringBuilder(line.length() + 9);
                                                sb.append("Invalid: ");
                                                sb.append(line);
                                                Log.e("HermeticFileOverrides", sb.toString());
                                            } else {
                                                String str3 = new String(strArrSplit[c2]);
                                                String strDecode = Uri.decode(new String(strArrSplit[1]));
                                                String strDecode2 = (String) map.get(strArrSplit[2]);
                                                if (strDecode2 == null) {
                                                    String str4 = new String(strArrSplit[2]);
                                                    strDecode2 = Uri.decode(str4);
                                                    if (strDecode2.length() < 1024 || strDecode2 == str4) {
                                                        map.put(str4, strDecode2);
                                                    }
                                                }
                                                w24 w24Var2 = (w24) w24Var.get(str3);
                                                if (w24Var2 == null) {
                                                    c = 0;
                                                    w24Var2 = new w24(0);
                                                    w24Var.put(str3, w24Var2);
                                                } else {
                                                    c = 0;
                                                }
                                                w24Var2.put(strDecode, strDecode2);
                                                c2 = c;
                                            }
                                        }
                                        String string = file2.toString();
                                        String packageName = contextCreateDeviceProtectedStorageContext.getPackageName();
                                        StringBuilder sb2 = new StringBuilder(string.length() + 28 + String.valueOf(packageName).length());
                                        sb2.append("Parsed ");
                                        sb2.append(string);
                                        sb2.append(" for Android package ");
                                        sb2.append(packageName);
                                        Log.w("HermeticFileOverrides", sb2.toString());
                                        tx5 tx5Var = new tx5(w24Var);
                                        bufferedReader.close();
                                        of3Var2 = new of3(tx5Var);
                                    } catch (Throwable th) {
                                        try {
                                            bufferedReader.close();
                                            throw th;
                                        } catch (Throwable th2) {
                                            th.addSuppressed(th2);
                                            throw th;
                                        }
                                    }
                                } catch (IOException e2) {
                                    throw new RuntimeException(e2);
                                }
                            } else {
                                of3Var2 = C1551i.f6878a;
                            }
                            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                            t63Var = of3Var2;
                        } catch (Throwable th3) {
                            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                            throw th3;
                        }
                    } else {
                        t63Var = C1551i.f6878a;
                    }
                    f17941a = t63Var;
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
        return t63Var;
    }

    /* JADX INFO: renamed from: v */
    public static String m10781v(Context context, String str) {
        lh0.m7228k(context);
        Resources resources = context.getResources();
        if (TextUtils.isEmpty(str)) {
            str = tx3.m10171I(context);
        }
        int identifier = resources.getIdentifier("google_app_id", "string", str);
        if (identifier == 0) {
            return null;
        }
        try {
            return resources.getString(identifier);
        } catch (Resources.NotFoundException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: w */
    public static String m10782w(String str, Object... objArr) {
        int length;
        int length2;
        int iIndexOf;
        String strM10664q;
        int i = 0;
        int i2 = 0;
        while (true) {
            length = objArr.length;
            if (i2 >= length) {
                break;
            }
            Object obj = objArr[i2];
            if (obj == null) {
                strM10664q = "null";
            } else {
                try {
                    strM10664q = obj.toString();
                } catch (Exception e) {
                    String strM1375n = ba0.m1375n(obj.getClass().getName(), "@", Integer.toHexString(System.identityHashCode(obj)));
                    Logger.getLogger("com.google.common.base.Strings").logp(Level.WARNING, "com.google.common.base.Strings", "lenientToString", "Exception during lenientFormat for ".concat(strM1375n), (Throwable) e);
                    strM10664q = vc4.m10664q("<", strM1375n, " threw ", e.getClass().getName(), ">");
                }
            }
            objArr[i2] = strM10664q;
            i2++;
        }
        StringBuilder sb = new StringBuilder(str.length() + (length * 16));
        int i3 = 0;
        while (true) {
            length2 = objArr.length;
            if (i >= length2 || (iIndexOf = str.indexOf("%s", i3)) == -1) {
                break;
            }
            sb.append((CharSequence) str, i3, iIndexOf);
            sb.append(objArr[i]);
            i++;
            i3 = iIndexOf + 2;
        }
        sb.append((CharSequence) str, i3, str.length());
        if (i < length2) {
            sb.append(" [");
            sb.append(objArr[i]);
            for (int i4 = i + 1; i4 < objArr.length; i4++) {
                sb.append(", ");
                sb.append(objArr[i4]);
            }
            sb.append(']');
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: x */
    public static xm5 m10783x(ll5 ll5Var) throws GeneralSecurityException {
        if (ll5Var == ll5.f10061x) {
            return xm5.f19065c;
        }
        if (ll5Var == ll5.f10062y) {
            return xm5.f19067e;
        }
        throw new GeneralSecurityException("Unable to serialize variant: ".concat(String.valueOf(ll5Var)));
    }

    /* JADX INFO: renamed from: y */
    public static final void m10784y(ByteBuffer byteBuffer, ByteBuffer byteBuffer2, ByteBuffer byteBuffer3, int i) {
        if (i < 0 || byteBuffer2.remaining() < i || byteBuffer3.remaining() < i || byteBuffer.remaining() < i) {
            C0522cg.m1952l("That combination of buffers, offsets and length to xor result in out-of-bond accesses.");
            return;
        }
        for (int i2 = 0; i2 < i; i2++) {
            byteBuffer.put((byte) (byteBuffer2.get() ^ byteBuffer3.get()));
        }
    }

    /* JADX INFO: renamed from: z */
    public static void m10785z(long[] jArr) {
        jArr[10] = 0;
        int i = 0;
        while (i < 10) {
            long j = jArr[i];
            long j2 = j / 67108864;
            jArr[i] = j - (j2 << 26);
            int i2 = i + 1;
            long j3 = jArr[i2] + j2;
            jArr[i2] = j3;
            long j4 = j3 / 33554432;
            jArr[i2] = j3 - (j4 << 25);
            i += 2;
            jArr[i] = jArr[i] + j4;
        }
        long j5 = jArr[0];
        long j6 = jArr[10];
        long j7 = j5 + (j6 << 4);
        jArr[0] = j7;
        long j8 = j7 + (j6 << 1);
        jArr[0] = j8;
        long j9 = j8 + j6;
        jArr[0] = j9;
        jArr[10] = 0;
        long j10 = j9 / 67108864;
        jArr[0] = j9 - (j10 << 26);
        jArr[1] = jArr[1] + j10;
    }

    /* JADX INFO: renamed from: j */
    public abstract void mo7810j(Throwable th);

    /* JADX INFO: renamed from: k */
    public abstract void mo7811k(lb4 lb4Var);
}
