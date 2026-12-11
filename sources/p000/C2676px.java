package p000;

import java.util.HashMap;

/* JADX INFO: renamed from: px */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class C2676px {

    /* JADX INFO: renamed from: c */
    public static final HashMap f13737c;

    /* JADX INFO: renamed from: d */
    public static final HashMap f13738d;

    /* JADX INFO: renamed from: a */
    public final int f13739a;

    /* JADX INFO: renamed from: b */
    public final int[] f13740b;

    static {
        int[] iArr = {48, 57};
        int[] iArr2 = {9, 10, 12, 13, 32, 32};
        int[] iArr3 = {48, 57, 65, 90, 95, 95, 97, 122};
        HashMap map = new HashMap();
        f13737c = map;
        map.put("\\d", new C2676px(1, iArr));
        map.put("\\D", new C2676px(-1, iArr));
        map.put("\\s", new C2676px(1, iArr2));
        map.put("\\S", new C2676px(-1, iArr2));
        map.put("\\w", new C2676px(1, iArr3));
        map.put("\\W", new C2676px(-1, iArr3));
        int[] iArr4 = {48, 57, 65, 90, 97, 122};
        int[] iArr5 = {65, 90, 97, 122};
        int[] iArr6 = {0, 127};
        int[] iArr7 = {9, 9, 32, 32};
        int[] iArr8 = {0, 31, 127, 127};
        int[] iArr9 = {48, 57};
        int[] iArr10 = {33, 126};
        int[] iArr11 = {97, 122};
        int[] iArr12 = {32, 126};
        int[] iArr13 = {33, 47, 58, 64, 91, 96, 123, 126};
        int[] iArr14 = {9, 13, 32, 32};
        int[] iArr15 = {65, 90};
        int[] iArr16 = {48, 57, 65, 90, 95, 95, 97, 122};
        int[] iArr17 = {48, 57, 65, 70, 97, 102};
        HashMap map2 = new HashMap();
        f13738d = map2;
        map2.put("[:alnum:]", new C2676px(1, iArr4));
        map2.put("[:^alnum:]", new C2676px(-1, iArr4));
        map2.put("[:alpha:]", new C2676px(1, iArr5));
        map2.put("[:^alpha:]", new C2676px(-1, iArr5));
        map2.put("[:ascii:]", new C2676px(1, iArr6));
        map2.put("[:^ascii:]", new C2676px(-1, iArr6));
        map2.put("[:blank:]", new C2676px(1, iArr7));
        map2.put("[:^blank:]", new C2676px(-1, iArr7));
        map2.put("[:cntrl:]", new C2676px(1, iArr8));
        map2.put("[:^cntrl:]", new C2676px(-1, iArr8));
        map2.put("[:digit:]", new C2676px(1, iArr9));
        map2.put("[:^digit:]", new C2676px(-1, iArr9));
        map2.put("[:graph:]", new C2676px(1, iArr10));
        map2.put("[:^graph:]", new C2676px(-1, iArr10));
        map2.put("[:lower:]", new C2676px(1, iArr11));
        map2.put("[:^lower:]", new C2676px(-1, iArr11));
        map2.put("[:print:]", new C2676px(1, iArr12));
        map2.put("[:^print:]", new C2676px(-1, iArr12));
        map2.put("[:punct:]", new C2676px(1, iArr13));
        map2.put("[:^punct:]", new C2676px(-1, iArr13));
        map2.put("[:space:]", new C2676px(1, iArr14));
        map2.put("[:^space:]", new C2676px(-1, iArr14));
        map2.put("[:upper:]", new C2676px(1, iArr15));
        map2.put("[:^upper:]", new C2676px(-1, iArr15));
        map2.put("[:word:]", new C2676px(1, iArr16));
        map2.put("[:^word:]", new C2676px(-1, iArr16));
        map2.put("[:xdigit:]", new C2676px(1, iArr17));
        map2.put("[:^xdigit:]", new C2676px(-1, iArr17));
    }

    public C2676px(int i, int[] iArr) {
        this.f13739a = i;
        this.f13740b = iArr;
    }
}
