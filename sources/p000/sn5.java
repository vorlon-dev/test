package p000;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.text.Editable;
import android.text.Selection;
import android.util.Log;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.Enumeration;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class sn5 implements h50, el2, ib5, InterfaceC1286cu, s50, t50, wy1, ea0, mm1, wa0, qg3 {

    /* JADX INFO: renamed from: b */
    public static final sn5 f15605b = new sn5(1);

    /* JADX INFO: renamed from: c */
    public static final sn5 f15606c = new sn5(2);

    /* JADX INFO: renamed from: d */
    public static final sn5 f15607d = new sn5(3);

    /* JADX INFO: renamed from: e */
    public static final byte[] f15608e = {48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 65, 66, 67, 68, 69, 70};

    /* JADX INFO: renamed from: f */
    public static final sn5 f15609f = new sn5(5);

    /* JADX INFO: renamed from: v */
    public static final sn5 f15610v = new sn5(6);

    /* JADX INFO: renamed from: w */
    public static final sn5 f15611w = new sn5(7);

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f15612a;

    public /* synthetic */ sn5(int i) {
        this.f15612a = i;
    }

    /* JADX INFO: renamed from: i */
    public static void m9882i(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
            }
        }
    }

    /* JADX INFO: renamed from: k */
    public static d04 m9883k(sn5 sn5Var) {
        return new d04(System.currentTimeMillis() + 3600000, new xc2(8, 2), new c04(true, false, false), 10.0d, 1.2d, 60);
    }

    /* JADX INFO: renamed from: l */
    public static se3 m9884l(Context context, String[] strArr, String str, lb4 lb4Var) {
        String[] strArrM9887o = m9887o(context);
        int length = strArrM9887o.length;
        boolean z = false;
        int i = 0;
        while (true) {
            ZipFile zipFile = null;
            if (i >= length) {
                return null;
            }
            String str2 = strArrM9887o[i];
            int i2 = 0;
            while (true) {
                int i3 = i2 + 1;
                if (i2 >= 5) {
                    break;
                }
                try {
                    zipFile = new ZipFile(new File(str2), 1);
                    break;
                } catch (IOException unused) {
                    i2 = i3;
                }
            }
            if (zipFile != null) {
                int i4 = 0;
                while (true) {
                    int i5 = i4 + 1;
                    if (i4 < 5) {
                        for (String str3 : strArr) {
                            StringBuilder sb = new StringBuilder("lib");
                            char c = File.separatorChar;
                            sb.append(c);
                            sb.append(str3);
                            sb.append(c);
                            sb.append(str);
                            String string = sb.toString();
                            lb4Var.m7126k("Looking for %s in APK %s...", string, str2);
                            ZipEntry entry = zipFile.getEntry(string);
                            if (entry != null) {
                                se3 se3Var = new se3(2, z);
                                se3Var.f15404b = zipFile;
                                se3Var.f15405c = entry;
                                return se3Var;
                            }
                        }
                        i4 = i5;
                    } else {
                        try {
                            zipFile.close();
                            break;
                        } catch (IOException unused2) {
                        }
                    }
                }
            }
            i++;
        }
    }

    /* JADX INFO: renamed from: m */
    public static String[] m9885m(Context context, String str) {
        StringBuilder sb = new StringBuilder("lib");
        char c = File.separatorChar;
        sb.append(c);
        sb.append("([^\\");
        sb.append(c);
        sb.append("]*)");
        sb.append(c);
        sb.append(str);
        Pattern patternCompile = Pattern.compile(sb.toString());
        HashSet hashSet = new HashSet();
        for (String str2 : m9887o(context)) {
            try {
                Enumeration<? extends ZipEntry> enumerationEntries = new ZipFile(new File(str2), 1).entries();
                while (enumerationEntries.hasMoreElements()) {
                    Matcher matcher = patternCompile.matcher(enumerationEntries.nextElement().getName());
                    if (matcher.matches()) {
                        hashSet.add(matcher.group(1));
                    }
                }
            } catch (IOException unused) {
            }
        }
        return (String[]) hashSet.toArray(new String[hashSet.size()]);
    }

    /* JADX INFO: renamed from: n */
    public static boolean m9886n(wq0 wq0Var, Editable editable, int i, int i2, boolean z) {
        int iMin;
        if (editable != null && i >= 0 && i2 >= 0) {
            int selectionStart = Selection.getSelectionStart(editable);
            int selectionEnd = Selection.getSelectionEnd(editable);
            if (selectionStart != -1 && selectionEnd != -1 && selectionStart == selectionEnd) {
                if (z) {
                    int iMax = Math.max(i, 0);
                    int length = editable.length();
                    if (selectionStart >= 0 && length >= selectionStart && iMax >= 0) {
                        loop0: while (true) {
                            boolean z2 = false;
                            while (true) {
                                if (iMax == 0) {
                                    break loop0;
                                }
                                selectionStart--;
                                if (selectionStart < 0) {
                                    if (!z2) {
                                        selectionStart = 0;
                                        break loop0;
                                    }
                                    break loop0;
                                }
                                char cCharAt = editable.charAt(selectionStart);
                                if (z2) {
                                    if (Character.isHighSurrogate(cCharAt)) {
                                        iMax--;
                                    }
                                } else if (!Character.isSurrogate(cCharAt)) {
                                    iMax--;
                                } else if (!Character.isHighSurrogate(cCharAt)) {
                                    z2 = true;
                                }
                                selectionStart = -1;
                                break loop0;
                            }
                        }
                    }
                    selectionStart = -1;
                    break loop0;
                    int iMax2 = Math.max(i2, 0);
                    iMin = editable.length();
                    if (selectionEnd >= 0 && iMin >= selectionEnd && iMax2 >= 0) {
                        loop2: while (true) {
                            boolean z3 = false;
                            while (true) {
                                if (iMax2 != 0) {
                                    if (selectionEnd >= iMin) {
                                        if (!z3) {
                                            break loop2;
                                        }
                                        break loop2;
                                    }
                                    char cCharAt2 = editable.charAt(selectionEnd);
                                    if (z3) {
                                        if (Character.isLowSurrogate(cCharAt2)) {
                                            iMax2--;
                                            selectionEnd++;
                                        }
                                    } else if (!Character.isSurrogate(cCharAt2)) {
                                        iMax2--;
                                        selectionEnd++;
                                    } else if (!Character.isLowSurrogate(cCharAt2)) {
                                        selectionEnd++;
                                        z3 = true;
                                    }
                                    iMin = -1;
                                    break loop2;
                                }
                                iMin = selectionEnd;
                                break loop2;
                            }
                        }
                    }
                    iMin = -1;
                    break loop2;
                    if (selectionStart != -1 && iMin != -1) {
                    }
                } else {
                    selectionStart = Math.max(selectionStart - i, 0);
                    iMin = Math.min(selectionEnd + i2, editable.length());
                }
                vm4[] vm4VarArr = (vm4[]) editable.getSpans(selectionStart, iMin, vm4.class);
                if (vm4VarArr != null && vm4VarArr.length > 0) {
                    for (vm4 vm4Var : vm4VarArr) {
                        int spanStart = editable.getSpanStart(vm4Var);
                        int spanEnd = editable.getSpanEnd(vm4Var);
                        selectionStart = Math.min(spanStart, selectionStart);
                        iMin = Math.max(spanEnd, iMin);
                    }
                    int iMax3 = Math.max(selectionStart, 0);
                    int iMin2 = Math.min(iMin, editable.length());
                    wq0Var.beginBatchEdit();
                    editable.delete(iMax3, iMin2);
                    wq0Var.endBatchEdit();
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: o */
    public static String[] m9887o(Context context) {
        ApplicationInfo applicationInfo = context.getApplicationInfo();
        String[] strArr = applicationInfo.splitSourceDirs;
        if (strArr == null || strArr.length == 0) {
            return new String[]{applicationInfo.sourceDir};
        }
        String[] strArr2 = new String[strArr.length + 1];
        strArr2[0] = applicationInfo.sourceDir;
        System.arraycopy(strArr, 0, strArr2, 1, strArr.length);
        return strArr2;
    }

    @Override // p000.el2
    /* JADX INFO: renamed from: a */
    public byte[] mo3420a(Object obj) {
        switch (this.f15612a) {
            case 4:
                byte[] bytes = ((String) obj).getBytes(AbstractC2582ny.f11452b);
                int i = 0;
                while (i < bytes.length) {
                    byte b = bytes[i];
                    if (b < 32 || b >= 126 || b == 37) {
                        byte[] bArr = new byte[((bytes.length - i) * 3) + i];
                        if (i != 0) {
                            System.arraycopy(bytes, 0, bArr, 0, i);
                        }
                        int i2 = i;
                        while (i < bytes.length) {
                            byte b2 = bytes[i];
                            if (b2 < 32 || b2 >= 126 || b2 == 37) {
                                bArr[i2] = 37;
                                byte[] bArr2 = f15608e;
                                bArr[i2 + 1] = bArr2[(b2 >> 4) & 15];
                                bArr[i2 + 2] = bArr2[b2 & 15];
                                i2 += 3;
                            } else {
                                bArr[i2] = b2;
                                i2++;
                            }
                            i++;
                        }
                        return Arrays.copyOf(bArr, i2);
                    }
                    i++;
                }
                return bytes;
            case 17:
                return (byte[]) obj;
            default:
                return ((j64) obj).f8230a.f7011b;
        }
    }

    @Override // p000.mm1
    /* JADX INFO: renamed from: b */
    public yc2 mo3661b(String str) {
        return gr2.f6092a;
    }

    /* JADX INFO: renamed from: c */
    public boolean m9888c(int i) {
        return 4 <= i || Log.isLoggable("FirebaseCrashlytics", i);
    }

    @Override // p000.InterfaceC1286cu
    public byte[] copyFrom(byte[] bArr, int i, int i2) {
        return Arrays.copyOfRange(bArr, i, i2 + i);
    }

    @Override // p000.el2
    /* JADX INFO: renamed from: d */
    public Object mo3421d(byte[] bArr) {
        int i;
        byte b;
        char c = 0;
        switch (this.f15612a) {
            case 4:
                for (int i2 = 0; i2 < bArr.length; i2++) {
                    byte b2 = bArr[i2];
                    if (b2 < 32 || b2 >= 126 || (b2 == 37 && i2 + 2 < bArr.length)) {
                        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(bArr.length);
                        int i3 = 0;
                        while (i3 < bArr.length) {
                            if (bArr[i3] == 37 && i3 + 2 < bArr.length) {
                                try {
                                    byteBufferAllocate.put((byte) Integer.parseInt(new String(bArr, i3 + 1, 2, AbstractC2582ny.f11451a), 16));
                                    i3 += 3;
                                } catch (NumberFormatException unused) {
                                    byteBufferAllocate.put(bArr[i3]);
                                    i3++;
                                }
                            }
                            byteBufferAllocate.put(bArr[i3]);
                            i3++;
                        }
                        return new String(byteBufferAllocate.array(), 0, byteBufferAllocate.position(), AbstractC2582ny.f11452b);
                    }
                }
                return new String(bArr, 0);
            case 17:
                return bArr;
            default:
                if (bArr.length == 1 && bArr[0] == 48) {
                    return j64.f8217e;
                }
                int length = bArr.length;
                if (length != 1) {
                    if (length == 2 && (b = bArr[0]) >= 48 && b <= 57) {
                        i = (b - 48) * 10;
                        c = 1;
                    }
                    return j64.f8219g.m6334h("Unknown code ".concat(new String(bArr, AbstractC2582ny.f11451a)));
                }
                i = 0;
                byte b3 = bArr[c];
                if (b3 >= 48 && b3 <= 57) {
                    int i4 = (b3 - 48) + i;
                    List list = j64.f8216d;
                    if (i4 < list.size()) {
                        return (j64) list.get(i4);
                    }
                }
                return j64.f8219g.m6334h("Unknown code ".concat(new String(bArr, AbstractC2582ny.f11451a)));
        }
    }

    @Override // p000.t50
    /* JADX INFO: renamed from: e */
    public int mo6384e(AbstractC0004a2 abstractC0004a2, int i, Object obj, int i2) {
        switch (this.f15612a) {
            case 10:
                return abstractC0004a2.mo112S();
            default:
                abstractC0004a2.mo120z((OutputStream) obj, i);
                return 0;
        }
    }

    @Override // p000.qg3
    /* JADX INFO: renamed from: f */
    public void mo6385f() {
        Log.d("ProfileInstaller", "DIAGNOSTIC_PROFILE_IS_COMPRESSED");
    }

    @Override // p000.qg3
    /* JADX INFO: renamed from: g */
    public void mo6386g(int i, Object obj) {
        String str;
        switch (i) {
            case 1:
                str = "RESULT_INSTALL_SUCCESS";
                break;
            case 2:
                str = "RESULT_ALREADY_INSTALLED";
                break;
            case 3:
                str = "RESULT_UNSUPPORTED_ART_VERSION";
                break;
            case 4:
                str = "RESULT_NOT_WRITABLE";
                break;
            case 5:
                str = "RESULT_DESIRED_FORMAT_UNSUPPORTED";
                break;
            case 6:
                str = "RESULT_BASELINE_PROFILE_NOT_FOUND";
                break;
            case 7:
                str = "RESULT_IO_EXCEPTION";
                break;
            case 8:
                str = "RESULT_PARSE_EXCEPTION";
                break;
            case 9:
            default:
                str = "";
                break;
            case 10:
                str = "RESULT_INSTALL_SKIP_FILE_SUCCESS";
                break;
            case 11:
                str = "RESULT_DELETE_SKIP_FILE_SUCCESS";
                break;
        }
        if (i == 6 || i == 7 || i == 8) {
            Log.e("ProfileInstaller", str, (Throwable) obj);
        } else {
            Log.d("ProfileInstaller", str);
        }
    }

    /* JADX INFO: renamed from: j */
    public void m9889j(String str) {
        if (m9888c(3)) {
            Log.d("FirebaseCrashlytics", str, null);
        }
    }

    @Override // p000.h50
    /* JADX INFO: renamed from: p */
    public Object mo146p(mj4 mj4Var) {
        Object objMo3310c = mj4Var.mo3310c(new mj3(yn4.class, Executor.class));
        objMo3310c.getClass();
        return lh0.m7238u((Executor) objMo3310c);
    }

    /* JADX INFO: renamed from: q */
    public void m9890q(String str) {
        if (m9888c(2)) {
            Log.v("FirebaseCrashlytics", str, null);
        }
    }

    /* JADX INFO: renamed from: r */
    public void m9891r(String str, Exception exc) {
        if (m9888c(5)) {
            Log.w("FirebaseCrashlytics", str, exc);
        }
    }

    public String toString() {
        switch (this.f15612a) {
            case 19:
                return "internal:health-check-consumer-listener";
            default:
                return super.toString();
        }
    }

    @Override // p000.ib5
    public boolean zzb(Class cls) {
        return aa5.class.isAssignableFrom(cls);
    }

    @Override // p000.ib5
    public wb5 zzc(Class cls) {
        if (!aa5.class.isAssignableFrom(cls)) {
            C0522cg.m1952l("Unsupported message type: ".concat(cls.getName()));
            return null;
        }
        try {
            return (wb5) aa5.m271n(cls.asSubclass(aa5.class)).mo285s(3);
        } catch (Exception e) {
            xh2.m11308n("Unable to get message info for ".concat(cls.getName()), e);
            return null;
        }
    }

    @Override // p000.wa0
    /* JADX INFO: renamed from: h */
    public Object mo6873h(va0 va0Var) throws va0 {
        throw va0Var;
    }
}
