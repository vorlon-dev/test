package io.flutter.plugins.firebase.core;

import io.flutter.plugin.common.BasicMessageChannel;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.MessageCodec;
import io.flutter.plugins.firebase.core.FirebaseCoreHostApi;
import java.util.List;
import kotlin.Result;
import kotlin.Unit;
import p000.bb4;
import p000.n91;
import p000.p01;
import p000.v90;
import p000.w52;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public interface FirebaseCoreHostApi {
    public static final Companion Companion = Companion.$$INSTANCE;

    void initializeApp(String str, CoreFirebaseOptions coreFirebaseOptions, n91 n91Var);

    void initializeCore(n91 n91Var);

    void optionsFromResource(n91 n91Var);

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        private static final w52 codec$delegate = new bb4(new v90(21));

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final GeneratedAndroidFirebaseCorePigeonCodec codec_delegate$lambda$0() {
            return new GeneratedAndroidFirebaseCorePigeonCodec();
        }

        public static /* synthetic */ void setUp$default(Companion companion, BinaryMessenger binaryMessenger, FirebaseCoreHostApi firebaseCoreHostApi, String str, int i, Object obj) {
            if ((i & 4) != 0) {
                str = "";
            }
            companion.setUp(binaryMessenger, firebaseCoreHostApi, str);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$0$0(FirebaseCoreHostApi firebaseCoreHostApi, Object obj, BasicMessageChannel.Reply reply) {
            reply.getClass();
            obj.getClass();
            List list = (List) obj;
            Object obj2 = list.get(0);
            obj2.getClass();
            Object obj3 = list.get(1);
            obj3.getClass();
            firebaseCoreHostApi.initializeApp((String) obj2, (CoreFirebaseOptions) obj3, new p01(reply, 25));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit setUp$lambda$0$0$0(BasicMessageChannel.Reply reply, Result result) {
            Throwable thM12276exceptionOrNullimpl = Result.m12276exceptionOrNullimpl(result.m12282unboximpl());
            if (thM12276exceptionOrNullimpl != null) {
                reply.reply(GeneratedAndroidFirebaseCorePigeonUtils.INSTANCE.wrapError(thM12276exceptionOrNullimpl));
            } else {
                Object objM12282unboximpl = result.m12282unboximpl();
                if (Result.m12279isFailureimpl(objM12282unboximpl)) {
                    objM12282unboximpl = null;
                }
                reply.reply(GeneratedAndroidFirebaseCorePigeonUtils.INSTANCE.wrapResult((CoreInitializeResponse) objM12282unboximpl));
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$1$0(FirebaseCoreHostApi firebaseCoreHostApi, Object obj, BasicMessageChannel.Reply reply) {
            reply.getClass();
            firebaseCoreHostApi.initializeCore(new p01(reply, 23));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit setUp$lambda$1$0$0(BasicMessageChannel.Reply reply, Result result) {
            Throwable thM12276exceptionOrNullimpl = Result.m12276exceptionOrNullimpl(result.m12282unboximpl());
            if (thM12276exceptionOrNullimpl != null) {
                reply.reply(GeneratedAndroidFirebaseCorePigeonUtils.INSTANCE.wrapError(thM12276exceptionOrNullimpl));
            } else {
                Object objM12282unboximpl = result.m12282unboximpl();
                if (Result.m12279isFailureimpl(objM12282unboximpl)) {
                    objM12282unboximpl = null;
                }
                reply.reply(GeneratedAndroidFirebaseCorePigeonUtils.INSTANCE.wrapResult((List) objM12282unboximpl));
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$2$0(FirebaseCoreHostApi firebaseCoreHostApi, Object obj, BasicMessageChannel.Reply reply) {
            reply.getClass();
            firebaseCoreHostApi.optionsFromResource(new p01(reply, 24));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit setUp$lambda$2$0$0(BasicMessageChannel.Reply reply, Result result) {
            Throwable thM12276exceptionOrNullimpl = Result.m12276exceptionOrNullimpl(result.m12282unboximpl());
            if (thM12276exceptionOrNullimpl != null) {
                reply.reply(GeneratedAndroidFirebaseCorePigeonUtils.INSTANCE.wrapError(thM12276exceptionOrNullimpl));
            } else {
                Object objM12282unboximpl = result.m12282unboximpl();
                if (Result.m12279isFailureimpl(objM12282unboximpl)) {
                    objM12282unboximpl = null;
                }
                reply.reply(GeneratedAndroidFirebaseCorePigeonUtils.INSTANCE.wrapResult((CoreFirebaseOptions) objM12282unboximpl));
            }
            return Unit.INSTANCE;
        }

        public final MessageCodec<Object> getCodec() {
            return (MessageCodec) codec$delegate.getValue();
        }

        public final void setUp(BinaryMessenger binaryMessenger, final FirebaseCoreHostApi firebaseCoreHostApi, String str) {
            binaryMessenger.getClass();
            str.getClass();
            String strConcat = str.length() > 0 ? ".".concat(str) : "";
            BasicMessageChannel basicMessageChannel = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.firebase_core_platform_interface.FirebaseCoreHostApi.initializeApp".concat(strConcat), getCodec());
            if (firebaseCoreHostApi != null) {
                final int i = 0;
                basicMessageChannel.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: v01
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        int i2 = i;
                        FirebaseCoreHostApi firebaseCoreHostApi2 = firebaseCoreHostApi;
                        switch (i2) {
                            case 0:
                                FirebaseCoreHostApi.Companion.setUp$lambda$0$0(firebaseCoreHostApi2, obj, reply);
                                break;
                            case 1:
                                FirebaseCoreHostApi.Companion.setUp$lambda$1$0(firebaseCoreHostApi2, obj, reply);
                                break;
                            default:
                                FirebaseCoreHostApi.Companion.setUp$lambda$2$0(firebaseCoreHostApi2, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel2 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.firebase_core_platform_interface.FirebaseCoreHostApi.initializeCore".concat(strConcat), getCodec());
            if (firebaseCoreHostApi != null) {
                final int i2 = 1;
                basicMessageChannel2.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: v01
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        int i3 = i2;
                        FirebaseCoreHostApi firebaseCoreHostApi2 = firebaseCoreHostApi;
                        switch (i3) {
                            case 0:
                                FirebaseCoreHostApi.Companion.setUp$lambda$0$0(firebaseCoreHostApi2, obj, reply);
                                break;
                            case 1:
                                FirebaseCoreHostApi.Companion.setUp$lambda$1$0(firebaseCoreHostApi2, obj, reply);
                                break;
                            default:
                                FirebaseCoreHostApi.Companion.setUp$lambda$2$0(firebaseCoreHostApi2, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel2.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel3 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.firebase_core_platform_interface.FirebaseCoreHostApi.optionsFromResource".concat(strConcat), getCodec());
            if (firebaseCoreHostApi == null) {
                basicMessageChannel3.setMessageHandler(null);
            } else {
                final int i3 = 2;
                basicMessageChannel3.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: v01
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        int i4 = i3;
                        FirebaseCoreHostApi firebaseCoreHostApi2 = firebaseCoreHostApi;
                        switch (i4) {
                            case 0:
                                FirebaseCoreHostApi.Companion.setUp$lambda$0$0(firebaseCoreHostApi2, obj, reply);
                                break;
                            case 1:
                                FirebaseCoreHostApi.Companion.setUp$lambda$1$0(firebaseCoreHostApi2, obj, reply);
                                break;
                            default:
                                FirebaseCoreHostApi.Companion.setUp$lambda$2$0(firebaseCoreHostApi2, obj, reply);
                                break;
                        }
                    }
                });
            }
        }

        public final void setUp(BinaryMessenger binaryMessenger, FirebaseCoreHostApi firebaseCoreHostApi) {
            binaryMessenger.getClass();
            setUp$default(this, binaryMessenger, firebaseCoreHostApi, null, 4, null);
        }
    }
}
