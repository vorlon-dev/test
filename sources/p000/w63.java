package p000;

import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class w63 {
    /* JADX INFO: renamed from: a */
    public static void m10844a(long j, C2714qs c2714qs, int i, ArrayList arrayList, int i2, int i3, ArrayList arrayList2) {
        int i4;
        int i5;
        ArrayList arrayList3;
        long j2;
        int i6;
        int i7 = i;
        ArrayList arrayList4 = arrayList;
        ArrayList arrayList5 = arrayList2;
        if (i2 >= i3) {
            C0522cg.m1952l("Failed requirement.");
            return;
        }
        for (int i8 = i2; i8 < i3; i8++) {
            if (((C1545hu) arrayList4.get(i8)).mo3213d() < i7) {
                C0522cg.m1952l("Failed requirement.");
                return;
            }
        }
        C1545hu c1545hu = (C1545hu) arrayList.get(i2);
        C1545hu c1545hu2 = (C1545hu) arrayList4.get(i3 - 1);
        if (i7 == c1545hu.mo3213d()) {
            int iIntValue = ((Number) arrayList5.get(i2)).intValue();
            int i9 = i2 + 1;
            C1545hu c1545hu3 = (C1545hu) arrayList4.get(i9);
            i4 = i9;
            i5 = iIntValue;
            c1545hu = c1545hu3;
        } else {
            i4 = i2;
            i5 = -1;
        }
        if (c1545hu.mo3217i(i7) == c1545hu2.mo3217i(i7)) {
            int iMin = Math.min(c1545hu.mo3213d(), c1545hu2.mo3213d());
            int i10 = 0;
            for (int i11 = i7; i11 < iMin && c1545hu.mo3217i(i11) == c1545hu2.mo3217i(i11); i11++) {
                i10++;
            }
            long j3 = (c2714qs.f14365b / 4) + j + 2 + ((long) i10) + 1;
            c2714qs.m12284writeInt(-i10);
            c2714qs.m12284writeInt(i5);
            int i12 = i7 + i10;
            while (i7 < i12) {
                c2714qs.m12284writeInt(c1545hu.mo3217i(i7) & 255);
                i7++;
            }
            if (i4 + 1 == i3) {
                if (i12 == ((C1545hu) arrayList4.get(i4)).mo3213d()) {
                    c2714qs.m12284writeInt(((Number) arrayList5.get(i4)).intValue());
                    return;
                } else {
                    C0522cg.m1953m("Check failed.");
                    return;
                }
            }
            C2714qs c2714qs2 = new C2714qs();
            c2714qs.m12284writeInt(((int) ((c2714qs2.f14365b / 4) + j3)) * (-1));
            m10844a(j3, c2714qs2, i12, arrayList4, i4, i3, arrayList5);
            c2714qs.mo6861h(c2714qs2);
            return;
        }
        int i13 = 1;
        for (int i14 = i4 + 1; i14 < i3; i14++) {
            if (((C1545hu) arrayList4.get(i14 - 1)).mo3217i(i7) != ((C1545hu) arrayList4.get(i14)).mo3217i(i7)) {
                i13++;
            }
        }
        long j4 = (c2714qs.f14365b / 4) + j + 2 + ((long) (i13 * 2));
        c2714qs.m12284writeInt(i13);
        c2714qs.m12284writeInt(i5);
        for (int i15 = i4; i15 < i3; i15++) {
            int iMo3217i = ((C1545hu) arrayList4.get(i15)).mo3217i(i7);
            if (i15 == i4 || iMo3217i != ((C1545hu) arrayList4.get(i15 - 1)).mo3217i(i7)) {
                c2714qs.m12284writeInt(iMo3217i & 255);
            }
        }
        C2714qs c2714qs3 = new C2714qs();
        int i16 = i4;
        while (i16 < i3) {
            byte bMo3217i = ((C1545hu) arrayList4.get(i16)).mo3217i(i7);
            int i17 = i16 + 1;
            int i18 = i17;
            while (true) {
                if (i18 >= i3) {
                    i18 = i3;
                    break;
                } else if (bMo3217i != ((C1545hu) arrayList4.get(i18)).mo3217i(i7)) {
                    break;
                } else {
                    i18++;
                }
            }
            if (i17 == i18 && i7 + 1 == ((C1545hu) arrayList4.get(i16)).mo3213d()) {
                c2714qs.m12284writeInt(((Number) arrayList5.get(i16)).intValue());
                arrayList3 = arrayList5;
                j2 = j4;
                i6 = i18;
            } else {
                c2714qs.m12284writeInt(((int) ((c2714qs3.f14365b / 4) + j4)) * (-1));
                arrayList3 = arrayList5;
                j2 = j4;
                i6 = i18;
                m10844a(j2, c2714qs3, i7 + 1, arrayList, i16, i6, arrayList3);
                arrayList4 = arrayList;
            }
            j4 = j2;
            i16 = i6;
            arrayList5 = arrayList3;
        }
        c2714qs.mo6861h(c2714qs3);
    }

    /* JADX INFO: renamed from: b */
    public static x63 m10845b(C1545hu... c1545huArr) {
        int i;
        if (c1545huArr.length == 0) {
            return new x63(new C1545hu[0], new int[]{0, -1});
        }
        ArrayList arrayList = new ArrayList(new C2698qd(c1545huArr, false));
        l10.m7024u0(arrayList);
        int size = arrayList.size();
        ArrayList arrayList2 = new ArrayList(size);
        for (int i2 = 0; i2 < size; i2++) {
            arrayList2.add(-1);
        }
        int length = c1545huArr.length;
        int i3 = 0;
        int i4 = 0;
        while (i3 < length) {
            C1545hu c1545hu = c1545huArr[i3];
            int i5 = i4 + 1;
            int size2 = arrayList.size();
            int size3 = arrayList.size();
            if (size2 < 0) {
                C0522cg.m1952l(vc4.m10662o(size2, "fromIndex (0) is greater than toIndex (", ")."));
                return null;
            }
            if (size2 > size3) {
                xh2.m11307m("toIndex (", size2, ") is greater than size (", size3, ").");
                return null;
            }
            int i6 = size2 - 1;
            int i7 = 0;
            while (true) {
                if (i7 > i6) {
                    i = -(i7 + 1);
                    break;
                }
                i = (i7 + i6) >>> 1;
                int iM11647h = yk3.m11647h((Comparable) arrayList.get(i), c1545hu);
                if (iM11647h >= 0) {
                    if (iM11647h <= 0) {
                        break;
                    }
                    i6 = i - 1;
                } else {
                    i7 = i + 1;
                }
            }
            arrayList2.set(i, Integer.valueOf(i4));
            i3++;
            i4 = i5;
        }
        if (((C1545hu) arrayList.get(0)).mo3213d() <= 0) {
            C0522cg.m1952l("the empty byte string is not a supported option");
            return null;
        }
        int i8 = 0;
        while (i8 < arrayList.size()) {
            C1545hu c1545hu2 = (C1545hu) arrayList.get(i8);
            int i9 = i8 + 1;
            int i10 = i9;
            while (i10 < arrayList.size()) {
                C1545hu c1545hu3 = (C1545hu) arrayList.get(i10);
                c1545hu3.getClass();
                c1545hu2.getClass();
                if (!c1545hu3.mo3219l(0, c1545hu2, c1545hu2.mo3213d())) {
                    break;
                }
                if (c1545hu3.mo3213d() == c1545hu2.mo3213d()) {
                    xh2.m11309o(c1545hu3, "duplicate option: ");
                    return null;
                }
                if (((Number) arrayList2.get(i10)).intValue() > ((Number) arrayList2.get(i8)).intValue()) {
                    arrayList.remove(i10);
                    ((Number) arrayList2.remove(i10)).intValue();
                } else {
                    i10++;
                }
            }
            i8 = i9;
        }
        C2714qs c2714qs = new C2714qs();
        m10844a(0L, c2714qs, 0, arrayList, 0, arrayList.size(), arrayList2);
        int i11 = (int) (c2714qs.f14365b / 4);
        int[] iArr = new int[i11];
        for (int i12 = 0; i12 < i11; i12++) {
            iArr[i12] = c2714qs.readInt();
        }
        return new x63((C1545hu[]) Arrays.copyOf(c1545huArr, c1545huArr.length), iArr);
    }
}
