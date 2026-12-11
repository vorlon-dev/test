package p000;

import android.R;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import androidx.media3.exoplayer.ExoPlayer;
import androidx.media3.exoplayer.rtsp.RtspHeaders;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.google.android.gms.tasks.Task;
import com.google.android.recaptcha.RecaptchaAction;
import com.google.firebase.auth.FirebaseAuth;
import io.flutter.embedding.android.KeyboardMap;
import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.ObjectInputStream;
import java.lang.annotation.Annotation;
import java.net.HttpURLConnection;
import java.net.SocketTimeoutException;
import java.net.URL;
import java.net.UnknownHostException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlin.Unit;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: yw */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC3062yw {

    /* JADX INFO: renamed from: g */
    public static final po5 f20057g;

    /* JADX INFO: renamed from: h */
    public static final po5 f20058h;

    /* JADX INFO: renamed from: i */
    public static final po5 f20059i;

    /* JADX INFO: renamed from: j */
    public static final po5 f20060j;

    /* JADX INFO: renamed from: k */
    public static final po5 f20061k;

    /* JADX INFO: renamed from: q */
    public static ws2 f20067q;

    /* JADX INFO: renamed from: a */
    public static final int[] f20051a = {R.attr.name, R.attr.tint, R.attr.height, R.attr.width, R.attr.alpha, R.attr.autoMirrored, R.attr.tintMode, R.attr.viewportWidth, R.attr.viewportHeight};

    /* JADX INFO: renamed from: b */
    public static final int[] f20052b = {R.attr.name, R.attr.pivotX, R.attr.pivotY, R.attr.scaleX, R.attr.scaleY, R.attr.rotation, R.attr.translateX, R.attr.translateY};

    /* JADX INFO: renamed from: c */
    public static final int[] f20053c = {R.attr.name, R.attr.fillColor, R.attr.pathData, R.attr.strokeColor, R.attr.strokeWidth, R.attr.trimPathStart, R.attr.trimPathEnd, R.attr.trimPathOffset, R.attr.strokeLineCap, R.attr.strokeLineJoin, R.attr.strokeMiterLimit, R.attr.strokeAlpha, R.attr.fillAlpha, R.attr.fillType};

    /* JADX INFO: renamed from: d */
    public static final int[] f20054d = {R.attr.name, R.attr.pathData, R.attr.fillType};

    /* JADX INFO: renamed from: e */
    public static final int[] f20055e = {R.attr.drawable};

    /* JADX INFO: renamed from: f */
    public static final int[] f20056f = {R.attr.name, R.attr.animation};

    /* JADX INFO: renamed from: l */
    public static final hr0 f20062l = new hr0(false);

    /* JADX INFO: renamed from: m */
    public static final hr0 f20063m = new hr0(true);

    /* JADX INFO: renamed from: n */
    public static final Object f20064n = new Object();

    /* JADX INFO: renamed from: o */
    public static final jo5 f20065o = new jo5(TtmlNode.ATTR_ID);

    /* JADX INFO: renamed from: p */
    public static final jo5 f20066p = new jo5("type");

    static {
        int i = 5;
        f20057g = new po5("COMPLETING_ALREADY", i);
        f20058h = new po5("COMPLETING_WAITING_CHILDREN", i);
        f20059i = new po5("COMPLETING_RETRY", i);
        f20060j = new po5("TOO_LATE_TO_CANCEL", i);
        f20061k = new po5("SEALED", i);
    }

    /* JADX INFO: renamed from: A */
    public static final Object m11767A(Object obj) {
        dw1 dw1Var;
        ew1 ew1Var = obj instanceof ew1 ? (ew1) obj : null;
        return (ew1Var == null || (dw1Var = ew1Var.f4621a) == null) ? obj : dw1Var;
    }

    /* JADX INFO: renamed from: D */
    public static jz5 m11768D(bm0 bm0Var, a56 a56Var) throws GeneralSecurityException {
        if (!m56.m7387a(bm0Var)) {
            nl5.m7797e("keyset doesn't contain a valid primary key");
            return null;
        }
        bm0Var.m1536L();
        return new jz5();
    }

    /* JADX INFO: renamed from: E */
    public static void m11769E(String str, mb5 mb5Var, ic5 ic5Var, pb5 pb5Var, w92 w92Var) {
        try {
            lh0.m7228k(mb5Var);
            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
            httpURLConnection.setDoOutput(true);
            byte[] bytes = mb5Var.mo12156zza().getBytes(Charset.defaultCharset());
            httpURLConnection.setFixedLengthStreamingMode(bytes.length);
            httpURLConnection.setRequestProperty(RtspHeaders.CONTENT_TYPE, "application/json");
            httpURLConnection.setConnectTimeout(10000);
            httpURLConnection.setReadTimeout(ExoPlayer.DEFAULT_STUCK_PLAYING_NOT_ENDING_TIMEOUT_MS);
            w92Var.m10905j(httpURLConnection);
            BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(httpURLConnection.getOutputStream(), bytes.length);
            try {
                bufferedOutputStream.write(bytes, 0, bytes.length);
                bufferedOutputStream.close();
                m11771G(httpURLConnection, ic5Var, pb5Var);
            } catch (Throwable th) {
                try {
                    bufferedOutputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (NullPointerException e) {
            e = e;
            ic5Var.mo12158zza(e.getMessage());
        } catch (SocketTimeoutException unused) {
            ic5Var.mo12158zza("TIMEOUT");
        } catch (UnknownHostException unused2) {
            ic5Var.mo12158zza("<<Network Error>>");
        } catch (IOException e2) {
            e = e2;
            ic5Var.mo12158zza(e.getMessage());
        } catch (JSONException e3) {
            e = e3;
            ic5Var.mo12158zza(e.getMessage());
        }
    }

    /* JADX INFO: renamed from: F */
    public static void m11770F(String str, ic5 ic5Var, pb5 pb5Var, w92 w92Var) {
        try {
            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
            httpURLConnection.setConnectTimeout(10000);
            httpURLConnection.setReadTimeout(ExoPlayer.DEFAULT_STUCK_PLAYING_NOT_ENDING_TIMEOUT_MS);
            w92Var.m10905j(httpURLConnection);
            m11771G(httpURLConnection, ic5Var, pb5Var);
        } catch (SocketTimeoutException unused) {
            ic5Var.mo12158zza("TIMEOUT");
        } catch (UnknownHostException unused2) {
            ic5Var.mo12158zza("<<Network Error>>");
        } catch (IOException e) {
            ic5Var.mo12158zza(e.getMessage());
        }
    }

    /* JADX INFO: renamed from: G */
    public static void m11771G(HttpURLConnection httpURLConnection, ic5 ic5Var, pb5 pb5Var) {
        try {
            try {
                int responseCode = httpURLConnection.getResponseCode();
                boolean z = false;
                InputStream inputStream = responseCode >= 200 && responseCode < 300 ? httpURLConnection.getInputStream() : httpURLConnection.getErrorStream();
                StringBuilder sb = new StringBuilder();
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, StandardCharsets.UTF_8));
                while (true) {
                    try {
                        String line = bufferedReader.readLine();
                        if (line == null) {
                            break;
                        } else {
                            sb.append(line);
                        }
                    } catch (Throwable th) {
                        try {
                            bufferedReader.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                        throw th;
                    }
                }
                bufferedReader.close();
                String string = sb.toString();
                if (responseCode >= 200 && responseCode < 300) {
                    z = true;
                }
                if (z) {
                    ic5Var.mo224m(pd6.m8853Z(string, pb5Var));
                } else {
                    ic5Var.mo12158zza(pd6.m8848U(string));
                }
                httpURLConnection.disconnect();
            } catch (Throwable th3) {
                httpURLConnection.disconnect();
                throw th3;
            }
        } catch (SocketTimeoutException unused) {
            ic5Var.mo12158zza("TIMEOUT");
            httpURLConnection.disconnect();
        } catch (IOException e) {
            e = e;
            ic5Var.mo12158zza(e.getMessage());
            httpURLConnection.disconnect();
        } catch (z85 e2) {
            e = e2;
            ic5Var.mo12158zza(e.getMessage());
            httpURLConnection.disconnect();
        }
    }

    /* JADX INFO: renamed from: a */
    public static final CancellationException m11772a(String str, Throwable th) {
        CancellationException cancellationException = new CancellationException(str);
        cancellationException.initCause(th);
        return cancellationException;
    }

    /* JADX INFO: renamed from: b */
    public static final Map m11773b(String str) {
        nr0 nr0Var = nr0.f11321a;
        if (str != null && str.length() != 0) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    next.getClass();
                    String strOptString = jSONObject.optString(next);
                    strOptString.getClass();
                    linkedHashMap.put(next, strOptString);
                }
                return linkedHashMap;
            } catch (JSONException e) {
                qd2 qd2Var = qd2.f14085a;
                qd2.m9188c(gc2.WARN, "LoginUserOperation: ignoring malformed profile map", e);
            }
        }
        return nr0Var;
    }

    /* JADX INFO: renamed from: c */
    public static final LinkedHashSet m11774c(byte[] bArr) throws IOException {
        bArr.getClass();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        if (bArr.length == 0) {
            return linkedHashSet;
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
        try {
            try {
                ObjectInputStream objectInputStream = new ObjectInputStream(byteArrayInputStream);
                try {
                    int i = objectInputStream.readInt();
                    for (int i2 = 0; i2 < i; i2++) {
                        Uri uri = Uri.parse(objectInputStream.readUTF());
                        boolean z = objectInputStream.readBoolean();
                        uri.getClass();
                        linkedHashSet.add(new k70(uri, z));
                    }
                    Unit unit = Unit.INSTANCE;
                    objectInputStream.close();
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        m11776e(objectInputStream, th);
                        throw th2;
                    }
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
            Unit unit2 = Unit.INSTANCE;
            byteArrayInputStream.close();
            return linkedHashSet;
        } catch (Throwable th3) {
            try {
                throw th3;
            } catch (Throwable th4) {
                m11776e(byteArrayInputStream, th3);
                throw th4;
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public static final String m11775d(f22 f22Var, ww3 ww3Var) {
        ww3Var.getClass();
        f22Var.getClass();
        for (Annotation annotation : ww3Var.getAnnotations()) {
            if (annotation instanceof j22) {
                return ((j22) annotation).discriminator();
            }
        }
        return f22Var.f4744a.f8869g;
    }

    /* JADX INFO: renamed from: e */
    public static final void m11776e(Closeable closeable, Throwable th) {
        if (closeable != null) {
            if (th == null) {
                closeable.close();
                return;
            }
            try {
                closeable.close();
            } catch (Throwable th2) {
                dc0.m2966G(th, th2);
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public static final void m11777f(f22 f22Var, uy1 uy1Var, r42 r42Var, Object obj) {
        f22Var.getClass();
        r42Var.getClass();
        new y64(new l50(uy1Var, 0), f22Var, ey4.OBJ, new y64[ey4.f4678w.mo2843a()]).mo10114l(r42Var, obj);
    }

    /* JADX INFO: renamed from: g */
    public static boolean m11778g(String str, String str2) {
        char c;
        int length = str.length();
        if (str == str2) {
            return true;
        }
        if (length == str2.length()) {
            for (int i = 0; i < length; i++) {
                char cCharAt = str.charAt(i);
                char cCharAt2 = str2.charAt(i);
                if (cCharAt == cCharAt2 || ((c = (char) ((cCharAt | ' ') - 97)) < 26 && c == ((char) ((cCharAt2 | ' ') - 97)))) {
                }
            }
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: i */
    public static final int m11780i(String str, Cursor cursor) {
        String strM8058M;
        cursor.getClass();
        int columnIndex = cursor.getColumnIndex(str);
        if (columnIndex < 0) {
            columnIndex = cursor.getColumnIndex("`" + str + '`');
            if (columnIndex < 0) {
                if (Build.VERSION.SDK_INT <= 25 && str.length() != 0) {
                    String[] columnNames = cursor.getColumnNames();
                    columnNames.getClass();
                    String strConcat = ".".concat(str);
                    String strM1371j = ba0.m1371j('`', ".", str);
                    int length = columnNames.length;
                    int i = 0;
                    int i2 = 0;
                    while (true) {
                        if (i2 < length) {
                            String str2 = columnNames[i2];
                            int i3 = i + 1;
                            if (str2.length() < str.length() + 2 || !(v74.m10598L0(str2, strConcat, false) || (str2.charAt(0) == '`' && v74.m10598L0(str2, strM1371j, false)))) {
                                i2++;
                                i = i3;
                            } else {
                                columnIndex = i;
                            }
                        } else {
                            columnIndex = -1;
                        }
                    }
                } else {
                    columnIndex = -1;
                }
            }
        }
        if (columnIndex >= 0) {
            return columnIndex;
        }
        try {
            String[] columnNames2 = cursor.getColumnNames();
            columnNames2.getClass();
            strM8058M = AbstractC2606oe.m8058M(columnNames2, null, null, 63);
        } catch (Exception e) {
            Log.d("RoomCursorUtil", "Cannot collect column names for debug purposes", e);
            strM8058M = "unknown";
        }
        C0522cg.m1952l(n32.m7634j("column '", str, "' does not exist. Available columns: ", strM8058M));
        return 0;
    }

    /* JADX INFO: renamed from: j */
    public static final Bundle m11781j(Bundle bundle, String str) {
        Bundle bundle2 = bundle.getBundle(str);
        if (bundle2 != null) {
            return bundle2;
        }
        C0522cg.m1952l(n32.m7633i("No valid saved state was found for the key '", str, "'. It may be missing, null, or not of the expected type. This can occur if the value was saved with a different type or if the saved state was modified unexpectedly."));
        return null;
    }

    /* JADX INFO: renamed from: k */
    public static final int m11782k(int i) {
        if (i == 0) {
            return 1;
        }
        if (i == 1) {
            return 2;
        }
        C0522cg.m1952l(vc4.m10662o(i, "Could not convert ", " to BackoffPolicy"));
        return 0;
    }

    /* JADX INFO: renamed from: l */
    public static final int m11783l(int i) {
        if (i == 0) {
            return 1;
        }
        if (i == 1) {
            return 2;
        }
        if (i == 2) {
            return 3;
        }
        if (i == 3) {
            return 4;
        }
        if (i == 4) {
            return 5;
        }
        if (Build.VERSION.SDK_INT >= 30 && i == 5) {
            return 6;
        }
        C0522cg.m1952l(vc4.m10662o(i, "Could not convert ", " to NetworkType"));
        return 0;
    }

    /* JADX INFO: renamed from: m */
    public static final int m11784m(int i) {
        if (i == 0) {
            return 1;
        }
        if (i == 1) {
            return 2;
        }
        C0522cg.m1952l(vc4.m10662o(i, "Could not convert ", " to OutOfQuotaPolicy"));
        return 0;
    }

    /* JADX INFO: renamed from: n */
    public static final int m11785n(int i) {
        if (i == 0) {
            return 1;
        }
        if (i == 1) {
            return 2;
        }
        if (i == 2) {
            return 3;
        }
        if (i == 3) {
            return 4;
        }
        if (i == 4) {
            return 5;
        }
        if (i == 5) {
            return 6;
        }
        C0522cg.m1952l(vc4.m10662o(i, "Could not convert ", " to State"));
        return 0;
    }

    /* JADX INFO: renamed from: o */
    public static boolean m11786o(char c) {
        return c >= 'A' && c <= 'Z';
    }

    /* JADX INFO: renamed from: p */
    public static String m11787p(String str, Object... objArr) {
        int iIndexOf;
        String string;
        String strValueOf = String.valueOf(str);
        int i = 0;
        for (int i2 = 0; i2 < objArr.length; i2++) {
            Object obj = objArr[i2];
            if (obj == null) {
                string = "null";
            } else {
                try {
                    string = obj.toString();
                } catch (Exception e) {
                    String str2 = obj.getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(obj));
                    Logger.getLogger("com.google.common.base.Strings").log(Level.WARNING, "Exception during lenientFormat for ".concat(str2), (Throwable) e);
                    StringBuilder sbM7642r = n32.m7642r("<", str2, " threw ");
                    sbM7642r.append(e.getClass().getName());
                    sbM7642r.append(">");
                    string = sbM7642r.toString();
                }
            }
            objArr[i2] = string;
        }
        StringBuilder sb = new StringBuilder((objArr.length * 16) + strValueOf.length());
        int i3 = 0;
        while (i < objArr.length && (iIndexOf = strValueOf.indexOf("%s", i3)) != -1) {
            sb.append((CharSequence) strValueOf, i3, iIndexOf);
            sb.append(objArr[i]);
            i3 = iIndexOf + 2;
            i++;
        }
        sb.append((CharSequence) strValueOf, i3, strValueOf.length());
        if (i < objArr.length) {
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

    /* JADX INFO: renamed from: t */
    public static Object m11789t(il1 il1Var, String str, JSONObject jSONObject, z80 z80Var) {
        vi1 vi1Var = (vi1) il1Var;
        return vi1Var.m10689e(str, "PUT", jSONObject, ((e60) vi1Var.f17713c.m10556a()).getHttpTimeout(), null, z80Var);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0024 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:12:0x0025  */
    /* JADX INFO: renamed from: u */
    public static final int m11790u(dw3 dw3Var, int i) {
        int i2;
        int[] iArr = dw3Var.f3938f;
        int i3 = i + 1;
        int length = dw3Var.f3937e.length;
        iArr.getClass();
        int i4 = length - 1;
        int i5 = 0;
        while (i5 <= i4) {
            i2 = (i5 + i4) >>> 1;
            int i6 = iArr[i2];
            if (i6 < i3) {
                i5 = i2 + 1;
            } else {
                if (i6 <= i3) {
                    if (i2 >= 0) {
                        return i2;
                    }
                    return ~i2;
                }
                i4 = i2 - 1;
            }
        }
        i2 = (-i5) - 1;
        if (i2 >= 0) {
            return i2;
        }
        return ~i2;
    }

    /* JADX INFO: renamed from: v */
    public static final int m11791v(int i) {
        if (i == 0) {
            throw null;
        }
        int iM1357C = ba0.m1357C(i);
        if (iM1357C == 0) {
            return 0;
        }
        int i2 = 1;
        if (iM1357C != 1) {
            i2 = 2;
            if (iM1357C != 2) {
                i2 = 3;
                if (iM1357C != 3) {
                    i2 = 4;
                    if (iM1357C != 4) {
                        if (iM1357C == 5) {
                            return 5;
                        }
                        C0522cg.m1945e();
                        return 0;
                    }
                }
            }
        }
        return i2;
    }

    /* JADX INFO: renamed from: w */
    public static String m11792w(String str) {
        int length = str.length();
        int i = 0;
        while (i < length) {
            if (m11786o(str.charAt(i))) {
                char[] charArray = str.toCharArray();
                while (i < length) {
                    char c = charArray[i];
                    if (m11786o(c)) {
                        charArray[i] = (char) (c ^ ' ');
                    }
                    i++;
                }
                return String.valueOf(charArray);
            }
            i++;
        }
        return str;
    }

    /* JADX INFO: renamed from: x */
    public static final gn4 m11793x(String str) {
        int i;
        AbstractC2606oe.m8084g(10);
        int length = str.length();
        if (length == 0) {
            return null;
        }
        int i2 = 0;
        char cCharAt = str.charAt(0);
        if (cCharAt < '0') {
            i = 1;
            if (length == 1 || cCharAt != '+') {
                return null;
            }
        } else {
            i = 0;
        }
        int i3 = 119304647;
        while (i < length) {
            int iDigit = Character.digit((int) str.charAt(i), 10);
            if (iDigit < 0) {
                return null;
            }
            int i4 = i2 ^ Integer.MIN_VALUE;
            if (Integer.compare(i4, i3 ^ Integer.MIN_VALUE) > 0) {
                if (i3 != 119304647 || Integer.compare(i4, -1717986919) > 0) {
                    return null;
                }
                i3 = 429496729;
            }
            int i5 = i2 * 10;
            int i6 = iDigit + i5;
            if (Integer.compare(i6 ^ Integer.MIN_VALUE, i5 ^ Integer.MIN_VALUE) < 0) {
                return null;
            }
            i++;
            i2 = i6;
        }
        return new gn4(i2);
    }

    /* JADX INFO: renamed from: y */
    public static final mn4 m11794y(String str) {
        str.getClass();
        int i = 10;
        AbstractC2606oe.m8084g(10);
        int length = str.length();
        if (length == 0) {
            return null;
        }
        int i2 = 0;
        char cCharAt = str.charAt(0);
        if (cCharAt < '0') {
            i2 = 1;
            if (length == 1 || cCharAt != '+') {
                return null;
            }
        }
        long j = 0;
        long j2 = 512409557603043100L;
        while (i2 < length) {
            int iDigit = Character.digit((int) str.charAt(i2), i);
            if (iDigit < 0) {
                return null;
            }
            long j3 = j ^ Long.MIN_VALUE;
            int i3 = length;
            if (Long.compare(j3, j2 ^ Long.MIN_VALUE) > 0) {
                if (j2 != 512409557603043100L || Long.compare(j3, -7378697629483820647L) > 0) {
                    return null;
                }
                j2 = 1844674407370955161L;
            }
            long j4 = j * 10;
            long j5 = (((long) iDigit) & KeyboardMap.kValueMask) + j4;
            if (Long.compare(j5 ^ Long.MIN_VALUE, j4 ^ Long.MIN_VALUE) < 0) {
                return null;
            }
            i2++;
            j = j5;
            length = i3;
            i = 10;
        }
        return new mn4(j);
    }

    /* JADX INFO: renamed from: z */
    public static String m11795z(String str) {
        int length = str.length();
        int i = 0;
        while (i < length) {
            char cCharAt = str.charAt(i);
            if (cCharAt >= 'a' && cCharAt <= 'z') {
                char[] charArray = str.toCharArray();
                while (i < length) {
                    char c = charArray[i];
                    if (c >= 'a' && c <= 'z') {
                        charArray[i] = (char) (c ^ ' ');
                    }
                    i++;
                }
                return String.valueOf(charArray);
            }
            i++;
        }
        return str;
    }

    /* JADX INFO: renamed from: B */
    public Task m11796B(FirebaseAuth firebaseAuth, String str, RecaptchaAction recaptchaAction) {
        f55 f55Var = new f55(7);
        f55Var.f4841b = this;
        C0017ab c0017abM2231u = firebaseAuth.m2231u();
        if (c0017abM2231u != null && c0017abM2231u.m302r("EMAIL_PASSWORD_PROVIDER")) {
            Task taskM294i = c0017abM2231u.m294i(str, Boolean.FALSE, recaptchaAction);
            return taskM294i.continueWithTask(f55Var).continueWithTask(new lb4(str, c0017abM2231u, recaptchaAction, f55Var, 15));
        }
        Task taskMo1316C = mo1316C(null);
        by3 by3Var = new by3();
        by3Var.f1864b = recaptchaAction;
        by3Var.f1865c = firebaseAuth;
        by3Var.f1863a = str;
        by3Var.f1866d = f55Var;
        return taskMo1316C.continueWithTask(by3Var);
    }

    /* JADX INFO: renamed from: C */
    public abstract Task mo1316C(String str);

    /* JADX INFO: renamed from: q */
    public abstract void mo4751q(int i, String str);

    /* JADX INFO: renamed from: r */
    public abstract void mo4752r(String str, Object[] objArr, int i);
}
