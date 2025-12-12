/*
* Licensed to the Apache Software Foundation (ASF) under one or more
* contributor license agreements.  See the NOTICE file distributed with
* this work for additional information regarding copyright ownership.
* The ASF licenses this file to You under the Apache License, Version 2.0
* (the "License"); you may not use this file except in compliance with
* the License.  You may obtain a copy of the License at
*
*     http://www.apache.org/licenses/LICENSE-2.0
*
* Unless required by applicable law or agreed to in writing, software
* distributed under the License is distributed on an "AS IS" BASIS,
* WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
* See the License for the specific language governing permissions and
* limitations under the License.
*/

package com.bdsw.proto.service;

import org.apache.dubbo.common.stream.StreamObserver;
import org.apache.dubbo.common.URL;
import org.apache.dubbo.rpc.Invoker;
import org.apache.dubbo.rpc.PathResolver;
import org.apache.dubbo.rpc.RpcException;
import org.apache.dubbo.rpc.ServerService;
import org.apache.dubbo.rpc.TriRpcStatus;
import org.apache.dubbo.rpc.model.MethodDescriptor;
import org.apache.dubbo.rpc.model.ServiceDescriptor;
import org.apache.dubbo.rpc.model.StubMethodDescriptor;
import org.apache.dubbo.rpc.model.StubServiceDescriptor;
import org.apache.dubbo.rpc.stub.BiStreamMethodHandler;
import org.apache.dubbo.rpc.stub.ServerStreamMethodHandler;
import org.apache.dubbo.rpc.stub.StubInvocationUtil;
import org.apache.dubbo.rpc.stub.StubInvoker;
import org.apache.dubbo.rpc.stub.StubMethodHandler;
import org.apache.dubbo.rpc.stub.StubSuppliers;
import org.apache.dubbo.rpc.stub.UnaryStubMethodHandler;

import com.google.protobuf.Message;

import java.util.HashMap;
import java.util.Map;
import java.util.function.BiConsumer;
import java.util.concurrent.CompletableFuture;

public final class DubboAuthServiceTriple {

    public static final String SERVICE_NAME = AuthService.SERVICE_NAME;

    private static final StubServiceDescriptor serviceDescriptor = new StubServiceDescriptor(SERVICE_NAME,AuthService.class);

    static {
        org.apache.dubbo.rpc.protocol.tri.service.SchemaDescriptorRegistry.addSchemaDescriptor(SERVICE_NAME,AuthServiceProto.getDescriptor());
        StubSuppliers.addSupplier(SERVICE_NAME, DubboAuthServiceTriple::newStub);
        StubSuppliers.addSupplier(AuthService.JAVA_SERVICE_NAME,  DubboAuthServiceTriple::newStub);
        StubSuppliers.addDescriptor(SERVICE_NAME, serviceDescriptor);
        StubSuppliers.addDescriptor(AuthService.JAVA_SERVICE_NAME, serviceDescriptor);
    }

    @SuppressWarnings("all")
    public static AuthService newStub(Invoker<?> invoker) {
        return new AuthServiceStub((Invoker<AuthService>)invoker);
    }

    /**
         * <pre>
         *  密码登录
         * </pre>
         */
    private static final StubMethodDescriptor loginByPasswordMethod = new StubMethodDescriptor("loginByPassword",
    PasswordLoginRequest.class, LoginResponse.class, MethodDescriptor.RpcType.UNARY,
    obj -> ((Message) obj).toByteArray(), obj -> ((Message) obj).toByteArray(), PasswordLoginRequest::parseFrom,
    LoginResponse::parseFrom);

    private static final StubMethodDescriptor loginByPasswordAsyncMethod = new StubMethodDescriptor("loginByPassword",
    PasswordLoginRequest.class, CompletableFuture.class, MethodDescriptor.RpcType.UNARY,
    obj -> ((Message) obj).toByteArray(), obj -> ((Message) obj).toByteArray(), PasswordLoginRequest::parseFrom,
    LoginResponse::parseFrom);

    private static final StubMethodDescriptor loginByPasswordProxyAsyncMethod = new StubMethodDescriptor("loginByPasswordAsync",
    PasswordLoginRequest.class, LoginResponse.class, MethodDescriptor.RpcType.UNARY,
    obj -> ((Message) obj).toByteArray(), obj -> ((Message) obj).toByteArray(), PasswordLoginRequest::parseFrom,
    LoginResponse::parseFrom);
    /**
         * <pre>
         *  Token登录/验证
         * </pre>
         */
    private static final StubMethodDescriptor loginByTokenMethod = new StubMethodDescriptor("loginByToken",
    TokenLoginRequest.class, LoginResponse.class, MethodDescriptor.RpcType.UNARY,
    obj -> ((Message) obj).toByteArray(), obj -> ((Message) obj).toByteArray(), TokenLoginRequest::parseFrom,
    LoginResponse::parseFrom);

    private static final StubMethodDescriptor loginByTokenAsyncMethod = new StubMethodDescriptor("loginByToken",
    TokenLoginRequest.class, CompletableFuture.class, MethodDescriptor.RpcType.UNARY,
    obj -> ((Message) obj).toByteArray(), obj -> ((Message) obj).toByteArray(), TokenLoginRequest::parseFrom,
    LoginResponse::parseFrom);

    private static final StubMethodDescriptor loginByTokenProxyAsyncMethod = new StubMethodDescriptor("loginByTokenAsync",
    TokenLoginRequest.class, LoginResponse.class, MethodDescriptor.RpcType.UNARY,
    obj -> ((Message) obj).toByteArray(), obj -> ((Message) obj).toByteArray(), TokenLoginRequest::parseFrom,
    LoginResponse::parseFrom);
    /**
         * <pre>
         *  二维码登录（生成二维码）
         * </pre>
         */
    private static final StubMethodDescriptor generateLoginQRCodeMethod = new StubMethodDescriptor("generateLoginQRCode",
    GenerateQRCodeRequest.class, QRCodeResponse.class, MethodDescriptor.RpcType.UNARY,
    obj -> ((Message) obj).toByteArray(), obj -> ((Message) obj).toByteArray(), GenerateQRCodeRequest::parseFrom,
    QRCodeResponse::parseFrom);

    private static final StubMethodDescriptor generateLoginQRCodeAsyncMethod = new StubMethodDescriptor("generateLoginQRCode",
    GenerateQRCodeRequest.class, CompletableFuture.class, MethodDescriptor.RpcType.UNARY,
    obj -> ((Message) obj).toByteArray(), obj -> ((Message) obj).toByteArray(), GenerateQRCodeRequest::parseFrom,
    QRCodeResponse::parseFrom);

    private static final StubMethodDescriptor generateLoginQRCodeProxyAsyncMethod = new StubMethodDescriptor("generateLoginQRCodeAsync",
    GenerateQRCodeRequest.class, QRCodeResponse.class, MethodDescriptor.RpcType.UNARY,
    obj -> ((Message) obj).toByteArray(), obj -> ((Message) obj).toByteArray(), GenerateQRCodeRequest::parseFrom,
    QRCodeResponse::parseFrom);
    /**
         * <pre>
         *  二维码登录（扫码确认）
         * </pre>
         */
    private static final StubMethodDescriptor confirmQRCodeLoginMethod = new StubMethodDescriptor("confirmQRCodeLogin",
    ConfirmQRCodeRequest.class, LoginResponse.class, MethodDescriptor.RpcType.UNARY,
    obj -> ((Message) obj).toByteArray(), obj -> ((Message) obj).toByteArray(), ConfirmQRCodeRequest::parseFrom,
    LoginResponse::parseFrom);

    private static final StubMethodDescriptor confirmQRCodeLoginAsyncMethod = new StubMethodDescriptor("confirmQRCodeLogin",
    ConfirmQRCodeRequest.class, CompletableFuture.class, MethodDescriptor.RpcType.UNARY,
    obj -> ((Message) obj).toByteArray(), obj -> ((Message) obj).toByteArray(), ConfirmQRCodeRequest::parseFrom,
    LoginResponse::parseFrom);

    private static final StubMethodDescriptor confirmQRCodeLoginProxyAsyncMethod = new StubMethodDescriptor("confirmQRCodeLoginAsync",
    ConfirmQRCodeRequest.class, LoginResponse.class, MethodDescriptor.RpcType.UNARY,
    obj -> ((Message) obj).toByteArray(), obj -> ((Message) obj).toByteArray(), ConfirmQRCodeRequest::parseFrom,
    LoginResponse::parseFrom);
    /**
         * <pre>
         *  登出
         * </pre>
         */
    private static final StubMethodDescriptor logoutMethod = new StubMethodDescriptor("logout",
    LogoutRequest.class, com.bdsw.proto.common.Response.class, MethodDescriptor.RpcType.UNARY,
    obj -> ((Message) obj).toByteArray(), obj -> ((Message) obj).toByteArray(), LogoutRequest::parseFrom,
    com.bdsw.proto.common.Response::parseFrom);

    private static final StubMethodDescriptor logoutAsyncMethod = new StubMethodDescriptor("logout",
    LogoutRequest.class, CompletableFuture.class, MethodDescriptor.RpcType.UNARY,
    obj -> ((Message) obj).toByteArray(), obj -> ((Message) obj).toByteArray(), LogoutRequest::parseFrom,
    com.bdsw.proto.common.Response::parseFrom);

    private static final StubMethodDescriptor logoutProxyAsyncMethod = new StubMethodDescriptor("logoutAsync",
    LogoutRequest.class, com.bdsw.proto.common.Response.class, MethodDescriptor.RpcType.UNARY,
    obj -> ((Message) obj).toByteArray(), obj -> ((Message) obj).toByteArray(), LogoutRequest::parseFrom,
    com.bdsw.proto.common.Response::parseFrom);
    /**
         * <pre>
         *  刷新Token
         * </pre>
         */
    private static final StubMethodDescriptor refreshTokenMethod = new StubMethodDescriptor("refreshToken",
    RefreshTokenRequest.class, TokenResponse.class, MethodDescriptor.RpcType.UNARY,
    obj -> ((Message) obj).toByteArray(), obj -> ((Message) obj).toByteArray(), RefreshTokenRequest::parseFrom,
    TokenResponse::parseFrom);

    private static final StubMethodDescriptor refreshTokenAsyncMethod = new StubMethodDescriptor("refreshToken",
    RefreshTokenRequest.class, CompletableFuture.class, MethodDescriptor.RpcType.UNARY,
    obj -> ((Message) obj).toByteArray(), obj -> ((Message) obj).toByteArray(), RefreshTokenRequest::parseFrom,
    TokenResponse::parseFrom);

    private static final StubMethodDescriptor refreshTokenProxyAsyncMethod = new StubMethodDescriptor("refreshTokenAsync",
    RefreshTokenRequest.class, TokenResponse.class, MethodDescriptor.RpcType.UNARY,
    obj -> ((Message) obj).toByteArray(), obj -> ((Message) obj).toByteArray(), RefreshTokenRequest::parseFrom,
    TokenResponse::parseFrom);
    /**
         * <pre>
         *  验证Token
         * </pre>
         */
    private static final StubMethodDescriptor verifyTokenMethod = new StubMethodDescriptor("verifyToken",
    VerifyTokenRequest.class, VerifyTokenResponse.class, MethodDescriptor.RpcType.UNARY,
    obj -> ((Message) obj).toByteArray(), obj -> ((Message) obj).toByteArray(), VerifyTokenRequest::parseFrom,
    VerifyTokenResponse::parseFrom);

    private static final StubMethodDescriptor verifyTokenAsyncMethod = new StubMethodDescriptor("verifyToken",
    VerifyTokenRequest.class, CompletableFuture.class, MethodDescriptor.RpcType.UNARY,
    obj -> ((Message) obj).toByteArray(), obj -> ((Message) obj).toByteArray(), VerifyTokenRequest::parseFrom,
    VerifyTokenResponse::parseFrom);

    private static final StubMethodDescriptor verifyTokenProxyAsyncMethod = new StubMethodDescriptor("verifyTokenAsync",
    VerifyTokenRequest.class, VerifyTokenResponse.class, MethodDescriptor.RpcType.UNARY,
    obj -> ((Message) obj).toByteArray(), obj -> ((Message) obj).toByteArray(), VerifyTokenRequest::parseFrom,
    VerifyTokenResponse::parseFrom);
    /**
         * <pre>
         *  强制下线（多设备管理）
         * </pre>
         */
    private static final StubMethodDescriptor forceLogoutMethod = new StubMethodDescriptor("forceLogout",
    ForceLogoutRequest.class, com.bdsw.proto.common.Response.class, MethodDescriptor.RpcType.UNARY,
    obj -> ((Message) obj).toByteArray(), obj -> ((Message) obj).toByteArray(), ForceLogoutRequest::parseFrom,
    com.bdsw.proto.common.Response::parseFrom);

    private static final StubMethodDescriptor forceLogoutAsyncMethod = new StubMethodDescriptor("forceLogout",
    ForceLogoutRequest.class, CompletableFuture.class, MethodDescriptor.RpcType.UNARY,
    obj -> ((Message) obj).toByteArray(), obj -> ((Message) obj).toByteArray(), ForceLogoutRequest::parseFrom,
    com.bdsw.proto.common.Response::parseFrom);

    private static final StubMethodDescriptor forceLogoutProxyAsyncMethod = new StubMethodDescriptor("forceLogoutAsync",
    ForceLogoutRequest.class, com.bdsw.proto.common.Response.class, MethodDescriptor.RpcType.UNARY,
    obj -> ((Message) obj).toByteArray(), obj -> ((Message) obj).toByteArray(), ForceLogoutRequest::parseFrom,
    com.bdsw.proto.common.Response::parseFrom);
    /**
         * <pre>
         *  获取用户设备列表
         * </pre>
         */
    private static final StubMethodDescriptor getUserDevicesMethod = new StubMethodDescriptor("getUserDevices",
    UserDevicesRequest.class, UserDevicesResponse.class, MethodDescriptor.RpcType.UNARY,
    obj -> ((Message) obj).toByteArray(), obj -> ((Message) obj).toByteArray(), UserDevicesRequest::parseFrom,
    UserDevicesResponse::parseFrom);

    private static final StubMethodDescriptor getUserDevicesAsyncMethod = new StubMethodDescriptor("getUserDevices",
    UserDevicesRequest.class, CompletableFuture.class, MethodDescriptor.RpcType.UNARY,
    obj -> ((Message) obj).toByteArray(), obj -> ((Message) obj).toByteArray(), UserDevicesRequest::parseFrom,
    UserDevicesResponse::parseFrom);

    private static final StubMethodDescriptor getUserDevicesProxyAsyncMethod = new StubMethodDescriptor("getUserDevicesAsync",
    UserDevicesRequest.class, UserDevicesResponse.class, MethodDescriptor.RpcType.UNARY,
    obj -> ((Message) obj).toByteArray(), obj -> ((Message) obj).toByteArray(), UserDevicesRequest::parseFrom,
    UserDevicesResponse::parseFrom);




    static{
        serviceDescriptor.addMethod(loginByPasswordMethod);
        serviceDescriptor.addMethod(loginByPasswordProxyAsyncMethod);
        serviceDescriptor.addMethod(loginByTokenMethod);
        serviceDescriptor.addMethod(loginByTokenProxyAsyncMethod);
        serviceDescriptor.addMethod(generateLoginQRCodeMethod);
        serviceDescriptor.addMethod(generateLoginQRCodeProxyAsyncMethod);
        serviceDescriptor.addMethod(confirmQRCodeLoginMethod);
        serviceDescriptor.addMethod(confirmQRCodeLoginProxyAsyncMethod);
        serviceDescriptor.addMethod(logoutMethod);
        serviceDescriptor.addMethod(logoutProxyAsyncMethod);
        serviceDescriptor.addMethod(refreshTokenMethod);
        serviceDescriptor.addMethod(refreshTokenProxyAsyncMethod);
        serviceDescriptor.addMethod(verifyTokenMethod);
        serviceDescriptor.addMethod(verifyTokenProxyAsyncMethod);
        serviceDescriptor.addMethod(forceLogoutMethod);
        serviceDescriptor.addMethod(forceLogoutProxyAsyncMethod);
        serviceDescriptor.addMethod(getUserDevicesMethod);
        serviceDescriptor.addMethod(getUserDevicesProxyAsyncMethod);
    }

    public static class AuthServiceStub implements AuthService{
        private final Invoker<AuthService> invoker;

        public AuthServiceStub(Invoker<AuthService> invoker) {
            this.invoker = invoker;
        }

        /**
         * <pre>
         *  密码登录
         * </pre>
         */
        @Override
        public LoginResponse loginByPassword(PasswordLoginRequest request){
            return StubInvocationUtil.unaryCall(invoker, loginByPasswordMethod, request);
        }

        public CompletableFuture<LoginResponse> loginByPasswordAsync(PasswordLoginRequest request){
            return StubInvocationUtil.unaryCall(invoker, loginByPasswordAsyncMethod, request);
        }

        /**
         * <pre>
         *  密码登录
         * </pre>
         */
        public void loginByPassword(PasswordLoginRequest request, StreamObserver<LoginResponse> responseObserver){
            StubInvocationUtil.unaryCall(invoker, loginByPasswordMethod , request, responseObserver);
        }
        /**
         * <pre>
         *  Token登录/验证
         * </pre>
         */
        @Override
        public LoginResponse loginByToken(TokenLoginRequest request){
            return StubInvocationUtil.unaryCall(invoker, loginByTokenMethod, request);
        }

        public CompletableFuture<LoginResponse> loginByTokenAsync(TokenLoginRequest request){
            return StubInvocationUtil.unaryCall(invoker, loginByTokenAsyncMethod, request);
        }

        /**
         * <pre>
         *  Token登录/验证
         * </pre>
         */
        public void loginByToken(TokenLoginRequest request, StreamObserver<LoginResponse> responseObserver){
            StubInvocationUtil.unaryCall(invoker, loginByTokenMethod , request, responseObserver);
        }
        /**
         * <pre>
         *  二维码登录（生成二维码）
         * </pre>
         */
        @Override
        public QRCodeResponse generateLoginQRCode(GenerateQRCodeRequest request){
            return StubInvocationUtil.unaryCall(invoker, generateLoginQRCodeMethod, request);
        }

        public CompletableFuture<QRCodeResponse> generateLoginQRCodeAsync(GenerateQRCodeRequest request){
            return StubInvocationUtil.unaryCall(invoker, generateLoginQRCodeAsyncMethod, request);
        }

        /**
         * <pre>
         *  二维码登录（生成二维码）
         * </pre>
         */
        public void generateLoginQRCode(GenerateQRCodeRequest request, StreamObserver<QRCodeResponse> responseObserver){
            StubInvocationUtil.unaryCall(invoker, generateLoginQRCodeMethod , request, responseObserver);
        }
        /**
         * <pre>
         *  二维码登录（扫码确认）
         * </pre>
         */
        @Override
        public LoginResponse confirmQRCodeLogin(ConfirmQRCodeRequest request){
            return StubInvocationUtil.unaryCall(invoker, confirmQRCodeLoginMethod, request);
        }

        public CompletableFuture<LoginResponse> confirmQRCodeLoginAsync(ConfirmQRCodeRequest request){
            return StubInvocationUtil.unaryCall(invoker, confirmQRCodeLoginAsyncMethod, request);
        }

        /**
         * <pre>
         *  二维码登录（扫码确认）
         * </pre>
         */
        public void confirmQRCodeLogin(ConfirmQRCodeRequest request, StreamObserver<LoginResponse> responseObserver){
            StubInvocationUtil.unaryCall(invoker, confirmQRCodeLoginMethod , request, responseObserver);
        }
        /**
         * <pre>
         *  登出
         * </pre>
         */
        @Override
        public com.bdsw.proto.common.Response logout(LogoutRequest request){
            return StubInvocationUtil.unaryCall(invoker, logoutMethod, request);
        }

        public CompletableFuture<com.bdsw.proto.common.Response> logoutAsync(LogoutRequest request){
            return StubInvocationUtil.unaryCall(invoker, logoutAsyncMethod, request);
        }

        /**
         * <pre>
         *  登出
         * </pre>
         */
        public void logout(LogoutRequest request, StreamObserver<com.bdsw.proto.common.Response> responseObserver){
            StubInvocationUtil.unaryCall(invoker, logoutMethod , request, responseObserver);
        }
        /**
         * <pre>
         *  刷新Token
         * </pre>
         */
        @Override
        public TokenResponse refreshToken(RefreshTokenRequest request){
            return StubInvocationUtil.unaryCall(invoker, refreshTokenMethod, request);
        }

        public CompletableFuture<TokenResponse> refreshTokenAsync(RefreshTokenRequest request){
            return StubInvocationUtil.unaryCall(invoker, refreshTokenAsyncMethod, request);
        }

        /**
         * <pre>
         *  刷新Token
         * </pre>
         */
        public void refreshToken(RefreshTokenRequest request, StreamObserver<TokenResponse> responseObserver){
            StubInvocationUtil.unaryCall(invoker, refreshTokenMethod , request, responseObserver);
        }
        /**
         * <pre>
         *  验证Token
         * </pre>
         */
        @Override
        public VerifyTokenResponse verifyToken(VerifyTokenRequest request){
            return StubInvocationUtil.unaryCall(invoker, verifyTokenMethod, request);
        }

        public CompletableFuture<VerifyTokenResponse> verifyTokenAsync(VerifyTokenRequest request){
            return StubInvocationUtil.unaryCall(invoker, verifyTokenAsyncMethod, request);
        }

        /**
         * <pre>
         *  验证Token
         * </pre>
         */
        public void verifyToken(VerifyTokenRequest request, StreamObserver<VerifyTokenResponse> responseObserver){
            StubInvocationUtil.unaryCall(invoker, verifyTokenMethod , request, responseObserver);
        }
        /**
         * <pre>
         *  强制下线（多设备管理）
         * </pre>
         */
        @Override
        public com.bdsw.proto.common.Response forceLogout(ForceLogoutRequest request){
            return StubInvocationUtil.unaryCall(invoker, forceLogoutMethod, request);
        }

        public CompletableFuture<com.bdsw.proto.common.Response> forceLogoutAsync(ForceLogoutRequest request){
            return StubInvocationUtil.unaryCall(invoker, forceLogoutAsyncMethod, request);
        }

        /**
         * <pre>
         *  强制下线（多设备管理）
         * </pre>
         */
        public void forceLogout(ForceLogoutRequest request, StreamObserver<com.bdsw.proto.common.Response> responseObserver){
            StubInvocationUtil.unaryCall(invoker, forceLogoutMethod , request, responseObserver);
        }
        /**
         * <pre>
         *  获取用户设备列表
         * </pre>
         */
        @Override
        public UserDevicesResponse getUserDevices(UserDevicesRequest request){
            return StubInvocationUtil.unaryCall(invoker, getUserDevicesMethod, request);
        }

        public CompletableFuture<UserDevicesResponse> getUserDevicesAsync(UserDevicesRequest request){
            return StubInvocationUtil.unaryCall(invoker, getUserDevicesAsyncMethod, request);
        }

        /**
         * <pre>
         *  获取用户设备列表
         * </pre>
         */
        public void getUserDevices(UserDevicesRequest request, StreamObserver<UserDevicesResponse> responseObserver){
            StubInvocationUtil.unaryCall(invoker, getUserDevicesMethod , request, responseObserver);
        }



    }

    public static abstract class AuthServiceImplBase implements AuthService, ServerService<AuthService> {

        private <T, R> BiConsumer<T, StreamObserver<R>> syncToAsync(java.util.function.Function<T, R> syncFun) {
            return new BiConsumer<T, StreamObserver<R>>() {
                @Override
                public void accept(T t, StreamObserver<R> observer) {
                    try {
                        R ret = syncFun.apply(t);
                        observer.onNext(ret);
                        observer.onCompleted();
                    } catch (Throwable e) {
                        observer.onError(e);
                    }
                }
            };
        }

        @Override
        public CompletableFuture<LoginResponse> loginByPasswordAsync(PasswordLoginRequest request){
                return CompletableFuture.completedFuture(loginByPassword(request));
        }
        @Override
        public CompletableFuture<LoginResponse> loginByTokenAsync(TokenLoginRequest request){
                return CompletableFuture.completedFuture(loginByToken(request));
        }
        @Override
        public CompletableFuture<QRCodeResponse> generateLoginQRCodeAsync(GenerateQRCodeRequest request){
                return CompletableFuture.completedFuture(generateLoginQRCode(request));
        }
        @Override
        public CompletableFuture<LoginResponse> confirmQRCodeLoginAsync(ConfirmQRCodeRequest request){
                return CompletableFuture.completedFuture(confirmQRCodeLogin(request));
        }
        @Override
        public CompletableFuture<com.bdsw.proto.common.Response> logoutAsync(LogoutRequest request){
                return CompletableFuture.completedFuture(logout(request));
        }
        @Override
        public CompletableFuture<TokenResponse> refreshTokenAsync(RefreshTokenRequest request){
                return CompletableFuture.completedFuture(refreshToken(request));
        }
        @Override
        public CompletableFuture<VerifyTokenResponse> verifyTokenAsync(VerifyTokenRequest request){
                return CompletableFuture.completedFuture(verifyToken(request));
        }
        @Override
        public CompletableFuture<com.bdsw.proto.common.Response> forceLogoutAsync(ForceLogoutRequest request){
                return CompletableFuture.completedFuture(forceLogout(request));
        }
        @Override
        public CompletableFuture<UserDevicesResponse> getUserDevicesAsync(UserDevicesRequest request){
                return CompletableFuture.completedFuture(getUserDevices(request));
        }

        /**
        * This server stream type unary method is <b>only</b> used for generated stub to support async unary method.
        * It will not be called if you are NOT using Dubbo3 generated triple stub and <b>DO NOT</b> implement this method.
        */
        public void loginByPassword(PasswordLoginRequest request, StreamObserver<LoginResponse> responseObserver){
            loginByPasswordAsync(request).whenComplete((r, t) -> {
                if (t != null) {
                    responseObserver.onError(t);
                } else {
                    responseObserver.onNext(r);
                    responseObserver.onCompleted();
                }
            });
        }
        public void loginByToken(TokenLoginRequest request, StreamObserver<LoginResponse> responseObserver){
            loginByTokenAsync(request).whenComplete((r, t) -> {
                if (t != null) {
                    responseObserver.onError(t);
                } else {
                    responseObserver.onNext(r);
                    responseObserver.onCompleted();
                }
            });
        }
        public void generateLoginQRCode(GenerateQRCodeRequest request, StreamObserver<QRCodeResponse> responseObserver){
            generateLoginQRCodeAsync(request).whenComplete((r, t) -> {
                if (t != null) {
                    responseObserver.onError(t);
                } else {
                    responseObserver.onNext(r);
                    responseObserver.onCompleted();
                }
            });
        }
        public void confirmQRCodeLogin(ConfirmQRCodeRequest request, StreamObserver<LoginResponse> responseObserver){
            confirmQRCodeLoginAsync(request).whenComplete((r, t) -> {
                if (t != null) {
                    responseObserver.onError(t);
                } else {
                    responseObserver.onNext(r);
                    responseObserver.onCompleted();
                }
            });
        }
        public void logout(LogoutRequest request, StreamObserver<com.bdsw.proto.common.Response> responseObserver){
            logoutAsync(request).whenComplete((r, t) -> {
                if (t != null) {
                    responseObserver.onError(t);
                } else {
                    responseObserver.onNext(r);
                    responseObserver.onCompleted();
                }
            });
        }
        public void refreshToken(RefreshTokenRequest request, StreamObserver<TokenResponse> responseObserver){
            refreshTokenAsync(request).whenComplete((r, t) -> {
                if (t != null) {
                    responseObserver.onError(t);
                } else {
                    responseObserver.onNext(r);
                    responseObserver.onCompleted();
                }
            });
        }
        public void verifyToken(VerifyTokenRequest request, StreamObserver<VerifyTokenResponse> responseObserver){
            verifyTokenAsync(request).whenComplete((r, t) -> {
                if (t != null) {
                    responseObserver.onError(t);
                } else {
                    responseObserver.onNext(r);
                    responseObserver.onCompleted();
                }
            });
        }
        public void forceLogout(ForceLogoutRequest request, StreamObserver<com.bdsw.proto.common.Response> responseObserver){
            forceLogoutAsync(request).whenComplete((r, t) -> {
                if (t != null) {
                    responseObserver.onError(t);
                } else {
                    responseObserver.onNext(r);
                    responseObserver.onCompleted();
                }
            });
        }
        public void getUserDevices(UserDevicesRequest request, StreamObserver<UserDevicesResponse> responseObserver){
            getUserDevicesAsync(request).whenComplete((r, t) -> {
                if (t != null) {
                    responseObserver.onError(t);
                } else {
                    responseObserver.onNext(r);
                    responseObserver.onCompleted();
                }
            });
        }

        @Override
        public final Invoker<AuthService> getInvoker(URL url) {
            PathResolver pathResolver = url.getOrDefaultFrameworkModel()
            .getExtensionLoader(PathResolver.class)
            .getDefaultExtension();
            Map<String,StubMethodHandler<?, ?>> handlers = new HashMap<>();

            pathResolver.addNativeStub( "/" + SERVICE_NAME + "/loginByPassword");
            pathResolver.addNativeStub( "/" + SERVICE_NAME + "/loginByPasswordAsync");
            // for compatibility
            pathResolver.addNativeStub( "/" + JAVA_SERVICE_NAME + "/loginByPassword");
            pathResolver.addNativeStub( "/" + JAVA_SERVICE_NAME + "/loginByPasswordAsync");

            pathResolver.addNativeStub( "/" + SERVICE_NAME + "/loginByToken");
            pathResolver.addNativeStub( "/" + SERVICE_NAME + "/loginByTokenAsync");
            // for compatibility
            pathResolver.addNativeStub( "/" + JAVA_SERVICE_NAME + "/loginByToken");
            pathResolver.addNativeStub( "/" + JAVA_SERVICE_NAME + "/loginByTokenAsync");

            pathResolver.addNativeStub( "/" + SERVICE_NAME + "/generateLoginQRCode");
            pathResolver.addNativeStub( "/" + SERVICE_NAME + "/generateLoginQRCodeAsync");
            // for compatibility
            pathResolver.addNativeStub( "/" + JAVA_SERVICE_NAME + "/generateLoginQRCode");
            pathResolver.addNativeStub( "/" + JAVA_SERVICE_NAME + "/generateLoginQRCodeAsync");

            pathResolver.addNativeStub( "/" + SERVICE_NAME + "/confirmQRCodeLogin");
            pathResolver.addNativeStub( "/" + SERVICE_NAME + "/confirmQRCodeLoginAsync");
            // for compatibility
            pathResolver.addNativeStub( "/" + JAVA_SERVICE_NAME + "/confirmQRCodeLogin");
            pathResolver.addNativeStub( "/" + JAVA_SERVICE_NAME + "/confirmQRCodeLoginAsync");

            pathResolver.addNativeStub( "/" + SERVICE_NAME + "/logout");
            pathResolver.addNativeStub( "/" + SERVICE_NAME + "/logoutAsync");
            // for compatibility
            pathResolver.addNativeStub( "/" + JAVA_SERVICE_NAME + "/logout");
            pathResolver.addNativeStub( "/" + JAVA_SERVICE_NAME + "/logoutAsync");

            pathResolver.addNativeStub( "/" + SERVICE_NAME + "/refreshToken");
            pathResolver.addNativeStub( "/" + SERVICE_NAME + "/refreshTokenAsync");
            // for compatibility
            pathResolver.addNativeStub( "/" + JAVA_SERVICE_NAME + "/refreshToken");
            pathResolver.addNativeStub( "/" + JAVA_SERVICE_NAME + "/refreshTokenAsync");

            pathResolver.addNativeStub( "/" + SERVICE_NAME + "/verifyToken");
            pathResolver.addNativeStub( "/" + SERVICE_NAME + "/verifyTokenAsync");
            // for compatibility
            pathResolver.addNativeStub( "/" + JAVA_SERVICE_NAME + "/verifyToken");
            pathResolver.addNativeStub( "/" + JAVA_SERVICE_NAME + "/verifyTokenAsync");

            pathResolver.addNativeStub( "/" + SERVICE_NAME + "/forceLogout");
            pathResolver.addNativeStub( "/" + SERVICE_NAME + "/forceLogoutAsync");
            // for compatibility
            pathResolver.addNativeStub( "/" + JAVA_SERVICE_NAME + "/forceLogout");
            pathResolver.addNativeStub( "/" + JAVA_SERVICE_NAME + "/forceLogoutAsync");

            pathResolver.addNativeStub( "/" + SERVICE_NAME + "/getUserDevices");
            pathResolver.addNativeStub( "/" + SERVICE_NAME + "/getUserDevicesAsync");
            // for compatibility
            pathResolver.addNativeStub( "/" + JAVA_SERVICE_NAME + "/getUserDevices");
            pathResolver.addNativeStub( "/" + JAVA_SERVICE_NAME + "/getUserDevicesAsync");


            BiConsumer<PasswordLoginRequest, StreamObserver<LoginResponse>> loginByPasswordFunc = this::loginByPassword;
            handlers.put(loginByPasswordMethod.getMethodName(), new UnaryStubMethodHandler<>(loginByPasswordFunc));
            BiConsumer<PasswordLoginRequest, StreamObserver<LoginResponse>> loginByPasswordAsyncFunc = syncToAsync(this::loginByPassword);
            handlers.put(loginByPasswordProxyAsyncMethod.getMethodName(), new UnaryStubMethodHandler<>(loginByPasswordAsyncFunc));
            BiConsumer<TokenLoginRequest, StreamObserver<LoginResponse>> loginByTokenFunc = this::loginByToken;
            handlers.put(loginByTokenMethod.getMethodName(), new UnaryStubMethodHandler<>(loginByTokenFunc));
            BiConsumer<TokenLoginRequest, StreamObserver<LoginResponse>> loginByTokenAsyncFunc = syncToAsync(this::loginByToken);
            handlers.put(loginByTokenProxyAsyncMethod.getMethodName(), new UnaryStubMethodHandler<>(loginByTokenAsyncFunc));
            BiConsumer<GenerateQRCodeRequest, StreamObserver<QRCodeResponse>> generateLoginQRCodeFunc = this::generateLoginQRCode;
            handlers.put(generateLoginQRCodeMethod.getMethodName(), new UnaryStubMethodHandler<>(generateLoginQRCodeFunc));
            BiConsumer<GenerateQRCodeRequest, StreamObserver<QRCodeResponse>> generateLoginQRCodeAsyncFunc = syncToAsync(this::generateLoginQRCode);
            handlers.put(generateLoginQRCodeProxyAsyncMethod.getMethodName(), new UnaryStubMethodHandler<>(generateLoginQRCodeAsyncFunc));
            BiConsumer<ConfirmQRCodeRequest, StreamObserver<LoginResponse>> confirmQRCodeLoginFunc = this::confirmQRCodeLogin;
            handlers.put(confirmQRCodeLoginMethod.getMethodName(), new UnaryStubMethodHandler<>(confirmQRCodeLoginFunc));
            BiConsumer<ConfirmQRCodeRequest, StreamObserver<LoginResponse>> confirmQRCodeLoginAsyncFunc = syncToAsync(this::confirmQRCodeLogin);
            handlers.put(confirmQRCodeLoginProxyAsyncMethod.getMethodName(), new UnaryStubMethodHandler<>(confirmQRCodeLoginAsyncFunc));
            BiConsumer<LogoutRequest, StreamObserver<com.bdsw.proto.common.Response>> logoutFunc = this::logout;
            handlers.put(logoutMethod.getMethodName(), new UnaryStubMethodHandler<>(logoutFunc));
            BiConsumer<LogoutRequest, StreamObserver<com.bdsw.proto.common.Response>> logoutAsyncFunc = syncToAsync(this::logout);
            handlers.put(logoutProxyAsyncMethod.getMethodName(), new UnaryStubMethodHandler<>(logoutAsyncFunc));
            BiConsumer<RefreshTokenRequest, StreamObserver<TokenResponse>> refreshTokenFunc = this::refreshToken;
            handlers.put(refreshTokenMethod.getMethodName(), new UnaryStubMethodHandler<>(refreshTokenFunc));
            BiConsumer<RefreshTokenRequest, StreamObserver<TokenResponse>> refreshTokenAsyncFunc = syncToAsync(this::refreshToken);
            handlers.put(refreshTokenProxyAsyncMethod.getMethodName(), new UnaryStubMethodHandler<>(refreshTokenAsyncFunc));
            BiConsumer<VerifyTokenRequest, StreamObserver<VerifyTokenResponse>> verifyTokenFunc = this::verifyToken;
            handlers.put(verifyTokenMethod.getMethodName(), new UnaryStubMethodHandler<>(verifyTokenFunc));
            BiConsumer<VerifyTokenRequest, StreamObserver<VerifyTokenResponse>> verifyTokenAsyncFunc = syncToAsync(this::verifyToken);
            handlers.put(verifyTokenProxyAsyncMethod.getMethodName(), new UnaryStubMethodHandler<>(verifyTokenAsyncFunc));
            BiConsumer<ForceLogoutRequest, StreamObserver<com.bdsw.proto.common.Response>> forceLogoutFunc = this::forceLogout;
            handlers.put(forceLogoutMethod.getMethodName(), new UnaryStubMethodHandler<>(forceLogoutFunc));
            BiConsumer<ForceLogoutRequest, StreamObserver<com.bdsw.proto.common.Response>> forceLogoutAsyncFunc = syncToAsync(this::forceLogout);
            handlers.put(forceLogoutProxyAsyncMethod.getMethodName(), new UnaryStubMethodHandler<>(forceLogoutAsyncFunc));
            BiConsumer<UserDevicesRequest, StreamObserver<UserDevicesResponse>> getUserDevicesFunc = this::getUserDevices;
            handlers.put(getUserDevicesMethod.getMethodName(), new UnaryStubMethodHandler<>(getUserDevicesFunc));
            BiConsumer<UserDevicesRequest, StreamObserver<UserDevicesResponse>> getUserDevicesAsyncFunc = syncToAsync(this::getUserDevices);
            handlers.put(getUserDevicesProxyAsyncMethod.getMethodName(), new UnaryStubMethodHandler<>(getUserDevicesAsyncFunc));




            return new StubInvoker<>(this, url, AuthService.class, handlers);
        }


        @Override
        public LoginResponse loginByPassword(PasswordLoginRequest request){
            throw unimplementedMethodException(loginByPasswordMethod);
        }

        @Override
        public LoginResponse loginByToken(TokenLoginRequest request){
            throw unimplementedMethodException(loginByTokenMethod);
        }

        @Override
        public QRCodeResponse generateLoginQRCode(GenerateQRCodeRequest request){
            throw unimplementedMethodException(generateLoginQRCodeMethod);
        }

        @Override
        public LoginResponse confirmQRCodeLogin(ConfirmQRCodeRequest request){
            throw unimplementedMethodException(confirmQRCodeLoginMethod);
        }

        @Override
        public com.bdsw.proto.common.Response logout(LogoutRequest request){
            throw unimplementedMethodException(logoutMethod);
        }

        @Override
        public TokenResponse refreshToken(RefreshTokenRequest request){
            throw unimplementedMethodException(refreshTokenMethod);
        }

        @Override
        public VerifyTokenResponse verifyToken(VerifyTokenRequest request){
            throw unimplementedMethodException(verifyTokenMethod);
        }

        @Override
        public com.bdsw.proto.common.Response forceLogout(ForceLogoutRequest request){
            throw unimplementedMethodException(forceLogoutMethod);
        }

        @Override
        public UserDevicesResponse getUserDevices(UserDevicesRequest request){
            throw unimplementedMethodException(getUserDevicesMethod);
        }





        @Override
        public final ServiceDescriptor getServiceDescriptor() {
            return serviceDescriptor;
        }
        private RpcException unimplementedMethodException(StubMethodDescriptor methodDescriptor) {
            return TriRpcStatus.UNIMPLEMENTED.withDescription(String.format("Method %s is unimplemented",
                "/" + serviceDescriptor.getInterfaceName() + "/" + methodDescriptor.getMethodName())).asException();
        }
    }

}
