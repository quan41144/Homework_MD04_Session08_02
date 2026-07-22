package ra.appointmentservice.service.Impl;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ra.appointmentservice.client.DoctorClient;
import ra.appointmentservice.exception.ServerUnavailableException;

@Service
@RequiredArgsConstructor
public class AppointmentManagementServiceImpl {
    private final DoctorClient doctorClient;
    @CircuitBreaker(name = "doctorService", fallbackMethod = "getDoctorByIdFallBack")
    public Object callDoctorService(Long id) {
        return doctorClient.getDoctorById(id);
    }
    public Object getDoctorByIdFallBack(Long id, Exception e) {
        throw new ServerUnavailableException("Hiện tại không thể kiểm tra thông tin bác sĩ, vui lòng thử lại sau vài giây");
    }
}
