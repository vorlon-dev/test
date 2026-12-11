package p000;

import java.io.Serializable;
import java.lang.annotation.Annotation;
import java.lang.reflect.GenericDeclaration;
import java.lang.reflect.Method;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: cv */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC1287cv implements c42, Serializable, h52 {
    public static final Object NO_RECEIVER = C0495bv.f1761a;
    private final boolean isTopLevel;
    private final String name;
    private final Class owner;
    protected final Object receiver;
    private transient c42 reflected;
    private final String signature;

    public AbstractC1287cv(Object obj, Class cls, String str, String str2, boolean z) {
        this.receiver = obj;
        this.owner = cls;
        this.name = str;
        this.signature = str2;
        this.isTopLevel = z;
    }

    @Override // p000.c42
    public Object call(Object... objArr) {
        return getReflected().call(objArr);
    }

    @Override // p000.c42
    public Object callBy(Map map) {
        return getReflected().callBy(map);
    }

    public c42 compute() {
        c42 c42Var = this.reflected;
        if (c42Var != null) {
            return c42Var;
        }
        c42 c42VarComputeReflected = computeReflected();
        this.reflected = c42VarComputeReflected;
        return c42VarComputeReflected;
    }

    public abstract c42 computeReflected();

    @Override // p000.h52
    public GenericDeclaration findJavaDeclaration() {
        f42 owner = getOwner();
        String signature = getSignature();
        signature.getClass();
        if (!(owner instanceof InterfaceC0451az)) {
            return null;
        }
        String strM7970C1 = o74.m7970C1(signature, '(');
        if (strM7970C1.equals("<init>")) {
            throw new UnsupportedOperationException("Generic Java constructors are not supported: " + owner + '/' + signature);
        }
        Method[] declaredMethods = ((InterfaceC0451az) owner).mo1298c().getDeclaredMethods();
        declaredMethods.getClass();
        for (Method method : declaredMethods) {
            if (nz1.m7903b(method.getName(), strM7970C1)) {
                StringBuilder sb = new StringBuilder();
                sb.append(method.getName());
                sb.append("(");
                Class<?>[] parameterTypes = method.getParameterTypes();
                parameterTypes.getClass();
                for (Class<?> cls : parameterTypes) {
                    cls.getClass();
                    yk3.m11642c(sb, cls);
                }
                sb.append(")");
                Class<?> returnType = method.getReturnType();
                returnType.getClass();
                yk3.m11642c(sb, returnType);
                if (sb.toString().equals(signature)) {
                    return method;
                }
            }
        }
        return null;
    }

    @Override // p000.b42
    public List<Annotation> getAnnotations() {
        return getReflected().getAnnotations();
    }

    public Object getBoundReceiver() {
        return this.receiver;
    }

    @Override // p000.c42
    public String getName() {
        return this.name;
    }

    public f42 getOwner() {
        Class cls = this.owner;
        if (cls == null) {
            return null;
        }
        if (!this.isTopLevel) {
            return fm3.m3701a(cls);
        }
        fm3.f5138a.getClass();
        return new z83(cls);
    }

    @Override // p000.c42
    public List<Object> getParameters() {
        return getReflected().getParameters();
    }

    public abstract c42 getReflected();

    @Override // p000.c42
    public s42 getReturnType() {
        return getReflected().getReturnType();
    }

    public String getSignature() {
        return this.signature;
    }

    @Override // p000.c42
    public List<km4> getTypeParameters() {
        return getReflected().getTypeParameters();
    }

    @Override // p000.c42
    public y42 getVisibility() {
        return getReflected().getVisibility();
    }

    @Override // p000.c42
    public boolean isAbstract() {
        return getReflected().isAbstract();
    }

    @Override // p000.c42
    public boolean isFinal() {
        return getReflected().isFinal();
    }

    @Override // p000.c42
    public boolean isOpen() {
        return getReflected().isOpen();
    }

    @Override // p000.c42
    public boolean isSuspend() {
        return getReflected().isSuspend();
    }
}
