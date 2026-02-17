package dev.akarshmi.scholrforge.auth.dto;

public record TokenResponseDto (
        String accessToken,
        String refreshToken,
        long expiresInSeconds,
        String tokenType,
        UserDto user

){
    public static TokenResponseDto of(String accessToken,String refreshToken, long expiresInSeconds, UserDto user)
    {
        return new TokenResponseDto(accessToken,refreshToken,expiresInSeconds,"Bearer",user);

    }
}
