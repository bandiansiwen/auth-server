package com.bdsw.auth.dubbo;

import com.bdsw.proto.common.Response;
import com.bdsw.proto.service.*;
import lombok.extern.slf4j.Slf4j;
import org.apache.dubbo.config.annotation.DubboService;

import java.util.concurrent.CompletableFuture;

@Slf4j
@DubboService
public class DubboAuthServiceImpl implements AuthService {

    @Override
    public LoginResponse loginByPassword(PasswordLoginRequest request) {
        return null;
    }

    @Override
    public CompletableFuture<LoginResponse> loginByPasswordAsync(PasswordLoginRequest request) {
        return null;
    }

    @Override
    public LoginResponse loginByToken(TokenLoginRequest request) {
        return null;
    }

    @Override
    public CompletableFuture<LoginResponse> loginByTokenAsync(TokenLoginRequest request) {
        return null;
    }

    @Override
    public QRCodeResponse generateLoginQRCode(GenerateQRCodeRequest request) {
        return null;
    }

    @Override
    public CompletableFuture<QRCodeResponse> generateLoginQRCodeAsync(GenerateQRCodeRequest request) {
        return null;
    }

    @Override
    public LoginResponse confirmQRCodeLogin(ConfirmQRCodeRequest request) {
        return null;
    }

    @Override
    public CompletableFuture<LoginResponse> confirmQRCodeLoginAsync(ConfirmQRCodeRequest request) {
        return null;
    }

    @Override
    public Response logout(LogoutRequest request) {
        return null;
    }

    @Override
    public CompletableFuture<Response> logoutAsync(LogoutRequest request) {
        return null;
    }

    @Override
    public TokenResponse refreshToken(RefreshTokenRequest request) {
        return null;
    }

    @Override
    public CompletableFuture<TokenResponse> refreshTokenAsync(RefreshTokenRequest request) {
        return null;
    }

    @Override
    public VerifyTokenResponse verifyToken(VerifyTokenRequest request) {
        return null;
    }

    @Override
    public CompletableFuture<VerifyTokenResponse> verifyTokenAsync(VerifyTokenRequest request) {
        return null;
    }

    @Override
    public Response forceLogout(ForceLogoutRequest request) {
        return null;
    }

    @Override
    public CompletableFuture<Response> forceLogoutAsync(ForceLogoutRequest request) {
        return null;
    }

    @Override
    public UserDevicesResponse getUserDevices(UserDevicesRequest request) {
        return null;
    }

    @Override
    public CompletableFuture<UserDevicesResponse> getUserDevicesAsync(UserDevicesRequest request) {
        return null;
    }
}
