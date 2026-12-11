package p000;

import android.app.ActivityManager;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Bundle;
import android.os.Debug;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import androidx.media3.exoplayer.upstream.CmcdConfiguration;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.zen.music.zenmusic.C1261R;
import io.flutter.plugins.firebase.crashlytics.Constants;
import io.ktor.http.ContentType;
import io.ktor.http.LinkHeader;
import io.ktor.util.date.GMTDateParser;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.security.GeneralSecurityException;
import java.security.KeyFactory;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.Provider;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.ConcurrentModificationException;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Scanner;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.zip.DataFormatException;
import java.util.zip.Deflater;
import java.util.zip.DeflaterOutputStream;
import java.util.zip.Inflater;
import javax.crypto.KeyAgreement;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class u30 {

    /* JADX INFO: renamed from: R */
    public static final g46 f16707R;

    /* JADX INFO: renamed from: S */
    public static final u26 f16708S;

    /* JADX INFO: renamed from: T */
    public static final n26 f16709T;

    /* JADX INFO: renamed from: U */
    public static final rg6 f16710U;

    /* JADX INFO: renamed from: V */
    public static final tg6 f16711V;

    /* JADX INFO: renamed from: a */
    public static final char[] f16712a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', GMTDateParser.DAY_OF_MONTH, 'e', 'f'};

    /* JADX INFO: renamed from: b */
    public static final char[] f16713b = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', GMTDateParser.DAY_OF_MONTH, 'e', 'f'};

    /* JADX INFO: renamed from: c */
    public static final String[] f16714c = {TtmlNode.RUBY_BASE, "basefont", "bgsound", "command", "link"};

    /* JADX INFO: renamed from: d */
    public static final String[] f16715d = {"noframes", "style"};

    /* JADX INFO: renamed from: e */
    public static final String[] f16716e = {TtmlNode.TAG_BODY, "br", "html"};

    /* JADX INFO: renamed from: f */
    public static final String[] f16717f = {TtmlNode.TAG_BODY, "br", "html"};

    /* JADX INFO: renamed from: g */
    public static final String[] f16718g = {TtmlNode.TAG_BODY, "br", TtmlNode.TAG_HEAD, "html"};

    /* JADX INFO: renamed from: h */
    public static final String[] f16719h = {"basefont", "bgsound", "link", "meta", "noframes", "style"};

    /* JADX INFO: renamed from: i */
    public static final String[] f16720i = {TtmlNode.RUBY_BASE, "basefont", "bgsound", "command", "link", "meta", "noframes", "script", "style", "template", LinkHeader.Parameters.Title};

    /* JADX INFO: renamed from: j */
    public static final String[] f16721j = {"address", "article", "aside", "blockquote", TtmlNode.CENTER, "details", "dir", TtmlNode.TAG_DIV, CmcdConfiguration.KEY_DEADLINE, "fieldset", "figcaption", "figure", "footer", "header", "hgroup", "menu", "nav", "ol", TtmlNode.TAG_P, "section", "summary", "ul"};

    /* JADX INFO: renamed from: k */
    public static final String[] f16722k = {"h1", "h2", "h3", "h4", "h5", "h6"};

    /* JADX INFO: renamed from: l */
    public static final String[] f16723l = {"address", TtmlNode.TAG_DIV, TtmlNode.TAG_P};

    /* JADX INFO: renamed from: m */
    public static final String[] f16724m = {"dd", "dt"};

    /* JADX INFO: renamed from: n */
    public static final String[] f16725n = {"applet", "marquee", "object"};

    /* JADX INFO: renamed from: o */
    public static final String[] f16726o = {"param", "source", "track"};

    /* JADX INFO: renamed from: p */
    public static final String[] f16727p = {"caption", "col", "colgroup", "frame", TtmlNode.TAG_HEAD, "tbody", "td", "tfoot", "th", "thead", "tr"};

    /* JADX INFO: renamed from: q */
    public static final String[] f16728q = {"address", "article", "aside", "blockquote", "button", TtmlNode.CENTER, "details", "dir", TtmlNode.TAG_DIV, CmcdConfiguration.KEY_DEADLINE, "fieldset", "figcaption", "figure", "footer", "header", "hgroup", "listing", "menu", "nav", "ol", "pre", "section", "summary", "ul"};

    /* JADX INFO: renamed from: r */
    public static final String[] f16729r = {TtmlNode.TAG_BODY, "dd", "dt", "html", "li", "optgroup", "option", TtmlNode.TAG_P, "rb", "rp", "rt", "rtc", "tbody", "td", "tfoot", "th", "thead", "tr"};

    /* JADX INFO: renamed from: s */
    public static final String[] f16730s = {CmcdData.OBJECT_TYPE_AUDIO_ONLY, "b", "big", "code", "em", ContentType.Font.TYPE, CmcdData.OBJECT_TYPE_INIT_SEGMENT, "nobr", CmcdData.STREAMING_FORMAT_SS, "small", "strike", "strong", TtmlNode.TAG_TT, "u"};

    /* JADX INFO: renamed from: t */
    public static final String[] f16731t = {"tbody", "tfoot", "thead"};

    /* JADX INFO: renamed from: u */
    public static final String[] f16732u = {"td", "th", "tr"};

    /* JADX INFO: renamed from: v */
    public static final String[] f16733v = {"script", "style", "template"};

    /* JADX INFO: renamed from: w */
    public static final String[] f16734w = {"td", "th"};

    /* JADX INFO: renamed from: x */
    public static final String[] f16735x = {TtmlNode.TAG_BODY, "caption", "col", "colgroup", "html"};

    /* JADX INFO: renamed from: y */
    public static final String[] f16736y = {"table", "tbody", "tfoot", "thead", "tr"};

    /* JADX INFO: renamed from: z */
    public static final String[] f16737z = {"caption", "col", "colgroup", "tbody", "td", "tfoot", "th", "thead", "tr"};

    /* JADX INFO: renamed from: A */
    public static final String[] f16690A = {TtmlNode.TAG_BODY, "caption", "col", "colgroup", "html", "tbody", "td", "tfoot", "th", "thead", "tr"};

    /* JADX INFO: renamed from: B */
    public static final String[] f16691B = {"table", "tbody", "tfoot", "thead", "tr"};

    /* JADX INFO: renamed from: C */
    public static final String[] f16692C = {"caption", "col", "colgroup", "tbody", "tfoot", "thead"};

    /* JADX INFO: renamed from: D */
    public static final String[] f16693D = {TtmlNode.TAG_BODY, "caption", "col", "colgroup", "html", "td", "th", "tr"};

    /* JADX INFO: renamed from: E */
    public static final String[] f16694E = {"caption", "col", "colgroup", "tbody", "tfoot", "thead", "tr"};

    /* JADX INFO: renamed from: F */
    public static final String[] f16695F = {TtmlNode.TAG_BODY, "caption", "col", "colgroup", "html", "td", "th"};

    /* JADX INFO: renamed from: G */
    public static final String[] f16696G = {"input", "keygen", "textarea"};

    /* JADX INFO: renamed from: H */
    public static final String[] f16697H = {"caption", "table", "tbody", "td", "tfoot", "th", "thead", "tr"};

    /* JADX INFO: renamed from: I */
    public static final String[] f16698I = {"tbody", "tfoot", "thead"};

    /* JADX INFO: renamed from: J */
    public static final String[] f16699J = {TtmlNode.TAG_HEAD, "noscript"};

    /* JADX INFO: renamed from: K */
    public static final String[] f16700K = {TtmlNode.TAG_BODY, "col", "colgroup", "html", "tbody", "td", "tfoot", "th", "thead", "tr"};

    /* JADX INFO: renamed from: L */
    public static final String[] f16701L = {TtmlNode.RUBY_BASE, "basefont", "bgsound", "link", "meta", "noframes", "script", "style", "template", LinkHeader.Parameters.Title};

    /* JADX INFO: renamed from: M */
    public static final String[] f16702M = {"caption", "colgroup", "tbody", "tfoot", "thead"};

    /* JADX INFO: renamed from: N */
    public static final String[] f16703N = {"b", "big", "blockquote", TtmlNode.TAG_BODY, "br", TtmlNode.CENTER, "code", "dd", TtmlNode.TAG_DIV, CmcdConfiguration.KEY_DEADLINE, "dt", "em", "embed", "h1", "h2", "h3", "h4", "h5", "h6", TtmlNode.TAG_HEAD, "hr", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "img", "li", "listing", "menu", "meta", "nobr", "ol", TtmlNode.TAG_P, "pre", TtmlNode.ATTR_TTS_RUBY, CmcdData.STREAMING_FORMAT_SS, "small", TtmlNode.TAG_SPAN, "strike", "strong", "sub", "sup", "table", TtmlNode.TAG_TT, "u", "ul", "var"};

    /* JADX INFO: renamed from: O */
    public static final int[] f16704O = {C1261R.attr.colorPrimary};

    /* JADX INFO: renamed from: P */
    public static final int[] f16705P = {C1261R.attr.colorPrimaryVariant};

    /* JADX INFO: renamed from: Q */
    public static final k46 f16706Q = new k46(ro5.class, new fp5(13));

    static {
        int i = 14;
        f16707R = new g46("type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey", new dp5(i));
        f16708S = new u26(ho5.class, new bp5(i));
        f16709T = new n26("type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey", new ep5(i));
        int i2 = 1;
        f16710U = new rg6(i2);
        f16711V = new tg6(i2);
    }

    public u30() {
        new ConcurrentHashMap();
    }

    /* JADX INFO: renamed from: A */
    public static int m10244A(Context context, String str, String str2) {
        String packageName;
        Resources resources = context.getResources();
        int i = context.getApplicationContext().getApplicationInfo().icon;
        if (i > 0) {
            try {
                packageName = context.getResources().getResourcePackageName(i);
                if ("android".equals(packageName)) {
                    packageName = context.getPackageName();
                }
            } catch (Resources.NotFoundException unused) {
                packageName = context.getPackageName();
            }
        } else {
            packageName = context.getPackageName();
        }
        return resources.getIdentifier(str, str2, packageName);
    }

    /* JADX INFO: renamed from: C */
    public static String m10245C(String str) {
        if (Build.VERSION.SDK_INT >= 26) {
            return "TRuntime.".concat(str);
        }
        String strConcat = "TRuntime.".concat(str);
        return strConcat.length() > 23 ? strConcat.substring(0, 23) : strConcat;
    }

    /* JADX INFO: renamed from: D */
    public static String m10246D(byte[] bArr) {
        char[] cArr = new char[bArr.length * 2];
        for (int i = 0; i < bArr.length; i++) {
            byte b = bArr[i];
            int i2 = i * 2;
            char[] cArr2 = f16712a;
            cArr[i2] = cArr2[(b & 255) >>> 4];
            cArr[i2 + 1] = cArr2[b & 15];
        }
        return new String(cArr);
    }

    /* JADX INFO: renamed from: E */
    public static final int m10247E(C1567ie c1567ie, Object obj, int i) {
        int i2 = c1567ie.f7150c;
        if (i2 == 0) {
            return -1;
        }
        try {
            int iM4989h = im4.m4989h(i2, i, c1567ie.f7148a);
            if (iM4989h < 0 || nz1.m7903b(obj, c1567ie.f7149b[iM4989h])) {
                return iM4989h;
            }
            int i3 = iM4989h + 1;
            while (i3 < i2 && c1567ie.f7148a[i3] == i) {
                if (nz1.m7903b(obj, c1567ie.f7149b[i3])) {
                    return i3;
                }
                i3++;
            }
            for (int i4 = iM4989h - 1; i4 >= 0 && c1567ie.f7148a[i4] == i; i4--) {
                if (nz1.m7903b(obj, c1567ie.f7149b[i4])) {
                    return i4;
                }
            }
            return ~i3;
        } catch (IndexOutOfBoundsException unused) {
            throw new ConcurrentModificationException();
        }
    }

    /* JADX INFO: renamed from: F */
    public static final void m10248F(AbstractC3023y0 abstractC3023y0, String str) {
        abstractC3023y0.m11443p(abstractC3023y0.f19302a - 1, "Trailing comma before the end of JSON ".concat(str), "Trailing commas are non-complaint JSON and not allowed by default. Use 'allowTrailingComma = true' in 'Json {}' builder to support them.");
        throw null;
    }

    /* JADX INFO: renamed from: G */
    public static final boolean m10249G(qa0 qa0Var) {
        f12 f12Var = (f12) qa0Var.getCoroutineContext().get(xp0.f19105d);
        if (f12Var != null) {
            return f12Var.isActive();
        }
        return true;
    }

    /* JADX INFO: renamed from: H */
    public static boolean m10250H() {
        if (Build.PRODUCT.contains("sdk")) {
            return true;
        }
        String str = Build.HARDWARE;
        return str.contains("goldfish") || str.contains("ranchu");
    }

    /* JADX INFO: renamed from: I */
    public static boolean m10251I() {
        boolean zM10250H = m10250H();
        String str = Build.TAGS;
        if ((zM10250H || str == null || !str.contains("test-keys")) && !new File("/system/app/Superuser.apk").exists()) {
            return !zM10250H && new File("/system/xbin/su").exists();
        }
        return true;
    }

    /* JADX INFO: renamed from: J */
    public static final void m10252J(Context context) {
        Map map;
        context.getClass();
        File databasePath = context.getDatabasePath("androidx.work.workdb");
        databasePath.getClass();
        if (databasePath.exists()) {
            xc2.m11246h().m11249c(dx4.f3949a, "Migrating WorkDatabase to the no-backup directory");
            File databasePath2 = context.getDatabasePath("androidx.work.workdb");
            databasePath2.getClass();
            File file = new File(C2694q9.f13995a.m9168a(context), "androidx.work.workdb");
            String[] strArr = dx4.f3950b;
            int iM6505K = jh2.m6505K(strArr.length);
            if (iM6505K < 16) {
                iM6505K = 16;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap(iM6505K);
            for (String str : strArr) {
                linkedHashMap.put(new File(databasePath2.getPath() + str), new File(file.getPath() + str));
            }
            if (linkedHashMap.isEmpty()) {
                Map mapSingletonMap = Collections.singletonMap(databasePath2, file);
                mapSingletonMap.getClass();
                map = mapSingletonMap;
            } else {
                LinkedHashMap linkedHashMap2 = new LinkedHashMap(linkedHashMap);
                linkedHashMap2.put(databasePath2, file);
                map = linkedHashMap2;
            }
            for (Map.Entry entry : map.entrySet()) {
                File file2 = (File) entry.getKey();
                File file3 = (File) entry.getValue();
                if (file2.exists()) {
                    if (file3.exists()) {
                        xc2.m11246h().m11253k(dx4.f3949a, "Over-writing contents of " + file3);
                    }
                    xc2.m11246h().m11249c(dx4.f3949a, file2.renameTo(file3) ? "Migrated " + file2 + "to " + file3 : "Renaming " + file2 + " to " + file3 + " failed");
                }
            }
        }
    }

    /* JADX INFO: renamed from: K */
    public static final CharSequence m10253K(CharSequence charSequence, int i) {
        charSequence.getClass();
        if (charSequence.length() >= 200) {
            if (i != -1) {
                int i2 = i - 30;
                int i3 = i + 30;
                String str = i2 <= 0 ? "" : ".....";
                String str2 = i3 >= charSequence.length() ? "" : ".....";
                StringBuilder sbM1381t = ba0.m1381t(str);
                if (i2 < 0) {
                    i2 = 0;
                }
                int length = charSequence.length();
                if (i3 > length) {
                    i3 = length;
                }
                sbM1381t.append(charSequence.subSequence(i2, i3).toString());
                sbM1381t.append(str2);
                return sbM1381t.toString();
            }
            int length2 = charSequence.length() - 60;
            if (length2 > 0) {
                return "....." + charSequence.subSequence(length2, charSequence.length()).toString();
            }
        }
        return charSequence;
    }

    /* JADX INFO: renamed from: L */
    public static byte[] m10254L(InputStream inputStream, int i) throws IOException {
        byte[] bArr = new byte[i];
        int i2 = 0;
        while (i2 < i) {
            int i3 = inputStream.read(bArr, i2, i - i2);
            if (i3 < 0) {
                C0522cg.m1953m(n32.m7629e(i, "Not enough bytes to read: "));
                return null;
            }
            i2 += i3;
        }
        return bArr;
    }

    /* JADX INFO: renamed from: M */
    public static byte[] m10255M(FileInputStream fileInputStream, int i, int i2) {
        Inflater inflater = new Inflater();
        try {
            byte[] bArr = new byte[i2];
            byte[] bArr2 = new byte[2048];
            int i3 = 0;
            int iInflate = 0;
            while (!inflater.finished() && !inflater.needsDictionary() && i3 < i) {
                int i4 = fileInputStream.read(bArr2);
                if (i4 < 0) {
                    throw new IllegalStateException("Invalid zip data. Stream ended after $totalBytesRead bytes. Expected " + i + " bytes");
                }
                inflater.setInput(bArr2, 0, i4);
                try {
                    iInflate += inflater.inflate(bArr, iInflate, i2 - iInflate);
                    i3 += i4;
                } catch (DataFormatException e) {
                    throw new IllegalStateException(e.getMessage());
                }
            }
            if (i3 == i) {
                if (!inflater.finished()) {
                    throw new IllegalStateException("Inflater did not finish");
                }
                inflater.end();
                return bArr;
            }
            throw new IllegalStateException("Didn't read enough bytes during decompression. expected=" + i + " actual=" + i3);
        } catch (Throwable th) {
            inflater.end();
            throw th;
        }
    }

    /* JADX INFO: renamed from: N */
    public static long m10256N(InputStream inputStream, int i) throws IOException {
        byte[] bArrM10254L = m10254L(inputStream, i);
        long j = 0;
        for (int i2 = 0; i2 < i; i2++) {
            j += ((long) (bArrM10254L[i2] & 255)) << (i2 * 8);
        }
        return j;
    }

    /* JADX INFO: renamed from: P */
    public static String m10257P(String str) {
        byte[] bytes = str.getBytes();
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-1");
            messageDigest.update(bytes);
            return m10246D(messageDigest.digest());
        } catch (NoSuchAlgorithmException e) {
            Log.e("FirebaseCrashlytics", "Could not create hashing algorithm: SHA-1, returning empty string.", e);
            return "";
        }
    }

    /* JADX INFO: renamed from: S */
    public static String m10258S(FileInputStream fileInputStream) {
        Scanner scannerUseDelimiter = new Scanner(fileInputStream).useDelimiter("\\A");
        try {
            String next = scannerUseDelimiter.hasNext() ? scannerUseDelimiter.next() : "";
            scannerUseDelimiter.close();
            return next;
        } catch (Throwable th) {
            if (scannerUseDelimiter != null) {
                try {
                    scannerUseDelimiter.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: T */
    public static final void m10259T(AbstractC3023y0 abstractC3023y0, Number number) {
        AbstractC3023y0.m11430q(abstractC3023y0, "Unexpected special floating-point value " + number + ". By default, non-finite floating point values are prohibited because they do not conform JSON specification", 0, "It is possible to deserialize them using 'JsonBuilder.allowSpecialFloatingPointValues = true'", 2);
        throw null;
    }

    /* JADX INFO: renamed from: U */
    public static final void m10260U(int i, int i2, ww3 ww3Var) {
        ww3Var.getClass();
        ArrayList arrayList = new ArrayList();
        int i3 = (~i) & i2;
        for (int i4 = 0; i4 < 32; i4++) {
            if ((i3 & 1) != 0) {
                arrayList.add(ww3Var.mo353e(i4));
            }
            i3 >>>= 1;
        }
        throw new dm2(ww3Var.mo356h(), arrayList);
    }

    /* JADX INFO: renamed from: V */
    public static final Object m10261V(nw3 nw3Var, Object obj) {
        Object objMo12216trySendJP2dKIU = nw3Var.mo12216trySendJP2dKIU(obj);
        if (objMo12216trySendJP2dKIU instanceof C1289cx) {
            return ((C1334dx) ym4.m11671D(jr0.f8629a, new C2631ow(nw3Var, obj, (Continuation) null, 1))).f3940a;
        }
        C0497bx c0497bx = C1334dx.Companion;
        Unit unit = Unit.INSTANCE;
        c0497bx.getClass();
        return unit;
    }

    /* JADX INFO: renamed from: W */
    public static void m10262W(Parcel parcel, int i, Boolean bool) {
        if (bool == null) {
            return;
        }
        m10303u0(parcel, i, 4);
        parcel.writeInt(bool.booleanValue() ? 1 : 0);
    }

    /* JADX INFO: renamed from: X */
    public static void m10263X(Parcel parcel, int i, Bundle bundle) {
        if (bundle == null) {
            return;
        }
        int iM10305v0 = m10305v0(parcel, i);
        parcel.writeBundle(bundle);
        m10313z0(parcel, iM10305v0);
    }

    /* JADX INFO: renamed from: Y */
    public static void m10264Y(Parcel parcel, int i, byte[] bArr) {
        if (bArr == null) {
            return;
        }
        int iM10305v0 = m10305v0(parcel, i);
        parcel.writeByteArray(bArr);
        m10313z0(parcel, iM10305v0);
    }

    /* JADX INFO: renamed from: Z */
    public static void m10265Z(Parcel parcel, int i, byte[][] bArr) {
        if (bArr == null) {
            return;
        }
        int iM10305v0 = m10305v0(parcel, i);
        parcel.writeInt(bArr.length);
        for (byte[] bArr2 : bArr) {
            parcel.writeByteArray(bArr2);
        }
        m10313z0(parcel, iM10305v0);
    }

    /* JADX INFO: renamed from: a */
    public static final s80 m10266a(fa0 fa0Var) {
        if (fa0Var.get(xp0.f19105d) == null) {
            fa0Var = fa0Var.plus(g36.m4015a());
        }
        return new s80(fa0Var);
    }

    /* JADX INFO: renamed from: a0 */
    public static void m10267a0(Parcel parcel, int i, IBinder iBinder) {
        if (iBinder == null) {
            return;
        }
        int iM10305v0 = m10305v0(parcel, i);
        parcel.writeStrongBinder(iBinder);
        m10313z0(parcel, iM10305v0);
    }

    /* JADX INFO: renamed from: b */
    public static final r22 m10268b(Number number, String str, String str2) {
        str.getClass();
        str2.getClass();
        return m10274e(-1, "Unexpected special floating-point value " + number + " with key " + str + ". By default, non-finite floating point values are prohibited because they do not conform JSON specification. It is possible to deserialize them using 'JsonBuilder.allowSpecialFloatingPointValues = true'\nCurrent output: " + ((Object) m10253K(str2, -1)));
    }

    /* JADX INFO: renamed from: b0 */
    public static void m10269b0(Parcel parcel, int i, int[] iArr) {
        if (iArr == null) {
            return;
        }
        int iM10305v0 = m10305v0(parcel, i);
        parcel.writeIntArray(iArr);
        m10313z0(parcel, iM10305v0);
    }

    /* JADX INFO: renamed from: c */
    public static final r22 m10270c(String str, Number number) {
        str.getClass();
        return new r22("Unexpected special floating-point value " + number + ". By default, non-finite floating point values are prohibited because they do not conform JSON specification. It is possible to deserialize them using 'JsonBuilder.allowSpecialFloatingPointValues = true'\nCurrent output: " + ((Object) m10253K(str, -1)));
    }

    /* JADX INFO: renamed from: c0 */
    public static void m10271c0(Parcel parcel, int i, Integer num) {
        if (num == null) {
            return;
        }
        m10303u0(parcel, i, 4);
        parcel.writeInt(num.intValue());
    }

    /* JADX INFO: renamed from: d */
    public static final r22 m10272d(ww3 ww3Var) {
        return new r22("Value of type '" + ww3Var.mo356h() + "' can't be used in JSON as a key in the map. It should have either primitive or enum kind, but its kind is '" + ww3Var.getKind() + "'.\nUse 'allowStructuredMapKeys = true' in 'Json {}' builder to convert such maps to [key1, value1, key2, value2,...] arrays.");
    }

    /* JADX INFO: renamed from: d0 */
    public static void m10273d0(Parcel parcel, int i, Long l) {
        if (l == null) {
            return;
        }
        m10303u0(parcel, i, 8);
        parcel.writeLong(l.longValue());
    }

    /* JADX INFO: renamed from: e */
    public static final r22 m10274e(int i, String str) {
        if (i >= 0) {
            str = "Unexpected JSON token at offset " + i + ": " + str;
        }
        return new r22(str);
    }

    /* JADX INFO: renamed from: e0 */
    public static void m10275e0(Parcel parcel, int i, Parcelable parcelable, int i2) {
        if (parcelable == null) {
            return;
        }
        int iM10305v0 = m10305v0(parcel, i);
        parcelable.writeToParcel(parcel, i2);
        m10313z0(parcel, iM10305v0);
    }

    /* JADX INFO: renamed from: f */
    public static final r22 m10276f(String str, CharSequence charSequence, int i) {
        charSequence.getClass();
        return m10274e(i, str + "\nJSON input: " + ((Object) m10253K(charSequence, i)));
    }

    /* JADX INFO: renamed from: f0 */
    public static void m10277f0(Parcel parcel, int i, String str) {
        if (str == null) {
            return;
        }
        int iM10305v0 = m10305v0(parcel, i);
        parcel.writeString(str);
        m10313z0(parcel, iM10305v0);
    }

    /* JADX INFO: renamed from: g */
    public static Object m10278g(Parcel parcel, Parcelable.Creator creator) {
        if (parcel.readInt() != 0) {
            return creator.createFromParcel(parcel);
        }
        return null;
    }

    /* JADX INFO: renamed from: g0 */
    public static void m10279g0(Parcel parcel, List list, int i) {
        if (list == null) {
            return;
        }
        int iM10305v0 = m10305v0(parcel, i);
        parcel.writeStringList(list);
        m10313z0(parcel, iM10305v0);
    }

    /* JADX INFO: renamed from: h */
    public static final LinkedHashSet m10280h(Collection collection) {
        collection.getClass();
        HashSet hashSet = new HashSet();
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            hashSet.add(nz1.m7904c((String) it.next()));
        }
        List listM10515b = uw0.m10515b();
        ArrayList arrayList = new ArrayList();
        AbstractC1340e1 abstractC1340e1 = (AbstractC1340e1) listM10515b;
        abstractC1340e1.getClass();
        C0455b1 c0455b1 = new C0455b1(abstractC1340e1, 0);
        while (c0455b1.hasNext()) {
            Object next = c0455b1.next();
            uw0 uw0Var = (uw0) next;
            if (uw0Var.m10516a() == tw0.APP_STARTUP && hashSet.contains(uw0Var.m10517c())) {
                arrayList.add(next);
            }
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            linkedHashSet.add(((uw0) it2.next()).m10517c());
        }
        return linkedHashSet;
    }

    /* JADX INFO: renamed from: h0 */
    public static void m10281h0(Parcel parcel, int i, Parcelable[] parcelableArr, int i2) {
        if (parcelableArr == null) {
            return;
        }
        int iM10305v0 = m10305v0(parcel, i);
        parcel.writeInt(parcelableArr.length);
        for (Parcelable parcelable : parcelableArr) {
            if (parcelable == null) {
                parcel.writeInt(0);
            } else {
                int iDataPosition = parcel.dataPosition();
                parcel.writeInt(1);
                int iDataPosition2 = parcel.dataPosition();
                parcelable.writeToParcel(parcel, i2);
                int iDataPosition3 = parcel.dataPosition();
                parcel.setDataPosition(iDataPosition);
                parcel.writeInt(iDataPosition3 - iDataPosition2);
                parcel.setDataPosition(iDataPosition3);
            }
        }
        m10313z0(parcel, iM10305v0);
    }

    /* JADX INFO: renamed from: i */
    public static synchronized long m10282i(Context context) {
        ActivityManager.MemoryInfo memoryInfo;
        memoryInfo = new ActivityManager.MemoryInfo();
        ((ActivityManager) context.getSystemService("activity")).getMemoryInfo(memoryInfo);
        return memoryInfo.totalMem;
    }

    /* JADX INFO: renamed from: i0 */
    public static void m10283i0(Parcel parcel, List list, int i) {
        if (list == null) {
            return;
        }
        int iM10305v0 = m10305v0(parcel, i);
        int size = list.size();
        parcel.writeInt(size);
        for (int i2 = 0; i2 < size; i2++) {
            Parcelable parcelable = (Parcelable) list.get(i2);
            if (parcelable == null) {
                parcel.writeInt(0);
            } else {
                int iDataPosition = parcel.dataPosition();
                parcel.writeInt(1);
                int iDataPosition2 = parcel.dataPosition();
                parcelable.writeToParcel(parcel, 0);
                int iDataPosition3 = parcel.dataPosition();
                parcel.setDataPosition(iDataPosition);
                parcel.writeInt(iDataPosition3 - iDataPosition2);
                parcel.setDataPosition(iDataPosition3);
            }
        }
        m10313z0(parcel, iM10305v0);
    }

    /* JADX INFO: renamed from: j */
    public static final void m10284j(qa0 qa0Var, CancellationException cancellationException) {
        f12 f12Var = (f12) qa0Var.getCoroutineContext().get(xp0.f19105d);
        if (f12Var != null) {
            f12Var.cancel(cancellationException);
        } else {
            ff0.m3611f(qa0Var, "Scope cannot be cancelled because it does not have a job: ");
        }
    }

    /* JADX INFO: renamed from: j0 */
    public static void m10285j0(Parcel parcel, Parcelable parcelable, int i) {
        if (parcelable == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcelable.writeToParcel(parcel, i);
        }
    }

    /* JADX INFO: renamed from: k */
    public static final void m10286k(pl3 pl3Var, Throwable th) {
        CancellationException cancellationExceptionM11772a = th instanceof CancellationException ? (CancellationException) th : null;
        if (cancellationExceptionM11772a == null) {
            cancellationExceptionM11772a = AbstractC3062yw.m11772a("Channel was consumed, consumer had failed", th);
        }
        pl3Var.cancel(cancellationExceptionM11772a);
    }

    /* JADX INFO: renamed from: k0 */
    public static void m10287k0(ByteArrayOutputStream byteArrayOutputStream, long j, int i) throws IOException {
        byte[] bArr = new byte[i];
        for (int i2 = 0; i2 < i; i2++) {
            bArr[i2] = (byte) ((j >> (i2 * 8)) & 255);
        }
        byteArrayOutputStream.write(bArr);
    }

    /* JADX INFO: renamed from: l */
    public static void m10288l(Context context, AttributeSet attributeSet, int i, int i2) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, gk3.f5973m, i, i2);
        boolean z = typedArrayObtainStyledAttributes.getBoolean(1, false);
        typedArrayObtainStyledAttributes.recycle();
        if (z) {
            TypedValue typedValue = new TypedValue();
            if (!context.getTheme().resolveAttribute(C1261R.attr.isMaterialTheme, typedValue, true) || (typedValue.type == 18 && typedValue.data == 0)) {
                m10292n(context, f16705P, "Theme.MaterialComponents");
            }
        }
        m10292n(context, f16704O, "Theme.AppCompat");
    }

    /* JADX INFO: renamed from: l0 */
    public static void m10289l0(ByteArrayOutputStream byteArrayOutputStream, int i) throws IOException {
        m10287k0(byteArrayOutputStream, i, 2);
    }

    /* JADX INFO: renamed from: m */
    public static void m10290m(Context context, AttributeSet attributeSet, int[] iArr, int i, int i2, int... iArr2) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, gk3.f5973m, i, i2);
        boolean z = false;
        if (!typedArrayObtainStyledAttributes.getBoolean(2, false)) {
            typedArrayObtainStyledAttributes.recycle();
            return;
        }
        if (iArr2.length != 0) {
            TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, iArr, i, i2);
            int length = iArr2.length;
            int i3 = 0;
            while (true) {
                if (i3 >= length) {
                    typedArrayObtainStyledAttributes2.recycle();
                    z = true;
                    break;
                } else {
                    if (typedArrayObtainStyledAttributes2.getResourceId(iArr2[i3], -1) == -1) {
                        typedArrayObtainStyledAttributes2.recycle();
                        break;
                    }
                    i3++;
                }
            }
        } else if (typedArrayObtainStyledAttributes.getResourceId(0, -1) != -1) {
            z = true;
            break;
        }
        typedArrayObtainStyledAttributes.recycle();
        if (z) {
            return;
        }
        C0522cg.m1952l("This component requires that you specify a valid TextAppearance attribute. Update your app theme to inherit from Theme.MaterialComponents (or a descendant).");
    }

    /* JADX INFO: renamed from: m0 */
    public static lb4 m10291m0(Set set) {
        lb4 lb4Var = new lb4(1);
        lb4Var.f9773e = f16711V;
        Iterator it = set.iterator();
        while (it.hasNext()) {
            if6 if6Var = (if6) it.next();
            HashMap map = (HashMap) lb4Var.f9771c;
            HashMap map2 = (HashMap) lb4Var.f9770b;
            w95.m10912G(if6Var, Constants.KEY);
            boolean z = if6Var.f7180c;
            if (!z) {
                map.remove(if6Var);
                map2.put(if6Var, lb4.f9767f);
            } else {
                if (!z) {
                    C0522cg.m1952l("key must be repeating");
                    return null;
                }
                map2.remove(if6Var);
                map.put(if6Var, lb4.f9768v);
            }
        }
        return lb4Var;
    }

    /* JADX INFO: renamed from: n */
    public static void m10292n(Context context, int[] iArr, String str) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(iArr);
        for (int i = 0; i < iArr.length; i++) {
            if (!typedArrayObtainStyledAttributes.hasValue(i)) {
                typedArrayObtainStyledAttributes.recycle();
                C0522cg.m1952l(n32.m7633i("The style on this component requires your app theme to be ", str, " (or a descendant)."));
                return;
            }
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    /* JADX INFO: renamed from: n0 */
    public static String m10293n0() {
        Locale locale = Locale.getDefault();
        StringBuilder sb = new StringBuilder();
        String language = locale.getLanguage();
        if (language != null) {
            sb.append(language);
            String country = locale.getCountry();
            if (country != null) {
                sb.append("-");
                sb.append(country);
            }
        }
        Locale locale2 = Locale.US;
        if (!locale.equals(locale2)) {
            if (sb.length() > 0) {
                sb.append(", ");
            }
            String language2 = locale2.getLanguage();
            if (language2 != null) {
                sb.append(language2);
                String country2 = locale2.getCountry();
                if (country2 != null) {
                    sb.append("-");
                    sb.append(country2);
                }
            }
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: o */
    public static void m10294o(Closeable closeable, String str) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException e) {
                Log.e("FirebaseCrashlytics", str, e);
            }
        }
    }

    /* JADX INFO: renamed from: o0 */
    public static xm5 m10295o0(po5 po5Var) throws GeneralSecurityException {
        if (po5Var.equals(po5.f13570c)) {
            return xm5.f19065c;
        }
        if (po5Var == po5.f13571d) {
            return xm5.f19068f;
        }
        if (po5Var == po5.f13572e) {
            return xm5.f19067e;
        }
        throw new GeneralSecurityException("Unable to serialize variant: ".concat(String.valueOf(po5Var)));
    }

    /* JADX INFO: renamed from: p */
    public static byte[] m10296p(byte[] bArr) {
        Deflater deflater = new Deflater(1);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            DeflaterOutputStream deflaterOutputStream = new DeflaterOutputStream(byteArrayOutputStream, deflater);
            try {
                deflaterOutputStream.write(bArr);
                deflaterOutputStream.close();
                deflater.end();
                return byteArrayOutputStream.toByteArray();
            } catch (Throwable th) {
                try {
                    deflaterOutputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (Throwable th3) {
            deflater.end();
            throw th3;
        }
    }

    /* JADX INFO: renamed from: p0 */
    public static po5 m10297p0(xm5 xm5Var) throws GeneralSecurityException {
        po5 po5Var = po5.f13571d;
        if (xm5Var == xm5.f19065c) {
            return po5.f13570c;
        }
        if (xm5Var == xm5.f19068f || xm5Var == xm5.f19066d) {
            return po5Var;
        }
        if (xm5Var == xm5.f19067e) {
            return po5.f13572e;
        }
        throw new GeneralSecurityException("Unable to parse OutputPrefixType: ".concat(String.valueOf(xm5Var)));
    }

    /* JADX INFO: renamed from: q */
    public static final Object m10298q(ba1 ba1Var, Continuation continuation) throws Throwable {
        au3 au3Var = new au3(continuation.getContext(), continuation);
        Object objM7212M = lh0.m7212M(au3Var, true, au3Var, ba1Var);
        vz1.getCOROUTINE_SUSPENDED();
        return objM7212M;
    }

    /* JADX INFO: renamed from: q0 */
    public static qo5 m10299q0(ax5 ax5Var) {
        boolean z = false;
        int i = 9;
        if (ax5Var == ax5.f1187d) {
            return new qo5("HmacSha256", i, z);
        }
        if (ax5Var == ax5.f1188e) {
            return new qo5("HmacSha384", i, z);
        }
        if (ax5Var == ax5.f1189f) {
            return new qo5("HmacSha512", i, z);
        }
        C0522cg.m1952l("Unrecognized HPKE KDF identifier");
        return null;
    }

    /* JADX INFO: renamed from: r0 */
    public static qo5 m10300r0(wb6 wb6Var) throws GeneralSecurityException {
        int i = fs5.f5385a[wb6Var.ordinal()];
        if (i == 1) {
            return qo5.f14290c;
        }
        if (i == 2) {
            return qo5.f14291d;
        }
        if (i == 3) {
            return qo5.f14292e;
        }
        if (i == 4) {
            return qo5.f14293f;
        }
        if (i == 5) {
            return qo5.f14294v;
        }
        throw new GeneralSecurityException(n32.m7629e(wb6Var.zza(), "Unable to parse HashType: "));
    }

    /* JADX INFO: renamed from: s0 */
    public static hz5 m10301s0(zw5 zw5Var) {
        if (zw5Var == zw5.f20798d) {
            return new xc2(16);
        }
        if (zw5Var == zw5.f20799e) {
            return new xc2(32);
        }
        if (zw5Var == zw5.f20800f) {
            return new ep5(27);
        }
        C0522cg.m1952l("Unrecognized HPKE AEAD identifier");
        return null;
    }

    /* JADX INFO: renamed from: t0 */
    public static oz5 m10302t0(bx5 bx5Var) {
        Object s06Var;
        if (bx5Var != bx5.f1850g) {
            if (bx5Var == bx5.f1847d) {
                return se3.m9814r(vg6.f17676a);
            }
            if (bx5Var == bx5.f1848e) {
                return se3.m9814r(vg6.f17677b);
            }
            if (bx5Var == bx5.f1849f) {
                return se3.m9814r(vg6.f17678c);
            }
            C0522cg.m1952l("Unrecognized HPKE KEM identifier");
            return null;
        }
        boolean z = false;
        qo5 qo5Var = new qo5("HmacSha256", 9, false);
        kx4 kx4Var = new kx4();
        kx4Var.f9527a = qo5Var;
        try {
            Provider providerM4202Q = gk5.m4202Q();
            if (providerM4202Q == null) {
                throw new GeneralSecurityException("Conscrypt is not available.");
            }
            KeyFactory.getInstance("XDH", providerM4202Q);
            KeyAgreement.getInstance("XDH", providerM4202Q);
            kd1 kd1Var = new kd1(providerM4202Q, 2);
            kd1Var.m6744x();
            s06Var = kd1Var;
            kx4Var.f9528b = s06Var;
            return kx4Var;
        } catch (GeneralSecurityException unused) {
            s06Var = new s06((int) (z ? 1 : 0));
        }
    }

    /* JADX INFO: renamed from: u0 */
    public static void m10303u0(Parcel parcel, int i, int i2) {
        parcel.writeInt(i | (i2 << 16));
    }

    /* JADX INFO: renamed from: v */
    public static void m10304v(String str, String str2, Object obj) {
        String strM10245C = m10245C(str);
        if (Log.isLoggable(strM10245C, 3)) {
            Log.d(strM10245C, String.format(str2, obj));
        }
    }

    /* JADX INFO: renamed from: v0 */
    public static int m10305v0(Parcel parcel, int i) {
        parcel.writeInt(i | (-65536));
        parcel.writeInt(0);
        return parcel.dataPosition();
    }

    /* JADX INFO: renamed from: w */
    public static void m10306w(Exception exc, String str, String str2) {
        String strM10245C = m10245C(str);
        if (Log.isLoggable(strM10245C, 6)) {
            Log.e(strM10245C, str2, exc);
        }
    }

    /* JADX INFO: renamed from: w0 */
    public static mi5 m10307w0(ga5 ga5Var, lb4 lb4Var, ArrayList arrayList, boolean z) {
        mi5 mi5VarMo386g;
        yk3.m11659v("reduce", 1, arrayList);
        yk3.m11660w("reduce", 2, arrayList);
        mi5 mi5VarM1542S = ((bm0) lb4Var.f9771c).m1542S(lb4Var, (mi5) arrayList.get(0));
        if (!(mi5VarM1542S instanceof se5)) {
            C0522cg.m1952l("Callback should be a method");
            return null;
        }
        if (arrayList.size() == 2) {
            mi5VarMo386g = ((bm0) lb4Var.f9771c).m1542S(lb4Var, (mi5) arrayList.get(1));
            if (mi5VarMo386g instanceof gc5) {
                C0522cg.m1952l("Failed to parse initial value");
                return null;
            }
        } else {
            if (ga5Var.m4090i() == 0) {
                C0522cg.m1953m("Empty array with no initial value error");
                return null;
            }
            mi5VarMo386g = null;
        }
        se5 se5Var = (se5) mi5VarM1542S;
        int iM4090i = ga5Var.m4090i();
        int i = z ? 0 : iM4090i - 1;
        int i2 = z ? iM4090i - 1 : 0;
        int i3 = true == z ? 1 : -1;
        if (mi5VarMo386g == null) {
            mi5VarMo386g = ga5Var.m4091j(i);
            i += i3;
        }
        while ((i2 - i) * i3 >= 0) {
            if (ga5Var.m4093l(i)) {
                mi5VarMo386g = se5Var.mo386g(lb4Var, Arrays.asList(mi5VarMo386g, ga5Var.m4091j(i), new jd5(Double.valueOf(i)), ga5Var));
                if (mi5VarMo386g instanceof gc5) {
                    C0522cg.m1953m("Reduce operation failed");
                    return null;
                }
                i += i3;
            } else {
                i += i3;
            }
        }
        return mi5VarMo386g;
    }

    /* JADX INFO: renamed from: x */
    public static q51 m10308x(q51[] q51VarArr, int i) {
        int i2 = (i & 1) == 0 ? 400 : 700;
        boolean z = (i & 2) != 0;
        q51 q51Var = null;
        int i3 = Integer.MAX_VALUE;
        for (q51 q51Var2 : q51VarArr) {
            int iAbs = (Math.abs(q51Var2.f13853c - i2) * 2) + (q51Var2.f13854d == z ? 0 : 1);
            if (q51Var == null || i3 > iAbs) {
                q51Var = q51Var2;
                i3 = iAbs;
            }
        }
        return q51Var;
    }

    /* JADX INFO: renamed from: x0 */
    public static hc6 m10309x0(ro5 ro5Var) throws GeneralSecurityException {
        wb6 wb6Var;
        fc6 fc6VarM4484x = hc6.m4484x();
        int i = ro5Var.f14928d;
        fc6VarM4484x.m6826e();
        ((hc6) fc6VarM4484x.f9243b).zzf = i;
        qo5 qo5Var = ro5Var.f14930f;
        if (qo5Var.equals(qo5.f14290c)) {
            wb6Var = wb6.SHA1;
        } else if (qo5Var == qo5.f14291d) {
            wb6Var = wb6.SHA224;
        } else if (qo5Var == qo5.f14292e) {
            wb6Var = wb6.SHA256;
        } else if (qo5Var == qo5.f14293f) {
            wb6Var = wb6.SHA384;
        } else {
            if (qo5Var != qo5.f14294v) {
                throw new GeneralSecurityException("Unable to serialize HashType ".concat(String.valueOf(qo5Var)));
            }
            wb6Var = wb6.SHA512;
        }
        fc6VarM4484x.m6826e();
        ((hc6) fc6VarM4484x.f9243b).zze = wb6Var.zza();
        return (hc6) fc6VarM4484x.m6825d();
    }

    /* JADX INFO: renamed from: y */
    public static boolean m10310y(Context context, String str, boolean z) {
        Resources resources;
        if (context != null && (resources = context.getResources()) != null) {
            int iM10244A = m10244A(context, str, "bool");
            if (iM10244A > 0) {
                return resources.getBoolean(iM10244A);
            }
            int iM10244A2 = m10244A(context, str, "string");
            if (iM10244A2 > 0) {
                return Boolean.parseBoolean(context.getString(iM10244A2));
            }
        }
        return z;
    }

    /* JADX INFO: renamed from: y0 */
    public static ga5 m10311y0(ga5 ga5Var, lb4 lb4Var, ai5 ai5Var, Boolean bool, Boolean bool2) {
        ga5 ga5Var2 = new ga5();
        Iterator itM4089h = ga5Var.m4089h();
        while (itM4089h.hasNext()) {
            int iIntValue = ((Integer) itM4089h.next()).intValue();
            if (ga5Var.m4093l(iIntValue)) {
                mi5 mi5VarMo386g = ai5Var.mo386g(lb4Var, Arrays.asList(ga5Var.m4091j(iIntValue), new jd5(Double.valueOf(iIntValue)), ga5Var));
                if (mi5VarMo386g.zze().equals(bool)) {
                    break;
                }
                if (bool2 == null || mi5VarMo386g.zze().equals(bool2)) {
                    ga5Var2.m4092k(iIntValue, mi5VarMo386g);
                }
            }
        }
        return ga5Var2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX INFO: renamed from: z */
    public static int m10312z() {
        boolean zM10250H = m10250H();
        ?? r0 = zM10250H;
        if (m10251I()) {
            r0 = (zM10250H ? 1 : 0) | 2;
        }
        return (Debug.isDebuggerConnected() || Debug.waitingForDebugger()) ? r0 | 4 : r0;
    }

    /* JADX INFO: renamed from: z0 */
    public static void m10313z0(Parcel parcel, int i) {
        int iDataPosition = parcel.dataPosition();
        parcel.setDataPosition(i - 4);
        parcel.writeInt(iDataPosition - i);
        parcel.setDataPosition(iDataPosition);
    }

    /* JADX INFO: renamed from: B */
    public abstract String mo8925B();

    /* JADX INFO: renamed from: O */
    public abstract void mo8926O();

    /* JADX INFO: renamed from: Q */
    public abstract void mo8927Q();

    /* JADX INFO: renamed from: R */
    public abstract void mo8928R(pd6 pd6Var);

    /* JADX INFO: renamed from: r */
    public abstract Typeface mo8548r(Context context, n51 n51Var, Resources resources, int i);

    /* JADX INFO: renamed from: s */
    public abstract Typeface mo8549s(Context context, q51[] q51VarArr, int i);

    /* JADX INFO: renamed from: t */
    public Typeface mo9881t(Context context, List list, int i) {
        throw new IllegalStateException("createFromFontInfoWithFallback must only be called on API 29+");
    }

    /* JADX INFO: renamed from: u */
    public Typeface mo9299u(Context context, Resources resources, int i, String str, int i2) {
        File fileM8052G = AbstractC2606oe.m8052G(context);
        if (fileM8052G == null) {
            return null;
        }
        try {
            if (AbstractC2606oe.m8101q(fileM8052G, resources, i)) {
                return Typeface.createFromFile(fileM8052G.getPath());
            }
            return null;
        } catch (RuntimeException unused) {
            return null;
        } finally {
            fileM8052G.delete();
        }
    }
}
