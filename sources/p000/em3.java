package p000;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class em3 extends e10 {

    /* JADX INFO: renamed from: b */
    public final d42 f4470b;

    /* JADX INFO: renamed from: c */
    public final C2787sd f4471c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public em3(d42 d42Var, r42 r42Var) {
        super(r42Var);
        r42Var.getClass();
        this.f4470b = d42Var;
        ww3 descriptor = r42Var.getDescriptor();
        descriptor.getClass();
        this.f4471c = new C2787sd(descriptor, 0);
    }

    @Override // p000.AbstractC2855u
    /* JADX INFO: renamed from: a */
    public final Object mo334a() {
        return new ArrayList();
    }

    @Override // p000.AbstractC2855u
    /* JADX INFO: renamed from: b */
    public final int mo335b(Object obj) {
        ArrayList arrayList = (ArrayList) obj;
        arrayList.getClass();
        return arrayList.size();
    }

    @Override // p000.AbstractC2855u
    /* JADX INFO: renamed from: c */
    public final Iterator mo336c(Object obj) {
        Object[] objArr = (Object[]) obj;
        objArr.getClass();
        return new C0455b1(objArr);
    }

    @Override // p000.AbstractC2855u
    /* JADX INFO: renamed from: d */
    public final int mo337d(Object obj) {
        Object[] objArr = (Object[]) obj;
        objArr.getClass();
        return objArr.length;
    }

    @Override // p000.AbstractC2855u
    /* JADX INFO: renamed from: g */
    public final Object mo338g(Object obj) {
        throw null;
    }

    @Override // p000.r42
    public final ww3 getDescriptor() {
        return this.f4471c;
    }

    @Override // p000.AbstractC2855u
    /* JADX INFO: renamed from: h */
    public final Object mo339h(Object obj) {
        ArrayList arrayList = (ArrayList) obj;
        arrayList.getClass();
        Object objNewInstance = Array.newInstance((Class<?>) lh0.m7202A(this.f4470b), arrayList.size());
        objNewInstance.getClass();
        Object[] array = arrayList.toArray((Object[]) objNewInstance);
        array.getClass();
        return array;
    }

    @Override // p000.e10
    /* JADX INFO: renamed from: i */
    public final void mo340i(int i, Object obj, Object obj2) {
        ArrayList arrayList = (ArrayList) obj;
        arrayList.getClass();
        arrayList.add(i, obj2);
    }
}
