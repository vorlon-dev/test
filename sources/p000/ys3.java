package p000;

import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import androidx.window.extensions.core.util.function.Consumer;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class ys3 extends o52 implements l91 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f19987a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ zs3 f19988b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ys3(zs3 zs3Var, int i) {
        super(0);
        this.f19987a = i;
        this.f19988b = zs3Var;
    }

    @Override // p000.l91
    public final Object invoke() throws NoSuchMethodException, ClassNotFoundException {
        int i = this.f19987a;
        Class<?> cls = null;
        boolean z = false;
        zs3 zs3Var = this.f19988b;
        switch (i) {
            case 0:
                Class<?> clsLoadClass = zs3Var.f20727a.loadClass("androidx.window.extensions.layout.FoldingFeature");
                clsLoadClass.getClass();
                Method method = clsLoadClass.getMethod("getBounds", null);
                Method method2 = clsLoadClass.getMethod("getType", null);
                Method method3 = clsLoadClass.getMethod("getState", null);
                method.getClass();
                if (method.getReturnType().equals(lh0.m7202A(fm3.m3701a(Rect.class))) && Modifier.isPublic(method.getModifiers())) {
                    method2.getClass();
                    Class cls2 = Integer.TYPE;
                    if (method2.getReturnType().equals(lh0.m7202A(fm3.m3701a(cls2))) && Modifier.isPublic(method2.getModifiers())) {
                        method3.getClass();
                        if (method3.getReturnType().equals(lh0.m7202A(fm3.m3701a(cls2))) && Modifier.isPublic(method3.getModifiers())) {
                            z = true;
                        }
                    }
                }
                return Boolean.valueOf(z);
            case 1:
                try {
                    Class<?> clsLoadClass2 = zs3Var.f20728b.f13912a.loadClass("java.util.function.Consumer");
                    clsLoadClass2.getClass();
                    cls = clsLoadClass2;
                } catch (ClassNotFoundException unused) {
                }
                if (cls == null) {
                    return Boolean.FALSE;
                }
                Class<?> clsLoadClass3 = zs3Var.f20727a.loadClass("androidx.window.extensions.layout.WindowLayoutComponent");
                clsLoadClass3.getClass();
                Method method4 = clsLoadClass3.getMethod("addWindowLayoutInfoListener", Activity.class, cls);
                Method method5 = clsLoadClass3.getMethod("removeWindowLayoutInfoListener", cls);
                method4.getClass();
                if (Modifier.isPublic(method4.getModifiers())) {
                    method5.getClass();
                    if (Modifier.isPublic(method5.getModifiers())) {
                        z = true;
                    }
                }
                return Boolean.valueOf(z);
            case 2:
                Class<?> clsLoadClass4 = zs3Var.f20727a.loadClass("androidx.window.extensions.layout.WindowLayoutComponent");
                clsLoadClass4.getClass();
                Method method6 = clsLoadClass4.getMethod("addWindowLayoutInfoListener", Context.class, Consumer.class);
                Method method7 = clsLoadClass4.getMethod("removeWindowLayoutInfoListener", Consumer.class);
                method6.getClass();
                if (Modifier.isPublic(method6.getModifiers())) {
                    method7.getClass();
                    if (Modifier.isPublic(method7.getModifiers())) {
                        z = true;
                    }
                }
                return Boolean.valueOf(z);
            default:
                Class<?> clsLoadClass5 = zs3Var.f20729c.f13912a.loadClass("androidx.window.extensions.WindowExtensions");
                clsLoadClass5.getClass();
                Method method8 = clsLoadClass5.getMethod("getWindowLayoutComponent", null);
                Class<?> clsLoadClass6 = zs3Var.f20727a.loadClass("androidx.window.extensions.layout.WindowLayoutComponent");
                clsLoadClass6.getClass();
                method8.getClass();
                if (Modifier.isPublic(method8.getModifiers()) && method8.getReturnType().equals(clsLoadClass6)) {
                    z = true;
                }
                return Boolean.valueOf(z);
        }
    }
}
