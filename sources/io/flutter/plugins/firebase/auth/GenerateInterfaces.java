package io.flutter.plugins.firebase.auth;

import io.flutter.plugin.common.BasicMessageChannel;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.MessageCodec;
import java.util.List;
import p000.C2608og;
import p000.bb4;
import p000.cb1;
import p000.jd1;
import p000.w52;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public interface GenerateInterfaces {
    public static final Companion Companion = Companion.$$INSTANCE;

    void pigeonInterface(InternalMultiFactorInfo internalMultiFactorInfo);

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        private static final w52 codec$delegate = new bb4(new cb1(0));

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final GeneratedAndroidFirebaseAuthPigeonCodec codec_delegate$lambda$0() {
            return new GeneratedAndroidFirebaseAuthPigeonCodec();
        }

        public static /* synthetic */ void setUp$default(Companion companion, BinaryMessenger binaryMessenger, GenerateInterfaces generateInterfaces, String str, int i, Object obj) {
            if ((i & 4) != 0) {
                str = "";
            }
            companion.setUp(binaryMessenger, generateInterfaces, str);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$0$0(GenerateInterfaces generateInterfaces, Object obj, BasicMessageChannel.Reply reply) {
            List<Object> listWrapError;
            reply.getClass();
            obj.getClass();
            Object obj2 = ((List) obj).get(0);
            obj2.getClass();
            try {
                generateInterfaces.pigeonInterface((InternalMultiFactorInfo) obj2);
                listWrapError = jd1.m6413S(null);
            } catch (Throwable th) {
                listWrapError = GeneratedAndroidFirebaseAuthPigeonUtils.INSTANCE.wrapError(th);
            }
            reply.reply(listWrapError);
        }

        public final MessageCodec<Object> getCodec() {
            return (MessageCodec) codec$delegate.getValue();
        }

        public final void setUp(BinaryMessenger binaryMessenger, GenerateInterfaces generateInterfaces, String str) {
            binaryMessenger.getClass();
            str.getClass();
            BasicMessageChannel basicMessageChannel = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.firebase_auth_platform_interface.GenerateInterfaces.pigeonInterface".concat(str.length() > 0 ? ".".concat(str) : ""), getCodec());
            if (generateInterfaces != null) {
                basicMessageChannel.setMessageHandler(new C2608og(generateInterfaces, 23));
            } else {
                basicMessageChannel.setMessageHandler(null);
            }
        }

        public final void setUp(BinaryMessenger binaryMessenger, GenerateInterfaces generateInterfaces) {
            binaryMessenger.getClass();
            setUp$default(this, binaryMessenger, generateInterfaces, null, 4, null);
        }
    }
}
