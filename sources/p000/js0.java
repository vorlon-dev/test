package p000;

import java.util.Arrays;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class js0 implements r42 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f8660a = 0;

    /* JADX INFO: renamed from: b */
    public final Object f8661b;

    /* JADX INFO: renamed from: c */
    public final w52 f8662c;

    public js0(Unit unit) {
        unit.getClass();
        this.f8661b = unit;
        this.f8662c = tx3.m10190r(i62.f6985a, new dn2(this));
    }

    @Override // p000.r42
    public final Object deserialize(nh0 nh0Var) {
        int i = this.f8660a;
        Object obj = this.f8661b;
        switch (i) {
            case 0:
                Enum[] enumArr = (Enum[]) obj;
                int iMo3037z = nh0Var.mo3037z(getDescriptor());
                if (iMo3037z >= 0 && iMo3037z < enumArr.length) {
                    return enumArr[iMo3037z];
                }
                throw new fx3(iMo3037z + " is not among valid " + getDescriptor().mo356h() + " enum values, values size is " + enumArr.length);
            default:
                ww3 descriptor = getDescriptor();
                p50 p50VarMo3016c = nh0Var.mo3016c(descriptor);
                int iMo6241v = p50VarMo3016c.mo6241v(getDescriptor());
                if (iMo6241v != -1) {
                    throw new fx3(n32.m7629e(iMo6241v, "Unexpected index "));
                }
                Unit unit = Unit.INSTANCE;
                p50VarMo3016c.mo3015b(descriptor);
                return obj;
        }
    }

    @Override // p000.r42
    public final ww3 getDescriptor() {
        switch (this.f8660a) {
            case 0:
                return (ww3) ((bb4) this.f8662c).getValue();
            default:
                return (ww3) this.f8662c.getValue();
        }
    }

    @Override // p000.r42
    public final void serialize(tr0 tr0Var, Object obj) {
        switch (this.f8660a) {
            case 0:
                Enum r5 = (Enum) obj;
                r5.getClass();
                Enum[] enumArr = (Enum[]) this.f8661b;
                int iM8054I = AbstractC2606oe.m8054I(enumArr, r5);
                if (iM8054I != -1) {
                    tr0Var.mo10111h(getDescriptor(), iM8054I);
                    return;
                }
                StringBuilder sb = new StringBuilder();
                sb.append(r5);
                String strMo356h = getDescriptor().mo356h();
                String string = Arrays.toString(enumArr);
                string.getClass();
                sb.append(" is not a valid enum ");
                sb.append(strMo356h);
                sb.append(", must be one of ");
                sb.append(string);
                throw new fx3(sb.toString());
            default:
                obj.getClass();
                tr0Var.mo10107c(getDescriptor()).mo9036b(getDescriptor());
                return;
        }
    }

    public String toString() {
        switch (this.f8660a) {
            case 0:
                return "kotlinx.serialization.internal.EnumSerializer<" + getDescriptor().mo356h() + '>';
            default:
                return super.toString();
        }
    }

    public js0(String str, Enum[] enumArr) {
        enumArr.getClass();
        this.f8661b = enumArr;
        this.f8662c = new bb4(new is0(0, this, str));
    }
}
