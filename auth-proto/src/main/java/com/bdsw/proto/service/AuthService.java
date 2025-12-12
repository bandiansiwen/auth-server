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
import com.google.protobuf.Message;

import java.util.HashMap;
import java.util.Map;
import java.util.function.BiConsumer;
import java.util.concurrent.CompletableFuture;

public interface AuthService extends org.apache.dubbo.rpc.model.DubboStub {

    String JAVA_SERVICE_NAME = "com.bdsw.proto.service.AuthService";
    String SERVICE_NAME = "com.bdsw.proto.service.AuthService";
    /**
         * <pre>
         *  密码登录
         * </pre>
         */
    LoginResponse loginByPassword(PasswordLoginRequest request);

    CompletableFuture<LoginResponse> loginByPasswordAsync(PasswordLoginRequest request);



    /**
         * <pre>
         *  Token登录/验证
         * </pre>
         */
    LoginResponse loginByToken(TokenLoginRequest request);

    CompletableFuture<LoginResponse> loginByTokenAsync(TokenLoginRequest request);



    /**
         * <pre>
         *  二维码登录（生成二维码）
         * </pre>
         */
    QRCodeResponse generateLoginQRCode(GenerateQRCodeRequest request);

    CompletableFuture<QRCodeResponse> generateLoginQRCodeAsync(GenerateQRCodeRequest request);



    /**
         * <pre>
         *  二维码登录（扫码确认）
         * </pre>
         */
    LoginResponse confirmQRCodeLogin(ConfirmQRCodeRequest request);

    CompletableFuture<LoginResponse> confirmQRCodeLoginAsync(ConfirmQRCodeRequest request);



    /**
         * <pre>
         *  登出
         * </pre>
         */
    com.bdsw.proto.common.Response logout(LogoutRequest request);

    CompletableFuture<com.bdsw.proto.common.Response> logoutAsync(LogoutRequest request);



    /**
         * <pre>
         *  刷新Token
         * </pre>
         */
    TokenResponse refreshToken(RefreshTokenRequest request);

    CompletableFuture<TokenResponse> refreshTokenAsync(RefreshTokenRequest request);



    /**
         * <pre>
         *  验证Token
         * </pre>
         */
    VerifyTokenResponse verifyToken(VerifyTokenRequest request);

    CompletableFuture<VerifyTokenResponse> verifyTokenAsync(VerifyTokenRequest request);



    /**
         * <pre>
         *  强制下线（多设备管理）
         * </pre>
         */
    com.bdsw.proto.common.Response forceLogout(ForceLogoutRequest request);

    CompletableFuture<com.bdsw.proto.common.Response> forceLogoutAsync(ForceLogoutRequest request);



    /**
         * <pre>
         *  获取用户设备列表
         * </pre>
         */
    UserDevicesResponse getUserDevices(UserDevicesRequest request);

    CompletableFuture<UserDevicesResponse> getUserDevicesAsync(UserDevicesRequest request);








}
