package p000;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class gq4 {
    static {
        Logger.getLogger(gq4.class.getName());
    }

    /* JADX INFO: renamed from: a */
    public static byte[][] m4269a(ArrayList arrayList) {
        int size = arrayList.size() * 2;
        byte[][] bArr = new byte[size][];
        Iterator it = arrayList.iterator();
        int i = 0;
        while (it.hasNext()) {
            dg1 dg1Var = (dg1) it.next();
            int i2 = i + 1;
            bArr[i] = dg1Var.f3658a.mo3224r();
            i += 2;
            bArr[i2] = dg1Var.f3659b.mo3224r();
        }
        byte[] bArr2 = al4.f421b;
        int i3 = 0;
        while (i3 < size) {
            byte[] bArr3 = bArr[i3];
            int i4 = i3 + 1;
            byte[] bArr4 = bArr[i4];
            if (al4.m400a(bArr3, bArr2)) {
                for (byte b : bArr4) {
                    if (b == 44) {
                        ArrayList arrayList2 = new ArrayList(size + 10);
                        for (int i5 = 0; i5 < i3; i5++) {
                            arrayList2.add(bArr[i5]);
                        }
                        while (i3 < size) {
                            byte[] bArr5 = bArr[i3];
                            byte[] bArr6 = bArr[i3 + 1];
                            if (al4.m400a(bArr5, bArr2)) {
                                int i6 = 0;
                                for (int i7 = 0; i7 <= bArr6.length; i7++) {
                                    if (i7 == bArr6.length || bArr6[i7] == 44) {
                                        byte[] bArrM10071a = C2840tn.f16285e.m10071a(new String(bArr6, i6, i7 - i6, AbstractC2582ny.f11451a));
                                        arrayList2.add(bArr5);
                                        arrayList2.add(bArrM10071a);
                                        i6 = i7 + 1;
                                    }
                                }
                            } else {
                                arrayList2.add(bArr5);
                                arrayList2.add(bArr6);
                            }
                            i3 += 2;
                        }
                        return (byte[][]) arrayList2.toArray(new byte[0][]);
                    }
                }
                bArr[i4] = C2840tn.f16285e.m10071a(new String(bArr4, AbstractC2582ny.f11451a));
            }
            i3 += 2;
        }
        return bArr;
    }
}
