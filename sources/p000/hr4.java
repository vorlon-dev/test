package p000;

import android.os.Parcel;
import android.os.Parcelable;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class hr4 {

    /* JADX INFO: renamed from: a */
    public final C1478ge f6764a;

    /* JADX INFO: renamed from: b */
    public final C1478ge f6765b;

    /* JADX INFO: renamed from: c */
    public final C1478ge f6766c;

    public hr4(C1478ge c1478ge, C1478ge c1478ge2, C1478ge c1478ge3) {
        this.f6764a = c1478ge;
        this.f6765b = c1478ge2;
        this.f6766c = c1478ge3;
    }

    /* JADX INFO: renamed from: a */
    public abstract ir4 mo4537a();

    /* JADX INFO: renamed from: b */
    public final Class m4538b(Class cls) throws ClassNotFoundException {
        String name = cls.getName();
        C1478ge c1478ge = this.f6766c;
        Class cls2 = (Class) c1478ge.get(name);
        if (cls2 != null) {
            return cls2;
        }
        Class<?> cls3 = Class.forName(cls.getPackage().getName() + "." + cls.getSimpleName() + "Parcelizer", false, cls.getClassLoader());
        c1478ge.put(cls.getName(), cls3);
        return cls3;
    }

    /* JADX INFO: renamed from: c */
    public final Method m4539c(String str) throws NoSuchMethodException {
        C1478ge c1478ge = this.f6764a;
        Method method = (Method) c1478ge.get(str);
        if (method != null) {
            return method;
        }
        System.currentTimeMillis();
        Method declaredMethod = Class.forName(str, true, hr4.class.getClassLoader()).getDeclaredMethod("read", hr4.class);
        c1478ge.put(str, declaredMethod);
        return declaredMethod;
    }

    /* JADX INFO: renamed from: d */
    public final Method m4540d(Class cls) throws NoSuchMethodException, ClassNotFoundException {
        String name = cls.getName();
        C1478ge c1478ge = this.f6765b;
        Method method = (Method) c1478ge.get(name);
        if (method != null) {
            return method;
        }
        Class clsM4538b = m4538b(cls);
        System.currentTimeMillis();
        Method declaredMethod = clsM4538b.getDeclaredMethod("write", cls, hr4.class);
        c1478ge.put(cls.getName(), declaredMethod);
        return declaredMethod;
    }

    /* JADX INFO: renamed from: e */
    public abstract boolean mo4541e(int i);

    /* JADX INFO: renamed from: f */
    public final int m4542f(int i, int i2) {
        return !mo4541e(i2) ? i : ((ir4) this).f7494e.readInt();
    }

    /* JADX INFO: renamed from: g */
    public final Parcelable m4543g(Parcelable parcelable, int i) {
        if (!mo4541e(i)) {
            return parcelable;
        }
        return ((ir4) this).f7494e.readParcelable(ir4.class.getClassLoader());
    }

    /* JADX INFO: renamed from: h */
    public final jr4 m4544h() {
        String string = ((ir4) this).f7494e.readString();
        if (string == null) {
            return null;
        }
        try {
            return (jr4) m4539c(string).invoke(null, mo4537a());
        } catch (ClassNotFoundException e) {
            xh2.m11308n("VersionedParcel encountered ClassNotFoundException", e);
            return null;
        } catch (IllegalAccessException e2) {
            xh2.m11308n("VersionedParcel encountered IllegalAccessException", e2);
            return null;
        } catch (NoSuchMethodException e3) {
            xh2.m11308n("VersionedParcel encountered NoSuchMethodException", e3);
            return null;
        } catch (InvocationTargetException e4) {
            if (e4.getCause() instanceof RuntimeException) {
                throw ((RuntimeException) e4.getCause());
            }
            xh2.m11308n("VersionedParcel encountered InvocationTargetException", e4);
            return null;
        }
    }

    /* JADX INFO: renamed from: i */
    public abstract void mo4545i(int i);

    /* JADX INFO: renamed from: j */
    public final void m4546j(int i, int i2) {
        mo4545i(i2);
        ((ir4) this).f7494e.writeInt(i);
    }

    /* JADX INFO: renamed from: k */
    public final void m4547k(Parcelable parcelable, int i) {
        mo4545i(i);
        ((ir4) this).f7494e.writeParcelable(parcelable, 0);
    }

    /* JADX INFO: renamed from: l */
    public final void m4548l(jr4 jr4Var) {
        if (jr4Var == null) {
            ((ir4) this).f7494e.writeString(null);
            return;
        }
        try {
            ((ir4) this).f7494e.writeString(m4538b(jr4Var.getClass()).getName());
            ir4 ir4VarMo4537a = mo4537a();
            try {
                m4540d(jr4Var.getClass()).invoke(null, jr4Var, ir4VarMo4537a);
                Parcel parcel = ir4VarMo4537a.f7494e;
                int i = ir4VarMo4537a.f7498i;
                if (i >= 0) {
                    int i2 = ir4VarMo4537a.f7493d.get(i);
                    int iDataPosition = parcel.dataPosition();
                    parcel.setDataPosition(i2);
                    parcel.writeInt(iDataPosition - i2);
                    parcel.setDataPosition(iDataPosition);
                }
            } catch (ClassNotFoundException e) {
                xh2.m11308n("VersionedParcel encountered ClassNotFoundException", e);
            } catch (IllegalAccessException e2) {
                xh2.m11308n("VersionedParcel encountered IllegalAccessException", e2);
            } catch (NoSuchMethodException e3) {
                xh2.m11308n("VersionedParcel encountered NoSuchMethodException", e3);
            } catch (InvocationTargetException e4) {
                if (e4.getCause() instanceof RuntimeException) {
                    throw ((RuntimeException) e4.getCause());
                }
                xh2.m11308n("VersionedParcel encountered InvocationTargetException", e4);
            }
        } catch (ClassNotFoundException e5) {
            xh2.m11308n(jr4Var.getClass().getSimpleName().concat(" does not have a Parcelizer"), e5);
        }
    }
}
