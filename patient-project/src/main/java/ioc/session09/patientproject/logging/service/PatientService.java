package ioc.session09.patientproject.logging.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class PatientService {

    public void searchPatients() {
        log.trace("=== LOG TRACE ==: Đang lục tìm chi tiết dữ liệu trong cache...");
        log.debug("=== LOG DEBUG ==: Đang chuẩn bị câu lệnh SQL truy vấn bệnh nhân...");
        log.info("=== LOG INFO ==: Xử lý logic tìm kiếm hoàn tất.");
    }
}