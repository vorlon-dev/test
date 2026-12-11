package p000;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* JADX INFO: renamed from: ae */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class C0020ae extends e10 {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f222b;

    /* JADX INFO: renamed from: c */
    public final e82 f223c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0020ae(r42 r42Var, int i) {
        super(r42Var);
        this.f222b = i;
        r42Var.getClass();
        switch (i) {
            case 1:
                super(r42Var);
                ww3 descriptor = r42Var.getDescriptor();
                descriptor.getClass();
                this.f223c = new C2787sd(descriptor, 2);
                break;
            case 2:
                super(r42Var);
                ww3 descriptor2 = r42Var.getDescriptor();
                descriptor2.getClass();
                this.f223c = new C2787sd(descriptor2, 3);
                break;
            default:
                ww3 descriptor3 = r42Var.getDescriptor();
                descriptor3.getClass();
                this.f223c = new C2787sd(descriptor3, 1);
                break;
        }
    }

    @Override // p000.AbstractC2855u
    /* JADX INFO: renamed from: a */
    public final Object mo334a() {
        switch (this.f222b) {
            case 0:
                return new ArrayList();
            case 1:
                return new HashSet();
            default:
                return new LinkedHashSet();
        }
    }

    @Override // p000.AbstractC2855u
    /* JADX INFO: renamed from: b */
    public final int mo335b(Object obj) {
        switch (this.f222b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                arrayList.getClass();
                return arrayList.size();
            case 1:
                HashSet hashSet = (HashSet) obj;
                hashSet.getClass();
                return hashSet.size();
            default:
                LinkedHashSet linkedHashSet = (LinkedHashSet) obj;
                linkedHashSet.getClass();
                return linkedHashSet.size();
        }
    }

    @Override // p000.AbstractC2855u
    /* JADX INFO: renamed from: c */
    public final Iterator mo336c(Object obj) {
        Collection collection = (Collection) obj;
        collection.getClass();
        return collection.iterator();
    }

    @Override // p000.AbstractC2855u
    /* JADX INFO: renamed from: d */
    public final int mo337d(Object obj) {
        Collection collection = (Collection) obj;
        collection.getClass();
        return collection.size();
    }

    @Override // p000.AbstractC2855u
    /* JADX INFO: renamed from: g */
    public final Object mo338g(Object obj) {
        switch (this.f222b) {
            case 0:
                throw null;
            case 1:
                throw null;
            default:
                throw null;
        }
    }

    @Override // p000.r42
    public final ww3 getDescriptor() {
        switch (this.f222b) {
            case 0:
                break;
            case 1:
                break;
        }
        return (C2787sd) this.f223c;
    }

    @Override // p000.AbstractC2855u
    /* JADX INFO: renamed from: h */
    public final Object mo339h(Object obj) {
        switch (this.f222b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                arrayList.getClass();
                return arrayList;
            case 1:
                HashSet hashSet = (HashSet) obj;
                hashSet.getClass();
                return hashSet;
            default:
                LinkedHashSet linkedHashSet = (LinkedHashSet) obj;
                linkedHashSet.getClass();
                return linkedHashSet;
        }
    }

    @Override // p000.e10
    /* JADX INFO: renamed from: i */
    public final void mo340i(int i, Object obj, Object obj2) {
        switch (this.f222b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                arrayList.getClass();
                arrayList.add(i, obj2);
                break;
            case 1:
                HashSet hashSet = (HashSet) obj;
                hashSet.getClass();
                hashSet.add(obj2);
                break;
            default:
                LinkedHashSet linkedHashSet = (LinkedHashSet) obj;
                linkedHashSet.getClass();
                linkedHashSet.add(obj2);
                break;
        }
    }
}
