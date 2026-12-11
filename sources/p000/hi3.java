package p000;

import java.math.BigDecimal;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class hi3 extends fm2 {
    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public hi3(String str, String str2, BigDecimal bigDecimal) {
        this();
        str.getClass();
        str2.getClass();
        bigDecimal.getClass();
        fm2.m3679E(this, "sku", str, 12);
        fm2.m3679E(this, "iso", str2, 12);
        fm2.m3684u(this, "amount", bigDecimal);
    }

    public final BigDecimal getAmount() {
        return fm2.m3680e(this, "amount");
    }

    public final String getIso() {
        String str = (String) m3693k("iso", null);
        str.getClass();
        return str;
    }

    public final String getSku() {
        String str = (String) m3693k("sku", null);
        str.getClass();
        return str;
    }

    public hi3() {
        super(null, null, 3, null);
    }
}
