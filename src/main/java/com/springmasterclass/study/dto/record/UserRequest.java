package com.springmasterclass.study.dto.record;

import com.springmasterclass.study.anotation.Cccd;
import jakarta.validation.constraints.*;

public record UserRequest(
        @NotEmpty(message = "Tên không được null không được để trống")
        @NotNull(message = "Tên không được để trống")
        @NotBlank(message = "Tên không null, không rỗng, không chỉ chứa khoảng trắng")
        String name,
        String address,

        @Min(value = 0, message = "Sô điện thoại phải lớn hơn hoặc bằng 0")
        @Size(min = 10, max = 11, message = "Số điện thoại phải có độ dài từ 10 đến 11 ký tự")
        String phone,

        @Email(message = "Email không hợp lệ")
        @NotBlank
        String email,
        String username,
        String password,
        @Cccd
        String cccd
) {
}
