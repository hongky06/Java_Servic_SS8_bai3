package org.example.session08_baitap03.aspect;

import jakarta.servlet.http.HttpServletRequest;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

@Aspect
@Component
public class SecurityGatewayAspect {

    private final String VALID_OTP = "123456";

    @Before("@annotation(org.example.session08_baitap03.annotation.RequireOtp)")
    public void verifyGlobalOtp() {
        HttpServletRequest request = ((ServletRequestAttributes) RequestContextHolder.currentRequestAttributes()).getRequest();
        String userOtp = request.getHeader("X-OTP");

        System.out.println("[AOP INTEGRATION] Đang thẩm định mã OTP từ cổng Quốc tế...");

        if (userOtp == null || !VALID_OTP.equals(userOtp)) {
            System.err.println("[AOP BLOCKED] Giao dịch quốc tế bị chặn đứng: OTP không hợp lệ!");
            throw new SecurityException("Giao dịch bị từ chối: Mã OTP xác thực quốc tế không chính xác!");
        }
        System.out.println("[AOP PASSED] Xác thực thành công mã OTP.");
    }

    @Before("@annotation(org.example.session08_baitap03.annotation.RequireManagerApproval)")
    public void verifyManagerRole() {
        HttpServletRequest request = ((ServletRequestAttributes) RequestContextHolder.currentRequestAttributes()).getRequest();
        String userRole = request.getHeader("X-Role");

        System.out.println("[AOP INTEGRATION] Đang kiểm tra thẩm quyền hoàn tiền...");

        if (userRole == null || !"MANAGER".equals(userRole.toUpperCase())) {
            System.err.println("[AOP BLOCKED] Thao tác hoàn tiền bị từ chối. Chức vụ hiện tại: " + userRole);
            throw new SecurityException("Từ chối thực thi: Bạn không có quyền MANAGER để phê duyệt lệnh hoàn tiền!");
        }
        System.out.println("[AOP PASSED] Xác thực thẩm quyền MANAGER hợp lệ.");
    }
}