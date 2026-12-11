package p008j$.nio.file;

import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import p008j$.time.format.C2269a;
import p008j$.time.format.C2287s;
import p008j$.time.format.EnumC2292x;

/* JADX INFO: renamed from: j$.nio.file.y */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes2.dex */
public final class C2224y implements InterfaceC2198e0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f7794a = 0;

    /* JADX INFO: renamed from: b */
    public final Object f7795b;

    /* JADX INFO: renamed from: c */
    public final Object f7796c;

    public C2224y(Map map) {
        this.f7795b = map;
        HashMap map2 = new HashMap();
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : map.entrySet()) {
            HashMap map3 = new HashMap();
            for (Map.Entry entry2 : ((Map) entry.getValue()).entrySet()) {
                String str = (String) entry2.getValue();
                String str2 = (String) entry2.getValue();
                Long l = (Long) entry2.getKey();
                C2287s c2287s = C2269a.f7901b;
                map3.put(str, new AbstractMap.SimpleImmutableEntry(str2, l));
            }
            ArrayList arrayList2 = new ArrayList(map3.values());
            Collections.sort(arrayList2, C2269a.f7901b);
            map2.put((EnumC2292x) entry.getKey(), arrayList2);
            arrayList.addAll(arrayList2);
            map2.put(null, arrayList);
        }
        Collections.sort(arrayList, C2269a.f7901b);
        this.f7796c = map2;
    }

    /* JADX INFO: renamed from: a */
    public String m5943a(long j, EnumC2292x enumC2292x) {
        Map map = (Map) ((Map) this.f7795b).get(enumC2292x);
        if (map != null) {
            return (String) map.get(Long.valueOf(j));
        }
        return null;
    }

    @Override // p008j$.nio.file.InterfaceC2198e0
    public String name() {
        return (String) this.f7795b;
    }

    public String toString() {
        switch (this.f7794a) {
            case 0:
                return (String) this.f7795b;
            default:
                return super.toString();
        }
    }

    @Override // p008j$.nio.file.InterfaceC2198e0
    public Class type() {
        return (Class) this.f7796c;
    }

    public C2224y(String str, Class cls) {
        this.f7795b = str;
        this.f7796c = cls;
    }
}
