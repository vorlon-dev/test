package io.flutter.plugins.firebase.analytics;

import io.flutter.plugin.common.BasicMessageChannel;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.MessageCodec;
import io.flutter.plugins.firebase.analytics.FirebaseAnalyticsHostApi;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.Unit;
import p000.bb4;
import p000.n91;
import p000.v90;
import p000.w52;
import p000.zz0;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public interface FirebaseAnalyticsHostApi {
    public static final Companion Companion = Companion.$$INSTANCE;

    void getAppInstanceId(n91 n91Var);

    void getSessionId(n91 n91Var);

    void initiateOnDeviceConversionMeasurement(Map<String, String> map, n91 n91Var);

    void logEvent(Map<String, ? extends Object> map, n91 n91Var);

    void logTransaction(String str, n91 n91Var);

    void resetAnalyticsData(n91 n91Var);

    void setAnalyticsCollectionEnabled(boolean z, n91 n91Var);

    void setConsent(Map<String, Boolean> map, n91 n91Var);

    void setDefaultEventParameters(Map<String, ? extends Object> map, n91 n91Var);

    void setSessionTimeoutDuration(long j, n91 n91Var);

    void setUserId(String str, n91 n91Var);

    void setUserProperty(String str, String str2, n91 n91Var);

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        private static final w52 codec$delegate = new bb4(new v90(17));

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final GeneratedAndroidFirebaseAnalyticsPigeonCodec codec_delegate$lambda$0() {
            return new GeneratedAndroidFirebaseAnalyticsPigeonCodec();
        }

        public static /* synthetic */ void setUp$default(Companion companion, BinaryMessenger binaryMessenger, FirebaseAnalyticsHostApi firebaseAnalyticsHostApi, String str, int i, Object obj) {
            if ((i & 4) != 0) {
                str = "";
            }
            companion.setUp(binaryMessenger, firebaseAnalyticsHostApi, str);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$0$0(FirebaseAnalyticsHostApi firebaseAnalyticsHostApi, Object obj, BasicMessageChannel.Reply reply) {
            reply.getClass();
            obj.getClass();
            Object obj2 = ((List) obj).get(0);
            obj2.getClass();
            firebaseAnalyticsHostApi.logEvent((Map) obj2, new zz0(reply, 3));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit setUp$lambda$0$0$0(BasicMessageChannel.Reply reply, Result result) {
            Throwable thM12276exceptionOrNullimpl = Result.m12276exceptionOrNullimpl(result.m12282unboximpl());
            if (thM12276exceptionOrNullimpl != null) {
                reply.reply(GeneratedAndroidFirebaseAnalyticsPigeonUtils.INSTANCE.wrapError(thM12276exceptionOrNullimpl));
            } else {
                reply.reply(GeneratedAndroidFirebaseAnalyticsPigeonUtils.INSTANCE.wrapResult(null));
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$1$0(FirebaseAnalyticsHostApi firebaseAnalyticsHostApi, Object obj, BasicMessageChannel.Reply reply) {
            reply.getClass();
            obj.getClass();
            firebaseAnalyticsHostApi.setUserId((String) ((List) obj).get(0), new zz0(reply, 1));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit setUp$lambda$1$0$0(BasicMessageChannel.Reply reply, Result result) {
            Throwable thM12276exceptionOrNullimpl = Result.m12276exceptionOrNullimpl(result.m12282unboximpl());
            if (thM12276exceptionOrNullimpl != null) {
                reply.reply(GeneratedAndroidFirebaseAnalyticsPigeonUtils.INSTANCE.wrapError(thM12276exceptionOrNullimpl));
            } else {
                reply.reply(GeneratedAndroidFirebaseAnalyticsPigeonUtils.INSTANCE.wrapResult(null));
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$10$0(FirebaseAnalyticsHostApi firebaseAnalyticsHostApi, Object obj, BasicMessageChannel.Reply reply) {
            reply.getClass();
            obj.getClass();
            Object obj2 = ((List) obj).get(0);
            obj2.getClass();
            firebaseAnalyticsHostApi.initiateOnDeviceConversionMeasurement((Map) obj2, new zz0(reply, 9));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit setUp$lambda$10$0$0(BasicMessageChannel.Reply reply, Result result) {
            Throwable thM12276exceptionOrNullimpl = Result.m12276exceptionOrNullimpl(result.m12282unboximpl());
            if (thM12276exceptionOrNullimpl != null) {
                reply.reply(GeneratedAndroidFirebaseAnalyticsPigeonUtils.INSTANCE.wrapError(thM12276exceptionOrNullimpl));
            } else {
                reply.reply(GeneratedAndroidFirebaseAnalyticsPigeonUtils.INSTANCE.wrapResult(null));
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$11$0(FirebaseAnalyticsHostApi firebaseAnalyticsHostApi, Object obj, BasicMessageChannel.Reply reply) {
            reply.getClass();
            obj.getClass();
            Object obj2 = ((List) obj).get(0);
            obj2.getClass();
            firebaseAnalyticsHostApi.logTransaction((String) obj2, new zz0(reply, 2));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit setUp$lambda$11$0$0(BasicMessageChannel.Reply reply, Result result) {
            Throwable thM12276exceptionOrNullimpl = Result.m12276exceptionOrNullimpl(result.m12282unboximpl());
            if (thM12276exceptionOrNullimpl != null) {
                reply.reply(GeneratedAndroidFirebaseAnalyticsPigeonUtils.INSTANCE.wrapError(thM12276exceptionOrNullimpl));
            } else {
                reply.reply(GeneratedAndroidFirebaseAnalyticsPigeonUtils.INSTANCE.wrapResult(null));
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$2$0(FirebaseAnalyticsHostApi firebaseAnalyticsHostApi, Object obj, BasicMessageChannel.Reply reply) {
            reply.getClass();
            obj.getClass();
            List list = (List) obj;
            Object obj2 = list.get(0);
            obj2.getClass();
            firebaseAnalyticsHostApi.setUserProperty((String) obj2, (String) list.get(1), new zz0(reply, 7));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit setUp$lambda$2$0$0(BasicMessageChannel.Reply reply, Result result) {
            Throwable thM12276exceptionOrNullimpl = Result.m12276exceptionOrNullimpl(result.m12282unboximpl());
            if (thM12276exceptionOrNullimpl != null) {
                reply.reply(GeneratedAndroidFirebaseAnalyticsPigeonUtils.INSTANCE.wrapError(thM12276exceptionOrNullimpl));
            } else {
                reply.reply(GeneratedAndroidFirebaseAnalyticsPigeonUtils.INSTANCE.wrapResult(null));
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$3$0(FirebaseAnalyticsHostApi firebaseAnalyticsHostApi, Object obj, BasicMessageChannel.Reply reply) {
            reply.getClass();
            obj.getClass();
            Object obj2 = ((List) obj).get(0);
            obj2.getClass();
            firebaseAnalyticsHostApi.setAnalyticsCollectionEnabled(((Boolean) obj2).booleanValue(), new zz0(reply, 5));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit setUp$lambda$3$0$0(BasicMessageChannel.Reply reply, Result result) {
            Throwable thM12276exceptionOrNullimpl = Result.m12276exceptionOrNullimpl(result.m12282unboximpl());
            if (thM12276exceptionOrNullimpl != null) {
                reply.reply(GeneratedAndroidFirebaseAnalyticsPigeonUtils.INSTANCE.wrapError(thM12276exceptionOrNullimpl));
            } else {
                reply.reply(GeneratedAndroidFirebaseAnalyticsPigeonUtils.INSTANCE.wrapResult(null));
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$4$0(FirebaseAnalyticsHostApi firebaseAnalyticsHostApi, Object obj, BasicMessageChannel.Reply reply) {
            reply.getClass();
            firebaseAnalyticsHostApi.resetAnalyticsData(new zz0(reply, 11));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit setUp$lambda$4$0$0(BasicMessageChannel.Reply reply, Result result) {
            Throwable thM12276exceptionOrNullimpl = Result.m12276exceptionOrNullimpl(result.m12282unboximpl());
            if (thM12276exceptionOrNullimpl != null) {
                reply.reply(GeneratedAndroidFirebaseAnalyticsPigeonUtils.INSTANCE.wrapError(thM12276exceptionOrNullimpl));
            } else {
                reply.reply(GeneratedAndroidFirebaseAnalyticsPigeonUtils.INSTANCE.wrapResult(null));
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$5$0(FirebaseAnalyticsHostApi firebaseAnalyticsHostApi, Object obj, BasicMessageChannel.Reply reply) {
            reply.getClass();
            obj.getClass();
            Object obj2 = ((List) obj).get(0);
            obj2.getClass();
            firebaseAnalyticsHostApi.setSessionTimeoutDuration(((Long) obj2).longValue(), new zz0(reply, 8));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit setUp$lambda$5$0$0(BasicMessageChannel.Reply reply, Result result) {
            Throwable thM12276exceptionOrNullimpl = Result.m12276exceptionOrNullimpl(result.m12282unboximpl());
            if (thM12276exceptionOrNullimpl != null) {
                reply.reply(GeneratedAndroidFirebaseAnalyticsPigeonUtils.INSTANCE.wrapError(thM12276exceptionOrNullimpl));
            } else {
                reply.reply(GeneratedAndroidFirebaseAnalyticsPigeonUtils.INSTANCE.wrapResult(null));
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$6$0(FirebaseAnalyticsHostApi firebaseAnalyticsHostApi, Object obj, BasicMessageChannel.Reply reply) {
            reply.getClass();
            obj.getClass();
            Object obj2 = ((List) obj).get(0);
            obj2.getClass();
            firebaseAnalyticsHostApi.setConsent((Map) obj2, new zz0(reply, 6));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit setUp$lambda$6$0$0(BasicMessageChannel.Reply reply, Result result) {
            Throwable thM12276exceptionOrNullimpl = Result.m12276exceptionOrNullimpl(result.m12282unboximpl());
            if (thM12276exceptionOrNullimpl != null) {
                reply.reply(GeneratedAndroidFirebaseAnalyticsPigeonUtils.INSTANCE.wrapError(thM12276exceptionOrNullimpl));
            } else {
                reply.reply(GeneratedAndroidFirebaseAnalyticsPigeonUtils.INSTANCE.wrapResult(null));
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$7$0(FirebaseAnalyticsHostApi firebaseAnalyticsHostApi, Object obj, BasicMessageChannel.Reply reply) {
            reply.getClass();
            obj.getClass();
            firebaseAnalyticsHostApi.setDefaultEventParameters((Map) ((List) obj).get(0), new zz0(reply, 0));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit setUp$lambda$7$0$0(BasicMessageChannel.Reply reply, Result result) {
            Throwable thM12276exceptionOrNullimpl = Result.m12276exceptionOrNullimpl(result.m12282unboximpl());
            if (thM12276exceptionOrNullimpl != null) {
                reply.reply(GeneratedAndroidFirebaseAnalyticsPigeonUtils.INSTANCE.wrapError(thM12276exceptionOrNullimpl));
            } else {
                reply.reply(GeneratedAndroidFirebaseAnalyticsPigeonUtils.INSTANCE.wrapResult(null));
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$8$0(FirebaseAnalyticsHostApi firebaseAnalyticsHostApi, Object obj, BasicMessageChannel.Reply reply) {
            reply.getClass();
            firebaseAnalyticsHostApi.getAppInstanceId(new zz0(reply, 10));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit setUp$lambda$8$0$0(BasicMessageChannel.Reply reply, Result result) {
            Throwable thM12276exceptionOrNullimpl = Result.m12276exceptionOrNullimpl(result.m12282unboximpl());
            if (thM12276exceptionOrNullimpl != null) {
                reply.reply(GeneratedAndroidFirebaseAnalyticsPigeonUtils.INSTANCE.wrapError(thM12276exceptionOrNullimpl));
            } else {
                Object objM12282unboximpl = result.m12282unboximpl();
                if (Result.m12279isFailureimpl(objM12282unboximpl)) {
                    objM12282unboximpl = null;
                }
                reply.reply(GeneratedAndroidFirebaseAnalyticsPigeonUtils.INSTANCE.wrapResult((String) objM12282unboximpl));
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$9$0(FirebaseAnalyticsHostApi firebaseAnalyticsHostApi, Object obj, BasicMessageChannel.Reply reply) {
            reply.getClass();
            firebaseAnalyticsHostApi.getSessionId(new zz0(reply, 4));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit setUp$lambda$9$0$0(BasicMessageChannel.Reply reply, Result result) {
            Throwable thM12276exceptionOrNullimpl = Result.m12276exceptionOrNullimpl(result.m12282unboximpl());
            if (thM12276exceptionOrNullimpl != null) {
                reply.reply(GeneratedAndroidFirebaseAnalyticsPigeonUtils.INSTANCE.wrapError(thM12276exceptionOrNullimpl));
            } else {
                Object objM12282unboximpl = result.m12282unboximpl();
                if (Result.m12279isFailureimpl(objM12282unboximpl)) {
                    objM12282unboximpl = null;
                }
                reply.reply(GeneratedAndroidFirebaseAnalyticsPigeonUtils.INSTANCE.wrapResult((Long) objM12282unboximpl));
            }
            return Unit.INSTANCE;
        }

        public final MessageCodec<Object> getCodec() {
            return (MessageCodec) codec$delegate.getValue();
        }

        public final void setUp(BinaryMessenger binaryMessenger, final FirebaseAnalyticsHostApi firebaseAnalyticsHostApi, String str) {
            binaryMessenger.getClass();
            str.getClass();
            String strConcat = str.length() > 0 ? ".".concat(str) : "";
            BasicMessageChannel basicMessageChannel = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.firebase_analytics_platform_interface.FirebaseAnalyticsHostApi.logEvent".concat(strConcat), getCodec());
            if (firebaseAnalyticsHostApi != null) {
                final int i = 0;
                basicMessageChannel.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: yz0
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        int i2 = i;
                        FirebaseAnalyticsHostApi firebaseAnalyticsHostApi2 = firebaseAnalyticsHostApi;
                        switch (i2) {
                            case 0:
                                FirebaseAnalyticsHostApi.Companion.setUp$lambda$0$0(firebaseAnalyticsHostApi2, obj, reply);
                                break;
                            case 1:
                                FirebaseAnalyticsHostApi.Companion.setUp$lambda$8$0(firebaseAnalyticsHostApi2, obj, reply);
                                break;
                            case 2:
                                FirebaseAnalyticsHostApi.Companion.setUp$lambda$9$0(firebaseAnalyticsHostApi2, obj, reply);
                                break;
                            case 3:
                                FirebaseAnalyticsHostApi.Companion.setUp$lambda$10$0(firebaseAnalyticsHostApi2, obj, reply);
                                break;
                            case 4:
                                FirebaseAnalyticsHostApi.Companion.setUp$lambda$11$0(firebaseAnalyticsHostApi2, obj, reply);
                                break;
                            case 5:
                                FirebaseAnalyticsHostApi.Companion.setUp$lambda$1$0(firebaseAnalyticsHostApi2, obj, reply);
                                break;
                            case 6:
                                FirebaseAnalyticsHostApi.Companion.setUp$lambda$2$0(firebaseAnalyticsHostApi2, obj, reply);
                                break;
                            case 7:
                                FirebaseAnalyticsHostApi.Companion.setUp$lambda$3$0(firebaseAnalyticsHostApi2, obj, reply);
                                break;
                            case 8:
                                FirebaseAnalyticsHostApi.Companion.setUp$lambda$4$0(firebaseAnalyticsHostApi2, obj, reply);
                                break;
                            case 9:
                                FirebaseAnalyticsHostApi.Companion.setUp$lambda$5$0(firebaseAnalyticsHostApi2, obj, reply);
                                break;
                            case 10:
                                FirebaseAnalyticsHostApi.Companion.setUp$lambda$6$0(firebaseAnalyticsHostApi2, obj, reply);
                                break;
                            default:
                                FirebaseAnalyticsHostApi.Companion.setUp$lambda$7$0(firebaseAnalyticsHostApi2, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel2 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.firebase_analytics_platform_interface.FirebaseAnalyticsHostApi.setUserId".concat(strConcat), getCodec());
            if (firebaseAnalyticsHostApi != null) {
                final int i2 = 5;
                basicMessageChannel2.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: yz0
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        int i3 = i2;
                        FirebaseAnalyticsHostApi firebaseAnalyticsHostApi2 = firebaseAnalyticsHostApi;
                        switch (i3) {
                            case 0:
                                FirebaseAnalyticsHostApi.Companion.setUp$lambda$0$0(firebaseAnalyticsHostApi2, obj, reply);
                                break;
                            case 1:
                                FirebaseAnalyticsHostApi.Companion.setUp$lambda$8$0(firebaseAnalyticsHostApi2, obj, reply);
                                break;
                            case 2:
                                FirebaseAnalyticsHostApi.Companion.setUp$lambda$9$0(firebaseAnalyticsHostApi2, obj, reply);
                                break;
                            case 3:
                                FirebaseAnalyticsHostApi.Companion.setUp$lambda$10$0(firebaseAnalyticsHostApi2, obj, reply);
                                break;
                            case 4:
                                FirebaseAnalyticsHostApi.Companion.setUp$lambda$11$0(firebaseAnalyticsHostApi2, obj, reply);
                                break;
                            case 5:
                                FirebaseAnalyticsHostApi.Companion.setUp$lambda$1$0(firebaseAnalyticsHostApi2, obj, reply);
                                break;
                            case 6:
                                FirebaseAnalyticsHostApi.Companion.setUp$lambda$2$0(firebaseAnalyticsHostApi2, obj, reply);
                                break;
                            case 7:
                                FirebaseAnalyticsHostApi.Companion.setUp$lambda$3$0(firebaseAnalyticsHostApi2, obj, reply);
                                break;
                            case 8:
                                FirebaseAnalyticsHostApi.Companion.setUp$lambda$4$0(firebaseAnalyticsHostApi2, obj, reply);
                                break;
                            case 9:
                                FirebaseAnalyticsHostApi.Companion.setUp$lambda$5$0(firebaseAnalyticsHostApi2, obj, reply);
                                break;
                            case 10:
                                FirebaseAnalyticsHostApi.Companion.setUp$lambda$6$0(firebaseAnalyticsHostApi2, obj, reply);
                                break;
                            default:
                                FirebaseAnalyticsHostApi.Companion.setUp$lambda$7$0(firebaseAnalyticsHostApi2, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel2.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel3 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.firebase_analytics_platform_interface.FirebaseAnalyticsHostApi.setUserProperty".concat(strConcat), getCodec());
            if (firebaseAnalyticsHostApi != null) {
                final int i3 = 6;
                basicMessageChannel3.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: yz0
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        int i4 = i3;
                        FirebaseAnalyticsHostApi firebaseAnalyticsHostApi2 = firebaseAnalyticsHostApi;
                        switch (i4) {
                            case 0:
                                FirebaseAnalyticsHostApi.Companion.setUp$lambda$0$0(firebaseAnalyticsHostApi2, obj, reply);
                                break;
                            case 1:
                                FirebaseAnalyticsHostApi.Companion.setUp$lambda$8$0(firebaseAnalyticsHostApi2, obj, reply);
                                break;
                            case 2:
                                FirebaseAnalyticsHostApi.Companion.setUp$lambda$9$0(firebaseAnalyticsHostApi2, obj, reply);
                                break;
                            case 3:
                                FirebaseAnalyticsHostApi.Companion.setUp$lambda$10$0(firebaseAnalyticsHostApi2, obj, reply);
                                break;
                            case 4:
                                FirebaseAnalyticsHostApi.Companion.setUp$lambda$11$0(firebaseAnalyticsHostApi2, obj, reply);
                                break;
                            case 5:
                                FirebaseAnalyticsHostApi.Companion.setUp$lambda$1$0(firebaseAnalyticsHostApi2, obj, reply);
                                break;
                            case 6:
                                FirebaseAnalyticsHostApi.Companion.setUp$lambda$2$0(firebaseAnalyticsHostApi2, obj, reply);
                                break;
                            case 7:
                                FirebaseAnalyticsHostApi.Companion.setUp$lambda$3$0(firebaseAnalyticsHostApi2, obj, reply);
                                break;
                            case 8:
                                FirebaseAnalyticsHostApi.Companion.setUp$lambda$4$0(firebaseAnalyticsHostApi2, obj, reply);
                                break;
                            case 9:
                                FirebaseAnalyticsHostApi.Companion.setUp$lambda$5$0(firebaseAnalyticsHostApi2, obj, reply);
                                break;
                            case 10:
                                FirebaseAnalyticsHostApi.Companion.setUp$lambda$6$0(firebaseAnalyticsHostApi2, obj, reply);
                                break;
                            default:
                                FirebaseAnalyticsHostApi.Companion.setUp$lambda$7$0(firebaseAnalyticsHostApi2, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel3.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel4 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.firebase_analytics_platform_interface.FirebaseAnalyticsHostApi.setAnalyticsCollectionEnabled".concat(strConcat), getCodec());
            if (firebaseAnalyticsHostApi != null) {
                final int i4 = 7;
                basicMessageChannel4.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: yz0
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        int i5 = i4;
                        FirebaseAnalyticsHostApi firebaseAnalyticsHostApi2 = firebaseAnalyticsHostApi;
                        switch (i5) {
                            case 0:
                                FirebaseAnalyticsHostApi.Companion.setUp$lambda$0$0(firebaseAnalyticsHostApi2, obj, reply);
                                break;
                            case 1:
                                FirebaseAnalyticsHostApi.Companion.setUp$lambda$8$0(firebaseAnalyticsHostApi2, obj, reply);
                                break;
                            case 2:
                                FirebaseAnalyticsHostApi.Companion.setUp$lambda$9$0(firebaseAnalyticsHostApi2, obj, reply);
                                break;
                            case 3:
                                FirebaseAnalyticsHostApi.Companion.setUp$lambda$10$0(firebaseAnalyticsHostApi2, obj, reply);
                                break;
                            case 4:
                                FirebaseAnalyticsHostApi.Companion.setUp$lambda$11$0(firebaseAnalyticsHostApi2, obj, reply);
                                break;
                            case 5:
                                FirebaseAnalyticsHostApi.Companion.setUp$lambda$1$0(firebaseAnalyticsHostApi2, obj, reply);
                                break;
                            case 6:
                                FirebaseAnalyticsHostApi.Companion.setUp$lambda$2$0(firebaseAnalyticsHostApi2, obj, reply);
                                break;
                            case 7:
                                FirebaseAnalyticsHostApi.Companion.setUp$lambda$3$0(firebaseAnalyticsHostApi2, obj, reply);
                                break;
                            case 8:
                                FirebaseAnalyticsHostApi.Companion.setUp$lambda$4$0(firebaseAnalyticsHostApi2, obj, reply);
                                break;
                            case 9:
                                FirebaseAnalyticsHostApi.Companion.setUp$lambda$5$0(firebaseAnalyticsHostApi2, obj, reply);
                                break;
                            case 10:
                                FirebaseAnalyticsHostApi.Companion.setUp$lambda$6$0(firebaseAnalyticsHostApi2, obj, reply);
                                break;
                            default:
                                FirebaseAnalyticsHostApi.Companion.setUp$lambda$7$0(firebaseAnalyticsHostApi2, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel4.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel5 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.firebase_analytics_platform_interface.FirebaseAnalyticsHostApi.resetAnalyticsData".concat(strConcat), getCodec());
            if (firebaseAnalyticsHostApi != null) {
                final int i5 = 8;
                basicMessageChannel5.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: yz0
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        int i6 = i5;
                        FirebaseAnalyticsHostApi firebaseAnalyticsHostApi2 = firebaseAnalyticsHostApi;
                        switch (i6) {
                            case 0:
                                FirebaseAnalyticsHostApi.Companion.setUp$lambda$0$0(firebaseAnalyticsHostApi2, obj, reply);
                                break;
                            case 1:
                                FirebaseAnalyticsHostApi.Companion.setUp$lambda$8$0(firebaseAnalyticsHostApi2, obj, reply);
                                break;
                            case 2:
                                FirebaseAnalyticsHostApi.Companion.setUp$lambda$9$0(firebaseAnalyticsHostApi2, obj, reply);
                                break;
                            case 3:
                                FirebaseAnalyticsHostApi.Companion.setUp$lambda$10$0(firebaseAnalyticsHostApi2, obj, reply);
                                break;
                            case 4:
                                FirebaseAnalyticsHostApi.Companion.setUp$lambda$11$0(firebaseAnalyticsHostApi2, obj, reply);
                                break;
                            case 5:
                                FirebaseAnalyticsHostApi.Companion.setUp$lambda$1$0(firebaseAnalyticsHostApi2, obj, reply);
                                break;
                            case 6:
                                FirebaseAnalyticsHostApi.Companion.setUp$lambda$2$0(firebaseAnalyticsHostApi2, obj, reply);
                                break;
                            case 7:
                                FirebaseAnalyticsHostApi.Companion.setUp$lambda$3$0(firebaseAnalyticsHostApi2, obj, reply);
                                break;
                            case 8:
                                FirebaseAnalyticsHostApi.Companion.setUp$lambda$4$0(firebaseAnalyticsHostApi2, obj, reply);
                                break;
                            case 9:
                                FirebaseAnalyticsHostApi.Companion.setUp$lambda$5$0(firebaseAnalyticsHostApi2, obj, reply);
                                break;
                            case 10:
                                FirebaseAnalyticsHostApi.Companion.setUp$lambda$6$0(firebaseAnalyticsHostApi2, obj, reply);
                                break;
                            default:
                                FirebaseAnalyticsHostApi.Companion.setUp$lambda$7$0(firebaseAnalyticsHostApi2, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel5.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel6 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.firebase_analytics_platform_interface.FirebaseAnalyticsHostApi.setSessionTimeoutDuration".concat(strConcat), getCodec());
            if (firebaseAnalyticsHostApi != null) {
                final int i6 = 9;
                basicMessageChannel6.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: yz0
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        int i7 = i6;
                        FirebaseAnalyticsHostApi firebaseAnalyticsHostApi2 = firebaseAnalyticsHostApi;
                        switch (i7) {
                            case 0:
                                FirebaseAnalyticsHostApi.Companion.setUp$lambda$0$0(firebaseAnalyticsHostApi2, obj, reply);
                                break;
                            case 1:
                                FirebaseAnalyticsHostApi.Companion.setUp$lambda$8$0(firebaseAnalyticsHostApi2, obj, reply);
                                break;
                            case 2:
                                FirebaseAnalyticsHostApi.Companion.setUp$lambda$9$0(firebaseAnalyticsHostApi2, obj, reply);
                                break;
                            case 3:
                                FirebaseAnalyticsHostApi.Companion.setUp$lambda$10$0(firebaseAnalyticsHostApi2, obj, reply);
                                break;
                            case 4:
                                FirebaseAnalyticsHostApi.Companion.setUp$lambda$11$0(firebaseAnalyticsHostApi2, obj, reply);
                                break;
                            case 5:
                                FirebaseAnalyticsHostApi.Companion.setUp$lambda$1$0(firebaseAnalyticsHostApi2, obj, reply);
                                break;
                            case 6:
                                FirebaseAnalyticsHostApi.Companion.setUp$lambda$2$0(firebaseAnalyticsHostApi2, obj, reply);
                                break;
                            case 7:
                                FirebaseAnalyticsHostApi.Companion.setUp$lambda$3$0(firebaseAnalyticsHostApi2, obj, reply);
                                break;
                            case 8:
                                FirebaseAnalyticsHostApi.Companion.setUp$lambda$4$0(firebaseAnalyticsHostApi2, obj, reply);
                                break;
                            case 9:
                                FirebaseAnalyticsHostApi.Companion.setUp$lambda$5$0(firebaseAnalyticsHostApi2, obj, reply);
                                break;
                            case 10:
                                FirebaseAnalyticsHostApi.Companion.setUp$lambda$6$0(firebaseAnalyticsHostApi2, obj, reply);
                                break;
                            default:
                                FirebaseAnalyticsHostApi.Companion.setUp$lambda$7$0(firebaseAnalyticsHostApi2, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel6.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel7 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.firebase_analytics_platform_interface.FirebaseAnalyticsHostApi.setConsent".concat(strConcat), getCodec());
            if (firebaseAnalyticsHostApi != null) {
                final int i7 = 10;
                basicMessageChannel7.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: yz0
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        int i8 = i7;
                        FirebaseAnalyticsHostApi firebaseAnalyticsHostApi2 = firebaseAnalyticsHostApi;
                        switch (i8) {
                            case 0:
                                FirebaseAnalyticsHostApi.Companion.setUp$lambda$0$0(firebaseAnalyticsHostApi2, obj, reply);
                                break;
                            case 1:
                                FirebaseAnalyticsHostApi.Companion.setUp$lambda$8$0(firebaseAnalyticsHostApi2, obj, reply);
                                break;
                            case 2:
                                FirebaseAnalyticsHostApi.Companion.setUp$lambda$9$0(firebaseAnalyticsHostApi2, obj, reply);
                                break;
                            case 3:
                                FirebaseAnalyticsHostApi.Companion.setUp$lambda$10$0(firebaseAnalyticsHostApi2, obj, reply);
                                break;
                            case 4:
                                FirebaseAnalyticsHostApi.Companion.setUp$lambda$11$0(firebaseAnalyticsHostApi2, obj, reply);
                                break;
                            case 5:
                                FirebaseAnalyticsHostApi.Companion.setUp$lambda$1$0(firebaseAnalyticsHostApi2, obj, reply);
                                break;
                            case 6:
                                FirebaseAnalyticsHostApi.Companion.setUp$lambda$2$0(firebaseAnalyticsHostApi2, obj, reply);
                                break;
                            case 7:
                                FirebaseAnalyticsHostApi.Companion.setUp$lambda$3$0(firebaseAnalyticsHostApi2, obj, reply);
                                break;
                            case 8:
                                FirebaseAnalyticsHostApi.Companion.setUp$lambda$4$0(firebaseAnalyticsHostApi2, obj, reply);
                                break;
                            case 9:
                                FirebaseAnalyticsHostApi.Companion.setUp$lambda$5$0(firebaseAnalyticsHostApi2, obj, reply);
                                break;
                            case 10:
                                FirebaseAnalyticsHostApi.Companion.setUp$lambda$6$0(firebaseAnalyticsHostApi2, obj, reply);
                                break;
                            default:
                                FirebaseAnalyticsHostApi.Companion.setUp$lambda$7$0(firebaseAnalyticsHostApi2, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel7.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel8 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.firebase_analytics_platform_interface.FirebaseAnalyticsHostApi.setDefaultEventParameters".concat(strConcat), getCodec());
            if (firebaseAnalyticsHostApi != null) {
                final int i8 = 11;
                basicMessageChannel8.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: yz0
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        int i9 = i8;
                        FirebaseAnalyticsHostApi firebaseAnalyticsHostApi2 = firebaseAnalyticsHostApi;
                        switch (i9) {
                            case 0:
                                FirebaseAnalyticsHostApi.Companion.setUp$lambda$0$0(firebaseAnalyticsHostApi2, obj, reply);
                                break;
                            case 1:
                                FirebaseAnalyticsHostApi.Companion.setUp$lambda$8$0(firebaseAnalyticsHostApi2, obj, reply);
                                break;
                            case 2:
                                FirebaseAnalyticsHostApi.Companion.setUp$lambda$9$0(firebaseAnalyticsHostApi2, obj, reply);
                                break;
                            case 3:
                                FirebaseAnalyticsHostApi.Companion.setUp$lambda$10$0(firebaseAnalyticsHostApi2, obj, reply);
                                break;
                            case 4:
                                FirebaseAnalyticsHostApi.Companion.setUp$lambda$11$0(firebaseAnalyticsHostApi2, obj, reply);
                                break;
                            case 5:
                                FirebaseAnalyticsHostApi.Companion.setUp$lambda$1$0(firebaseAnalyticsHostApi2, obj, reply);
                                break;
                            case 6:
                                FirebaseAnalyticsHostApi.Companion.setUp$lambda$2$0(firebaseAnalyticsHostApi2, obj, reply);
                                break;
                            case 7:
                                FirebaseAnalyticsHostApi.Companion.setUp$lambda$3$0(firebaseAnalyticsHostApi2, obj, reply);
                                break;
                            case 8:
                                FirebaseAnalyticsHostApi.Companion.setUp$lambda$4$0(firebaseAnalyticsHostApi2, obj, reply);
                                break;
                            case 9:
                                FirebaseAnalyticsHostApi.Companion.setUp$lambda$5$0(firebaseAnalyticsHostApi2, obj, reply);
                                break;
                            case 10:
                                FirebaseAnalyticsHostApi.Companion.setUp$lambda$6$0(firebaseAnalyticsHostApi2, obj, reply);
                                break;
                            default:
                                FirebaseAnalyticsHostApi.Companion.setUp$lambda$7$0(firebaseAnalyticsHostApi2, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel8.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel9 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.firebase_analytics_platform_interface.FirebaseAnalyticsHostApi.getAppInstanceId".concat(strConcat), getCodec());
            if (firebaseAnalyticsHostApi != null) {
                final int i9 = 1;
                basicMessageChannel9.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: yz0
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        int i10 = i9;
                        FirebaseAnalyticsHostApi firebaseAnalyticsHostApi2 = firebaseAnalyticsHostApi;
                        switch (i10) {
                            case 0:
                                FirebaseAnalyticsHostApi.Companion.setUp$lambda$0$0(firebaseAnalyticsHostApi2, obj, reply);
                                break;
                            case 1:
                                FirebaseAnalyticsHostApi.Companion.setUp$lambda$8$0(firebaseAnalyticsHostApi2, obj, reply);
                                break;
                            case 2:
                                FirebaseAnalyticsHostApi.Companion.setUp$lambda$9$0(firebaseAnalyticsHostApi2, obj, reply);
                                break;
                            case 3:
                                FirebaseAnalyticsHostApi.Companion.setUp$lambda$10$0(firebaseAnalyticsHostApi2, obj, reply);
                                break;
                            case 4:
                                FirebaseAnalyticsHostApi.Companion.setUp$lambda$11$0(firebaseAnalyticsHostApi2, obj, reply);
                                break;
                            case 5:
                                FirebaseAnalyticsHostApi.Companion.setUp$lambda$1$0(firebaseAnalyticsHostApi2, obj, reply);
                                break;
                            case 6:
                                FirebaseAnalyticsHostApi.Companion.setUp$lambda$2$0(firebaseAnalyticsHostApi2, obj, reply);
                                break;
                            case 7:
                                FirebaseAnalyticsHostApi.Companion.setUp$lambda$3$0(firebaseAnalyticsHostApi2, obj, reply);
                                break;
                            case 8:
                                FirebaseAnalyticsHostApi.Companion.setUp$lambda$4$0(firebaseAnalyticsHostApi2, obj, reply);
                                break;
                            case 9:
                                FirebaseAnalyticsHostApi.Companion.setUp$lambda$5$0(firebaseAnalyticsHostApi2, obj, reply);
                                break;
                            case 10:
                                FirebaseAnalyticsHostApi.Companion.setUp$lambda$6$0(firebaseAnalyticsHostApi2, obj, reply);
                                break;
                            default:
                                FirebaseAnalyticsHostApi.Companion.setUp$lambda$7$0(firebaseAnalyticsHostApi2, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel9.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel10 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.firebase_analytics_platform_interface.FirebaseAnalyticsHostApi.getSessionId".concat(strConcat), getCodec());
            if (firebaseAnalyticsHostApi != null) {
                final int i10 = 2;
                basicMessageChannel10.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: yz0
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        int i11 = i10;
                        FirebaseAnalyticsHostApi firebaseAnalyticsHostApi2 = firebaseAnalyticsHostApi;
                        switch (i11) {
                            case 0:
                                FirebaseAnalyticsHostApi.Companion.setUp$lambda$0$0(firebaseAnalyticsHostApi2, obj, reply);
                                break;
                            case 1:
                                FirebaseAnalyticsHostApi.Companion.setUp$lambda$8$0(firebaseAnalyticsHostApi2, obj, reply);
                                break;
                            case 2:
                                FirebaseAnalyticsHostApi.Companion.setUp$lambda$9$0(firebaseAnalyticsHostApi2, obj, reply);
                                break;
                            case 3:
                                FirebaseAnalyticsHostApi.Companion.setUp$lambda$10$0(firebaseAnalyticsHostApi2, obj, reply);
                                break;
                            case 4:
                                FirebaseAnalyticsHostApi.Companion.setUp$lambda$11$0(firebaseAnalyticsHostApi2, obj, reply);
                                break;
                            case 5:
                                FirebaseAnalyticsHostApi.Companion.setUp$lambda$1$0(firebaseAnalyticsHostApi2, obj, reply);
                                break;
                            case 6:
                                FirebaseAnalyticsHostApi.Companion.setUp$lambda$2$0(firebaseAnalyticsHostApi2, obj, reply);
                                break;
                            case 7:
                                FirebaseAnalyticsHostApi.Companion.setUp$lambda$3$0(firebaseAnalyticsHostApi2, obj, reply);
                                break;
                            case 8:
                                FirebaseAnalyticsHostApi.Companion.setUp$lambda$4$0(firebaseAnalyticsHostApi2, obj, reply);
                                break;
                            case 9:
                                FirebaseAnalyticsHostApi.Companion.setUp$lambda$5$0(firebaseAnalyticsHostApi2, obj, reply);
                                break;
                            case 10:
                                FirebaseAnalyticsHostApi.Companion.setUp$lambda$6$0(firebaseAnalyticsHostApi2, obj, reply);
                                break;
                            default:
                                FirebaseAnalyticsHostApi.Companion.setUp$lambda$7$0(firebaseAnalyticsHostApi2, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel10.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel11 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.firebase_analytics_platform_interface.FirebaseAnalyticsHostApi.initiateOnDeviceConversionMeasurement".concat(strConcat), getCodec());
            if (firebaseAnalyticsHostApi != null) {
                final int i11 = 3;
                basicMessageChannel11.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: yz0
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        int i12 = i11;
                        FirebaseAnalyticsHostApi firebaseAnalyticsHostApi2 = firebaseAnalyticsHostApi;
                        switch (i12) {
                            case 0:
                                FirebaseAnalyticsHostApi.Companion.setUp$lambda$0$0(firebaseAnalyticsHostApi2, obj, reply);
                                break;
                            case 1:
                                FirebaseAnalyticsHostApi.Companion.setUp$lambda$8$0(firebaseAnalyticsHostApi2, obj, reply);
                                break;
                            case 2:
                                FirebaseAnalyticsHostApi.Companion.setUp$lambda$9$0(firebaseAnalyticsHostApi2, obj, reply);
                                break;
                            case 3:
                                FirebaseAnalyticsHostApi.Companion.setUp$lambda$10$0(firebaseAnalyticsHostApi2, obj, reply);
                                break;
                            case 4:
                                FirebaseAnalyticsHostApi.Companion.setUp$lambda$11$0(firebaseAnalyticsHostApi2, obj, reply);
                                break;
                            case 5:
                                FirebaseAnalyticsHostApi.Companion.setUp$lambda$1$0(firebaseAnalyticsHostApi2, obj, reply);
                                break;
                            case 6:
                                FirebaseAnalyticsHostApi.Companion.setUp$lambda$2$0(firebaseAnalyticsHostApi2, obj, reply);
                                break;
                            case 7:
                                FirebaseAnalyticsHostApi.Companion.setUp$lambda$3$0(firebaseAnalyticsHostApi2, obj, reply);
                                break;
                            case 8:
                                FirebaseAnalyticsHostApi.Companion.setUp$lambda$4$0(firebaseAnalyticsHostApi2, obj, reply);
                                break;
                            case 9:
                                FirebaseAnalyticsHostApi.Companion.setUp$lambda$5$0(firebaseAnalyticsHostApi2, obj, reply);
                                break;
                            case 10:
                                FirebaseAnalyticsHostApi.Companion.setUp$lambda$6$0(firebaseAnalyticsHostApi2, obj, reply);
                                break;
                            default:
                                FirebaseAnalyticsHostApi.Companion.setUp$lambda$7$0(firebaseAnalyticsHostApi2, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel11.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel12 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.firebase_analytics_platform_interface.FirebaseAnalyticsHostApi.logTransaction".concat(strConcat), getCodec());
            if (firebaseAnalyticsHostApi == null) {
                basicMessageChannel12.setMessageHandler(null);
            } else {
                final int i12 = 4;
                basicMessageChannel12.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: yz0
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        int i13 = i12;
                        FirebaseAnalyticsHostApi firebaseAnalyticsHostApi2 = firebaseAnalyticsHostApi;
                        switch (i13) {
                            case 0:
                                FirebaseAnalyticsHostApi.Companion.setUp$lambda$0$0(firebaseAnalyticsHostApi2, obj, reply);
                                break;
                            case 1:
                                FirebaseAnalyticsHostApi.Companion.setUp$lambda$8$0(firebaseAnalyticsHostApi2, obj, reply);
                                break;
                            case 2:
                                FirebaseAnalyticsHostApi.Companion.setUp$lambda$9$0(firebaseAnalyticsHostApi2, obj, reply);
                                break;
                            case 3:
                                FirebaseAnalyticsHostApi.Companion.setUp$lambda$10$0(firebaseAnalyticsHostApi2, obj, reply);
                                break;
                            case 4:
                                FirebaseAnalyticsHostApi.Companion.setUp$lambda$11$0(firebaseAnalyticsHostApi2, obj, reply);
                                break;
                            case 5:
                                FirebaseAnalyticsHostApi.Companion.setUp$lambda$1$0(firebaseAnalyticsHostApi2, obj, reply);
                                break;
                            case 6:
                                FirebaseAnalyticsHostApi.Companion.setUp$lambda$2$0(firebaseAnalyticsHostApi2, obj, reply);
                                break;
                            case 7:
                                FirebaseAnalyticsHostApi.Companion.setUp$lambda$3$0(firebaseAnalyticsHostApi2, obj, reply);
                                break;
                            case 8:
                                FirebaseAnalyticsHostApi.Companion.setUp$lambda$4$0(firebaseAnalyticsHostApi2, obj, reply);
                                break;
                            case 9:
                                FirebaseAnalyticsHostApi.Companion.setUp$lambda$5$0(firebaseAnalyticsHostApi2, obj, reply);
                                break;
                            case 10:
                                FirebaseAnalyticsHostApi.Companion.setUp$lambda$6$0(firebaseAnalyticsHostApi2, obj, reply);
                                break;
                            default:
                                FirebaseAnalyticsHostApi.Companion.setUp$lambda$7$0(firebaseAnalyticsHostApi2, obj, reply);
                                break;
                        }
                    }
                });
            }
        }

        public final void setUp(BinaryMessenger binaryMessenger, FirebaseAnalyticsHostApi firebaseAnalyticsHostApi) {
            binaryMessenger.getClass();
            setUp$default(this, binaryMessenger, firebaseAnalyticsHostApi, null, 4, null);
        }
    }
}
