package p000;

import com.zen.music.zenmusic.dsp.core.models.ParametricEQ;
import com.zen.music.zenmusic.dsp.core.models.ParametricEQBand;
import io.flutter.plugins.firebase.auth.MultiFactorTotpSecretHostApi;
import io.flutter.plugins.firebase.auth.MultiFactorUserHostApi;
import io.ktor.client.engine.okhttp.OkHttpEngine;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class dn2 implements l91 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f3819a;

    public /* synthetic */ dn2(js0 js0Var) {
        this.f3819a = 18;
    }

    @Override // p000.l91
    public final Object invoke() {
        switch (this.f3819a) {
            case 0:
                return MultiFactorTotpSecretHostApi.Companion.codec_delegate$lambda$0();
            case 1:
                return MultiFactorUserHostApi.Companion.codec_delegate$lambda$0();
            case 2:
                return new C0020ae(ao2.INSTANCE, 0);
            case 3:
                return new C0020ae(C2537mt.INSTANCE, 0);
            case 4:
                return new C0020ae(C2421kn.INSTANCE, 0);
            case 5:
                return new C0020ae(io2.INSTANCE, 0);
            case 6:
                return new C0020ae(qq2.INSTANCE, 0);
            case 7:
                return new C0020ae(v80.INSTANCE, 0);
            case 8:
                return new C0020ae(up2.INSTANCE, 0);
            case 9:
                return new C0020ae(C2421kn.INSTANCE, 0);
            case 10:
                return new C0020ae(aq2.INSTANCE, 0);
            case 11:
                return new C0020ae(aq2.INSTANCE, 0);
            case 12:
                return new C0020ae(qq2.INSTANCE, 0);
            case 13:
                return new C0020ae(v80.INSTANCE, 0);
            case 14:
                return new C0020ae(C2421kn.INSTANCE, 0);
            case 15:
                return new C0020ae(lt2.INSTANCE, 0);
            case 16:
                return new C0020ae(bc4.INSTANCE, 0);
            case 17:
                return new C0020ae(bz4.INSTANCE, 0);
            case 18:
                d84 d84Var = d84.f3512r;
                ww3[] ww3VarArr = new ww3[0];
                if (o74.m7986g1("kotlin.Unit")) {
                    C0522cg.m1952l("Blank serial names are prohibited");
                    return null;
                }
                if (d84Var == d84.f3509o) {
                    C0522cg.m1952l("For StructureKind.CLASS please use 'buildClassSerialDescriptor' instead");
                    return null;
                }
                C1408ez c1408ez = new C1408ez("kotlin.Unit");
                c1408ez.f4682b = mr0.f10746a;
                Unit unit = Unit.INSTANCE;
                return new yw3("kotlin.Unit", d84Var, c1408ez.f4683c.size(), AbstractC2606oe.m8077c0(ww3VarArr), c1408ez);
            case 19:
                return OkHttpEngine.okHttpClientPrototype_delegate$lambda$5();
            case 20:
                return ParametricEQ._childSerializers$_anonymous_();
            case 21:
                return ParametricEQ._childSerializers$_anonymous_$0();
            case 22:
                return ParametricEQBand._childSerializers$_anonymous_();
            case 23:
                return Unit.INSTANCE;
            case 24:
                return new C0020ae(dd3.INSTANCE, 0);
            case 25:
                return new C0020ae(dd3.INSTANCE, 0);
            case 26:
                return new C0020ae(sd3.INSTANCE, 0);
            case 27:
                return new C0020ae(v80.INSTANCE, 0);
            case 28:
                return new C0020ae(C2421kn.INSTANCE, 0);
            default:
                return new C0020ae(fp3.INSTANCE, 0);
        }
    }

    public /* synthetic */ dn2(int i) {
        this.f3819a = i;
    }
}
