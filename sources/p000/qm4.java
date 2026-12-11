package p000;

import android.content.Context;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.fonts.FontVariationAxis;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public class qm4 extends om4 {

    /* JADX INFO: renamed from: b0 */
    public final Class f14244b0;

    /* JADX INFO: renamed from: c0 */
    public final Constructor f14245c0;

    /* JADX INFO: renamed from: d0 */
    public final Method f14246d0;

    /* JADX INFO: renamed from: e0 */
    public final Method f14247e0;

    /* JADX INFO: renamed from: f0 */
    public final Method f14248f0;

    /* JADX INFO: renamed from: g0 */
    public final Method f14249g0;

    /* JADX INFO: renamed from: h0 */
    public final Method f14250h0;

    public qm4() throws NoSuchMethodException {
        Method methodMo9298G0;
        Constructor<?> constructor;
        Method methodM9294F0;
        Method method;
        Method method2;
        Method method3;
        Class<?> cls = null;
        try {
            Class<?> cls2 = Class.forName("android.graphics.FontFamily");
            constructor = cls2.getConstructor(null);
            methodM9294F0 = m9294F0(cls2);
            Class cls3 = Integer.TYPE;
            method = cls2.getMethod("addFontFromBuffer", ByteBuffer.class, cls3, FontVariationAxis[].class, cls3, cls3);
            method2 = cls2.getMethod("freeze", null);
            method3 = cls2.getMethod("abortCreation", null);
            methodMo9298G0 = mo9298G0(cls2);
            cls = cls2;
        } catch (ClassNotFoundException | NoSuchMethodException e) {
            Log.e("TypefaceCompatApi26Impl", "Unable to collect necessary methods for class ".concat(e.getClass().getName()), e);
            methodMo9298G0 = null;
            constructor = null;
            methodM9294F0 = null;
            method = null;
            method2 = null;
            method3 = null;
        }
        this.f14244b0 = cls;
        this.f14245c0 = constructor;
        this.f14246d0 = methodM9294F0;
        this.f14247e0 = method;
        this.f14248f0 = method2;
        this.f14249g0 = method3;
        this.f14250h0 = methodMo9298G0;
    }

    /* JADX INFO: renamed from: F0 */
    public static Method m9294F0(Class cls) {
        Class cls2 = Boolean.TYPE;
        Class cls3 = Integer.TYPE;
        return cls.getMethod("addFontFromAssetManager", AssetManager.class, String.class, cls3, cls2, cls3, cls3, cls3, FontVariationAxis[].class);
    }

    /* JADX INFO: renamed from: C0 */
    public final boolean m9295C0(Context context, Object obj, String str, int i, int i2, int i3, FontVariationAxis[] fontVariationAxisArr) {
        try {
            return ((Boolean) this.f14246d0.invoke(obj, context.getAssets(), str, 0, Boolean.FALSE, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), fontVariationAxisArr)).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: D0 */
    public Typeface mo9296D0(Object obj) {
        try {
            Object objNewInstance = Array.newInstance((Class<?>) this.f14244b0, 1);
            Array.set(objNewInstance, 0, obj);
            return (Typeface) this.f14250h0.invoke(null, objNewInstance, -1, -1);
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: E0 */
    public final boolean m9297E0(Object obj) {
        try {
            return ((Boolean) this.f14248f0.invoke(obj, null)).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: G0 */
    public Method mo9298G0(Class cls) throws NoSuchMethodException {
        Class<?> cls2 = Array.newInstance((Class<?>) cls, 1).getClass();
        Class cls3 = Integer.TYPE;
        Method declaredMethod = Typeface.class.getDeclaredMethod("createFromFamiliesWithDefault", cls2, cls3, cls3);
        declaredMethod.setAccessible(true);
        return declaredMethod;
    }

    @Override // p000.om4, p000.u30
    /* JADX INFO: renamed from: r */
    public final Typeface mo8548r(Context context, n51 n51Var, Resources resources, int i) throws IllegalAccessException, InstantiationException, InvocationTargetException {
        Object objNewInstance;
        Method method = this.f14246d0;
        if (method == null) {
            Log.w("TypefaceCompatApi26Impl", "Unable to collect necessary private methods. Fallback to legacy implementation.");
        }
        if (method == null) {
            return super.mo8548r(context, n51Var, resources, i);
        }
        try {
            objNewInstance = this.f14245c0.newInstance(null);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
            objNewInstance = null;
        }
        if (objNewInstance != null) {
            o51[] o51VarArr = n51Var.f10976a;
            int length = o51VarArr.length;
            int i2 = 0;
            while (i2 < length) {
                o51 o51Var = o51VarArr[i2];
                String str = o51Var.f11601a;
                int i3 = o51Var.f11605e;
                int i4 = o51Var.f11602b;
                boolean z = o51Var.f11603c;
                FontVariationAxis[] fontVariationAxisArrFromFontVariationSettings = FontVariationAxis.fromFontVariationSettings(o51Var.f11604d);
                qm4 qm4Var = this;
                Context context2 = context;
                if (qm4Var.m9295C0(context2, objNewInstance, str, i3, i4, z ? 1 : 0, fontVariationAxisArrFromFontVariationSettings)) {
                    i2++;
                    this = qm4Var;
                    context = context2;
                } else {
                    try {
                        qm4Var.f14249g0.invoke(objNewInstance, null);
                    } catch (IllegalAccessException | InvocationTargetException unused2) {
                    }
                }
            }
            qm4 qm4Var2 = this;
            if (qm4Var2.m9297E0(objNewInstance)) {
                return qm4Var2.mo9296D0(objNewInstance);
            }
        }
        return null;
    }

    @Override // p000.om4, p000.u30
    /* JADX INFO: renamed from: s */
    public final Typeface mo8549s(Context context, q51[] q51VarArr, int i) throws IOException {
        Object objNewInstance;
        Typeface typefaceMo9296D0;
        boolean zBooleanValue;
        if (q51VarArr.length >= 1) {
            Method method = this.f14246d0;
            if (method == null) {
                Log.w("TypefaceCompatApi26Impl", "Unable to collect necessary private methods. Fallback to legacy implementation.");
            }
            try {
                if (method != null) {
                    HashMap map = new HashMap();
                    for (q51 q51Var : q51VarArr) {
                        if (q51Var.f13856f == 0) {
                            Uri uri = q51Var.f13851a;
                            if (!map.containsKey(uri)) {
                                map.put(uri, AbstractC2606oe.m8061P(context, uri));
                            }
                        }
                    }
                    Map mapUnmodifiableMap = Collections.unmodifiableMap(map);
                    try {
                        objNewInstance = this.f14245c0.newInstance(null);
                    } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
                        objNewInstance = null;
                    }
                    if (objNewInstance != null) {
                        int length = q51VarArr.length;
                        int i2 = 0;
                        boolean z = false;
                        while (true) {
                            Method method2 = this.f14249g0;
                            if (i2 >= length) {
                                if (!z) {
                                    method2.invoke(objNewInstance, null);
                                    break;
                                }
                                if (!m9297E0(objNewInstance) || (typefaceMo9296D0 = mo9296D0(objNewInstance)) == null) {
                                    break;
                                    break;
                                }
                                return Typeface.create(typefaceMo9296D0, i);
                            }
                            q51 q51Var2 = q51VarArr[i2];
                            ByteBuffer byteBuffer = (ByteBuffer) mapUnmodifiableMap.get(q51Var2.f13851a);
                            if (byteBuffer != null) {
                                try {
                                    zBooleanValue = ((Boolean) this.f14247e0.invoke(objNewInstance, byteBuffer, Integer.valueOf(q51Var2.f13852b), null, Integer.valueOf(q51Var2.f13853c), Integer.valueOf(q51Var2.f13854d ? 1 : 0))).booleanValue();
                                } catch (IllegalAccessException | InvocationTargetException unused2) {
                                    zBooleanValue = false;
                                }
                                if (!zBooleanValue) {
                                    method2.invoke(objNewInstance, null);
                                    break;
                                }
                                z = true;
                            }
                            i2++;
                            z = z;
                        }
                    }
                } else {
                    q51 q51VarM10308x = u30.m10308x(q51VarArr, i);
                    ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = context.getContentResolver().openFileDescriptor(q51VarM10308x.f13851a, "r", null);
                    if (parcelFileDescriptorOpenFileDescriptor != null) {
                        try {
                            Typeface typefaceBuild = new Typeface.Builder(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor()).setWeight(q51VarM10308x.f13853c).setItalic(q51VarM10308x.f13854d).build();
                            parcelFileDescriptorOpenFileDescriptor.close();
                            return typefaceBuild;
                        } catch (Throwable th) {
                            try {
                                parcelFileDescriptorOpenFileDescriptor.close();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                            throw th;
                        }
                    }
                    if (parcelFileDescriptorOpenFileDescriptor != null) {
                        parcelFileDescriptorOpenFileDescriptor.close();
                        return null;
                    }
                }
            } catch (IOException | IllegalAccessException | InvocationTargetException unused3) {
            }
        }
        return null;
    }

    @Override // p000.u30
    /* JADX INFO: renamed from: u */
    public final Typeface mo9299u(Context context, Resources resources, int i, String str, int i2) throws IllegalAccessException, InstantiationException, InvocationTargetException {
        Object objNewInstance;
        Method method = this.f14246d0;
        if (method == null) {
            Log.w("TypefaceCompatApi26Impl", "Unable to collect necessary private methods. Fallback to legacy implementation.");
        }
        if (method == null) {
            return super.mo9299u(context, resources, i, str, i2);
        }
        try {
            objNewInstance = this.f14245c0.newInstance(null);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
            objNewInstance = null;
        }
        if (objNewInstance != null) {
            if (!m9295C0(context, objNewInstance, str, 0, -1, -1, null)) {
                try {
                    this.f14249g0.invoke(objNewInstance, null);
                } catch (IllegalAccessException | InvocationTargetException unused2) {
                }
            } else if (m9297E0(objNewInstance)) {
                return mo9296D0(objNewInstance);
            }
        }
        return null;
    }
}
