package ioc.session09.patientproject.logging.controller;

import ioc.session09.patientproject.logging.model.Patient;
import ioc.session09.patientproject.logging.service.PatientService; // Import service ở trên vào
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/patients")
@Slf4j
public class PatientController {

    @Autowired
    private PatientService patientService;

    @PostMapping
    public ResponseEntity<String> addPatient(@RequestBody Patient patient) {
        log.info("Tiếp nhận yêu cầu thêm bệnh nhân mới: {}", patient.getName());
        if (patient.getAge() > 120) {
            log.warn("CẢNH BÁO: Bệnh nhân {} có số tuổi bất thường: {} tuổi!", patient.getName(), patient.getAge());
        }
        return ResponseEntity.ok("Thêm bệnh nhân thành công: " + patient.getName());
    }

    @GetMapping("/search")
    public ResponseEntity<String> searchPatients() {
        log.info("Controller: Nhận yêu cầu tìm kiếm bệnh nhân");

        patientService.searchPatients();

        return ResponseEntity.ok("Tìm kiếm dữ liệu thành công! Hãy xem Console.");
    }
}