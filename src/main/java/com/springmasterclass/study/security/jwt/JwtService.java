package com.springmasterclass.study.security.jwt;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import java.security.Key;
import java.util.*;
import java.util.function.Function;

@Service
public class JwtService {

    @Value("${jwt.secret}")
    private String secret;
    @Value("${jwt.expiration}")
    private Long expiration;

    // Chuẩn bị thông tin bổ sung của  người dùng
//    public String generateToken(UserDetails userDetails){
//        Map<String,Object> claims = new HashMap<>();
//
//        // ví dụ : You can add role: claims.put("roles", userDetails.getAuthorities();
//        return  createToken(claims, userDetails.getUsername());
//    }
    public String generateToken(UserDetails userDetails) {
        Map<String, Object> claims = new HashMap<>();
        List<String> roles = userDetails.getAuthorities().stream()
                .map(GrantedAuthority::getAuthority)
                .toList();
        claims.put("roles", roles);

        List<String> authorities = userDetails.getAuthorities().stream()
                .map(GrantedAuthority::getAuthority)
                .toList();
        claims.put("authorities",authorities);
        return createToken(claims, userDetails.getUsername());
    }



    // Create token
    // Thực hiện tạo Jwt
    private String createToken(Map<String, Object> claims, String subject) {
        return Jwts.builder()
                .setClaims(claims)
                .setSubject(subject)
                .setIssuedAt(new Date(System.currentTimeMillis()))
                .setExpiration(new Date(System.currentTimeMillis()+ expiration))
                .signWith(getSignKey(), SignatureAlgorithm.HS256 )
                .compact();

    }

    // Lấy Secret Key để ký JWT
    private Key getSignKey(){
        byte[] keyBytes = Base64.getDecoder().decode(secret); // Giải mã Base64 của đối tương secret thành mảng byte
        return Keys.hmacShaKeyFor(keyBytes); // Nó tạo ra một đối tượng Key phù hợp với thuật toán HMAC.
    }

    // Get username to token - Lấy username từ Jwt - Mục đích: Nhận JWT và trích xuất username được lưu trong Subject.
    public String extractUsername(String token){
        return extractClaims(token, Claims::getSubject);
    }

    // TODO [Bài 1.2]: Viết thêm (hoặc sửa) hàm extractAuthorities(String token) để đọc claim "authorities" từ JWT:
     @SuppressWarnings("unchecked")
     public List<String> extractAuthorities(String token) {
         return extractClaims(token, claims -> claims.get("authorities", List.class));
     }

    @SuppressWarnings("unchecked")
    public List<String> extractRoles(String token) {
        return extractClaims(token, claims -> claims.get("roles", List.class));
    }
    //Trích xuất thông tin từ JWT
    public <T> T extractClaims(String token, Function<Claims,T> claimsResolver){
        final Claims claims = extracAllClaims(token);  //Claims: Kiểu dữ liệu đại diện cho Payload JWT.
        return claimsResolver.apply(claims);
    }
    // Đọc toàn bộ Payload JWT
    private Claims extracAllClaims(String token ){
        return Jwts.parserBuilder()
                .setSigningKey(getSignKey())
                .build()
                .parseClaimsJws(token)
                .getBody();
    }

    // Check token expire - Kiểm tra JWT
    //Đây là phương thức kiểm tra token có hợp lệ đối với người dùng hiện tại hay không.
    public Boolean validateToken (String token,UserDetails userDetails){
        final String username = extractUsername(token);
        return (username.equals(userDetails.getUsername()) && !isTokenExpired(token));
    }
    //Kiểm tra thời gian hết hạn
    private Boolean isTokenExpired(String token){
        Date expiration = extractClaims(token, Claims::getExpiration);
        return expiration.before(new Date());
    }
}
