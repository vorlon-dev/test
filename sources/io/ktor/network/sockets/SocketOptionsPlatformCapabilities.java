package io.ktor.network.sockets;

import java.io.IOException;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.net.SocketOption;
import java.nio.channels.DatagramChannel;
import java.nio.channels.ServerSocketChannel;
import java.nio.channels.SocketChannel;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import p000.gu0;
import p000.j10;
import p000.jh2;
import p000.n32;
import p000.nr0;
import p000.nz1;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class SocketOptionsPlatformCapabilities {
    public static final SocketOptionsPlatformCapabilities INSTANCE;
    private static final Method channelSetOption;
    private static final Method datagramSetOption;
    private static final Method serverChannelSetOption;
    private static final Map<String, Field> standardSocketOptions;

    static {
        Method method;
        Method method2;
        Class<?> cls;
        Method[] methods;
        int length;
        int i;
        Class<?> cls2;
        Method[] methods2;
        int length2;
        int i2;
        Map map = nr0.f11321a;
        INSTANCE = new SocketOptionsPlatformCapabilities();
        try {
            try {
                try {
                    Field[] fields = Class.forName("java.net.StandardSocketOptions").getFields();
                    if (fields != null) {
                        ArrayList arrayList = new ArrayList();
                        for (Field field : fields) {
                            int modifiers = field.getModifiers();
                            if (Modifier.isStatic(modifiers) && Modifier.isFinal(modifiers) && Modifier.isPublic(modifiers)) {
                                arrayList.add(field);
                            }
                        }
                        int iM6505K = jh2.m6505K(j10.m6215t0(arrayList, 10));
                        if (iM6505K < 16) {
                            iM6505K = 16;
                        }
                        Map linkedHashMap = new LinkedHashMap(iM6505K);
                        for (Object obj : arrayList) {
                            String name = ((Field) obj).getName();
                            name.getClass();
                            linkedHashMap.put(name, obj);
                        }
                        map = linkedHashMap;
                    }
                    while (true) {
                        if (i2 >= length2) {
                            method = null;
                            break;
                        }
                        method = methods2[i2];
                        int modifiers2 = method.getModifiers();
                        if (Modifier.isPublic(modifiers2) && !Modifier.isStatic(modifiers2) && nz1.m7903b(method.getName(), "setOption") && method.getParameterTypes().length == 2 && nz1.m7903b(method.getReturnType(), cls2) && nz1.m7903b(method.getParameterTypes()[0], SocketOption.class) && nz1.m7903b(method.getParameterTypes()[1], Object.class)) {
                            break;
                        } else {
                            i2++;
                        }
                    }
                    while (true) {
                        if (i >= length) {
                            method2 = null;
                            break;
                        }
                        method2 = methods[i];
                        int modifiers3 = method2.getModifiers();
                        if (Modifier.isPublic(modifiers3) && !Modifier.isStatic(modifiers3) && nz1.m7903b(method2.getName(), "setOption") && method2.getParameterTypes().length == 2 && nz1.m7903b(method2.getReturnType(), cls) && nz1.m7903b(method2.getParameterTypes()[0], SocketOption.class) && nz1.m7903b(method2.getParameterTypes()[1], Object.class)) {
                            break;
                        } else {
                            i++;
                        }
                    }
                } catch (Throwable unused) {
                }
                cls2 = Class.forName("java.nio.channels.SocketChannel");
                methods2 = cls2.getMethods();
                methods2.getClass();
                length2 = methods2.length;
                i2 = 0;
            } catch (Throwable unused2) {
            }
            cls = Class.forName("java.nio.channels.ServerSocketChannel");
            methods = cls.getMethods();
            methods.getClass();
            length = methods.length;
            i = 0;
        } catch (Throwable unused3) {
        }
        standardSocketOptions = map;
        Method method3 = null;
        channelSetOption = method;
        serverChannelSetOption = method2;
        try {
            Class<?> cls3 = Class.forName("java.nio.channels.DatagramChannel");
            Method[] methods3 = cls3.getMethods();
            methods3.getClass();
            for (Method method4 : methods3) {
                int modifiers4 = method4.getModifiers();
                if (Modifier.isPublic(modifiers4) && !Modifier.isStatic(modifiers4) && nz1.m7903b(method4.getName(), "setOption") && method4.getParameterTypes().length == 2 && nz1.m7903b(method4.getReturnType(), cls3) && nz1.m7903b(method4.getParameterTypes()[0], SocketOption.class) && nz1.m7903b(method4.getParameterTypes()[1], Object.class)) {
                    method3 = method4;
                    break;
                }
            }
        } catch (Throwable unused4) {
        }
        datagramSetOption = method3;
    }

    private SocketOptionsPlatformCapabilities() {
    }

    private final Object socketOption(String str) throws IOException {
        Object obj;
        Field field = standardSocketOptions.get(str);
        if (field != null && (obj = field.get(null)) != null) {
            return obj;
        }
        gu0.m4318i(n32.m7633i("Socket option ", str, " is not supported"));
        return null;
    }

    public final void setReusePort(SocketChannel socketChannel) throws IllegalAccessException, IOException, InvocationTargetException {
        socketChannel.getClass();
        Object objSocketOption = socketOption("SO_REUSEPORT");
        Method method = channelSetOption;
        method.getClass();
        method.invoke(socketChannel, objSocketOption, Boolean.TRUE);
    }

    public final void setReusePort(ServerSocketChannel serverSocketChannel) throws IllegalAccessException, IOException, InvocationTargetException {
        serverSocketChannel.getClass();
        Object objSocketOption = socketOption("SO_REUSEPORT");
        Method method = serverChannelSetOption;
        method.getClass();
        method.invoke(serverSocketChannel, objSocketOption, Boolean.TRUE);
    }

    public final void setReusePort(DatagramChannel datagramChannel) throws IllegalAccessException, IOException, InvocationTargetException {
        datagramChannel.getClass();
        Object objSocketOption = socketOption("SO_REUSEPORT");
        Method method = datagramSetOption;
        method.getClass();
        method.invoke(datagramChannel, objSocketOption, Boolean.TRUE);
    }
}
