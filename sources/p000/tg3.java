package p000;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.AssetFileDescriptor;
import android.os.Build;
import java.io.File;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class tg3 {

    /* JADX INFO: renamed from: a */
    public static final uo3 f16104a = new uo3();

    /* JADX INFO: renamed from: b */
    public static final Object f16105b = new Object();

    /* JADX INFO: renamed from: c */
    public static jg1 f16106c = null;

    /* JADX INFO: renamed from: a */
    public static long m10035a(Context context) {
        PackageManager packageManager = context.getApplicationContext().getPackageManager();
        return Build.VERSION.SDK_INT >= 33 ? AbstractC2985x2.m11159f(packageManager, context).lastUpdateTime : packageManager.getPackageInfo(context.getPackageName(), 0).lastUpdateTime;
    }

    /* JADX INFO: renamed from: b */
    public static jg1 m10036b() {
        jg1 jg1Var = new jg1(24);
        f16106c = jg1Var;
        f16104a.m4406j(jg1Var);
        return f16106c;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x00f5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:109:0x00a8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:20:0x002c  */
    /* JADX WARN: Code duplicated, block: B:21:0x002e  */
    /* JADX WARN: Code duplicated, block: B:43:0x006f  */
    /* JADX WARN: Code duplicated, block: B:49:0x0092  */
    /* JADX WARN: Code duplicated, block: B:58:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:67:0x00c3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:68:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:69:0x00c8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:70:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:71:0x00cc A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:72:0x00ce  */
    /* JADX INFO: renamed from: c */
    public static void m10037c(Context context, boolean z) {
        int i;
        boolean z2;
        int i2;
        File file;
        boolean z3;
        File file2;
        long length;
        boolean z4;
        File file3;
        sg3 sg3VarM9840a;
        sg3 sg3Var;
        int i3;
        AssetFileDescriptor assetFileDescriptorOpenFd;
        if (z || f16106c == null) {
            synchronized (f16105b) {
                if (z) {
                    i = 0;
                    assetFileDescriptorOpenFd = context.getAssets().openFd("dexopt/baseline.prof");
                    if (assetFileDescriptorOpenFd.getLength() > 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    assetFileDescriptorOpenFd.close();
                    i2 = Build.VERSION.SDK_INT;
                    if (i2 >= 28) {
                        file = new File(new File("/data/misc/profiles/ref/", context.getPackageName()), "primary.prof");
                        long length2 = file.length();
                        if (file.exists()) {
                            z3 = false;
                        } else {
                            z3 = false;
                        }
                        file2 = new File(new File("/data/misc/profiles/cur/0/", context.getPackageName()), "primary.prof");
                        length = file2.length();
                        if (file2.exists()) {
                            z4 = false;
                        } else {
                            z4 = false;
                        }
                        long jM10035a = m10035a(context);
                        file3 = new File(context.getFilesDir(), "profileInstalled");
                        if (file3.exists()) {
                            sg3VarM9840a = sg3.m9840a(file3);
                        } else {
                            sg3VarM9840a = null;
                        }
                        if (sg3VarM9840a == null) {
                            if (!z2) {
                                i = 327680;
                            } else if (z3) {
                                i = 1;
                            } else if (z4) {
                                i = 2;
                            }
                        } else if (!z2) {
                            i = 327680;
                        } else if (z3) {
                            i = 1;
                        } else if (z4) {
                            i = 2;
                        }
                        if (z) {
                            i = 2;
                        }
                        if (sg3VarM9840a != null) {
                            i = 3;
                        }
                        sg3Var = new sg3(jM10035a, 1, i, length);
                        if (sg3VarM9840a != null) {
                            sg3Var.m9841b(file3);
                        } else {
                            sg3Var.m9841b(file3);
                        }
                        m10036b();
                        return;
                    }
                    m10036b();
                    return;
                }
                if (f16106c != null) {
                    return;
                }
                i = 0;
                try {
                    assetFileDescriptorOpenFd = context.getAssets().openFd("dexopt/baseline.prof");
                    try {
                        if (assetFileDescriptorOpenFd.getLength() > 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        assetFileDescriptorOpenFd.close();
                    } catch (Throwable th) {
                        if (assetFileDescriptorOpenFd == null) {
                            throw th;
                        }
                        try {
                            assetFileDescriptorOpenFd.close();
                            throw th;
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                            throw th;
                        }
                    }
                } catch (IOException unused) {
                    z2 = false;
                }
                i2 = Build.VERSION.SDK_INT;
                if (i2 >= 28 && i2 != 30) {
                    file = new File(new File("/data/misc/profiles/ref/", context.getPackageName()), "primary.prof");
                    long length3 = file.length();
                    if (file.exists() || length3 <= 0) {
                        z3 = false;
                    } else {
                        z3 = true;
                    }
                    file2 = new File(new File("/data/misc/profiles/cur/0/", context.getPackageName()), "primary.prof");
                    length = file2.length();
                    if (file2.exists() || length <= 0) {
                        z4 = false;
                    } else {
                        z4 = true;
                    }
                    try {
                        long jM10035a2 = m10035a(context);
                        file3 = new File(context.getFilesDir(), "profileInstalled");
                        if (file3.exists()) {
                            try {
                                sg3VarM9840a = sg3.m9840a(file3);
                            } catch (IOException unused2) {
                                m10036b();
                                return;
                            }
                        } else {
                            sg3VarM9840a = null;
                        }
                        if (sg3VarM9840a == null && sg3VarM9840a.f15439c == jM10035a2 && (i3 = sg3VarM9840a.f15438b) != 2) {
                            i = i3;
                        } else if (!z2) {
                            i = 327680;
                        } else if (z3) {
                            i = 1;
                        } else if (z4) {
                            i = 2;
                        }
                        if (z && z4 && i != 1) {
                            i = 2;
                        }
                        if (sg3VarM9840a != null && sg3VarM9840a.f15438b == 2 && i == 1 && length3 < sg3VarM9840a.f15440d) {
                            i = 3;
                        }
                        sg3Var = new sg3(jM10035a2, 1, i, length);
                        if (sg3VarM9840a != null || !sg3VarM9840a.equals(sg3Var)) {
                            try {
                                sg3Var.m9841b(file3);
                            } catch (IOException unused3) {
                            }
                        }
                        m10036b();
                        return;
                    } catch (PackageManager.NameNotFoundException unused4) {
                        m10036b();
                        return;
                    }
                }
                m10036b();
                return;
                throw th;
            }
        }
    }
}
