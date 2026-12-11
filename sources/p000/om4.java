package p000;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.ParcelFileDescriptor;
import android.system.ErrnoException;
import android.system.Os;
import android.system.OsConstants;
import android.util.Log;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public class om4 extends u30 {

    /* JADX INFO: renamed from: W */
    public static Class f12783W = null;

    /* JADX INFO: renamed from: X */
    public static Constructor f12784X = null;

    /* JADX INFO: renamed from: Y */
    public static Method f12785Y = null;

    /* JADX INFO: renamed from: Z */
    public static Method f12786Z = null;

    /* JADX INFO: renamed from: a0 */
    public static boolean f12787a0 = false;

    /* JADX INFO: renamed from: A0 */
    public static boolean m8546A0(int i, String str, Object obj, boolean z) throws NoSuchMethodException {
        m8547B0();
        try {
            return ((Boolean) f12785Y.invoke(obj, str, Integer.valueOf(i), Boolean.valueOf(z))).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException e) {
            qg1.m9205m(e);
            return false;
        }
    }

    /* JADX INFO: renamed from: B0 */
    public static void m8547B0() throws NoSuchMethodException {
        Method method;
        Class<?> cls;
        Method method2;
        if (f12787a0) {
            return;
        }
        f12787a0 = true;
        Constructor<?> constructor = null;
        try {
            cls = Class.forName("android.graphics.FontFamily");
            Constructor<?> constructor2 = cls.getConstructor(null);
            method2 = cls.getMethod("addFontWeightStyle", String.class, Integer.TYPE, Boolean.TYPE);
            method = Typeface.class.getMethod("createFromFamiliesWithDefault", Array.newInstance(cls, 1).getClass());
            constructor = constructor2;
        } catch (ClassNotFoundException | NoSuchMethodException e) {
            Log.e("TypefaceCompatApi21Impl", e.getClass().getName(), e);
            method = null;
            cls = null;
            method2 = null;
        }
        f12784X = constructor;
        f12783W = cls;
        f12785Y = method2;
        f12786Z = method;
    }

    @Override // p000.u30
    /* JADX INFO: renamed from: r */
    public Typeface mo8548r(Context context, n51 n51Var, Resources resources, int i) throws NoSuchMethodException {
        m8547B0();
        try {
            Object objNewInstance = f12784X.newInstance(null);
            for (o51 o51Var : n51Var.f10976a) {
                File fileM8052G = AbstractC2606oe.m8052G(context);
                if (fileM8052G == null) {
                    return null;
                }
                try {
                    if (!AbstractC2606oe.m8101q(fileM8052G, resources, o51Var.f11606f)) {
                        return null;
                    }
                    if (!m8546A0(o51Var.f11602b, fileM8052G.getPath(), objNewInstance, o51Var.f11603c)) {
                        return null;
                    }
                    fileM8052G.delete();
                } catch (RuntimeException unused) {
                    return null;
                } finally {
                    fileM8052G.delete();
                }
            }
            m8547B0();
            try {
                Object objNewInstance2 = Array.newInstance((Class<?>) f12783W, 1);
                Array.set(objNewInstance2, 0, objNewInstance);
                return (Typeface) f12786Z.invoke(null, objNewInstance2);
            } catch (IllegalAccessException | InvocationTargetException e) {
                qg1.m9205m(e);
                return null;
            }
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException e2) {
            qg1.m9205m(e2);
            return null;
        }
    }

    @Override // p000.u30
    /* JADX INFO: renamed from: s */
    public Typeface mo8549s(Context context, q51[] q51VarArr, int i) {
        File file;
        Typeface typefaceCreateFromFile;
        if (q51VarArr.length >= 1) {
            try {
                ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = context.getContentResolver().openFileDescriptor(u30.m10308x(q51VarArr, i).f13851a, "r", null);
                if (parcelFileDescriptorOpenFileDescriptor != null) {
                    try {
                        try {
                            String str = Os.readlink("/proc/self/fd/" + parcelFileDescriptorOpenFileDescriptor.getFd());
                            file = OsConstants.S_ISREG(Os.stat(str).st_mode) ? new File(str) : null;
                        } catch (Throwable th) {
                            try {
                                parcelFileDescriptorOpenFileDescriptor.close();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                            throw th;
                        }
                    } catch (ErrnoException unused) {
                    }
                    if (file != null && file.canRead()) {
                        Typeface typefaceCreateFromFile2 = Typeface.createFromFile(file);
                        parcelFileDescriptorOpenFileDescriptor.close();
                        return typefaceCreateFromFile2;
                    }
                    FileInputStream fileInputStream = new FileInputStream(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor());
                    try {
                        File fileM8052G = AbstractC2606oe.m8052G(context);
                        if (fileM8052G == null) {
                            typefaceCreateFromFile = null;
                        } else {
                            try {
                                if (AbstractC2606oe.m8102r(fileM8052G, fileInputStream)) {
                                    typefaceCreateFromFile = Typeface.createFromFile(fileM8052G.getPath());
                                    fileM8052G.delete();
                                } else {
                                    fileM8052G.delete();
                                    typefaceCreateFromFile = null;
                                }
                            } catch (RuntimeException unused2) {
                            } catch (Throwable th3) {
                                fileM8052G.delete();
                                throw th3;
                            }
                        }
                        fileInputStream.close();
                        parcelFileDescriptorOpenFileDescriptor.close();
                        return typefaceCreateFromFile;
                    } catch (Throwable th4) {
                        try {
                            fileInputStream.close();
                        } catch (Throwable th5) {
                            th4.addSuppressed(th5);
                        }
                        throw th4;
                    }
                }
                if (parcelFileDescriptorOpenFileDescriptor != null) {
                    parcelFileDescriptorOpenFileDescriptor.close();
                    return null;
                }
            } catch (IOException unused3) {
            }
        }
        return null;
    }
}
