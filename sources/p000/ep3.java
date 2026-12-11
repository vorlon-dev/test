package p000;

import com.zen.music.zenmusic.dsp.core.models.SavedEQProfile;
import io.flutter.plugins.urllauncher.UrlLauncherApi;
import io.ktor.util.CryptoKt;
import io.ktor.util.collections.ConcurrentSetKt;
import io.ktor.util.date.DateJvmKt;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class ep3 implements l91 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f4515a;

    public /* synthetic */ ep3(int i) {
        this.f4515a = i;
    }

    @Override // p000.l91
    public final Object invoke() {
        switch (this.f4515a) {
            case 0:
                return new C0020ae(gp3.INSTANCE, 0);
            case 1:
                return new C0020ae(sr3.INSTANCE, 0);
            case 2:
                return SavedEQProfile._childSerializers$_anonymous_();
            case 3:
                return new C0020ae(su3.INSTANCE, 0);
            case 4:
                return new C0020ae(v80.INSTANCE, 0);
            case 5:
                return new C0020ae(zu3.INSTANCE, 0);
            case 6:
                return new C0020ae(jv3.INSTANCE, 0);
            case 7:
                return new C0020ae(v80.INSTANCE, 0);
            case 8:
                return new C0020ae(nv3.INSTANCE, 0);
            case 9:
                throw new fx3("It is not possible to retrieve an array serializer using KClass alone, use KType instead or ArraySerializer factory");
            case 10:
                return new bg1(e74.f4140a, yf3.INSTANCE, 1);
            case 11:
                return 33554432;
            case 12:
                return Boolean.FALSE;
            case 13:
                return new C0020ae(fy1.f5452a, 0);
            case 14:
                return CryptoKt.generateNonce();
            case 15:
                return CryptoKt.generateNonce();
            case 16:
                return new C0020ae(e74.f4140a, 0);
            case 17:
                return new C0020ae(bc4.INSTANCE, 0);
            case 18:
                return new C0020ae(e74.f4140a, 0);
            case 19:
                return new C0020ae(e74.f4140a, 0);
            case 20:
                return new C0020ae(ae4.INSTANCE, 0);
            case 21:
                return new C0020ae(bc4.INSTANCE, 0);
            case 22:
                return new C0020ae(em4.INSTANCE, 0);
            case 23:
                return new C0020ae(v80.INSTANCE, 0);
            case 24:
                return ConcurrentSetKt.ConcurrentSet();
            case 25:
                return ConcurrentSetKt.ConcurrentSet();
            case 26:
                return ConcurrentSetKt.ConcurrentSet();
            case 27:
                return ConcurrentSetKt.ConcurrentSet();
            case 28:
                return UrlLauncherApi.Companion.codec_delegate$lambda$0();
            default:
                return Long.valueOf(DateJvmKt.getTimeMillis());
        }
    }
}
