package p000;

import java.lang.reflect.Method;
import java.lang.reflect.Modifier;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class xs3 extends o52 implements l91 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f19156a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ q70 f19157b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ xs3(q70 q70Var, int i) {
        super(0);
        this.f19156a = i;
        this.f19157b = q70Var;
    }

    @Override // p000.l91
    public final Object invoke() throws NoSuchMethodException, ClassNotFoundException {
        int i = this.f19156a;
        q70 q70Var = this.f19157b;
        switch (i) {
            case 0:
                Class<?> clsLoadClass = q70Var.f13912a.loadClass("androidx.window.extensions.WindowExtensionsProvider");
                clsLoadClass.getClass();
                return clsLoadClass;
            default:
                Class<?> clsLoadClass2 = q70Var.f13912a.loadClass("androidx.window.extensions.WindowExtensionsProvider");
                clsLoadClass2.getClass();
                Method declaredMethod = clsLoadClass2.getDeclaredMethod("getWindowExtensions", null);
                Class<?> clsLoadClass3 = q70Var.f13912a.loadClass("androidx.window.extensions.WindowExtensions");
                clsLoadClass3.getClass();
                declaredMethod.getClass();
                return Boolean.valueOf(declaredMethod.getReturnType().equals(clsLoadClass3) && Modifier.isPublic(declaredMethod.getModifiers()));
        }
    }
}
