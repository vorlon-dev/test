package p000;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.net.Uri;
import android.util.Log;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class pm4 extends u30 {

    /* JADX INFO: renamed from: W */
    public static final Class f13533W;

    /* JADX INFO: renamed from: X */
    public static final Constructor f13534X;

    /* JADX INFO: renamed from: Y */
    public static final Method f13535Y;

    /* JADX INFO: renamed from: Z */
    public static final Method f13536Z;

    static {
        Class<?> cls;
        Method method;
        Method method2;
        Constructor<?> constructor = null;
        try {
            cls = Class.forName("android.graphics.FontFamily");
            Constructor<?> constructor2 = cls.getConstructor(null);
            Class cls2 = Integer.TYPE;
            method2 = cls.getMethod("addFontWeightStyle", ByteBuffer.class, cls2, List.class, cls2, Boolean.TYPE);
            method = Typeface.class.getMethod("createFromFamiliesWithDefault", Array.newInstance(cls, 1).getClass());
            constructor = constructor2;
        } catch (ClassNotFoundException | NoSuchMethodException e) {
            Log.e("TypefaceCompatApi24Impl", e.getClass().getName(), e);
            cls = null;
            method = null;
            method2 = null;
        }
        f13534X = constructor;
        f13533W = cls;
        f13535Y = method2;
        f13536Z = method;
    }

    /* JADX INFO: renamed from: A0 */
    public static boolean m8916A0(Object obj, ByteBuffer byteBuffer, int i, int i2, boolean z) {
        try {
            return ((Boolean) f13535Y.invoke(obj, byteBuffer, Integer.valueOf(i), null, Integer.valueOf(i2), Boolean.valueOf(z))).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: B0 */
    public static Typeface m8917B0(Object obj) {
        try {
            Object objNewInstance = Array.newInstance((Class<?>) f13533W, 1);
            Array.set(objNewInstance, 0, obj);
            return (Typeface) f13536Z.invoke(null, objNewInstance);
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return null;
        }
    }

    @Override // p000.u30
    /* JADX INFO: renamed from: r */
    public final Typeface mo8548r(Context context, n51 n51Var, Resources resources, int i) throws IllegalAccessException, InstantiationException, InvocationTargetException {
        Object objNewInstance;
        MappedByteBuffer map;
        try {
            objNewInstance = f13534X.newInstance(null);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
            objNewInstance = null;
        }
        if (objNewInstance != null) {
            for (o51 o51Var : n51Var.f10976a) {
                int i2 = o51Var.f11606f;
                File fileM8052G = AbstractC2606oe.m8052G(context);
                if (fileM8052G != null) {
                    try {
                        if (AbstractC2606oe.m8101q(fileM8052G, resources, i2)) {
                            try {
                                FileInputStream fileInputStream = new FileInputStream(fileM8052G);
                                try {
                                    FileChannel channel = fileInputStream.getChannel();
                                    map = channel.map(FileChannel.MapMode.READ_ONLY, 0L, channel.size());
                                    fileInputStream.close();
                                    fileM8052G.delete();
                                } catch (Throwable th) {
                                    try {
                                        fileInputStream.close();
                                    } catch (Throwable th2) {
                                        th.addSuppressed(th2);
                                    }
                                    throw th;
                                }
                            } catch (IOException unused2) {
                                map = null;
                            }
                        } else {
                            fileM8052G.delete();
                        }
                        if (map != null && m8916A0(objNewInstance, map, o51Var.f11605e, o51Var.f11602b, o51Var.f11603c)) {
                        }
                    } catch (Throwable th3) {
                        fileM8052G.delete();
                        throw th3;
                    }
                }
                map = null;
                if (map != null) {
                }
            }
            return m8917B0(objNewInstance);
        }
        return null;
    }

    @Override // p000.u30
    /* JADX INFO: renamed from: s */
    public final Typeface mo8549s(Context context, q51[] q51VarArr, int i) {
        Object objNewInstance;
        try {
            objNewInstance = f13534X.newInstance(null);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
            objNewInstance = null;
        }
        if (objNewInstance != null) {
            w24 w24Var = new w24(0);
            for (q51 q51Var : q51VarArr) {
                Uri uri = q51Var.f13851a;
                ByteBuffer byteBufferM8061P = (ByteBuffer) w24Var.get(uri);
                if (byteBufferM8061P == null) {
                    byteBufferM8061P = AbstractC2606oe.m8061P(context, uri);
                    w24Var.put(uri, byteBufferM8061P);
                }
                if (byteBufferM8061P != null && m8916A0(objNewInstance, byteBufferM8061P, q51Var.f13852b, q51Var.f13853c, q51Var.f13854d)) {
                }
            }
            Typeface typefaceM8917B0 = m8917B0(objNewInstance);
            if (typefaceM8917B0 != null) {
                return Typeface.create(typefaceM8917B0, i);
            }
        }
        return null;
    }
}
