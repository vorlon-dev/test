package p000;

import android.graphics.Paint;
import android.icu.text.DecimalFormatSymbols;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcelable;
import android.system.Os;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.method.PasswordTransformationMethod;
import android.util.Size;
import android.util.SizeF;
import android.view.ActionMode;
import android.widget.TextView;
import androidx.media3.exoplayer.rtsp.RtspHeaders;
import java.io.File;
import java.io.IOException;
import java.io.Serializable;
import java.security.InvalidAlgorithmParameterException;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import okhttp3.Headers;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okhttp3.internal._HeadersCommonKt;
import okhttp3.internal.connection.RealCall;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class i15 {

    /* JADX INFO: renamed from: b */
    public static final po5 f6909b;

    /* JADX INFO: renamed from: c */
    public static final po5 f6910c;

    /* JADX INFO: renamed from: d */
    public static final byte[] f6911d = {48, 49, 53, 0};

    /* JADX INFO: renamed from: e */
    public static final byte[] f6912e = {48, 49, 48, 0};

    /* JADX INFO: renamed from: f */
    public static final byte[] f6913f = {48, 48, 57, 0};

    /* JADX INFO: renamed from: g */
    public static final byte[] f6914g = {48, 48, 53, 0};

    /* JADX INFO: renamed from: h */
    public static final byte[] f6915h = {48, 48, 49, 0};

    /* JADX INFO: renamed from: i */
    public static final byte[] f6916i = {48, 48, 49, 0};

    /* JADX INFO: renamed from: j */
    public static final byte[] f6917j = {48, 48, 50, 0};

    /* JADX INFO: renamed from: k */
    public static final jk4 f6918k = new jk4(8);

    /* JADX INFO: renamed from: l */
    public static final ep5 f6919l = new ep5(26);

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f6920a;

    static {
        int i = 5;
        f6909b = new po5("REMOVED_TASK", i);
        f6910c = new po5("CLOSED_EMPTY", i);
    }

    public /* synthetic */ i15(int i) {
        this.f6920a = i;
    }

    /* JADX INFO: renamed from: A */
    public static String m4767A(String str) {
        if (str.toLowerCase(Locale.US).startsWith("android-keystore://")) {
            return str.substring(19);
        }
        C0522cg.m1952l("key URI must start with android-keystore://");
        return null;
    }

    /* JADX INFO: renamed from: B */
    public static String m4768B(byte[] bArr) {
        StringBuilder sb = new StringBuilder(bArr.length);
        for (byte b : bArr) {
            if (b == 34) {
                sb.append("\\\"");
            } else if (b == 39) {
                sb.append("\\'");
            } else if (b != 92) {
                switch (b) {
                    case 7:
                        sb.append("\\a");
                        break;
                    case 8:
                        sb.append("\\b");
                        break;
                    case 9:
                        sb.append("\\t");
                        break;
                    case 10:
                        sb.append("\\n");
                        break;
                    case 11:
                        sb.append("\\v");
                        break;
                    case 12:
                        sb.append("\\f");
                        break;
                    case 13:
                        sb.append("\\r");
                        break;
                    default:
                        if (b < 32 || b > 126) {
                            sb.append('\\');
                            sb.append((char) (((b >>> 6) & 3) + 48));
                            sb.append((char) (((b >>> 3) & 7) + 48));
                            sb.append((char) ((b & 7) + 48));
                        } else {
                            sb.append((char) b);
                        }
                        break;
                }
            } else {
                sb.append("\\\\");
            }
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: C */
    public static void m4769C(int i) throws InvalidAlgorithmParameterException {
        if (i != 16 && i != 32) {
            throw new InvalidAlgorithmParameterException(String.format("invalid key size %d; only 128-bit and 256-bit AES keys are supported", Integer.valueOf(i << 3)));
        }
    }

    /* JADX INFO: renamed from: D */
    public static IOException m4770D(File file, IOException iOException, String str) {
        File parentFile = file.getParentFile();
        if (parentFile == null) {
            return m4771E(file, iOException, str);
        }
        if (!parentFile.exists()) {
            return m4771E(file, iOException, str);
        }
        if (parentFile.isDirectory()) {
            if (parentFile.canRead()) {
                return parentFile.canWrite() ? m4771E(file, iOException, str) : m4771E(file, iOException, str);
            }
            return parentFile.canWrite() ? m4771E(file, iOException, str) : m4771E(file, iOException, str);
        }
        if (parentFile.canRead()) {
            return parentFile.canWrite() ? m4771E(file, iOException, str) : m4771E(file, iOException, str);
        }
        return parentFile.canWrite() ? m4771E(file, iOException, str) : m4771E(file, iOException, str);
    }

    /* JADX INFO: renamed from: E */
    public static IOException m4771E(File file, IOException iOException, String str) {
        String strConcat;
        try {
            Locale locale = Locale.US;
            String str2 = " canonical[" + file.getCanonicalPath() + "] freeSpace[" + file.getFreeSpace() + "] protoName[" + str + "]";
            StringBuilder sb = new StringBuilder(str2.length() + 16);
            sb.append("Inoperable file:");
            sb.append(str2);
            strConcat = sb.toString();
            try {
                String str3 = " mode[" + Os.stat(file.getCanonicalPath()).st_mode + "]";
                StringBuilder sb2 = new StringBuilder(strConcat.length() + str3.length());
                sb2.append(strConcat);
                sb2.append(str3);
                strConcat = sb2.toString();
            } catch (Exception unused) {
            }
        } catch (IOException unused2) {
            strConcat = "Inoperable file:".concat(" failed");
        }
        return new IOException(strConcat, iOException);
    }

    /* JADX INFO: renamed from: F */
    public static Object m4772F(Class cls, String str, kx4... kx4VarArr) {
        int length = kx4VarArr.length;
        Class<?>[] clsArr = new Class[length];
        Object[] objArr = new Object[length];
        for (int i = 0; i < kx4VarArr.length; i++) {
            kx4 kx4Var = kx4VarArr[i];
            kx4Var.getClass();
            clsArr[i] = (Class) kx4Var.f9527a;
            objArr[i] = kx4VarArr[i].f9528b;
        }
        return cls.getDeclaredMethod(str, clsArr).invoke(null, objArr);
    }

    /* JADX INFO: renamed from: d */
    public static tz3 m4773d(tz3 tz3Var) {
        tg2 tg2Var = tz3Var.f16637a;
        tg2Var.m10025b();
        return tg2Var.f16101x > 0 ? tz3Var : tz3.f16636b;
    }

    /* JADX INFO: renamed from: e */
    public static final Bundle m4774e(c93... c93VarArr) {
        Bundle bundle = new Bundle(c93VarArr.length);
        for (c93 c93Var : c93VarArr) {
            String str = (String) c93Var.f2126a;
            Object obj = c93Var.f2127b;
            if (obj == null) {
                bundle.putString(str, null);
            } else if (obj instanceof Boolean) {
                bundle.putBoolean(str, ((Boolean) obj).booleanValue());
            } else if (obj instanceof Byte) {
                bundle.putByte(str, ((Number) obj).byteValue());
            } else if (obj instanceof Character) {
                bundle.putChar(str, ((Character) obj).charValue());
            } else if (obj instanceof Double) {
                bundle.putDouble(str, ((Number) obj).doubleValue());
            } else if (obj instanceof Float) {
                bundle.putFloat(str, ((Number) obj).floatValue());
            } else if (obj instanceof Integer) {
                bundle.putInt(str, ((Number) obj).intValue());
            } else if (obj instanceof Long) {
                bundle.putLong(str, ((Number) obj).longValue());
            } else if (obj instanceof Short) {
                bundle.putShort(str, ((Number) obj).shortValue());
            } else if (obj instanceof Bundle) {
                bundle.putBundle(str, (Bundle) obj);
            } else if (obj instanceof CharSequence) {
                bundle.putCharSequence(str, (CharSequence) obj);
            } else if (obj instanceof Parcelable) {
                bundle.putParcelable(str, (Parcelable) obj);
            } else if (obj instanceof boolean[]) {
                bundle.putBooleanArray(str, (boolean[]) obj);
            } else if (obj instanceof byte[]) {
                bundle.putByteArray(str, (byte[]) obj);
            } else if (obj instanceof char[]) {
                bundle.putCharArray(str, (char[]) obj);
            } else if (obj instanceof double[]) {
                bundle.putDoubleArray(str, (double[]) obj);
            } else if (obj instanceof float[]) {
                bundle.putFloatArray(str, (float[]) obj);
            } else if (obj instanceof int[]) {
                bundle.putIntArray(str, (int[]) obj);
            } else if (obj instanceof long[]) {
                bundle.putLongArray(str, (long[]) obj);
            } else if (obj instanceof short[]) {
                bundle.putShortArray(str, (short[]) obj);
            } else if (obj instanceof Object[]) {
                Class<?> componentType = obj.getClass().getComponentType();
                componentType.getClass();
                if (Parcelable.class.isAssignableFrom(componentType)) {
                    bundle.putParcelableArray(str, (Parcelable[]) obj);
                } else if (String.class.isAssignableFrom(componentType)) {
                    bundle.putStringArray(str, (String[]) obj);
                } else if (CharSequence.class.isAssignableFrom(componentType)) {
                    bundle.putCharSequenceArray(str, (CharSequence[]) obj);
                } else {
                    if (!Serializable.class.isAssignableFrom(componentType)) {
                        throw new IllegalArgumentException("Illegal value array type " + componentType.getCanonicalName() + " for key \"" + str + '\"');
                    }
                    bundle.putSerializable(str, (Serializable) obj);
                }
            } else if (obj instanceof Serializable) {
                bundle.putSerializable(str, (Serializable) obj);
            } else if (obj instanceof IBinder) {
                bundle.putBinder(str, (IBinder) obj);
            } else if (obj instanceof Size) {
                bundle.putSize(str, (Size) obj);
            } else {
                if (!(obj instanceof SizeF)) {
                    throw new IllegalArgumentException("Illegal value type " + obj.getClass().getCanonicalName() + " for key \"" + str + '\"');
                }
                bundle.putSizeF(str, (SizeF) obj);
            }
        }
        return bundle;
    }

    /* JADX INFO: renamed from: f */
    public static void m4775f(boolean z, String str, long j, long j2) {
        if (z) {
            return;
        }
        throw new ArithmeticException("overflow: " + str + "(" + j + ", " + j2 + ")");
    }

    /* JADX INFO: renamed from: g */
    public static void m4776g(long j, String str) {
        if (j >= 0) {
            return;
        }
        throw new IllegalArgumentException(str + " (" + j + ") must be >= 0");
    }

    /* JADX INFO: renamed from: h */
    public static final void m4777h(int i) {
        if (i >= 1) {
            return;
        }
        C0522cg.m1951k(n32.m7629e(i, "Expected positive parallelism level, but got "));
    }

    /* JADX INFO: renamed from: i */
    public static void m4778i(boolean z) {
        if (!z) {
            throw new ArithmeticException("mode was UNNECESSARY, but rounding was necessary");
        }
    }

    /* JADX INFO: renamed from: j */
    public static final Object m4779j(f22 f22Var, r42 r42Var, i44 i44Var) {
        f22Var.getClass();
        r42Var.getClass();
        i44Var.getClass();
        il3 il3Var = new il3(new se3(i44Var), C2498lx.f10237d.m6941A(16384));
        try {
            Object objMo3031s = new x64(f22Var, ey4.OBJ, il3Var, r42Var.getDescriptor(), null).mo3031s(r42Var);
            il3Var.m11442o();
            return objMo3031s;
        } finally {
            il3Var.m4958D();
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0066  */
    /* JADX WARN: Code duplicated, block: B:28:0x0067  */
    /* JADX WARN: Code duplicated, block: B:31:0x0073 A[Catch: all -> 0x0037, TRY_LEAVE, TryCatch #1 {all -> 0x0037, blocks: (B:13:0x0031, B:25:0x0056, B:29:0x006b, B:31:0x0073, B:20:0x0047, B:24:0x0052), top: B:47:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:34:0x0088 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x008a  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0085, code lost:
    
        if (r2.emit(r10, r0) == r1) goto L33;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:32:0x0085 -> B:14:0x0034). Please report as a decompilation issue!!! */
    /* JADX INFO: renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object m4780k(p000.y21 r7, p000.pl3 r8, boolean r9, kotlin.coroutines.Continuation r10) throws java.lang.Throwable {
        /*
            boolean r0 = r10 instanceof p000.a31
            if (r0 == 0) goto L13
            r0 = r10
            a31 r0 = (p000.a31) r0
            int r1 = r0.f54f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f54f = r1
            goto L18
        L13:
            a31 r0 = new a31
            r0.<init>(r10)
        L18:
            java.lang.Object r10 = r0.f53e
            java.lang.Object r1 = p000.vz1.getCOROUTINE_SUSPENDED()
            int r2 = r0.f54f
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L4b
            if (r2 == r4) goto L3f
            if (r2 != r3) goto L39
            boolean r9 = r0.f52d
            vs r7 = r0.f51c
            pl3 r8 = r0.f50b
            y21 r2 = r0.f49a
            kotlin.AbstractC2425a.m6890b(r10)     // Catch: java.lang.Throwable -> L37
        L34:
            r10 = r7
            r7 = r2
            goto L56
        L37:
            r7 = move-exception
            goto L90
        L39:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            p000.C0522cg.m1953m(r7)
            return r5
        L3f:
            boolean r9 = r0.f52d
            vs r7 = r0.f51c
            pl3 r8 = r0.f50b
            y21 r2 = r0.f49a
            kotlin.AbstractC2425a.m6890b(r10)     // Catch: java.lang.Throwable -> L37
            goto L6b
        L4b:
            kotlin.AbstractC2425a.m6890b(r10)
            boolean r10 = r7 instanceof p000.zd4
            if (r10 != 0) goto L98
            vs r10 = r8.iterator()     // Catch: java.lang.Throwable -> L37
        L56:
            r0.f49a = r7     // Catch: java.lang.Throwable -> L37
            r0.f50b = r8     // Catch: java.lang.Throwable -> L37
            r0.f51c = r10     // Catch: java.lang.Throwable -> L37
            r0.f52d = r9     // Catch: java.lang.Throwable -> L37
            r0.f54f = r4     // Catch: java.lang.Throwable -> L37
            java.lang.Object r2 = r10.m10717a(r0)     // Catch: java.lang.Throwable -> L37
            if (r2 != r1) goto L67
            goto L87
        L67:
            r6 = r2
            r2 = r7
            r7 = r10
            r10 = r6
        L6b:
            java.lang.Boolean r10 = (java.lang.Boolean) r10     // Catch: java.lang.Throwable -> L37
            boolean r10 = r10.booleanValue()     // Catch: java.lang.Throwable -> L37
            if (r10 == 0) goto L88
            java.lang.Object r10 = r7.m10718c()     // Catch: java.lang.Throwable -> L37
            r0.f49a = r2     // Catch: java.lang.Throwable -> L37
            r0.f50b = r8     // Catch: java.lang.Throwable -> L37
            r0.f51c = r7     // Catch: java.lang.Throwable -> L37
            r0.f52d = r9     // Catch: java.lang.Throwable -> L37
            r0.f54f = r3     // Catch: java.lang.Throwable -> L37
            java.lang.Object r10 = r2.emit(r10, r0)     // Catch: java.lang.Throwable -> L37
            if (r10 != r1) goto L34
        L87:
            return r1
        L88:
            if (r9 == 0) goto L8d
            r8.cancel(r5)
        L8d:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        L90:
            throw r7     // Catch: java.lang.Throwable -> L91
        L91:
            r10 = move-exception
            if (r9 == 0) goto L97
            p000.u30.m10286k(r8, r7)
        L97:
            throw r10
        L98:
            zd4 r7 = (p000.zd4) r7
            java.lang.Throwable r7 = r7.f20448a
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.i15.m4780k(y21, pl3, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: renamed from: m */
    public static final String m4781m(List list) {
        x80 x80Var;
        list.getClass();
        y80 y80Var = (y80) h10.m4362D0(list);
        if (y80Var == null || (x80Var = y80Var.f19475a) == null) {
            return null;
        }
        return x80Var.f18787a;
    }

    /* JADX INFO: renamed from: n */
    public static he3 m4782n(C2408kc c2408kc) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 28) {
            return new he3(p80.m8780p(c2408kc));
        }
        TextPaint textPaint = new TextPaint(c2408kc.getPaint());
        TextDirectionHeuristic textDirectionHeuristic = TextDirectionHeuristics.FIRSTSTRONG_LTR;
        int breakStrategy = c2408kc.getBreakStrategy();
        int hyphenationFrequency = c2408kc.getHyphenationFrequency();
        if (c2408kc.getTransformationMethod() instanceof PasswordTransformationMethod) {
            textDirectionHeuristic = TextDirectionHeuristics.LTR;
        } else if (i < 28 || (c2408kc.getInputType() & 15) != 3) {
            boolean z = c2408kc.getLayoutDirection() == 1;
            switch (c2408kc.getTextDirection()) {
                case 2:
                    textDirectionHeuristic = TextDirectionHeuristics.ANYRTL_LTR;
                    break;
                case 3:
                    textDirectionHeuristic = TextDirectionHeuristics.LTR;
                    break;
                case 4:
                    textDirectionHeuristic = TextDirectionHeuristics.RTL;
                    break;
                case 5:
                    textDirectionHeuristic = TextDirectionHeuristics.LOCALE;
                    break;
                case 6:
                    break;
                case 7:
                    textDirectionHeuristic = TextDirectionHeuristics.FIRSTSTRONG_RTL;
                    break;
                default:
                    if (z) {
                        textDirectionHeuristic = TextDirectionHeuristics.FIRSTSTRONG_RTL;
                    }
                    break;
            }
        } else {
            byte directionality = Character.getDirectionality(p80.m8770f(DecimalFormatSymbols.getInstance(c2408kc.getTextLocale()))[0].codePointAt(0));
            textDirectionHeuristic = (directionality == 1 || directionality == 2) ? TextDirectionHeuristics.RTL : TextDirectionHeuristics.LTR;
        }
        return new he3(textPaint, textDirectionHeuristic, breakStrategy, hyphenationFrequency);
    }

    /* JADX INFO: renamed from: o */
    public static final boolean m4783o(StackTraceElement[] stackTraceElementArr) {
        for (StackTraceElement stackTraceElement : stackTraceElementArr) {
            String className = stackTraceElement.getClassName();
            className.getClass();
            if (v74.m10604R0(className, "com.onesignal", false)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: p */
    public static LinkedHashSet m4784p(Set set, Iterable iterable) {
        int size;
        set.getClass();
        iterable.getClass();
        Integer numValueOf = iterable instanceof Collection ? Integer.valueOf(((Collection) iterable).size()) : null;
        if (numValueOf != null) {
            size = set.size() + numValueOf.intValue();
        } else {
            size = set.size() * 2;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet(jh2.m6505K(size));
        linkedHashSet.addAll(set);
        h10.m4392v0(iterable, linkedHashSet);
        return linkedHashSet;
    }

    /* JADX INFO: renamed from: q */
    public static void m4785q(TextView textView, int i) {
        if (i < 0) {
            a73.m203n();
            return;
        }
        if (Build.VERSION.SDK_INT >= 28) {
            p80.m8783s(textView, i);
            return;
        }
        Paint.FontMetricsInt fontMetricsInt = textView.getPaint().getFontMetricsInt();
        int i2 = textView.getIncludeFontPadding() ? fontMetricsInt.top : fontMetricsInt.ascent;
        if (i > Math.abs(i2)) {
            textView.setPadding(textView.getPaddingLeft(), i + i2, textView.getPaddingRight(), textView.getPaddingBottom());
        }
    }

    /* JADX INFO: renamed from: r */
    public static void m4786r(TextView textView, int i) {
        if (i < 0) {
            a73.m203n();
            return;
        }
        Paint.FontMetricsInt fontMetricsInt = textView.getPaint().getFontMetricsInt();
        int i2 = textView.getIncludeFontPadding() ? fontMetricsInt.bottom : fontMetricsInt.descent;
        if (i > Math.abs(i2)) {
            textView.setPadding(textView.getPaddingLeft(), textView.getPaddingTop(), textView.getPaddingRight(), i - i2);
        }
    }

    /* JADX INFO: renamed from: s */
    public static void m4787s(TextView textView, int i) {
        if (i < 0) {
            a73.m203n();
            return;
        }
        int fontMetricsInt = textView.getPaint().getFontMetricsInt(null);
        if (i != fontMetricsInt) {
            textView.setLineSpacing(i - fontMetricsInt, 1.0f);
        }
    }

    /* JADX INFO: renamed from: t */
    public static Set m4788t(Object obj) {
        Set setSingleton = Collections.singleton(obj);
        setSingleton.getClass();
        return setSingleton;
    }

    /* JADX INFO: renamed from: u */
    public static Set m4789u(Object... objArr) {
        int length = objArr.length;
        if (length == 0) {
            return pr0.f13592a;
        }
        if (length == 1) {
            return m4788t(objArr[0]);
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet(jh2.m6505K(objArr.length));
        for (Object obj : objArr) {
            linkedHashSet.add(obj);
        }
        return linkedHashSet;
    }

    /* JADX INFO: renamed from: v */
    public static final s63 m4790v(vt0 vt0Var, boolean z) {
        return new s63(z, vt0Var != null ? vt0Var.f17854e : null, vt0Var != null ? vt0Var.f17855f : null, vt0Var != null ? vt0Var.f17856g : null);
    }

    /* JADX INFO: renamed from: w */
    public static ActionMode.Callback m4791w(ActionMode.Callback callback) {
        return (!(callback instanceof xc4) || Build.VERSION.SDK_INT < 26) ? callback : ((xc4) callback).f18897a;
    }

    /* JADX INFO: renamed from: x */
    public static i15 m4792x(StringBuilder sb) {
        return sb != null ? new zj3(sb, 1) : new zj3(sb, 0);
    }

    /* JADX INFO: renamed from: y */
    public static ActionMode.Callback m4793y(ActionMode.Callback callback, TextView textView) {
        int i = Build.VERSION.SDK_INT;
        return (i < 26 || i > 27 || (callback instanceof xc4) || callback == null) ? callback : new xc4(callback, textView);
    }

    /* JADX INFO: renamed from: z */
    public static IOException m4794z(l66 l66Var, Uri uri, IOException iOException, String str) {
        try {
            d76 d76Var = new d76();
            d76Var.f3500a = true;
            File file = (File) l66Var.m7105a(uri, d76Var);
            if (!file.exists()) {
                return m4770D(file, iOException, str);
            }
            if (file.isFile()) {
                if (file.canRead()) {
                    return file.canWrite() ? m4770D(file, iOException, str) : m4770D(file, iOException, str);
                }
                return file.canWrite() ? m4770D(file, iOException, str) : m4770D(file, iOException, str);
            }
            if (file.canRead()) {
                return file.canWrite() ? m4770D(file, iOException, str) : m4770D(file, iOException, str);
            }
            return file.canWrite() ? m4770D(file, iOException, str) : m4770D(file, iOException, str);
        } catch (IOException unused) {
            return new IOException(iOException);
        }
    }

    /* JADX INFO: renamed from: a */
    public abstract i15 mo4795a(char c);

    /* JADX INFO: renamed from: b */
    public abstract i15 mo4796b(String str);

    /* JADX INFO: renamed from: c */
    public abstract i15 mo4797c(char[] cArr, int i);

    /* JADX INFO: renamed from: l */
    public qo5 m4798l(String str) throws al3 {
        boolean z;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.clear();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        linkedHashMap2.putAll(linkedHashMap);
        linkedHashMap2.putAll(Collections.singletonMap("Accept-Language", Collections.singletonList("en".concat("-GB").concat(", en;q=0.9"))));
        Map mapUnmodifiableMap = Collections.unmodifiableMap(linkedHashMap2);
        ws2 ws2Var = (ws2) this;
        Request.Builder builder = new Request.Builder();
        builder.m8235b("GET", null);
        builder.m8236c(str);
        Headers.Builder builder2 = builder.f12128c;
        builder2.getClass();
        _HeadersCommonKt.m8252b(RtspHeaders.USER_AGENT);
        _HeadersCommonKt.m8253c("Mozilla/5.0 (Windows NT 10.0; Win64; x64; rv:140.0) Gecko/20100101 Firefox/140.0", RtspHeaders.USER_AGENT);
        _HeadersCommonKt.m8251a(builder2, RtspHeaders.USER_AGENT, "Mozilla/5.0 (Windows NT 10.0; Win64; x64; rv:140.0) Gecko/20100101 Firefox/140.0");
        ty4.f16607b.getClass();
        mapUnmodifiableMap.getClass();
        Iterator it = mapUnmodifiableMap.entrySet().iterator();
        while (true) {
            z = false;
            if (!it.hasNext()) {
                break;
            }
            Map.Entry entry = (Map.Entry) it.next();
            String str2 = (String) entry.getKey();
            List<String> list = (List) entry.getValue();
            if (list.size() > 1) {
                str2.getClass();
                builder.f12128c.m8212d(str2);
                for (String str3 : list) {
                    str3.getClass();
                    Headers.Builder builder3 = builder.f12128c;
                    builder3.getClass();
                    _HeadersCommonKt.m8252b(str2);
                    _HeadersCommonKt.m8253c(str3, str2);
                    _HeadersCommonKt.m8251a(builder3, str2, str3);
                }
            } else if (list.size() == 1) {
                str2.getClass();
                Object obj = list.get(0);
                obj.getClass();
                builder.m8234a(str2, (String) obj);
            }
        }
        Request request = new Request(builder);
        OkHttpClient okHttpClient = ws2Var.f18532m;
        okHttpClient.getClass();
        Response responseM8380e = new RealCall(okHttpClient, request, false).m8380e();
        if (responseM8380e.f12152d == 429) {
            responseM8380e.close();
            throw new al3("reCaptcha Challenge requested");
        }
        ResponseBody responseBody = responseM8380e.f12155v;
        String strM8245p = responseBody != null ? responseBody.m8245p() : null;
        if (strM8245p == null) {
            strM8245p = "";
        }
        String str4 = responseM8380e.f12149a.f12120a.f12031h;
        responseM8380e.f12154f.m8206d();
        return new qo5(strM8245p, 6, z);
    }

    public String toString() {
        switch (this.f6920a) {
            case 8:
                return getClass().getSimpleName();
            default:
                return super.toString();
        }
    }
}
